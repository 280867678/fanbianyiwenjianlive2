package com.facebook.imagepipeline.producers;

import android.util.Pair;
import com.facebook.imagepipeline.producers.MultiplexProducer.Multiplexer;
import java.util.List;

class MultiplexProducer$Multiplexer$1 extends BaseProducerContextCallbacks {
    final /* synthetic */ Multiplexer this$1;
    final /* synthetic */ Pair val$consumerContextPair;

    MultiplexProducer$Multiplexer$1(Multiplexer multiplexer, Pair pair) {
        this.this$1 = multiplexer;
        this.val$consumerContextPair = pair;
    }

    public void onCancellationRequested() {
        List list;
        List list2;
        List access$600;
        synchronized (this.this$1) {
            BaseProducerContext baseProducerContext;
            boolean remove = Multiplexer.access$200(this.this$1).remove(this.val$consumerContextPair);
            list = null;
            if (!remove) {
                baseProducerContext = null;
                list2 = baseProducerContext;
            } else if (Multiplexer.access$200(this.this$1).isEmpty()) {
                baseProducerContext = Multiplexer.access$300(this.this$1);
                list2 = null;
            } else {
                List access$400 = Multiplexer.access$400(this.this$1);
                list2 = Multiplexer.access$500(this.this$1);
                access$600 = Multiplexer.access$600(this.this$1);
                List list3 = access$400;
                baseProducerContext = null;
                list = list3;
            }
            access$600 = list2;
        }
        BaseProducerContext.callOnIsPrefetchChanged(list);
        BaseProducerContext.callOnPriorityChanged(list2);
        BaseProducerContext.callOnIsIntermediateResultExpectedChanged(access$600);
        if (baseProducerContext != null) {
            baseProducerContext.cancel();
        }
        if (remove) {
            ((Consumer) this.val$consumerContextPair.first).onCancellation();
        }
    }

    public void onIsPrefetchChanged() {
        BaseProducerContext.callOnIsPrefetchChanged(Multiplexer.access$400(this.this$1));
    }

    public void onIsIntermediateResultExpectedChanged() {
        BaseProducerContext.callOnIsIntermediateResultExpectedChanged(Multiplexer.access$600(this.this$1));
    }

    public void onPriorityChanged() {
        BaseProducerContext.callOnPriorityChanged(Multiplexer.access$500(this.this$1));
    }
}
