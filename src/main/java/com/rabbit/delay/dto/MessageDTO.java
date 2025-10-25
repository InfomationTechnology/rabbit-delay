package com.rabbit.delay.dto;

import lombok.Data;

import java.io.Serializable;

/**
 * <p>
 * 消息对象
 * </p>
 *
 * @author 福隆苑居士，公众号：【Java分享客栈】
 * @since 2022-07-27 11:14
 */
@Data
public class MessageDTO implements Serializable {
	private Integer id;
	private String content;
}
