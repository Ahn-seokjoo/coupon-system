package com.seokjoo.api.service

import com.seokjoo.api.domain.Coupon
import com.seokjoo.api.repository.CouponCountRepository
import com.seokjoo.api.repository.CouponRepository
import org.springframework.stereotype.Service

@Service
class ApplyService(
    private val couponRepository: CouponRepository,
    private val couponCountRepository: CouponCountRepository,
) {

    fun apply(userId: Long) {
        val count = couponCountRepository.increment() ?: return
        if (count > 100) return

        val coupon = Coupon(userId)
        couponRepository.save(coupon)
    }
}
