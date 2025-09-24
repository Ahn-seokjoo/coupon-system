package com.seokjoo.api.service

import com.seokjoo.api.domain.Coupon
import com.seokjoo.api.repository.CouponRepository
import org.springframework.stereotype.Service

@Service
class ApplyService(
    private val couponRepository: CouponRepository,
) {

    fun apply(userId: Long) {
        val count = couponRepository.count()
        if (count > 100) return

        val coupon = Coupon(userId)
        couponRepository.save(coupon)
    }
}
