package com.facebook.imagepipeline.producers;

class LocalVideoThumbnailProducer$2 extends BaseProducerContextCallbacks {
    final /* synthetic */ LocalVideoThumbnailProducer this$0;
    final /* synthetic */ StatefulProducerRunnable val$cancellableProducerRunnable;

    LocalVideoThumbnailProducer$2(LocalVideoThumbnailProducer localVideoThumbnailProducer, StatefulProducerRunnable statefulProducerRunnable) {
        this.this$0 = localVideoThumbnailProducer;
        this.val$cancellableProducerRunnable = statefulProducerRunnable;
    }

    public void onCancellationRequested() {
        this.val$cancellableProducerRunnable.cancel();
    }
}
