package p471rx.internal.operators;

import p471rx.Observable;
import p471rx.Subscriber;

/* renamed from: rx.internal.operators.NeverObservableHolder */
/* loaded from: classes2.dex */
public enum NeverObservableHolder implements Observable.OnSubscribe<Object> {
    INSTANCE;
    
    static final Observable<Object> NEVER = Observable.unsafeCreate(INSTANCE);

    public void call(Subscriber<? super Object> subscriber) {
    }

    public static <T> Observable<T> instance() {
        return (Observable<T>) NEVER;
    }
}
