package com.facebook.imagepipeline.producers;

import com.facebook.imagepipeline.producers.MultiplexProducer.Multiplexer;
import com.facebook.imagepipeline.systrace.FrescoSystrace;

class MultiplexProducer$Multiplexer$ForwardingConsumer extends BaseConsumer<T> {
    final /* synthetic */ Multiplexer this$1;

    private MultiplexProducer$Multiplexer$ForwardingConsumer(Multiplexer multiplexer) {
        this.this$1 = multiplexer;
    }

    protected void onNewResultImpl(T t, int i) {
        try {
            if (FrescoSystrace.isTracing()) {
                FrescoSystrace.beginSection("MultiplexProducer#onNewResult");
            }
            this.this$1.onNextResult(this, t, i);
        } finally {
            if (FrescoSystrace.isTracing() != 0) {
                FrescoSystrace.endSection();
            }
        }
    }

    protected void onFailureImpl(Throwable th) {
        try {
            if (FrescoSystrace.isTracing()) {
                FrescoSystrace.beginSection("MultiplexProducer#onFailure");
            }
            this.this$1.onFailure(this, th);
        } finally {
            if (FrescoSystrace.isTracing()) {
                FrescoSystrace.endSection();
            }
        }
    }

    protected void onCancellationImpl() {
        try {
            if (FrescoSystrace.isTracing()) {
                FrescoSystrace.beginSection("MultiplexProducer#onCancellation");
            }
            this.this$1.onCancelled(this);
        } finally {
            if (FrescoSystrace.isTracing()) {
                FrescoSystrace.endSection();
            }
        }
    }

    protected void onProgressUpdateImpl(float f) {
        try {
            if (FrescoSystrace.isTracing()) {
                FrescoSystrace.beginSection("MultiplexProducer#onProgressUpdate");
            }
            this.this$1.onProgressUpdate(this, f);
        } finally {
            if (FrescoSystrace.isTracing()) {
                FrescoSystrace.endSection();
            }
        }
    }
}
