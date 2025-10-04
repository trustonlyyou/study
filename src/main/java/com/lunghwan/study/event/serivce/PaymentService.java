package com.lunghwan.study.event.serivce;

import com.lunghwan.study.event.PasswordHistoryEventDto;
import com.lunghwan.study.event.dto.Member;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class PaymentService {

    private final ApplicationEventPublisher eventPublisher;


    @Transactional
    public ResponseEntity<?> payment(Member member) {
        // 패스워드 체크 로직
        boolean isPasswordCheck =  isPasswordCheck(member.getUserId(), member.getPassword());

        if (isPasswordCheck) {
            log.info("패스워드 체크 성공");
        } else {
            log.info("패스워드 체크 실패");
        }

        eventPublisher.publishEvent(
                PasswordHistoryEventDto.builder()
                        .userId(member.getUserId())
                        .successYn(isPasswordCheck ? "Y" : "N")
                        .build());

        return ResponseEntity.ok().build();
    }

    private boolean isPasswordCheck(String userId, String password) {
        return true;
    }
}
