package com.facebook.imagepipeline.producers;

import com.facebook.common.memory.PooledByteBuffer;
import com.facebook.common.references.CloseableReference;
import com.facebook.imagepipeline.image.EncodedImage;

class RemoveImageTransformMetaDataProducer$RemoveImageTransformMetaDataConsumer extends DelegatingConsumer<EncodedImage, CloseableReference<PooledByteBuffer>> {
    final /* synthetic */ RemoveImageTransformMetaDataProducer this$0;

    private RemoveImageTransformMetaDataProducer$RemoveImageTransformMetaDataConsumer(RemoveImageTransformMetaDataProducer removeImageTransformMetaDataProducer, Consumer<CloseableReference<PooledByteBuffer>> consumer) {
        this.this$0 = removeImageTransformMetaDataProducer;
        super(consumer);
    }

    protected void onNewResultImpl(EncodedImage encodedImage, int i) {
        CloseableReference closeableReference = null;
        try {
            if (EncodedImage.isValid(encodedImage)) {
                closeableReference = encodedImage.getByteBufferRef();
            }
            getConsumer().onNewResult(closeableReference, i);
        } finally {
            CloseableReference.closeSafely(closeableReference);
        }
    }
}
