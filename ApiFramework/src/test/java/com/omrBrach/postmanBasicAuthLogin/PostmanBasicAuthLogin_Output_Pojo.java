package com.omrBrach.postmanBasicAuthLogin;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Data;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class PostmanBasicAuthLogin_Output_Pojo {
	
	private int status;
    private String message;
    private Datas data;
    private String refer_msg;
    private int cart_count;
    private String role;


}
