package com.valenciacompany.nasa.features.nasa.data.datasources.remote.mapper

import com.valenciacompany.nasa.features.nasa.data.datasources.remote.model.ApodResponse
import com.valenciacompany.nasa.features.nasa.domain.entities.Apod

fun ApodResponse.toDomain(): Apod {
    return Apod(
        date = this.date,
        explanation = this.explanation,
        hdUrl = this.hdUrl ?: this.url,
        mediaType = this.mediaType,
        title = this.title,
        url = this.url,
        copyright = this.copyright ?: "NASA"
    )
}