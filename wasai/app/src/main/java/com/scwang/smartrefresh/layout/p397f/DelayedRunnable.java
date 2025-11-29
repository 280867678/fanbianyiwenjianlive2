package com.scwang.smartrefresh.layout.p397f;

/* renamed from: com.scwang.smartrefresh.layout.f.a */
/* loaded from: classes.dex */
public class DelayedRunnable implements Runnable {

    /* renamed from: a */
    public long f17763a;

    /* renamed from: b */
    private Runnable f17764b;

    public DelayedRunnable(Runnable runnable, long j) {
        this.f17764b = null;
        this.f17764b = runnable;
        this.f17763a = j;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (this.f17764b != null) {
                this.f17764b.run();
                this.f17764b = null;
            }
        } catch (Throwable th) {
            if (!(th instanceof NoClassDefFoundError)) {
                th.printStackTrace();
            }
        }
    }
}
