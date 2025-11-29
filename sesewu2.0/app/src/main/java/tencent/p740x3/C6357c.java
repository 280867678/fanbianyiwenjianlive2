package tencent.p740x3;

import java.lang.Thread;

/* renamed from: tencent.x3.c */
/* loaded from: classes.dex */
public final class C6357c extends C6423g7<C6344b> implements Thread.UncaughtExceptionHandler {

    /* renamed from: j */
    public C6593s7 f24146j = new C6593s7();

    /* renamed from: k */
    public boolean f24147k = false;

    public C6357c() {
        super("FlurryErrorProvider");
        C6627v7 v7Var;
        synchronized (C6627v7.class) {
            if (C6627v7.f24762c == null) {
                C6627v7.f24762c = new C6627v7();
            }
            v7Var = C6627v7.f24762c;
        }
        synchronized (v7Var.f24764b) {
            v7Var.f24764b.put(this, null);
        }
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        String str;
        th.printStackTrace();
        long currentTimeMillis = System.currentTimeMillis();
        if (this.f24147k) {
            StackTraceElement[] stackTrace = th.getStackTrace();
            if (stackTrace == null || stackTrace.length <= 0) {
                str = th.getMessage() != null ? th.getMessage() : "";
            } else {
                StringBuilder sb = new StringBuilder();
                if (th.getMessage() != null) {
                    sb.append(" (");
                    sb.append(th.getMessage());
                    sb.append(")\n");
                }
                str = sb.toString();
            }
            mo1542e(new C6452i7(this, new C6344b(EnumC6614u7.UNCAUGHT_EXCEPTION_ID.f24680c, currentTimeMillis, str, th.getClass().getName(), th, C6602t7.m1514a(), null, this.f24146j.m1517b())));
        }
    }
}
