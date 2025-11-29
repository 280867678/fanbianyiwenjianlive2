package p114io.reactivex.internal.operators.flowable;

import org.reactivestreams.Subscriber;
import p114io.reactivex.flowables.GroupedFlowable;

/* renamed from: io.reactivex.internal.operators.flowable.FlowableGroupBy$GroupedUnicast */
final class FlowableGroupBy$GroupedUnicast<K, T> extends GroupedFlowable<K, T> {
    final FlowableGroupBy$State<T, K> state;

    public static <T, K> FlowableGroupBy$GroupedUnicast<K, T> createWith(K k, int i, FlowableGroupBy$GroupBySubscriber<?, K, T> flowableGroupBy$GroupBySubscriber, boolean z) {
        return new FlowableGroupBy$GroupedUnicast<>(k, new FlowableGroupBy$State(i, flowableGroupBy$GroupBySubscriber, k, z));
    }

    protected FlowableGroupBy$GroupedUnicast(K k, FlowableGroupBy$State<T, K> flowableGroupBy$State) {
        super(k);
        this.state = flowableGroupBy$State;
    }

    /* access modifiers changed from: protected */
    @Override // p114io.reactivex.Flowable
    public void subscribeActual(Subscriber<? super T> subscriber) {
        this.state.subscribe(subscriber);
    }

    public void onNext(T t) {
        this.state.onNext(t);
    }

    public void onError(Throwable th) {
        this.state.onError(th);
    }

    public void onComplete() {
        this.state.onComplete();
    }
}
