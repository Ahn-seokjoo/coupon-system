package com.seokjoo.api.service

import com.seokjoo.api.repository.CouponRepository
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest
import java.util.concurrent.CountDownLatch
import java.util.concurrent.Executors

@SpringBootTest
class ApplyServiceTest @Autowired constructor(
    private val applyService: ApplyService,
    private val couponRepository: CouponRepository,
) {

    @Test
    fun `한번만 응모`() {
        applyService.apply(1L)

        val count = couponRepository.count()

        assertThat(count).isEqualTo(1)
    }

    @Test
    fun `여러명이 응모`() {
        val threadCount = 1000
        val executorService = Executors.newFixedThreadPool(32)
        val latch = CountDownLatch(threadCount)

        (0L..threadCount).forEach { userId ->
            executorService.submit {
                try {
                    applyService.apply(userId)
                } finally {
                    latch.countDown()
                }
            }
        }

        latch.await()

        Thread.sleep(10000)
        val count = couponRepository.count()

        assertThat(count).isEqualTo(100)
    }

    @Test
    fun `한명당 한개의 쿠폰만 발급`() {
        val threadCount = 1000
        val executorService = Executors.newFixedThreadPool(32)
        val latch = CountDownLatch(threadCount)

        (0L..threadCount).forEach { userId ->
            executorService.submit {
                try {
                    applyService.apply(1)
                } finally {
                    latch.countDown()
                }
            }
        }

        latch.await()

        Thread.sleep(10000)
        val count = couponRepository.count()

        assertThat(count).isEqualTo(1)
    }
}
