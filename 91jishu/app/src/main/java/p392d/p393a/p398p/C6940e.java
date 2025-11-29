package p392d.p393a.p398p;

/* renamed from: d.a.p.e */
/* loaded from: classes2.dex */
public final class C6940e extends IllegalStateException {
    public C6940e(Throwable th) {
        super("The exception could not be delivered to the consumer because it has already canceled/disposed the flow or the exception has nowhere to go to begin with. Further reading: https://github.com/ReactiveX/RxJava/wiki/What's-different-in-2.0#error-handling | " + th, th);
    }
}
