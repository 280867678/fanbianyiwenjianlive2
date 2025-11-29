package com.facebook.imagepipeline.producers;

class SwallowResultProducer$1 extends DelegatingConsumer<T, Void> {
    final /* synthetic */ SwallowResultProducer this$0;

    SwallowResultProducer$1(SwallowResultProducer swallowResultProducer, Consumer consumer) {
        this.this$0 = swallowResultProducer;
        super(consumer);
    }

    protected void onNewResultImpl(T t, int i) {
        if (BaseConsumer.isLast(i) != null) {
            getConsumer().onNewResult(null, i);
        }
    }
}
