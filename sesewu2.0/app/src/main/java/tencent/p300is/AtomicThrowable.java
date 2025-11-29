package tencent.p300is;

import java.util.concurrent.atomic.AtomicReference;
import tencent.p671ur.CompositeException;

/* renamed from: tencent.is.b */
/* loaded from: classes.dex */
public final class AtomicThrowable extends AtomicReference<Throwable> {
    private static final long serialVersionUID = 3949248817947090603L;

    /* renamed from: a */
    public boolean m8071a(Throwable th) {
        Throwable th2;
        Throwable th3 = ExceptionHelper.f10994a;
        do {
            th2 = get();
            if (th2 == ExceptionHelper.f10994a) {
                return false;
            }
        } while (!compareAndSet(th2, th2 == null ? th : new CompositeException(th2, th)));
        return true;
    }

    /* renamed from: b */
    public Throwable m8070b() {
        Throwable th = ExceptionHelper.f10994a;
        Throwable th2 = get();
        Throwable th3 = ExceptionHelper.f10994a;
        return th2 != th3 ? getAndSet(th3) : th2;
    }
}
