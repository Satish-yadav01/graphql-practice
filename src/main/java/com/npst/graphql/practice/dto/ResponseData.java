package com.npst.graphql.practice.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ResponseData {
    private long tid;
    private Object data;
    private String statusCode;
    private String statusMsg;
}
