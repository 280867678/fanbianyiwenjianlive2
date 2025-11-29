package com.taobao.sophix.p370a;

import com.taobao.sophix.p371b.C6360b;
import com.taobao.sophix.p380e.C6380e;
import com.taobao.sophix.p380e.C6386j;
import java.lang.Thread;

/* renamed from: com.taobao.sophix.a.a */
/* loaded from: classes.dex */
public class C6337a implements Thread.UncaughtExceptionHandler {

    /* renamed from: e */
    private static C6337a f23447e = new C6337a();

    /* renamed from: b */
    private volatile boolean f23449b = false;

    /* renamed from: a */
    private volatile boolean f23448a = false;

    /* renamed from: c */
    private volatile int f23450c = C6386j.m27507a(C6360b.f23514b, "happ_crash_num", 0);

    /* renamed from: d */
    private Thread.UncaughtExceptionHandler f23451d = Thread.getDefaultUncaughtExceptionHandler();

    private C6337a() {
    }

    /* renamed from: a */
    public static void m27289a(boolean z) {
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler;
        if (z == f23447e.f23449b) {
            return;
        }
        f23447e.f23449b = z;
        if (z) {
            Thread.setDefaultUncaughtExceptionHandler(f23447e);
            C6380e.m27488b("CrashHandler", "set", "crash number", String.valueOf(f23447e.f23450c));
            return;
        }
        Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
        Object[] objArr = new Object[6];
        objArr[0] = "current";
        String str = "null";
        objArr[1] = defaultUncaughtExceptionHandler == null ? str : defaultUncaughtExceptionHandler.toString();
        objArr[2] = "sophix";
        C6337a c6337a = f23447e;
        objArr[3] = c6337a == null ? str : c6337a.toString();
        objArr[4] = "origin";
        C6337a c6337a2 = f23447e;
        objArr[5] = (c6337a2 == null || (uncaughtExceptionHandler = c6337a2.f23451d) == null) ? str : uncaughtExceptionHandler.toString();
        C6380e.m27488b("CrashHandler", "handlers", objArr);
        C6337a c6337a3 = f23447e;
        if (defaultUncaughtExceptionHandler != c6337a3) {
            return;
        }
        Object[] objArr2 = new Object[1];
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler2 = c6337a3.f23451d;
        if (uncaughtExceptionHandler2 != null) {
            str = uncaughtExceptionHandler2.toString();
        }
        objArr2[0] = str;
        C6380e.m27488b("handler", "recove", objArr2);
        Thread.setDefaultUncaughtExceptionHandler(f23447e.f23451d);
    }

    /* renamed from: a */
    public static boolean m27290a() {
        return f23447e.f23449b;
    }

    /* renamed from: b */
    public static boolean m27291b() {
        return f23447e.f23448a;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        C6380e.m27491d("CrashHandler", "crash happend", new Object[0]);
        if (f23447e.f23449b) {
            if (!(th instanceof OutOfMemoryError)) {
                this.f23448a = true;
                this.f23450c++;
                C6386j.m27512b(C6360b.f23514b, "happ_crash_num", this.f23450c);
                C6380e.m27491d("CrashHandler", "crash is found", "crashNum", Integer.valueOf(this.f23450c));
            }
            m27289a(false);
        }
        this.f23451d.uncaughtException(thread, th);
    }
}
