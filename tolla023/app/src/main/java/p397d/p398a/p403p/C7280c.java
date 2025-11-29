package p397d.p398a.p403p;

/* renamed from: d.a.p.c */
/* loaded from: classes2.dex */
public final class C7280c extends RuntimeException {
    public C7280c(String str, Throwable th) {
        super(str, th == null ? new NullPointerException() : th);
    }

    public C7280c(Throwable th) {
        this("The exception was not handled due to missing onError handler in the subscribe() method call. Further reading: https://github.com/ReactiveX/RxJava/wiki/Error-Handling | " + th, th);
    }
}
