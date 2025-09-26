package com.seokjoo.api.service

import com.seokjoo.api.producer.CouponCreateProducer
import com.seokjoo.api.repository.AppliedUserRepository
import com.seokjoo.api.repository.CouponCountRepository
import com.seokjoo.api.repository.CouponRepository
import org.springframework.stereotype.Service

@Service
class ApplyService(
    private val couponRepository: CouponRepository,
    private val couponCountRepository: CouponCountRepository,
    private val couponCreateProducer: CouponCreateProducer,
    private val appliedUserRepository: AppliedUserRepository,
) {

    fun apply(userId: Long) {
        val apply = appliedUserRepository.add(userId)
        if (apply != 1L) return

        val count = couponCountRepository.increment() ?: 0
        if (count > 100) return

        couponCreateProducer.create(userId = userId)
    }
}
