package com.google.android.gms.common.l;

import android.content.Context;
import android.os.Binder;
import android.os.StrictMode;
import android.util.Log;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.HashSet;
import javax.annotation.concurrent.GuardedBy;

@KeepForSdk
/* loaded from: classes.dex */
public abstract class a<T> {

    /* renamed from: d  reason: collision with root package name */
    private static final Object f6050d = new Object();
    private static AbstractC0223a e;
    private static int f;
    private static Context g;
    @GuardedBy("sLock")
    private static HashSet<String> h;

    /* renamed from: a  reason: collision with root package name */
    protected final String f6051a;

    /* renamed from: b  reason: collision with root package name */
    protected final T f6052b;

    /* renamed from: c  reason: collision with root package name */
    private T f6053c = null;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.gms.common.l.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface AbstractC0223a {
        Boolean a(String str, Boolean bool);

        Float a(String str, Float f);

        Integer a(String str, Integer num);

        Long a(String str, Long l);

        String getString(String str, String str2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public a(String str, T t) {
        this.f6051a = str;
        this.f6052b = t;
    }

    @KeepForSdk
    public static boolean d() {
        synchronized (f6050d) {
        }
        return false;
    }

    private static boolean e() {
        synchronized (f6050d) {
        }
        return false;
    }

    protected abstract T a(String str);

    @VisibleForTesting
    @KeepForSdk
    public void a(T t) {
        Log.w("GservicesValue", "GservicesValue.override(): test should probably call initForTests() first");
        this.f6053c = t;
        synchronized (f6050d) {
            e();
        }
    }

    @KeepForSdk
    @Deprecated
    public final T b() {
        return a();
    }

    @VisibleForTesting
    @KeepForSdk
    public void c() {
        this.f6053c = null;
    }

    @KeepForSdk
    public final T a() {
        T t = this.f6053c;
        if (t != null) {
            return t;
        }
        StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
        synchronized (f6050d) {
        }
        synchronized (f6050d) {
            h = null;
            g = null;
        }
        try {
            try {
                return a(this.f6051a);
            } catch (SecurityException unused) {
                long clearCallingIdentity = Binder.clearCallingIdentity();
                T a2 = a(this.f6051a);
                Binder.restoreCallingIdentity(clearCallingIdentity);
                return a2;
            }
        } finally {
            StrictMode.setThreadPolicy(allowThreadDiskReads);
        }
    }

    @KeepForSdk
    public static a<Boolean> a(String str, boolean z) {
        return new b(str, Boolean.valueOf(z));
    }

    @KeepForSdk
    public static a<Long> a(String str, Long l) {
        return new c(str, l);
    }

    @KeepForSdk
    public static a<Integer> a(String str, Integer num) {
        return new d(str, num);
    }

    @KeepForSdk
    public static a<Float> a(String str, Float f2) {
        return new e(str, f2);
    }

    @KeepForSdk
    public static a<String> a(String str, String str2) {
        return new f(str, str2);
    }
}
