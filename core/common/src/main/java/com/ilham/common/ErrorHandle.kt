package com.ilham.common

import retrofit2.HttpException
import java.io.IOException

fun Throwable.toMessage(): String = when (this) {
    is IOException -> "Tidak ada koneksi internet."
    is HttpException -> when (code()) {
        401 -> "API key tidak valid atau belum diisi."
        429 -> "Batas request tercapai, coba lagi nanti."
        else -> "Server error (${code()})."
    }
    else -> message ?: "Terjadi kesalahan."
}