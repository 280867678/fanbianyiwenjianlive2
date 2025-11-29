package com.xiaomi.p446a.p447a.p448a;

import android.content.Context;
import android.os.Process;
import android.util.Log;
import com.xiaomi.push.C6613l;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.xiaomi.a.a.a.c */
/* loaded from: classes2.dex */
public abstract class AbstractC6188c {

    /* renamed from: a */
    private static int f23734a = 2;

    /* renamed from: b */
    private static Context f23735b = null;

    /* renamed from: c */
    private static boolean f23736c = false;

    /* renamed from: d */
    private static String f23737d = "XMPush-" + Process.myPid();

    /* renamed from: e */
    private static AbstractC6186a f23738e = new C6189a();

    /* renamed from: f */
    private static final HashMap<Integer, Long> f23739f = new HashMap<>();

    /* renamed from: g */
    private static final HashMap<Integer, String> f23740g = new HashMap<>();

    /* renamed from: h */
    private static final Integer f23741h = -1;

    /* renamed from: i */
    private static AtomicInteger f23742i = new AtomicInteger(1);

    /* renamed from: com.xiaomi.a.a.a.c$a */
    /* loaded from: classes2.dex */
    static class C6189a implements AbstractC6186a {

        /* renamed from: a */
        private String f23743a = AbstractC6188c.f23737d;

        C6189a() {
        }

        @Override // com.xiaomi.p446a.p447a.p448a.AbstractC6186a
        public void log(String str) {
            Log.v(this.f23743a, str);
        }

        @Override // com.xiaomi.p446a.p447a.p448a.AbstractC6186a
        public void log(String str, Throwable th) {
            Log.v(this.f23743a, str, th);
        }
    }

    /* renamed from: a */
    public static int m3181a() {
        return f23734a;
    }

    /* renamed from: a */
    public static void m3180a(int i) {
        if (i < 0 || i > 5) {
            m3179a(2, "set log level as " + i);
        }
        f23734a = i;
    }

    /* renamed from: a */
    public static void m3179a(int i, String str) {
        if (i >= f23734a) {
            f23738e.log(str);
        }
    }

    /* renamed from: a */
    public static void m3178a(int i, String str, Throwable th) {
        if (i >= f23734a) {
            f23738e.log(str, th);
        }
    }

    /* renamed from: a */
    public static void m3177a(int i, Throwable th) {
        if (i >= f23734a) {
            f23738e.log("", th);
        }
    }

    /* renamed from: a */
    public static void m3176a(Context context) {
        f23735b = context;
        if (C6613l.m933a(context)) {
            f23736c = true;
        }
    }

    /* renamed from: a */
    public static void m3175a(AbstractC6186a aVar) {
        f23738e = aVar;
    }

    /* renamed from: a */
    public static void m3174a(Integer num) {
        if (f23734a <= 1 && f23739f.containsKey(num)) {
            long currentTimeMillis = System.currentTimeMillis() - f23739f.remove(num).longValue();
            AbstractC6186a aVar = f23738e;
            aVar.log(f23740g.remove(num) + " ends in " + currentTimeMillis + " ms");
        }
    }

    /* renamed from: a */
    public static void m3173a(String str) {
        m3179a(2, m3160g(str));
    }

    /* renamed from: a */
    public static void m3172a(String str, String str2) {
        m3179a(2, m3164c(str, str2));
    }

    /* renamed from: a */
    public static void m3171a(String str, Throwable th) {
        m3178a(4, m3160g(str), th);
    }

    /* renamed from: a */
    public static void m3170a(Throwable th) {
        m3177a(4, th);
    }

    /* renamed from: b */
    public static String m3167b(String str, String str2) {
        return "[" + str + "] " + str2;
    }

    /* renamed from: b */
    public static void m3168b(String str) {
        m3179a(0, m3160g(str));
    }

    /* renamed from: c */
    private static String m3166c() {
        return "[Tid:" + Thread.currentThread().getId() + "] ";
    }

    /* renamed from: c */
    private static String m3164c(String str, String str2) {
        return m3166c() + m3167b(str, str2);
    }

    /* renamed from: c */
    public static void m3165c(String str) {
        m3179a(1, m3160g(str));
    }

    /* renamed from: d */
    public static void m3163d(String str) {
        m3179a(4, m3160g(str));
    }

    /* renamed from: e */
    public static Integer m3162e(String str) {
        if (f23734a > 1) {
            return f23741h;
        }
        Integer valueOf = Integer.valueOf(f23742i.incrementAndGet());
        f23739f.put(valueOf, Long.valueOf(System.currentTimeMillis()));
        f23740g.put(valueOf, str);
        AbstractC6186a aVar = f23738e;
        aVar.log(str + " starts");
        return valueOf;
    }

    /* renamed from: f */
    public static void m3161f(String str) {
        if (f23736c) {
            m3173a(str);
        } else {
            Log.i(f23737d, m3160g(str));
        }
    }

    /* renamed from: g */
    private static String m3160g(String str) {
        return m3166c() + str;
    }
}
