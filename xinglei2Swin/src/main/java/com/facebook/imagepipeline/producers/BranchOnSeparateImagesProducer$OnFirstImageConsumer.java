package com.facebook.imagepipeline.producers;

import com.facebook.imagepipeline.image.EncodedImage;
import com.facebook.imagepipeline.request.ImageRequest;

class BranchOnSeparateImagesProducer$OnFirstImageConsumer extends DelegatingConsumer<EncodedImage, EncodedImage> {
    private ProducerContext mProducerContext;
    final /* synthetic */ BranchOnSeparateImagesProducer this$0;

    private BranchOnSeparateImagesProducer$OnFirstImageConsumer(BranchOnSeparateImagesProducer branchOnSeparateImagesProducer, Consumer<EncodedImage> consumer, ProducerContext producerContext) {
        this.this$0 = branchOnSeparateImagesProducer;
        super(consumer);
        this.mProducerContext = producerContext;
    }

    protected void onNewResultImpl(EncodedImage encodedImage, int i) {
        ImageRequest imageRequest = this.mProducerContext.getImageRequest();
        boolean isLast = BaseConsumer.isLast(i);
        boolean isImageBigEnough = ThumbnailSizeChecker.isImageBigEnough(encodedImage, imageRequest.getResizeOptions());
        if (encodedImage != null && (isImageBigEnough || imageRequest.getLocalThumbnailPreviewsEnabled())) {
            if (isLast && isImageBigEnough) {
                getConsumer().onNewResult(encodedImage, i);
            } else {
                getConsumer().onNewResult(encodedImage, BaseConsumer.turnOffStatusFlag(i, 1));
            }
        }
        if (isLast && !isImageBigEnough) {
            EncodedImage.closeSafely(encodedImage);
            BranchOnSeparateImagesProducer.access$100(this.this$0).produceResults(getConsumer(), this.mProducerContext);
        }
    }

    protected void onFailureImpl(Throwable th) {
        BranchOnSeparateImagesProducer.access$100(this.this$0).produceResults(getConsumer(), this.mProducerContext);
    }
}
