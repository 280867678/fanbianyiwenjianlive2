package com.google.android.gms.common.p206a;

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
public abstract class AbstractC2909a<T> {

    /* renamed from: c */
    private static final Object f20827c = new Object();

    /* renamed from: d */
    private static AbstractC2910a f20828d = null;

    /* renamed from: e */
    private static int f20829e = 0;

    /* renamed from: f */
    private static Context f20830f;
    @GuardedBy("sLock")

    /* renamed from: g */
    private static HashSet<String> f20831g;

    /* renamed from: a */
    protected final String f20832a;

    /* renamed from: b */
    protected final T f20833b;

    /* renamed from: h */
    private T f20834h = null;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.gms.common.a.a$a */
    /* loaded from: classes.dex */
    public interface AbstractC2910a {
        /* renamed from: a */
        Boolean m22462a(String str, Boolean bool);

        /* renamed from: a */
        Float m22461a(String str, Float f);

        /* renamed from: a */
        Integer m22460a(String str, Integer num);

        /* renamed from: a */
        Long m22459a(String str, Long l);

        /* renamed from: a */
        String m22458a(String str, String str2);
    }

    @KeepForSdk
    /* renamed from: a */
    public static boolean m22473a() {
        synchronized (f20827c) {
        }
        return false;
    }

    /* renamed from: a */
    protected abstract T mo22457a(String str);

    /* renamed from: e */
    private static boolean m22463e() {
        synchronized (f20827c) {
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractC2909a(String str, T t) {
        this.f20832a = str;
        this.f20833b = t;
    }

    @VisibleForTesting
    @KeepForSdk
    /* renamed from: a */
    public void m22472a(T t) {
        Log.w("GservicesValue", "GservicesValue.override(): test should probably call initForTests() first");
        this.f20834h = t;
        synchronized (f20827c) {
            m22463e();
        }
    }

    @VisibleForTesting
    @KeepForSdk
    /* renamed from: b */
    public void m22466b() {
        this.f20834h = null;
    }

    @KeepForSdk
    /* renamed from: c */
    public final T m22465c() {
        T t = this.f20834h;
        if (t != null) {
            return t;
        }
        StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
        synchronized (f20827c) {
        }
        synchronized (f20827c) {
            f20831g = null;
            f20830f = null;
        }
        try {
            try {
                return mo22457a(this.f20832a);
            } catch (SecurityException unused) {
                long clearCallingIdentity = Binder.clearCallingIdentity();
                T a = mo22457a(this.f20832a);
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
    public final T m22464d() {
        return m22465c();
    }

    @KeepForSdk
    /* renamed from: a */
    public static AbstractC2909a<Boolean> m22467a(String str, boolean z) {
        return new C2911b(str, Boolean.valueOf(z));
    }

    @KeepForSdk
    /* renamed from: a */
    public static AbstractC2909a<Long> m22469a(String str, Long l) {
        return new C2912c(str, l);
    }

    @KeepForSdk
    /* renamed from: a */
    public static AbstractC2909a<Integer> m22470a(String str, Integer num) {
        return new C2913d(str, num);
    }

    @KeepForSdk
    /* renamed from: a */
    public static AbstractC2909a<Float> m22471a(String str, Float f) {
        return new C2914e(str, f);
    }

    @KeepForSdk
    /* renamed from: a */
    public static AbstractC2909a<String> m22468a(String str, String str2) {
        return new C2915f(str, str2);
    }
}
