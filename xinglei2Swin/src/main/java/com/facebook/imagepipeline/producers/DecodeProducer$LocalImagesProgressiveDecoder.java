package com.facebook.imagepipeline.producers;

import com.facebook.common.references.CloseableReference;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.image.EncodedImage;
import com.facebook.imagepipeline.image.ImmutableQualityInfo;
import com.facebook.imagepipeline.image.QualityInfo;

class DecodeProducer$LocalImagesProgressiveDecoder extends DecodeProducer$ProgressiveDecoder {
    final /* synthetic */ DecodeProducer this$0;

    public DecodeProducer$LocalImagesProgressiveDecoder(DecodeProducer decodeProducer, Consumer<CloseableReference<CloseableImage>> consumer, ProducerContext producerContext, boolean z, int i) {
        this.this$0 = decodeProducer;
        super(decodeProducer, consumer, producerContext, z, i);
    }

    protected synchronized boolean updateDecodeJob(EncodedImage encodedImage, int i) {
        if (BaseConsumer.isNotLast(i)) {
            return null;
        }
        return super.updateDecodeJob(encodedImage, i);
    }

    protected int getIntermediateImageEndOffset(EncodedImage encodedImage) {
        return encodedImage.getSize();
    }

    protected QualityInfo getQualityInfo() {
        return ImmutableQualityInfo.of(0, false, false);
    }
}
