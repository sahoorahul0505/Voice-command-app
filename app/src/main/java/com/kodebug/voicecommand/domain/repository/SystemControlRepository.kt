package com.kodebug.voicecommand.domain.repository

import android.content.Context

interface SystemControlRepository {
    fun openCamera(context: Context)
    fun setTorch(enabled: Boolean): Result<Unit>
    fun toggleFlashTorch(): Result<Boolean>
    fun callNumber(context: Context, number: String): Result<Unit>
//    fun openDialer(context: Context, number: String? = null)
}