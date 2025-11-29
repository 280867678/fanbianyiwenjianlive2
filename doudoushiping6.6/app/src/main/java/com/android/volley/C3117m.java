package com.android.volley;

import android.os.SystemClock;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* renamed from: com.android.volley.m */
/* loaded from: classes2.dex */
public class C3117m {

    /* renamed from: a */
    public static String f9343a = "Volley";

    /* renamed from: b */
    public static boolean f9344b = Log.isLoggable(f9343a, 2);

    /* renamed from: a */
    public static void m61702a(String str) {
        m61699b("Changing log tag to %s", str);
        f9343a = str;
        f9344b = Log.isLoggable(f9343a, 2);
    }

    /* renamed from: a */
    public static void m61701a(String str, Object... objArr) {
        if (f9344b) {
            Log.v(f9343a, m61695e(str, objArr));
        }
    }

    /* renamed from: b */
    public static void m61699b(String str, Object... objArr) {
        Log.d(f9343a, m61695e(str, objArr));
    }

    /* renamed from: c */
    public static void m61697c(String str, Object... objArr) {
        Log.e(f9343a, m61695e(str, objArr));
    }

    /* renamed from: a */
    public static void m61700a(Throwable th, String str, Object... objArr) {
        Log.e(f9343a, m61695e(str, objArr), th);
    }

    /* renamed from: d */
    public static void m61696d(String str, Object... objArr) {
        Log.wtf(f9343a, m61695e(str, objArr));
    }

    /* renamed from: b */
    public static void m61698b(Throwable th, String str, Object... objArr) {
        Log.wtf(f9343a, m61695e(str, objArr), th);
    }

    /* renamed from: e */
    private static String m61695e(String str, Object... objArr) {
        String str2;
        if (objArr != null) {
            str = String.format(Locale.US, str, objArr);
        }
        StackTraceElement[] stackTrace = new Throwable().fillInStackTrace().getStackTrace();
        int i = 2;
        while (true) {
            if (i >= stackTrace.length) {
                str2 = "<unknown>";
                break;
            } else if (!stackTrace[i].getClass().equals(C3117m.class)) {
                String className = stackTrace[i].getClassName();
                String substring = className.substring(className.lastIndexOf(46) + 1);
                str2 = substring.substring(substring.lastIndexOf(36) + 1) + "." + stackTrace[i].getMethodName();
                break;
            } else {
                i++;
            }
        }
        return String.format(Locale.US, "[%d] %s: %s", Long.valueOf(Thread.currentThread().getId()), str2, str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.android.volley.m$a */
    /* loaded from: classes2.dex */
    public static class C3118a {

        /* renamed from: a */
        public static final boolean f9345a = C3117m.f9344b;

        /* renamed from: b */
        private static final long f9346b = 0;

        /* renamed from: c */
        private final List<C3119a> f9347c = new ArrayList();

        /* renamed from: d */
        private boolean f9348d = false;

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: com.android.volley.m$a$a */
        /* loaded from: classes2.dex */
        public static class C3119a {

            /* renamed from: a */
            public final String f9349a;

            /* renamed from: b */
            public final long f9350b;

            /* renamed from: c */
            public final long f9351c;

            public C3119a(String str, long j, long j2) {
                this.f9349a = str;
                this.f9350b = j;
                this.f9351c = j2;
            }
        }

        /* renamed from: a */
        public synchronized void m61692a(String str, long j) {
            if (!this.f9348d) {
                this.f9347c.add(new C3119a(str, j, SystemClock.elapsedRealtime()));
            } else {
                throw new IllegalStateException("Marker added to finished log");
            }
        }

        /* renamed from: a */
        public synchronized void m61693a(String str) {
            this.f9348d = true;
            long a = m61694a();
            if (a > 0) {
                long j = this.f9347c.get(0).f9351c;
                C3117m.m61699b("(%-4d ms) %s", Long.valueOf(a), str);
                for (C3119a aVar : this.f9347c) {
                    long j2 = aVar.f9351c;
                    C3117m.m61699b("(+%-4d) [%2d] %s", Long.valueOf(j2 - j), Long.valueOf(aVar.f9350b), aVar.f9349a);
                    j = j2;
                }
            }
        }

        protected void finalize() throws Throwable {
            if (!this.f9348d) {
                m61693a("Request on the loose");
                C3117m.m61697c("Marker log finalized without finish() - uncaught exit point for request", new Object[0]);
            }
        }

        /* renamed from: a */
        private long m61694a() {
            if (this.f9347c.size() == 0) {
                return 0L;
            }
            long j = this.f9347c.get(0).f9351c;
            List<C3119a> list = this.f9347c;
            return list.get(list.size() - 1).f9351c - j;
        }
    }
}
