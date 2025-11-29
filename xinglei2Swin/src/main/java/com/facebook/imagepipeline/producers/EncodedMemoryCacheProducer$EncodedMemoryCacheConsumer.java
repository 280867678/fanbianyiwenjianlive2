package com.facebook.imagepipeline.producers;

import com.facebook.cache.common.CacheKey;
import com.facebook.common.memory.PooledByteBuffer;
import com.facebook.common.references.CloseableReference;
import com.facebook.imageformat.ImageFormat;
import com.facebook.imagepipeline.cache.MemoryCache;
import com.facebook.imagepipeline.image.EncodedImage;
import com.facebook.imagepipeline.systrace.FrescoSystrace;

class EncodedMemoryCacheProducer$EncodedMemoryCacheConsumer extends DelegatingConsumer<EncodedImage, EncodedImage> {
    private final boolean mIsMemoryCacheEnabled;
    private final MemoryCache<CacheKey, PooledByteBuffer> mMemoryCache;
    private final CacheKey mRequestedCacheKey;

    public EncodedMemoryCacheProducer$EncodedMemoryCacheConsumer(Consumer<EncodedImage> consumer, MemoryCache<CacheKey, PooledByteBuffer> memoryCache, CacheKey cacheKey, boolean z) {
        super(consumer);
        this.mMemoryCache = memoryCache;
        this.mRequestedCacheKey = cacheKey;
        this.mIsMemoryCacheEnabled = z;
    }

    public void onNewResultImpl(EncodedImage encodedImage, int i) {
        EncodedImage encodedImage2;
        CloseableReference byteBufferRef;
        CloseableReference closeableReference;
        try {
            if (FrescoSystrace.isTracing()) {
                FrescoSystrace.beginSection("EncodedMemoryCacheProducer#onNewResultImpl");
            }
            if (!(BaseConsumer.isNotLast(i) || encodedImage == null || BaseConsumer.statusHasAnyFlag(i, 10))) {
                if (encodedImage.getImageFormat() != ImageFormat.UNKNOWN) {
                    byteBufferRef = encodedImage.getByteBufferRef();
                    if (byteBufferRef != null) {
                        closeableReference = null;
                        if (this.mIsMemoryCacheEnabled) {
                            closeableReference = this.mMemoryCache.cache(this.mRequestedCacheKey, byteBufferRef);
                        }
                        CloseableReference.closeSafely(byteBufferRef);
                        if (closeableReference != null) {
                            encodedImage2 = new EncodedImage(closeableReference);
                            encodedImage2.copyMetaDataFrom(encodedImage);
                            CloseableReference.closeSafely(closeableReference);
                            getConsumer().onProgressUpdate(1.0f);
                            getConsumer().onNewResult(encodedImage2, i);
                            EncodedImage.closeSafely(encodedImage2);
                            if (FrescoSystrace.isTracing() != null) {
                                FrescoSystrace.endSection();
                            }
                            return;
                        }
                    }
                    getConsumer().onNewResult(encodedImage, i);
                    if (FrescoSystrace.isTracing() != null) {
                        FrescoSystrace.endSection();
                    }
                    return;
                }
            }
            getConsumer().onNewResult(encodedImage, i);
            if (FrescoSystrace.isTracing() != null) {
                FrescoSystrace.endSection();
            }
        } catch (Throwable th) {
            if (FrescoSystrace.isTracing() != 0) {
                FrescoSystrace.endSection();
            }
        }
    }
}
