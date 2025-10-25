package com.rabbit.delay.config;

import org.springframework.amqp.core.*;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.HashMap;
import java.util.Map;

/**
 * <p>
 * MQ交换机、路由、队列的声明及绑定关系
 * </p>
 *
 * @author 福隆苑居士，公众号：【Java分享客栈】
 * @since 2022-07-27 10:16
 */
@Configuration
public class DelayRabbitMqConfig {

	// =========================================== 延迟交换机和队列声明 start =========================================== //

	// ------------------------- 延迟交换机名称
	public static final String DELAY_EXCHANGE_NAME = "delay.queue.business.exchange";

	// ------------------------- 延迟队列名称
	// 5s延迟的队列
	public static final String DELAY_QUEUE5S_NAME = "delay.queue.business.queue5s";
	// 15min延迟的队列
	public static final String DELAY_QUEUE15M_NAME = "delay.queue.business.queue15m";

	// ------------------------- 延迟队列路由规则
	// 5s延迟的队列
	public static final String DELAY_QUEUE5S_ROUTING_KEY = "delay.queue.business.queue5s.routingKey";
	// 15min延迟的队列
	public static final String DELAY_QUEUE15M_ROUTING_KEY = "delay.queue.business.queue15m.routingKey";

	// 延迟交换机声明
	@Bean("delayExchange")
	public DirectExchange delayExchange(){
		return new DirectExchange(DELAY_EXCHANGE_NAME);
	}

	// 声明延迟交换机与5s延迟队列的绑定关系
	@Bean
	public Binding delayBinding5s(@Qualifier("delayQueue5s") Queue queue,
			@Qualifier("delayExchange") DirectExchange exchange){
		return BindingBuilder.bind(queue).to(exchange).with(DELAY_QUEUE5S_ROUTING_KEY);
	}

	// 声明延迟交换机与15min延迟队列的绑定关系
	@Bean
	public Binding delayBinding15m(@Qualifier("delayQueue15m") Queue queue,
			@Qualifier("delayExchange") DirectExchange exchange){
		return BindingBuilder.bind(queue).to(exchange).with(DELAY_QUEUE15M_ROUTING_KEY);
	}

	// 5s延迟的队列绑定到对应的死信交换机
	@Bean("delayQueue5s")
	public Queue delayQueue5s(){
		Map<String, Object> args = new HashMap<>(2);
		// x-dead-letter-exchange 这里声明当前队列绑定的死信交换机
		args.put("x-dead-letter-exchange", DEAD_LETTER_EXCHANGE);
		// x-dead-letter-routing-key 这里声明当前队列的死信路由key
		args.put("x-dead-letter-routing-key", DEAD_LETTER_QUEUE5S_ROUTING_KEY);
		// x-message-ttl 声明队列的TTL
		args.put("x-message-ttl", 5 * 1000);
		return QueueBuilder.durable(DELAY_QUEUE5S_NAME).withArguments(args).build();
	}

	// 15min延迟的队列绑定到对应的死信交换机
	@Bean("delayQueue15m")
	public Queue delayQueue15m(){
		Map<String, Object> args = new HashMap<>(2);
		// x-dead-letter-exchange 这里声明当前队列绑定的死信交换机
		args.put("x-dead-letter-exchange", DEAD_LETTER_EXCHANGE);
		// x-dead-letter-routing-key 这里声明当前队列的死信路由key
		args.put("x-dead-letter-routing-key", DEAD_LETTER_QUEUE15M_ROUTING_KEY);
		// x-message-ttl 声明队列的TTL
		args.put("x-message-ttl", 15 * 60 * 1000);
		return QueueBuilder.durable(DELAY_QUEUE15M_NAME).withArguments(args).build();
	}

	// =========================================== 延迟交换机和队列声明 end =========================================== //

	// ----------------------------------------------------------------------------------------------------------------- //

	// =========================================== 死信交换机和队列声明 start =========================================== //

	// ------------------------- 死信交换机名称
	public static final String DEAD_LETTER_EXCHANGE = "delay.queue.deadLetter.exchange";

	// ------------------------- 死信队列名称
	// 绑定5s延迟的死信队列
	public static final String DEAD_LETTER_QUEUE5S_NAME = "delay.queue.deadLetter.queue5s";
	// 绑定15min延迟的死信队列
	public static final String DEAD_LETTER_QUEUE15M_NAME = "delay.queue.deadLetter.queue15m";

	// ------------------------- 死信队列路由规则
	// 绑定5s延迟的死信队列
	public static final String DEAD_LETTER_QUEUE5S_ROUTING_KEY = "delay.queue.deadLetter.delay_5s.routingKey";
	// 绑定15min延迟的死信队列
	public static final String DEAD_LETTER_QUEUE15M_ROUTING_KEY = "delay.queue.deadLetter.delay_15m.routingKey";

	// 死信交换机声明
	@Bean("deadLetterExchange")
	public DirectExchange deadLetterExchange(){
		return new DirectExchange(DEAD_LETTER_EXCHANGE);
	}

	// 声明绑定5s延迟的死信队列
	@Bean("deadLetterQueue5s")
	public Queue deadLetterQueue5s(){
		return new Queue(DEAD_LETTER_QUEUE5S_NAME);
	}

	// 声明绑定15min延迟的死信队列
	@Bean("deadLetterQueue15m")
	public Queue deadLetterQueue15m(){
		return new Queue(DEAD_LETTER_QUEUE15M_NAME);
	}

	// 声明死信交换机与5s延迟死信队列的绑定关系
	@Bean
	public Binding deadLetterBinding5s(@Qualifier("deadLetterQueue5s") Queue queue,
			@Qualifier("deadLetterExchange") DirectExchange exchange){
		return BindingBuilder.bind(queue).to(exchange).with(DEAD_LETTER_QUEUE5S_ROUTING_KEY);
	}

	// 声明死信交换机与15min延迟死信队列的绑定关系
	@Bean
	public Binding deadLetterBinding15m(@Qualifier("deadLetterQueue15m") Queue queue,
			@Qualifier("deadLetterExchange") DirectExchange exchange){
		return BindingBuilder.bind(queue).to(exchange).with(DEAD_LETTER_QUEUE15M_ROUTING_KEY);
	}

	// =========================================== 死信交换机和队列声明 end =========================================== //

}
