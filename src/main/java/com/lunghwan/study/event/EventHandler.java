package com.lunghwan.study.event;

import com.lunghwan.study.event.entity.PasswordHistoryEntity;
import com.lunghwan.study.event.repository.PasswordHistoryRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

@RequiredArgsConstructor
@Component
@Slf4j
public class EventHandler {

    private final PasswordHistoryRepository passwordHistoryRepository;

    // 트랜잭션 커밋 이후 비동기 실행
    @Async("passwordHistoryExecutor")
    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void savePasswordCheckHistory(PasswordHistoryEventDto passwordHistoryEventDto) throws InterruptedException {
        Thread.sleep(2000);
        log.info(">>> Password Check History Event -> UserId : [{}]", passwordHistoryEventDto.getUserId());
        passwordHistoryRepository.save(PasswordHistoryEntity.builder()
                .userId(passwordHistoryEventDto.getUserId())
                .successYn(passwordHistoryEventDto.getSuccessYn())
                .build());
        log.info(">>> Password Check History Event Complete -> UserId : [{}]", passwordHistoryEventDto.getUserId());
    }
}
