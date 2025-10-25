package com.rabbit.delay.producer;

import cn.hutool.json.JSONUtil;
import com.rabbit.delay.dto.MessageDTO;
import com.rabbit.delay.util.MessagePostProcessorUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.AmqpException;
import org.springframework.amqp.core.Message;
import org.springframework.amqp.core.MessageDeliveryMode;
import org.springframework.amqp.core.MessagePostProcessor;
import org.springframework.amqp.core.ReturnedMessage;
import org.springframework.amqp.rabbit.connection.CorrelationData;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.UUID;

import static com.rabbit.delay.config.DelayPluginRabbitMqConfig.DELAY_PLUGIN_EXCHANGE;
import static com.rabbit.delay.config.DelayPluginRabbitMqConfig.DELAY_PLUGIN_QUEUE_ROUTING_KEY;
import static com.rabbit.delay.config.DelayRabbitMqConfig.*;

/**
 * <p>
 * 延迟消息服务
 * 	---- 插件方式
 * </p>
 *
 * @author 福隆苑居士，公众号：【Java分享客栈】
 * @since 2022-07-27 11:09
 */
@Service
@Slf4j
public class RabbitDelayPluginService implements RabbitTemplate.ConfirmCallback, RabbitTemplate.ReturnsCallback {

	@Resource
	private RabbitTemplate rabbitTemplate;

	/**
	 * 发送5s延迟的消息
	 */
	public void sendDelay6sMsg(MessageDTO messageDTO) {
		// 声明要确认消息发送 (注意，只有一个RabbitTemplate可以支持回调，测试的时候开启那个就要注释掉这个，否则会抛异常。)
//		rabbitTemplate.setConfirmCallback(this);
//		rabbitTemplate.setReturnsCallback(this);

		// 构建消息唯一ID
		CorrelationData correlationData = new CorrelationData(UUID.randomUUID().toString());

		// 获取MessagePostProcessor
		MessagePostProcessor messagePostProcessor = MessagePostProcessorUtil
				.getMessagePostProcessor(MessageDeliveryMode.PERSISTENT, 6000);

		// 发送消息
		rabbitTemplate.convertAndSend(DELAY_PLUGIN_EXCHANGE, DELAY_PLUGIN_QUEUE_ROUTING_KEY, messageDTO, messagePostProcessor, correlationData);
		log.info("[延迟插件]>>>> 发送6s延迟的消息，发送对象：{}", JSONUtil.toJsonStr(messageDTO));
	}

	/**
	 * 消息发送确认
	 */
	@Override
	public void confirm(CorrelationData correlationData, boolean ack, String s) {
		if (ack) {
			log.debug("[延迟插件]>>>> 消息发送成功！msgId={}", correlationData.getId());
		} else {
			log.debug("[延迟插件]>>>> 消息发送失败！msgId={}，case={}", correlationData.getId(), s);
		}
	}

	/**
	 * 消息发送失败
	 */
	@Override
	public void returnedMessage(ReturnedMessage returnedMessage) {
		log.error("[延迟插件]>>>> 消息发送失败！replyCode={}, replyText={}", returnedMessage.getReplyCode(), returnedMessage.getReplyText());
	}
}
