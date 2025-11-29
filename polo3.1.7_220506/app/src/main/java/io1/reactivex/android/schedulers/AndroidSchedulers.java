package io1.reactivex.android.schedulers;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Callable;
import io1.reactivex.AbstractC6211s;
import io1.reactivex.android.p505b.RxAndroidPlugins;

/* renamed from: f.a.x.c.a */
/* loaded from: classes2.dex */
public final class AndroidSchedulers {

    /* renamed from: a */
    public static final AbstractC6211s f20851a = RxAndroidPlugins.m454b(new CallableC6217a());

    /* compiled from: AndroidSchedulers.java */
    /* renamed from: f.a.x.c.a$a */
    /* loaded from: classes2.dex */
    public static class CallableC6217a implements Callable<AbstractC6211s> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public AbstractC6211s call() throws Exception {
            return C6218b.f20852a;
        }
    }

    /* compiled from: AndroidSchedulers.java */
    /* renamed from: f.a.x.c.a$b */
    /* loaded from: classes2.dex */
    public static final class C6218b {

        /* renamed from: a */
        public static final AbstractC6211s f20852a = new HandlerScheduler(new Handler(Looper.getMainLooper()), false);
    }

    /* renamed from: a */
    public static AbstractC6211s m453a() {
        return RxAndroidPlugins.m456a(f20851a);
    }
}
