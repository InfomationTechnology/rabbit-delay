package com.rabbit.delay.producer;

import cn.hutool.json.JSONUtil;
import com.rabbit.delay.dto.MessageDTO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.core.ReturnedMessage;
import org.springframework.amqp.rabbit.connection.CorrelationData;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

import java.util.UUID;

import static com.rabbit.delay.config.DelayRabbitMqConfig.*;

/**
 * <p>
 * 延迟消息服务
 * </p>
 *
 * @author 福隆苑居士，公众号：【Java分享客栈】
 * @since 2022-07-27 11:09
 */
@Service
@Slf4j
public class RabbitDelayService implements RabbitTemplate.ConfirmCallback, RabbitTemplate.ReturnsCallback {

	@Resource
	private RabbitTemplate rabbitTemplate;

	/**
	 * 发送5s延迟的消息
	 */
	public void sendDelay5sMsg(MessageDTO messageDTO) {
		// 声明要确认消息发送
		rabbitTemplate.setConfirmCallback(this);
		rabbitTemplate.setReturnsCallback(this);

		// 构建消息唯一ID
		CorrelationData correlationData = new CorrelationData(UUID.randomUUID().toString());

		// 发送消息
		rabbitTemplate.convertAndSend(DELAY_EXCHANGE_NAME, DELAY_QUEUE5S_ROUTING_KEY, messageDTO, correlationData);
		log.info("发送5s延迟的消息，发送对象：{}", JSONUtil.toJsonStr(messageDTO));
	}

	/**
	 * 发送15min延迟的消息
	 */
	public void sendDelay15mMsg(MessageDTO messageDTO) {
		// 声明要确认消息发送
		rabbitTemplate.setConfirmCallback(this);
		rabbitTemplate.setReturnsCallback(this);

		// 构建消息唯一ID
		CorrelationData correlationData = new CorrelationData(UUID.randomUUID().toString());

		// 发送消息
		rabbitTemplate.convertAndSend(DELAY_EXCHANGE_NAME, DELAY_QUEUE15M_ROUTING_KEY, messageDTO, correlationData);
		log.info("发送15min延迟的消息，发送对象：{}", JSONUtil.toJsonStr(messageDTO));
	}

	/**
	 * 消息发送确认
	 */
	@Override
	public void confirm(CorrelationData correlationData, boolean ack, String s) {
		if (ack) {
			log.debug("消息发送成功！msgId={}", correlationData.getId());
		} else {
			log.debug("消息发送失败！msgId={}，case={}", correlationData.getId(), s);
		}
	}

	/**
	 * 消息发送失败
	 */
	@Override
	public void returnedMessage(ReturnedMessage returnedMessage) {
		log.error("消息发送失败！returnedMessage={}", returnedMessage.getMessage());
	}
}
