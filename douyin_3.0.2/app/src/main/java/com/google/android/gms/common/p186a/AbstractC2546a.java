package com.google.android.gms.common.p186a;

import android.content.Context;
import android.os.Binder;
import android.os.StrictMode;
import android.util.Log;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.HashSet;
import javax.annotation.concurrent.GuardedBy;

@KeepForSdk
/* renamed from: com.google.android.gms.common.a.a */
/* loaded from: classes.dex */
public abstract class AbstractC2546a<T> {

    /* renamed from: c */
    private static final Object f18801c = new Object();

    /* renamed from: d */
    private static AbstractC2547a f18802d = null;

    /* renamed from: e */
    private static int f18803e = 0;

    /* renamed from: f */
    private static Context f18804f;
    @GuardedBy("sLock")

    /* renamed from: g */
    private static HashSet<String> f18805g;

    /* renamed from: a */
    protected final String f18806a;

    /* renamed from: b */
    protected final T f18807b;

    /* renamed from: h */
    private T f18808h = null;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.gms.common.a.a$a */
    /* loaded from: classes.dex */
    public interface AbstractC2547a {
        /* renamed from: a */
        Boolean m19877a(String str, Boolean bool);

        /* renamed from: a */
        Float m19876a(String str, Float f);

        /* renamed from: a */
        Integer m19875a(String str, Integer num);

        /* renamed from: a */
        Long m19874a(String str, Long l);

        /* renamed from: a */
        String m19873a(String str, String str2);
    }

    @KeepForSdk
    /* renamed from: a */
    public static boolean m19888a() {
        synchronized (f18801c) {
        }
        return false;
    }

    /* renamed from: a */
    protected abstract T mo19872a(String str);

    /* renamed from: e */
    private static boolean m19878e() {
        synchronized (f18801c) {
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractC2546a(String str, T t) {
        this.f18806a = str;
        this.f18807b = t;
    }

    @VisibleForTesting
    @KeepForSdk
    /* renamed from: a */
    public void m19887a(T t) {
        Log.w("GservicesValue", "GservicesValue.override(): test should probably call initForTests() first");
        this.f18808h = t;
        synchronized (f18801c) {
            m19878e();
        }
    }

    @VisibleForTesting
    @KeepForSdk
    /* renamed from: b */
    public void m19881b() {
        this.f18808h = null;
    }

    @KeepForSdk
    /* renamed from: c */
    public final T m19880c() {
        T t = this.f18808h;
        if (t != null) {
            return t;
        }
        StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
        synchronized (f18801c) {
        }
        synchronized (f18801c) {
            f18805g = null;
            f18804f = null;
        }
        try {
            try {
                return mo19872a(this.f18806a);
            } catch (SecurityException unused) {
                long clearCallingIdentity = Binder.clearCallingIdentity();
                T a = mo19872a(this.f18806a);
                Binder.restoreCallingIdentity(clearCallingIdentity);
                return a;
            }
        } finally {
            StrictMode.setThreadPolicy(allowThreadDiskReads);
        }
    }

    @KeepForSdk
    @Deprecated
    /* renamed from: d */
    public final T m19879d() {
        return m19880c();
    }

    @KeepForSdk
    /* renamed from: a */
    public static AbstractC2546a<Boolean> m19882a(String str, boolean z) {
        return new C2548b(str, Boolean.valueOf(z));
    }

    @KeepForSdk
    /* renamed from: a */
    public static AbstractC2546a<Long> m19884a(String str, Long l) {
        return new C2549c(str, l);
    }

    @KeepForSdk
    /* renamed from: a */
    public static AbstractC2546a<Integer> m19885a(String str, Integer num) {
        return new C2550d(str, num);
    }

    @KeepForSdk
    /* renamed from: a */
    public static AbstractC2546a<Float> m19886a(String str, Float f) {
        return new C2551e(str, f);
    }

    @KeepForSdk
    /* renamed from: a */
    public static AbstractC2546a<String> m19883a(String str, String str2) {
        return new C2552f(str, str2);
    }
}
