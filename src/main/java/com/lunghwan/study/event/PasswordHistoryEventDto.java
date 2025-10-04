package com.lunghwan.study.event;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class PasswordHistoryEventDto {
    private String userId;
    private String successYn;
}
