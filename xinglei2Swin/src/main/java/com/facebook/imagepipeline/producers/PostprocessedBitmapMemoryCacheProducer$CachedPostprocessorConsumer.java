package com.facebook.imagepipeline.producers;

import com.facebook.cache.common.CacheKey;
import com.facebook.common.references.CloseableReference;
import com.facebook.imagepipeline.cache.MemoryCache;
import com.facebook.imagepipeline.image.CloseableImage;

public class PostprocessedBitmapMemoryCacheProducer$CachedPostprocessorConsumer extends DelegatingConsumer<CloseableReference<CloseableImage>, CloseableReference<CloseableImage>> {
    private final CacheKey mCacheKey;
    private final boolean mIsMemoryCachedEnabled;
    private final boolean mIsRepeatedProcessor;
    private final MemoryCache<CacheKey, CloseableImage> mMemoryCache;

    public PostprocessedBitmapMemoryCacheProducer$CachedPostprocessorConsumer(Consumer<CloseableReference<CloseableImage>> consumer, CacheKey cacheKey, boolean z, MemoryCache<CacheKey, CloseableImage> memoryCache, boolean z2) {
        super(consumer);
        this.mCacheKey = cacheKey;
        this.mIsRepeatedProcessor = z;
        this.mMemoryCache = memoryCache;
        this.mIsMemoryCachedEnabled = z2;
    }

    protected void onNewResultImpl(CloseableReference<CloseableImage> closeableReference, int i) {
        CloseableReference<CloseableImage> closeableReference2 = null;
        if (closeableReference == null) {
            if (BaseConsumer.isLast(i) != null) {
                getConsumer().onNewResult(null, i);
            }
        } else if (!BaseConsumer.isNotLast(i) || this.mIsRepeatedProcessor) {
            if (this.mIsMemoryCachedEnabled) {
                closeableReference2 = this.mMemoryCache.cache(this.mCacheKey, closeableReference);
            }
            try {
                getConsumer().onProgressUpdate(1.0f);
                Consumer consumer = getConsumer();
                if (closeableReference2 != null) {
                    closeableReference = closeableReference2;
                }
                consumer.onNewResult(closeableReference, i);
            } finally {
                CloseableReference.closeSafely(closeableReference2);
            }
        }
    }
}
