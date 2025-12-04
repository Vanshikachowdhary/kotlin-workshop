package com.abnamro.kotlinexercises.workshop15

import java.util.UUID

data class Document(
    val captureCaseId: UUID,
    val originalFileName: String,
    val documentAttributes: List<DocumentAttribute>,
)

data class DocumentAttribute(
    val attributeKey: String,
    val attributeValue: String? = null,
    val category: DocumentAttributeCategory,
)

enum class DocumentAttributeCategory {
    CLASSIFICATION,
    EXTRACTION,
    INPUT,
}

fun document(block: DocumentBuilder.() -> Unit): Document = DocumentBuilder().apply(block).build()

class DocumentBuilder {
    var captureCaseId: String = ""
    var originalFileName: String = ""
    var documentAttributes: MutableList<DocumentAttribute> = mutableListOf()

    fun attribute(key: String, block: DocumentAttributeBuilder.() -> Unit = {}) {
        val documentAttribute = DocumentAttributeBuilder(key)
        documentAttribute.block()
        documentAttributes += documentAttribute.build()

    }

    fun build(): Document = Document(
        UUID.fromString(captureCaseId),
        originalFileName,
        documentAttributes
    )
}

class DocumentAttributeBuilder(val key: String) {
    var value: String? = null
    var category: DocumentAttributeCategory = DocumentAttributeCategory.EXTRACTION

    fun build(): DocumentAttribute = DocumentAttribute(key, value, category)
}


fun main() {

    val myDocument = document {
        originalFileName = "test.pdf"
        captureCaseId = "11111111-2222-3333-4444-555555555555"
        attribute("key1") {
            value = "value 1"
            category = DocumentAttributeCategory.CLASSIFICATION
        }
        attribute("key2")
    }

    println(myDocument)

}