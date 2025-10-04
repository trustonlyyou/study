package com.lunghwan.study.event.repository;

import com.lunghwan.study.event.entity.PasswordHistoryEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PasswordHistoryRepository extends JpaRepository<PasswordHistoryEntity, Long> {
}
