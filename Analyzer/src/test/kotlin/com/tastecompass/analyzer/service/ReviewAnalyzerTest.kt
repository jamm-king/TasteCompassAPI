package com.tastecompass.analyzer.service

import com.tastecompass.analyzer.client.OpenAIChatter
import com.tastecompass.analyzer.config.OpenAIConfig
import kotlinx.coroutines.runBlocking
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith
import org.slf4j.LoggerFactory
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.test.context.ContextConfiguration
import org.springframework.test.context.TestPropertySource
import org.springframework.test.context.junit.jupiter.SpringExtension

@ExtendWith(SpringExtension::class)
@ContextConfiguration(classes=[OpenAIConfig::class, OpenAIChatter::class, ReviewAnalyzer::class])
@TestPropertySource("classpath:openai.properties")
class ReviewAnalyzerTest {

    @Autowired
    lateinit var reviewAnalyzer: ReviewAnalyzer

    private val logger = LoggerFactory.getLogger(this::class.simpleName)
    private val review = """Synthetic restaurant review.""".trimIndent()

    @Test
    fun `should extract attributes from review`() = runBlocking {
        val json = reviewAnalyzer.analyze(review)
        logger.info(json.toString())
    }
}