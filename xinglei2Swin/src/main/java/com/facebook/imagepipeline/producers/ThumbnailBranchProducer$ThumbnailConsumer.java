package com.facebook.imagepipeline.producers;

import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.image.EncodedImage;

class ThumbnailBranchProducer$ThumbnailConsumer extends DelegatingConsumer<EncodedImage, EncodedImage> {
    private final ProducerContext mProducerContext;
    private final int mProducerIndex;
    private final ResizeOptions mResizeOptions = this.mProducerContext.getImageRequest().getResizeOptions();
    final /* synthetic */ ThumbnailBranchProducer this$0;

    public ThumbnailBranchProducer$ThumbnailConsumer(ThumbnailBranchProducer thumbnailBranchProducer, Consumer<EncodedImage> consumer, ProducerContext producerContext, int i) {
        this.this$0 = thumbnailBranchProducer;
        super(consumer);
        this.mProducerContext = producerContext;
        this.mProducerIndex = i;
    }

    protected void onNewResultImpl(EncodedImage encodedImage, int i) {
        if (encodedImage != null && (BaseConsumer.isNotLast(i) || ThumbnailSizeChecker.isImageBigEnough(encodedImage, this.mResizeOptions))) {
            getConsumer().onNewResult(encodedImage, i);
        } else if (BaseConsumer.isLast(i) != 0) {
            EncodedImage.closeSafely(encodedImage);
            if (ThumbnailBranchProducer.access$000(this.this$0, this.mProducerIndex + 1, getConsumer(), this.mProducerContext) == null) {
                getConsumer().onNewResult(0, 1);
            }
        }
    }

    protected void onFailureImpl(Throwable th) {
        if (!ThumbnailBranchProducer.access$000(this.this$0, this.mProducerIndex + 1, getConsumer(), this.mProducerContext)) {
            getConsumer().onFailure(th);
        }
    }
}
