package com.train.workmanagerdemo

import android.content.Context
import android.util.Log
import androidx.hilt.work.HiltWorker
import androidx.work.CoroutineWorker
import androidx.work.Data
import androidx.work.WorkerParameters
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject

@HiltWorker
class CustomWorker @AssistedInject constructor(
    // REMOVED @Assisted from here. Hilt handles this now!
    private val api: DemoApi,

    // Keep these two assisted. WorkManager provides these at runtime.
    @Assisted context: Context,
    @Assisted workerParameters: WorkerParameters
): CoroutineWorker(context, workerParameters) {

    override suspend fun doWork(): Result {
        try {
            val response = api.getPost()
            return if (response.isSuccessful){
                Log.d("CustomWorker","successful!")
                Log.d("CustomWorker","Id:${response.body()?.id} Title: ${response.body()?.title}")
                Result.success()
            } else {
                Log.d("CustomWorker","retry!")
                Result.retry()
            }
        } catch (e: Exception){
            Log.d("CustomWorker","error!")
            return Result.failure(Data.Builder().putString("error",e.toString()).build())
        }
    }
}