package p522h.p534b;

/* renamed from: h.b.b */
/* loaded from: classes2.dex */
public interface Subscriber<T> {
    void onComplete();

    void onError(Throwable th);

    void onNext(T t);

    void onSubscribe(AbstractC6273c cVar);
}
