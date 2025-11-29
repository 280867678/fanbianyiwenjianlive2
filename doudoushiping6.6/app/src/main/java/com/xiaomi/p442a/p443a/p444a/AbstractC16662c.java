package com.xiaomi.p442a.p443a.p444a;

import android.content.Context;
import android.os.Process;
import android.util.Log;
import com.xiaomi.push.C17063it;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.xiaomi.a.a.a.c */
/* loaded from: classes3.dex */
public abstract class AbstractC16662c {

    /* renamed from: a */
    private static int f52373a = 2;

    /* renamed from: b */
    private static Context f52374b;

    /* renamed from: c */
    private static boolean f52375c;

    /* renamed from: d */
    private static String f52376d = "XMPush-" + Process.myPid();

    /* renamed from: e */
    private static AbstractC16660a f52377e = new C16663a();

    /* renamed from: f */
    private static final HashMap<Integer, Long> f52378f = new HashMap<>();

    /* renamed from: g */
    private static final HashMap<Integer, String> f52379g = new HashMap<>();

    /* renamed from: h */
    private static final Integer f52380h = -1;

    /* renamed from: i */
    private static AtomicInteger f52381i = new AtomicInteger(1);

    /* renamed from: com.xiaomi.a.a.a.c$a */
    /* loaded from: classes3.dex */
    static class C16663a implements AbstractC16660a {

        /* renamed from: a */
        private String f52382a = AbstractC16662c.f52376d;

        C16663a() {
        }

        @Override // com.xiaomi.p442a.p443a.p444a.AbstractC16660a
        /* renamed from: a */
        public void mo21114a(String str) {
            this.f52382a = str;
        }

        @Override // com.xiaomi.p442a.p443a.p444a.AbstractC16660a
        /* renamed from: a */
        public void mo21113a(String str, Throwable th) {
            Log.v(this.f52382a, str, th);
        }

        @Override // com.xiaomi.p442a.p443a.p444a.AbstractC16660a
        /* renamed from: b */
        public void mo21110b(String str) {
            Log.v(this.f52382a, str);
        }
    }

    /* renamed from: a */
    public static int m22031a() {
        return f52373a;
    }

    /* renamed from: a */
    public static void m22030a(int i) {
        if (i < 0 || i > 5) {
            m22029a(2, "set log level as " + i);
        }
        f52373a = i;
    }

    /* renamed from: a */
    public static void m22029a(int i, String str) {
        if (i >= f52373a) {
            f52377e.mo21110b(str);
        }
    }

    /* renamed from: a */
    public static void m22028a(int i, String str, Throwable th) {
        if (i >= f52373a) {
            f52377e.mo21113a(str, th);
        }
    }

    /* renamed from: a */
    public static void m22027a(int i, Throwable th) {
        if (i >= f52373a) {
            f52377e.mo21113a("", th);
        }
    }

    /* renamed from: a */
    public static void m22026a(Context context) {
        f52374b = context;
        if (C17063it.m19710a(context)) {
            f52375c = true;
        }
    }

    /* renamed from: a */
    public static void m22025a(AbstractC16660a aVar) {
        f52377e = aVar;
    }

    /* renamed from: a */
    public static void m22024a(Integer num) {
        if (f52373a <= 1 && f52378f.containsKey(num)) {
            long currentTimeMillis = System.currentTimeMillis() - f52378f.remove(num).longValue();
            AbstractC16660a aVar = f52377e;
            aVar.mo21110b(f52379g.remove(num) + " ends in " + currentTimeMillis + " ms");
        }
    }

    /* renamed from: a */
    public static void m22023a(String str) {
        m22029a(2, m22010g(str));
    }

    /* renamed from: a */
    public static void m22022a(String str, String str2) {
        m22029a(2, m22014c(str, str2));
    }

    /* renamed from: a */
    public static void m22021a(String str, Throwable th) {
        m22028a(4, m22010g(str), th);
    }

    /* renamed from: a */
    public static void m22020a(Throwable th) {
        m22027a(4, th);
    }

    /* renamed from: b */
    public static String m22017b(String str, String str2) {
        return "[" + str + "] " + str2;
    }

    /* renamed from: b */
    public static void m22018b(String str) {
        m22029a(0, m22010g(str));
    }

    /* renamed from: c */
    private static String m22016c() {
        return "[Tid:" + Thread.currentThread().getId() + "] ";
    }

    /* renamed from: c */
    private static String m22014c(String str, String str2) {
        return m22016c() + m22017b(str, str2);
    }

    /* renamed from: c */
    public static void m22015c(String str) {
        m22029a(1, m22010g(str));
    }

    /* renamed from: d */
    public static void m22013d(String str) {
        m22029a(4, m22010g(str));
    }

    /* renamed from: e */
    public static Integer m22012e(String str) {
        if (f52373a > 1) {
            return f52380h;
        }
        Integer valueOf = Integer.valueOf(f52381i.incrementAndGet());
        f52378f.put(valueOf, Long.valueOf(System.currentTimeMillis()));
        f52379g.put(valueOf, str);
        AbstractC16660a aVar = f52377e;
        aVar.mo21110b(str + " starts");
        return valueOf;
    }

    /* renamed from: f */
    public static void m22011f(String str) {
        if (f52375c) {
            m22023a(str);
        } else {
            Log.i(f52376d, m22010g(str));
        }
    }

    /* renamed from: g */
    private static String m22010g(String str) {
        return m22016c() + str;
    }
}
