package defpackage;

/* compiled from: Subscriber.java */
/* renamed from: sw  reason: default package */
/* loaded from: classes2.dex */
public interface sw<T> {
    void onComplete();

    void onError(Throwable th);

    void onNext(T t);

    void onSubscribe(tw twVar);
}
