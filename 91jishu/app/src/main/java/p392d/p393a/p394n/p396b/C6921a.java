package p392d.p393a.p394n.p396b;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Callable;
import p392d.p393a.AbstractC6915k;
import p392d.p393a.p394n.p395a.C6920a;

/* renamed from: d.a.n.b.a */
/* loaded from: classes2.dex */
public final class C6921a {

    /* renamed from: a */
    private static final AbstractC6915k f28765a = C6920a.m2432d(new CallableC6922a());

    /* renamed from: d.a.n.b.a$a */
    /* loaded from: classes2.dex */
    static class CallableC6922a implements Callable<AbstractC6915k> {
        CallableC6922a() {
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public AbstractC6915k call() {
            return C6923b.f28766a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d.a.n.b.a$b */
    /* loaded from: classes2.dex */
    public static final class C6923b {

        /* renamed from: a */
        static final AbstractC6915k f28766a = new C6924b(new Handler(Looper.getMainLooper()), false);
    }

    /* renamed from: a */
    public static AbstractC6915k m2430a() {
        return C6920a.m2431e(f28765a);
    }
}
