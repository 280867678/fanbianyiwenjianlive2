package com.scwang.smartrefresh.layout.p319c;

/* renamed from: com.scwang.smartrefresh.layout.c.a */
/* loaded from: classes2.dex */
public class DelayedRunnable implements Runnable {

    /* renamed from: a */
    public long f33448a;

    /* renamed from: b */
    private Runnable f33449b;

    public DelayedRunnable(Runnable runnable, long j) {
        this.f33449b = runnable;
        this.f33448a = j;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (this.f33449b != null) {
                this.f33449b.run();
                this.f33449b = null;
            }
        } catch (Throwable th) {
            if (!(th instanceof NoClassDefFoundError)) {
                th.printStackTrace();
            }
        }
    }
}
