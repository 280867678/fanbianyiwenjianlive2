package com.facebook.imagepipeline.producers;

import com.facebook.common.memory.PooledByteBufferOutputStream;
import com.facebook.common.references.CloseableReference;
import com.facebook.imagepipeline.image.EncodedImage;

class WebpTranscodeProducer$1 extends StatefulProducerRunnable<EncodedImage> {
    final /* synthetic */ WebpTranscodeProducer this$0;
    final /* synthetic */ EncodedImage val$encodedImageCopy;

    WebpTranscodeProducer$1(WebpTranscodeProducer webpTranscodeProducer, Consumer consumer, ProducerListener producerListener, String str, String str2, EncodedImage encodedImage) {
        this.this$0 = webpTranscodeProducer;
        this.val$encodedImageCopy = encodedImage;
        super(consumer, producerListener, str, str2);
    }

    protected EncodedImage getResult() throws Exception {
        CloseableReference of;
        PooledByteBufferOutputStream newOutputStream = WebpTranscodeProducer.access$200(this.this$0).newOutputStream();
        try {
            WebpTranscodeProducer.access$300(this.val$encodedImageCopy, newOutputStream);
            of = CloseableReference.of(newOutputStream.toByteBuffer());
            EncodedImage encodedImage = new EncodedImage(of);
            encodedImage.copyMetaDataFrom(this.val$encodedImageCopy);
            CloseableReference.closeSafely(of);
            newOutputStream.close();
            return encodedImage;
        } catch (Throwable th) {
            newOutputStream.close();
        }
    }

    protected void disposeResult(EncodedImage encodedImage) {
        EncodedImage.closeSafely(encodedImage);
    }

    protected void onSuccess(EncodedImage encodedImage) {
        EncodedImage.closeSafely(this.val$encodedImageCopy);
        super.onSuccess(encodedImage);
    }

    protected void onFailure(Exception exception) {
        EncodedImage.closeSafely(this.val$encodedImageCopy);
        super.onFailure(exception);
    }

    protected void onCancellation() {
        EncodedImage.closeSafely(this.val$encodedImageCopy);
        super.onCancellation();
    }
}
