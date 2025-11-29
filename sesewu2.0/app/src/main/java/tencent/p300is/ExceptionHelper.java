package tencent.p300is;

/* renamed from: tencent.is.c */
/* loaded from: classes.dex */
public final class ExceptionHelper {

    /* renamed from: a */
    public static final Throwable f10994a = new C2493a();

    /* compiled from: ExceptionHelper.java */
    /* renamed from: tencent.is.c$a */
    /* loaded from: classes.dex */
    public static final class C2493a extends Throwable {
        private static final long serialVersionUID = -4649703670690200604L;

        public C2493a() {
            super("No further exceptions");
        }

        @Override // java.lang.Throwable
        public Throwable fillInStackTrace() {
            return this;
        }
    }

    /* renamed from: a */
    public static RuntimeException m8069a(Throwable th) {
        if (th instanceof Error) {
            throw ((Error) th);
        } else if (th instanceof RuntimeException) {
            return (RuntimeException) th;
        } else {
            return new RuntimeException(th);
        }
    }
}
