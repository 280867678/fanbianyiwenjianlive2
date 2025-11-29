package com.facebook.imagepipeline.producers;

class ThreadHandoffProducer$1 extends StatefulProducerRunnable<T> {
    final /* synthetic */ ThreadHandoffProducer this$0;
    final /* synthetic */ Consumer val$consumer;
    final /* synthetic */ ProducerContext val$context;
    final /* synthetic */ ProducerListener val$producerListener;
    final /* synthetic */ String val$requestId;

    protected void disposeResult(T t) {
    }

    protected T getResult() throws Exception {
        return null;
    }

    ThreadHandoffProducer$1(ThreadHandoffProducer threadHandoffProducer, Consumer consumer, ProducerListener producerListener, String str, String str2, ProducerListener producerListener2, String str3, Consumer consumer2, ProducerContext producerContext) {
        this.this$0 = threadHandoffProducer;
        this.val$producerListener = producerListener2;
        this.val$requestId = str3;
        this.val$consumer = consumer2;
        this.val$context = producerContext;
        super(consumer, producerListener, str, str2);
    }

    protected void onSuccess(T t) {
        this.val$producerListener.onProducerFinishWithSuccess(this.val$requestId, ThreadHandoffProducer.PRODUCER_NAME, null);
        ThreadHandoffProducer.access$000(this.this$0).produceResults(this.val$consumer, this.val$context);
    }
}
