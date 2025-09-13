package com.amvb.email.writer.app.request;

import lombok.Data;

@Data
public class EmailRequest {

	private String emailContent;
	private String tone;
}
