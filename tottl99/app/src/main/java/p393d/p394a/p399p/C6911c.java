package p393d.p394a.p399p;

/* renamed from: d.a.p.c */
/* loaded from: classes2.dex */
public final class C6911c extends RuntimeException {
    public C6911c(String str, Throwable th) {
        super(str, th == null ? new NullPointerException() : th);
    }

    public C6911c(Throwable th) {
        this("The exception was not handled due to missing onError handler in the subscribe() method call. Further reading: https://github.com/ReactiveX/RxJava/wiki/Error-Handling | " + th, th);
    }
}
