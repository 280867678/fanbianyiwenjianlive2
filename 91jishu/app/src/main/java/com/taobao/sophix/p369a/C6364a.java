package com.taobao.sophix.p369a;

import com.taobao.sophix.p370b.C6387b;
import com.taobao.sophix.p379e.C6407e;
import com.taobao.sophix.p379e.C6413j;
import java.lang.Thread;

/* renamed from: com.taobao.sophix.a.a */
/* loaded from: classes.dex */
public class C6364a implements Thread.UncaughtExceptionHandler {

    /* renamed from: e */
    private static C6364a f25604e = new C6364a();

    /* renamed from: b */
    private volatile boolean f25606b = false;

    /* renamed from: a */
    private volatile boolean f25605a = false;

    /* renamed from: c */
    private volatile int f25607c = C6413j.m4595a(C6387b.f25671b, "happ_crash_num", 0);

    /* renamed from: d */
    private Thread.UncaughtExceptionHandler f25608d = Thread.getDefaultUncaughtExceptionHandler();

    private C6364a() {
    }

    /* renamed from: a */
    public static void m4801a(boolean z) {
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler;
        if (z == f25604e.f25606b) {
            return;
        }
        f25604e.f25606b = z;
        if (z) {
            Thread.setDefaultUncaughtExceptionHandler(f25604e);
            C6407e.m4615b("CrashHandler", "set", "crash number", String.valueOf(f25604e.f25607c));
            return;
        }
        Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
        Object[] objArr = new Object[6];
        objArr[0] = "current";
        String str = "null";
        objArr[1] = defaultUncaughtExceptionHandler == null ? str : defaultUncaughtExceptionHandler.toString();
        objArr[2] = "sophix";
        C6364a c6364a = f25604e;
        objArr[3] = c6364a == null ? str : c6364a.toString();
        objArr[4] = "origin";
        C6364a c6364a2 = f25604e;
        objArr[5] = (c6364a2 == null || (uncaughtExceptionHandler = c6364a2.f25608d) == null) ? str : uncaughtExceptionHandler.toString();
        C6407e.m4615b("CrashHandler", "handlers", objArr);
        C6364a c6364a3 = f25604e;
        if (defaultUncaughtExceptionHandler != c6364a3) {
            return;
        }
        Object[] objArr2 = new Object[1];
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler2 = c6364a3.f25608d;
        if (uncaughtExceptionHandler2 != null) {
            str = uncaughtExceptionHandler2.toString();
        }
        objArr2[0] = str;
        C6407e.m4615b("handler", "recove", objArr2);
        Thread.setDefaultUncaughtExceptionHandler(f25604e.f25608d);
    }

    /* renamed from: a */
    public static boolean m4802a() {
        return f25604e.f25606b;
    }

    /* renamed from: b */
    public static boolean m4800b() {
        return f25604e.f25605a;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        C6407e.m4613d("CrashHandler", "crash happend", new Object[0]);
        if (f25604e.f25606b) {
            if (!(th instanceof OutOfMemoryError)) {
                this.f25605a = true;
                this.f25607c++;
                C6413j.m4592b(C6387b.f25671b, "happ_crash_num", this.f25607c);
                C6407e.m4613d("CrashHandler", "crash is found", "crashNum", Integer.valueOf(this.f25607c));
            }
            m4801a(false);
        }
        this.f25608d.uncaughtException(thread, th);
    }
}
