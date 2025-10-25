package com.rabbit.delay.config;

import org.springframework.amqp.core.*;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * <p>
 * 延迟插件 延迟队列声明
 * </p>
 *
 * @author 福隆苑居士，公众号：【Java分享客栈】
 * @since 2022-07-28 16:48
 */
@Configuration
public class DelayPluginRabbitMqConfig {
	// 延迟交换机名称
	public static final String DELAY_PLUGIN_EXCHANGE = "delay.plugin.exchange";
	// 延迟队列名称
	public static final String DELAY_PLUGIN_QUEUE = "delay.plugin.queue";
	// 路由名称
	public static final String DELAY_PLUGIN_QUEUE_ROUTING_KEY = "delay.plugin.queue.routingKey";

	// 声明交换机
	@Bean("delayPluginExchange")
	public DirectExchange delayPluginExchange() {
		DirectExchange exchange = new DirectExchange(DELAY_PLUGIN_EXCHANGE);
		// 设置延迟
		exchange.setDelayed(true);
		return exchange;
	}

	// 声明队列
	@Bean("delayPluginQueue")
	public Queue delayPluginQueue() {
		return new Queue(DELAY_PLUGIN_QUEUE);
	}

	// 绑定关系
	@Bean
	public Binding delayPluginBinding(@Qualifier("delayPluginQueue") Queue queue,
			@Qualifier("delayPluginExchange") DirectExchange exchange) {
		return BindingBuilder.bind(queue).to(exchange).with(DELAY_PLUGIN_QUEUE_ROUTING_KEY);
	}
}
