package com.rabbit.delay.controller;

import com.rabbit.delay.dto.MessageDTO;
import com.rabbit.delay.producer.RabbitDelayPluginService;
import com.rabbit.delay.producer.RabbitDelayService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * <p>
 * 延迟消息测试接口
 * </p>
 *
 * @author 福隆苑居士，公众号：【Java分享客栈】
 * @since 2022-07-27 14:44
 */
@RestController
@RequestMapping("/api/delay")
public class DelayTestController {

	private final RabbitDelayService rabbitDelayService;
	private final RabbitDelayPluginService rabbitDelayPluginService;

	public DelayTestController(RabbitDelayService rabbitDelayService, RabbitDelayPluginService rabbitDelayPluginService) {
		this.rabbitDelayService = rabbitDelayService;
		this.rabbitDelayPluginService = rabbitDelayPluginService;
	}

	/**
	 * 测试5s延迟队列
	 */
	@GetMapping("/5s")
	public String testDelay5s() {
		MessageDTO messageDTO = new MessageDTO();
		messageDTO.setId(1);
		messageDTO.setContent("5s延迟消息");
		rabbitDelayService.sendDelay5sMsg(messageDTO);
		return "发送成功";
	}

	/**
	 * 测试15min延迟队列
	 */
	@GetMapping("/15m")
	public String testDelay15m() {
		MessageDTO messageDTO = new MessageDTO();
		messageDTO.setId(2);
		messageDTO.setContent("15min延迟消息");
		rabbitDelayService.sendDelay15mMsg(messageDTO);
		return "发送成功";
	}

	/**
	 * 测试6s延迟队列
	 */
	@GetMapping("/plugin/6s")
	public String testDelayPlugin6s() {
		MessageDTO messageDTO = new MessageDTO();
		messageDTO.setId(3);
		messageDTO.setContent("插件方式发送6s延迟消息");
		rabbitDelayPluginService.sendDelay6sMsg(messageDTO);
		return "发送成功";
	}
}
