package com.seokjoo.consumer.consumer

import com.seokjoo.consumer.domain.Coupon
import com.seokjoo.consumer.repository.CouponRepository
import org.springframework.kafka.annotation.KafkaListener
import org.springframework.stereotype.Component

@Component
class CouponCreatedConsumer(
    private val couponRepository: CouponRepository,
) {

    @KafkaListener(topics = ["coupon_create"], groupId = "group_1")
    fun listener(userId: String) {
        val coupon = Coupon(userId.toLong())
        couponRepository.save(coupon)
    }
}
