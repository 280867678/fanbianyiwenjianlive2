package com.facebook.imagepipeline.producers;

class LocalFetchProducer$2 extends BaseProducerContextCallbacks {
    final /* synthetic */ LocalFetchProducer this$0;
    final /* synthetic */ StatefulProducerRunnable val$cancellableProducerRunnable;

    LocalFetchProducer$2(LocalFetchProducer localFetchProducer, StatefulProducerRunnable statefulProducerRunnable) {
        this.this$0 = localFetchProducer;
        this.val$cancellableProducerRunnable = statefulProducerRunnable;
    }

    public void onCancellationRequested() {
        this.val$cancellableProducerRunnable.cancel();
    }
}
