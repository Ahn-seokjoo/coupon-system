package com.seokjoo.consumer.consumer

import com.seokjoo.consumer.domain.Coupon
import com.seokjoo.consumer.domain.FailedEvent
import com.seokjoo.consumer.repository.CouponRepository
import com.seokjoo.consumer.repository.FailedEventRepository
import org.slf4j.LoggerFactory
import org.springframework.kafka.annotation.KafkaListener
import org.springframework.stereotype.Component

@Component
class CouponCreatedConsumer(
    private val couponRepository: CouponRepository,
    private val failedEventRepository: FailedEventRepository,
) {
    private val logger = LoggerFactory.getLogger(CouponCreatedConsumer::class.java)

    @KafkaListener(topics = ["coupon_create"], groupId = "group_1")
    fun listener(userId: String) {
        try {
            val coupon = Coupon(userId.toLong())
            couponRepository.save(coupon)
        } catch (e: Exception) {
            logger.error("failed to create coupon ${e}")
            failedEventRepository.save(FailedEvent(userId = userId.toLong()))
        }
    }
}
