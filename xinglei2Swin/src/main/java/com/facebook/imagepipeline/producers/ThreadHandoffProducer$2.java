package com.facebook.imagepipeline.producers;

class ThreadHandoffProducer$2 extends BaseProducerContextCallbacks {
    final /* synthetic */ ThreadHandoffProducer this$0;
    final /* synthetic */ StatefulProducerRunnable val$statefulRunnable;

    ThreadHandoffProducer$2(ThreadHandoffProducer threadHandoffProducer, StatefulProducerRunnable statefulProducerRunnable) {
        this.this$0 = threadHandoffProducer;
        this.val$statefulRunnable = statefulProducerRunnable;
    }

    public void onCancellationRequested() {
        this.val$statefulRunnable.cancel();
        ThreadHandoffProducer.access$100(this.this$0).remove(this.val$statefulRunnable);
    }
}
