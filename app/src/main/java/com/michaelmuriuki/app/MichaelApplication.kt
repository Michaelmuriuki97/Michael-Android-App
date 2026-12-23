package com.michaelmuriuki.app

import android.app.Application
import coil.ImageLoader
import coil.ImageLoaderFactory
import coil.disk.DiskCache
import coil.request.CachePolicy
import coil.request.ImageRequest
import java.io.File

/**
 * Keeps portfolio imagery on-device after the first successful online load.
 * The app's text and navigation are already bundled in the APK.
 */
class MichaelApplication : Application(), ImageLoaderFactory {
    override fun newImageLoader(): ImageLoader {
        return ImageLoader.Builder(this)
            .diskCache {
                DiskCache.Builder()
                    .directory(File(filesDir, "portfolio_image_cache"))
                    .maxSizeBytes(40L * 1024L * 1024L)
                    .build()
            }
            .build()
    }

    override fun onCreate() {
        super.onCreate()

        // Warm the persistent image cache so these images remain available offline
        // after the first successful connection.
        val imageUrls = listOf(
            "https://michael-muriuki-portfolio.pages.dev/assets/aistudio/1795952125785_35e909a1.jpg",
            "https://michael-muriuki-portfolio.pages.dev/assets/photos/trading-workstation.jpg",
            "https://michael-muriuki-portfolio.pages.dev/assets/photos/pharma-research-lab.jpg",
            "https://michael-muriuki-portfolio.pages.dev/assets/photos/software-workspace.jpg",
            "https://michael-muriuki-portfolio.pages.dev/assets/photos/beyond-architecture.webp"
        )

        val loader = newImageLoader()
        imageUrls.forEach { url ->
            val request = ImageRequest.Builder(this)
                .data(url)
                .diskCachePolicy(CachePolicy.ENABLED)
                .memoryCachePolicy(CachePolicy.DISABLED)
                .build()
            loader.enqueue(request)
        }
    }
}
