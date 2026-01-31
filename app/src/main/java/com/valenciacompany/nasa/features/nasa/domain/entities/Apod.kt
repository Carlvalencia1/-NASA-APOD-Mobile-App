package com.valenciacompany.nasa.features.nasa.domain.entities

data class Apod(
    val date: String,
    val explanation: String,
    val hdUrl: String,
    val mediaType: String,
    val title: String,
    val url: String,
    val copyright: String
)