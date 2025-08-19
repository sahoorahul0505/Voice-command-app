package com.kodebug.voicecommand.data.repositoryImpl

import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.hardware.camera2.CameraManager
import android.provider.MediaStore
import androidx.core.content.ContextCompat
import com.kodebug.voicecommand.domain.repository.SystemControlRepository
import javax.inject.Inject
import androidx.core.net.toUri

class SystemControlRepositoryImpl @Inject constructor(
    private val cameraManager: CameraManager,
) : SystemControlRepository {

    private var cachedTorch = false

    private fun firstBackCameraId(): String? {
        return cameraManager.cameraIdList.firstOrNull { id ->
            val chars = cameraManager.getCameraCharacteristics(id)
            val facing = chars.get(android.hardware.camera2.CameraCharacteristics.LENS_FACING)
            facing == android.hardware.camera2.CameraCharacteristics.LENS_FACING_BACK
        }
    }

    override fun openCamera(context: Context) {
        val intent = Intent(MediaStore.ACTION_IMAGE_CAPTURE)
        context.startActivity(intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK))
    }

    override fun setTorch(enabled: Boolean): Result<Unit> = runCatching {
        val id = firstBackCameraId() ?: error("No back camera")
        cameraManager.setTorchMode(id, enabled)
        cachedTorch = enabled
    }

    override fun toggleFlashTorch(): Result<Boolean> = runCatching {
        val id = firstBackCameraId() ?: error("No back camera")
        val next = !cachedTorch
        cameraManager.setTorchMode(id, next)
        cachedTorch = next
        next
    }

    override fun callNumber(context: Context, number: String): Result<Unit> = runCatching {
        val permission = ContextCompat.checkSelfPermission(context, android.Manifest.permission.CALL_PHONE)
        if (permission == PackageManager.PERMISSION_GRANTED) {
            context.startActivity(
                Intent(Intent.ACTION_CALL, "tel:$number".toUri())
                    .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            )
        } else {
            context.startActivity(
                Intent(Intent.ACTION_DIAL, "tel:$number".toUri())
                    .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            )
        }
    }

//    override fun openDialer(context: Context, number: String?) {
//        val uri = "tel:${number ?: ""}".toUri()
//        context.startActivity(Intent(Intent.ACTION_DIAL, uri)
//            .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK))
//    }
}