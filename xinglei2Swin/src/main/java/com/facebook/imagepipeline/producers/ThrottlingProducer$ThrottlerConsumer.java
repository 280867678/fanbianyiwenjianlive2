package com.facebook.imagepipeline.producers;

import android.util.Pair;

class ThrottlingProducer$ThrottlerConsumer extends DelegatingConsumer<T, T> {
    final /* synthetic */ ThrottlingProducer this$0;

    private ThrottlingProducer$ThrottlerConsumer(ThrottlingProducer throttlingProducer, Consumer<T> consumer) {
        this.this$0 = throttlingProducer;
        super(consumer);
    }

    protected void onNewResultImpl(T t, int i) {
        getConsumer().onNewResult(t, i);
        if (BaseConsumer.isLast(i) != null) {
            onRequestFinished();
        }
    }

    protected void onFailureImpl(Throwable th) {
        getConsumer().onFailure(th);
        onRequestFinished();
    }

    protected void onCancellationImpl() {
        getConsumer().onCancellation();
        onRequestFinished();
    }

    private void onRequestFinished() {
        synchronized (this.this$0) {
            Pair pair = (Pair) ThrottlingProducer.access$100(this.this$0).poll();
            if (pair == null) {
                ThrottlingProducer.access$210(this.this$0);
            }
        }
        if (pair != null) {
            ThrottlingProducer.access$300(this.this$0).execute(new ThrottlingProducer$ThrottlerConsumer$1(this, pair));
        }
    }
}
