package p397d.p398a.p399n.p401b;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Callable;
import p397d.p398a.AbstractC7257k;
import p397d.p398a.p399n.p400a.C7262a;

/* renamed from: d.a.n.b.a */
/* loaded from: classes2.dex */
public final class C7263a {

    /* renamed from: a */
    private static final AbstractC7257k f29523a = C7262a.m2561d(new CallableC7264a());

    /* renamed from: d.a.n.b.a$a */
    /* loaded from: classes2.dex */
    static class CallableC7264a implements Callable<AbstractC7257k> {
        CallableC7264a() {
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public AbstractC7257k call() {
            return C7265b.f29524a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d.a.n.b.a$b */
    /* loaded from: classes2.dex */
    public static final class C7265b {

        /* renamed from: a */
        static final AbstractC7257k f29524a = new C7266b(new Handler(Looper.getMainLooper()), false);
    }

    /* renamed from: a */
    public static AbstractC7257k m2559a() {
        return C7262a.m2560e(f29523a);
    }
}
