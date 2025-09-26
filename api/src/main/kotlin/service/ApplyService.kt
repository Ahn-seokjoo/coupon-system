package com.seokjoo.api.service

import com.seokjoo.api.domain.Coupon
import com.seokjoo.api.producer.CouponCreateProducer
import com.seokjoo.api.repository.CouponCountRepository
import com.seokjoo.api.repository.CouponRepository
import org.springframework.stereotype.Service

@Service
class ApplyService(
    private val couponRepository: CouponRepository,
    private val couponCountRepository: CouponCountRepository,
    private val couponCreateProducer: CouponCreateProducer,
) {

    fun apply(userId: Long) {
        val count = couponCountRepository.increment() ?: 0
        if (count > 100) return

        couponCreateProducer.create(userId = userId)
    }
}
