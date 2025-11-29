package rxc.subjects;

import rxc.Observable;
import rxc.Subscriber;
import rxc.observers.SerializedObserver;

/* loaded from: classes6.dex */
public class SerializedSubject<T, R> extends Subject<T, R> {
    private final Subject<T, R> actual;
    private final SerializedObserver<T> observer;

    public SerializedSubject(final Subject<T, R> subject) {
        super(new Observable.OnSubscribe<R>() { // from class: rxc.subjects.SerializedSubject.1
            @Override // rxc.functions.Action1
            public /* bridge */ /* synthetic */ void call(Object obj) {
                call((Subscriber) ((Subscriber) obj));
            }

            public void call(Subscriber<? super R> subscriber) {
                Subject.this.unsafeSubscribe(subscriber);
            }
        });
        this.actual = subject;
        this.observer = new SerializedObserver<>(subject);
    }

    @Override // rxc.Observer
    public void onCompleted() {
        this.observer.onCompleted();
    }

    @Override // rxc.Observer
    public void onError(Throwable th) {
        this.observer.onError(th);
    }

    @Override // rxc.Observer
    public void onNext(T t) {
        this.observer.onNext(t);
    }

    @Override // rxc.subjects.Subject
    public boolean hasObservers() {
        return this.actual.hasObservers();
    }
}
