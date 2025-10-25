package com.rabbit.delay.util;

import org.springframework.amqp.core.MessageDeliveryMode;
import org.springframework.amqp.core.MessagePostProcessor;

/**
 * <p>
 * MessagePostProcessor工具类
 * </p>
 *
 * @author 福隆苑居士，公众号：【Java分享客栈】
 * @since 2022-07-28 18:32
 */
public class MessagePostProcessorUtil {

	/**
	 * 获取MessagePostProcessor
	 * @param mode 投递模式
	 * @param delay 延迟时间，毫秒。
	 * @return 对象
	 */
	public static MessagePostProcessor getMessagePostProcessor(MessageDeliveryMode mode, Integer delay) {
		return message -> {
			message.getMessageProperties().setDeliveryMode(mode);
			message.getMessageProperties().setDelay(delay);
			return message;
		};
	}
}
