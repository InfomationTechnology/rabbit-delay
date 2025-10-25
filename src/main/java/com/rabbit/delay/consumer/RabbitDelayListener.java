package com.rabbit.delay.consumer;

import cn.hutool.json.JSONUtil;
import com.rabbit.delay.dto.MessageDTO;
import com.rabbitmq.client.Channel;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.support.AmqpHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.stereotype.Component;

import java.io.IOException;

import static com.rabbit.delay.config.DelayPluginRabbitMqConfig.DELAY_PLUGIN_QUEUE;
import static com.rabbit.delay.config.DelayRabbitMqConfig.DEAD_LETTER_QUEUE15M_NAME;
import static com.rabbit.delay.config.DelayRabbitMqConfig.DEAD_LETTER_QUEUE5S_NAME;

/**
 * <p>
 * MQ监听服务
 * </p>
 *
 * @author 福隆苑居士，公众号：【Java分享客栈】
 * @since 2022-07-27 14:31
 */
@Component
@Slf4j
public class RabbitDelayListener {

	/**
	 * 监听5s延迟消息的队列
	 */
	@RabbitListener(queues = DEAD_LETTER_QUEUE5S_NAME)
	public void receive5sHandler(MessageDTO messageDTO, Channel channel, @Header(AmqpHeaders.DELIVERY_TAG) long tag) {

		try {

			log.info("[RabbitDelayListener]>>>> 监听5s延迟消息：messageDTO={}", JSONUtil.toJsonStr(messageDTO));
			// 处理业务逻辑
			// ....

		} catch (Exception ex) {
			log.error("[RabbitDelayListener]>>>> 监听5s延迟消息发生异常: ", ex);
			// 记录错误日志
			// ....

		} finally {
			try {
				// 签收消息
				channel.basicAck(tag, false);
			} catch (IOException e) {
				log.error("[RabbitDelayListener]>>>> 签收发生异常: ", e);
			}
		}

	}

	/**
	 * 监听15min延迟消息的队列
	 */
	@RabbitListener(queues = DEAD_LETTER_QUEUE15M_NAME)
	public void receive15mHandler(MessageDTO messageDTO, Channel channel, @Header(AmqpHeaders.DELIVERY_TAG) long tag) {

		try {

			log.info("[RabbitDelayListener]>>>> 监听15min延迟消息：messageDTO={}", JSONUtil.toJsonStr(messageDTO));
			// 处理业务逻辑
			// ....

		} catch (Exception ex) {
			log.error("[RabbitDelayListener]>>>> 监听15min延迟消息发生异常: ", ex);
			// 记录错误日志
			// ....

		} finally {
			try {
				// 签收消息
				channel.basicAck(tag, false);
			} catch (IOException e) {
				log.error("[RabbitDelayListener]>>>> 签收发生异常: ", e);
			}
		}

	}

	/**
	 * 插件方式，监听5s延迟消息的队列
	 */
	@RabbitListener(queues = DELAY_PLUGIN_QUEUE)
	public void receivePlugin5sHandler(MessageDTO messageDTO, Channel channel, @Header(AmqpHeaders.DELIVERY_TAG) long tag) {

		try {

			log.info("[延迟插件]>>>> 监听6s延迟消息：messageDTO={}", JSONUtil.toJsonStr(messageDTO));
			// 处理业务逻辑
			// ....

		} catch (Exception ex) {
			log.error("[延迟插件]>>>> 监听6s延迟消息发生异常: ", ex);
			// 记录错误日志
			// ....

		} finally {
			try {
				// 签收消息
				channel.basicAck(tag, false);
			} catch (IOException e) {
				log.error("[延迟插件]>>>> 签收发生异常: ", e);
			}
		}

	}

}