package p471rx.observers;

import p471rx.Observer;
import p471rx.Subscriber;

/* renamed from: rx.observers.SerializedSubscriber */
/* loaded from: classes2.dex */
public class SerializedSubscriber<T> extends Subscriber<T> {

    /* renamed from: s */
    private final Observer<T> f26460s;

    public SerializedSubscriber(Subscriber<? super T> subscriber) {
        this(subscriber, true);
    }

    public SerializedSubscriber(Subscriber<? super T> subscriber, boolean z) {
        super(subscriber, z);
        this.f26460s = new SerializedObserver(subscriber);
    }

    @Override // p471rx.Observer
    public void onCompleted() {
        this.f26460s.onCompleted();
    }

    @Override // p471rx.Observer
    public void onError(Throwable th) {
        this.f26460s.onError(th);
    }

    @Override // p471rx.Observer
    public void onNext(T t) {
        this.f26460s.onNext(t);
    }
}
