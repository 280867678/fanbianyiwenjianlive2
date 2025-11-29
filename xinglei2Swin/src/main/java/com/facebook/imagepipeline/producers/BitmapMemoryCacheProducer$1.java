package com.facebook.imagepipeline.producers;

import com.facebook.cache.common.CacheKey;
import com.facebook.common.references.CloseableReference;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.image.QualityInfo;
import com.facebook.imagepipeline.systrace.FrescoSystrace;

class BitmapMemoryCacheProducer$1 extends DelegatingConsumer<CloseableReference<CloseableImage>, CloseableReference<CloseableImage>> {
    final /* synthetic */ BitmapMemoryCacheProducer this$0;
    final /* synthetic */ CacheKey val$cacheKey;
    final /* synthetic */ boolean val$isMemoryCacheEnabled;

    BitmapMemoryCacheProducer$1(BitmapMemoryCacheProducer bitmapMemoryCacheProducer, Consumer consumer, CacheKey cacheKey, boolean z) {
        this.this$0 = bitmapMemoryCacheProducer;
        this.val$cacheKey = cacheKey;
        this.val$isMemoryCacheEnabled = z;
        super(consumer);
    }

    public void onNewResultImpl(CloseableReference<CloseableImage> closeableReference, int i) {
        CloseableReference<CloseableImage> closeableReference2;
        CloseableReference closeableReference3;
        try {
            if (FrescoSystrace.isTracing()) {
                FrescoSystrace.beginSection("BitmapMemoryCacheProducer#onNewResultImpl");
            }
            boolean isLast = BaseConsumer.isLast(i);
            closeableReference2 = null;
            if (closeableReference == null) {
                if (isLast) {
                    getConsumer().onNewResult(null, i);
                }
                if (FrescoSystrace.isTracing() != null) {
                    FrescoSystrace.endSection();
                }
                return;
            }
            if (!((CloseableImage) closeableReference.get()).isStateful()) {
                if (!BaseConsumer.statusHasFlag(i, 8)) {
                    if (!isLast) {
                        closeableReference3 = BitmapMemoryCacheProducer.access$000(this.this$0).get(this.val$cacheKey);
                        if (closeableReference3 != null) {
                            QualityInfo qualityInfo = ((CloseableImage) closeableReference.get()).getQualityInfo();
                            QualityInfo qualityInfo2 = ((CloseableImage) closeableReference3.get()).getQualityInfo();
                            if (!qualityInfo2.isOfFullQuality()) {
                                if (qualityInfo2.getQuality() < qualityInfo.getQuality()) {
                                    CloseableReference.closeSafely(closeableReference3);
                                }
                            }
                            getConsumer().onNewResult(closeableReference3, i);
                            CloseableReference.closeSafely(closeableReference3);
                            if (FrescoSystrace.isTracing() != null) {
                                FrescoSystrace.endSection();
                            }
                            return;
                        }
                    }
                    if (this.val$isMemoryCacheEnabled) {
                        closeableReference2 = BitmapMemoryCacheProducer.access$000(this.this$0).cache(this.val$cacheKey, closeableReference);
                    }
                    if (isLast) {
                        getConsumer().onProgressUpdate(1.0f);
                    }
                    Consumer consumer = getConsumer();
                    if (closeableReference2 != null) {
                        closeableReference = closeableReference2;
                    }
                    consumer.onNewResult(closeableReference, i);
                    CloseableReference.closeSafely(closeableReference2);
                    if (FrescoSystrace.isTracing() != null) {
                        FrescoSystrace.endSection();
                    }
                    return;
                }
            }
            getConsumer().onNewResult(closeableReference, i);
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
