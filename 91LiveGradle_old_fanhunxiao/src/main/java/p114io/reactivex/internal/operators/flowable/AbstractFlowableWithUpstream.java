package p114io.reactivex.internal.operators.flowable;

import p114io.reactivex.Flowable;
import p114io.reactivex.internal.functions.ObjectHelper;
import p114io.reactivex.internal.fuseable.HasUpstreamPublisher;

/* access modifiers changed from: package-private */
/* renamed from: io.reactivex.internal.operators.flowable.AbstractFlowableWithUpstream */
public abstract class AbstractFlowableWithUpstream<T, R> extends Flowable<R> implements HasUpstreamPublisher<T> {
    protected final Flowable<T> source;

    AbstractFlowableWithUpstream(Flowable<T> flowable) {
        ObjectHelper.requireNonNull(flowable, "source is null");
        this.source = flowable;
    }
}
