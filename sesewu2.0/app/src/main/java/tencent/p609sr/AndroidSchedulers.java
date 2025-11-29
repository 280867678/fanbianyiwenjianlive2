package tencent.p609sr;

import android.os.Handler;
import android.os.Looper;
import java.util.Objects;
import tencent.p300is.ExceptionHelper;
import tencent.p578rr.AbstractC5237j;

/* renamed from: tencent.sr.a */
/* loaded from: classes.dex */
public final class AndroidSchedulers {

    /* renamed from: a */
    public static final AbstractC5237j f20405a;

    /* compiled from: AndroidSchedulers.java */
    /* renamed from: tencent.sr.a$a */
    /* loaded from: classes.dex */
    public static final class C5380a {

        /* renamed from: a */
        public static final AbstractC5237j f20406a = new HandlerScheduler(new Handler(Looper.getMainLooper()), false);
    }

    static {
        try {
            AbstractC5237j jVar = C5380a.f20406a;
            if (jVar != null) {
                f20405a = jVar;
                return;
            }
            throw new NullPointerException("Scheduler Callable returned null");
        } catch (Throwable th) {
            throw ExceptionHelper.m8069a(th);
        }
    }

    /* renamed from: a */
    public static AbstractC5237j m3436a() {
        AbstractC5237j jVar = f20405a;
        Objects.requireNonNull(jVar, "scheduler == null");
        return jVar;
    }
}
