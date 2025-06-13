package com.tastecompass.analyzer.service

import com.tastecompass.domain.entity.Review
import com.tastecompass.kakao.client.KakaoMapClientImpl
import com.tastecompass.kakao.config.KakaoConfig
import com.tastecompass.openai.client.OpenAIClientWrapperImpl
import com.tastecompass.openai.config.OpenAIConfig
import kotlinx.coroutines.runBlocking
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith
import org.slf4j.LoggerFactory
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.test.context.ContextConfiguration
import org.springframework.test.context.TestPropertySource
import org.springframework.test.context.junit.jupiter.SpringExtension

@ExtendWith(SpringExtension::class)
@ContextConfiguration(classes=[
    OpenAIConfig::class, OpenAIClientWrapperImpl::class,
    KakaoConfig::class, KakaoMapClientImpl::class,
    AnalyzerServiceImpl::class
])
@TestPropertySource("classpath:openai.properties")
class AnalyzerServiceTest {

    @Autowired
    lateinit var analyzerService: AnalyzerService

    private val logger = LoggerFactory.getLogger(this::class.java)
    private val text = """Synthetic restaurant review.""".trimIndent()
    private val query = """
        포항에서 회 먹을 건데 너무 시끄럽지 않은 곳으로 알려줘
    """.trimIndent()

    @Test
    fun `should extract attributes from review`() = runBlocking {
        val review = Review(
            source = "tistory",
            url = "sample",
            address = "sample",
            text = text
        )
        val result = analyzerService.analyze(review)
        logger.info(result.toString())
    }

    @Test
    fun `should extract attributes from query`() = runBlocking {
        val result = analyzerService.analyze(query)

        println("taste: ${result.taste ?: ""} (confidence: ${result.tasteConfidence ?: 0f})")
        println("mood: ${result.mood ?: ""} (confidence: ${result.moodConfidence ?: 0f})")
        println("category: ${result.category ?: ""} (confidence: ${result.categoryConfidence ?: 0f})")
        println("intent: ${result.intent ?: ""}")
    }

}