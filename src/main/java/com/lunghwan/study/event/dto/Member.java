package com.lunghwan.study.event.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class Member {

    private String userId;

    private String password;

    private String failCount;
}
