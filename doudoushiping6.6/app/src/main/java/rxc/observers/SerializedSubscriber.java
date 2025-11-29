package rxc.observers;

import rxc.Observer;
import rxc.Subscriber;

/* loaded from: classes6.dex */
public class SerializedSubscriber<T> extends Subscriber<T> {

    /* renamed from: s */
    private final Observer<T> f67648s;

    public SerializedSubscriber(Subscriber<? super T> subscriber) {
        this(subscriber, true);
    }

    public SerializedSubscriber(Subscriber<? super T> subscriber, boolean z) {
        super(subscriber, z);
        this.f67648s = new SerializedObserver(subscriber);
    }

    @Override // rxc.Observer
    public void onCompleted() {
        this.f67648s.onCompleted();
    }

    @Override // rxc.Observer
    public void onError(Throwable th) {
        this.f67648s.onError(th);
    }

    @Override // rxc.Observer
    public void onNext(T t) {
        this.f67648s.onNext(t);
    }
}
