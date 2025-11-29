package com.facebook.imagepipeline.producers;

import com.facebook.common.references.CloseableReference;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.image.CloseableStaticBitmap;

class BitmapPrepareProducer$BitmapPrepareConsumer extends DelegatingConsumer<CloseableReference<CloseableImage>, CloseableReference<CloseableImage>> {
    private final int mMaxBitmapSizeBytes;
    private final int mMinBitmapSizeBytes;

    BitmapPrepareProducer$BitmapPrepareConsumer(Consumer<CloseableReference<CloseableImage>> consumer, int i, int i2) {
        super(consumer);
        this.mMinBitmapSizeBytes = i;
        this.mMaxBitmapSizeBytes = i2;
    }

    protected void onNewResultImpl(CloseableReference<CloseableImage> closeableReference, int i) {
        internalPrepareBitmap(closeableReference);
        getConsumer().onNewResult(closeableReference, i);
    }

    private void internalPrepareBitmap(CloseableReference<CloseableImage> closeableReference) {
        if (closeableReference != null) {
            if (closeableReference.isValid()) {
                CloseableImage closeableImage = (CloseableImage) closeableReference.get();
                if (closeableImage != null) {
                    if (!closeableImage.isClosed()) {
                        if (closeableImage instanceof CloseableStaticBitmap) {
                            closeableReference = ((CloseableStaticBitmap) closeableImage).getUnderlyingBitmap();
                            if (closeableReference != null) {
                                int rowBytes = closeableReference.getRowBytes() * closeableReference.getHeight();
                                if (rowBytes >= this.mMinBitmapSizeBytes && rowBytes <= this.mMaxBitmapSizeBytes) {
                                    closeableReference.prepareToDraw();
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
