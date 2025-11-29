package com.facebook.imagepipeline.producers;

import com.facebook.common.util.TriState;
import com.facebook.imagepipeline.image.EncodedImage;
import javax.annotation.Nullable;

class WebpTranscodeProducer$WebpTranscodeConsumer extends DelegatingConsumer<EncodedImage, EncodedImage> {
    private final ProducerContext mContext;
    private TriState mShouldTranscodeWhenFinished = TriState.UNSET;
    final /* synthetic */ WebpTranscodeProducer this$0;

    public WebpTranscodeProducer$WebpTranscodeConsumer(WebpTranscodeProducer webpTranscodeProducer, Consumer<EncodedImage> consumer, ProducerContext producerContext) {
        this.this$0 = webpTranscodeProducer;
        super(consumer);
        this.mContext = producerContext;
    }

    protected void onNewResultImpl(@Nullable EncodedImage encodedImage, int i) {
        if (this.mShouldTranscodeWhenFinished == TriState.UNSET && encodedImage != null) {
            this.mShouldTranscodeWhenFinished = WebpTranscodeProducer.access$000(encodedImage);
        }
        if (this.mShouldTranscodeWhenFinished == TriState.NO) {
            getConsumer().onNewResult(encodedImage, i);
            return;
        }
        if (BaseConsumer.isLast(i)) {
            if (this.mShouldTranscodeWhenFinished != TriState.YES || encodedImage == null) {
                getConsumer().onNewResult(encodedImage, i);
            } else {
                WebpTranscodeProducer.access$100(this.this$0, encodedImage, getConsumer(), this.mContext);
            }
        }
    }
}
