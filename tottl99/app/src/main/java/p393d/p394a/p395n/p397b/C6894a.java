package p393d.p394a.p395n.p397b;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Callable;
import p393d.p394a.AbstractC6888k;
import p393d.p394a.p395n.p396a.C6893a;

/* renamed from: d.a.n.b.a */
/* loaded from: classes2.dex */
public final class C6894a {

    /* renamed from: a */
    private static final AbstractC6888k f25916a = C6893a.m29928d(new CallableC6895a());

    /* renamed from: d.a.n.b.a$a */
    /* loaded from: classes2.dex */
    static class CallableC6895a implements Callable<AbstractC6888k> {
        CallableC6895a() {
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public AbstractC6888k call() {
            return C6896b.f25917a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d.a.n.b.a$b */
    /* loaded from: classes2.dex */
    public static final class C6896b {

        /* renamed from: a */
        static final AbstractC6888k f25917a = new C6897b(new Handler(Looper.getMainLooper()), false);
    }

    /* renamed from: a */
    public static AbstractC6888k m29930a() {
        return C6893a.m29929e(f25916a);
    }
}
