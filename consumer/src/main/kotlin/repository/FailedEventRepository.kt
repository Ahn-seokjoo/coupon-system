package com.seokjoo.consumer.repository

import com.seokjoo.consumer.domain.FailedEvent
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface FailedEventRepository : JpaRepository<FailedEvent, Long>
