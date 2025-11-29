package com.scwang.smartrefresh.layout.p290c;

/* renamed from: com.scwang.smartrefresh.layout.c.a */
/* loaded from: classes2.dex */
public class DelayedRunnable implements Runnable {

    /* renamed from: a */
    public long f29815a;

    /* renamed from: b */
    private Runnable f29816b;

    public DelayedRunnable(Runnable runnable, long j) {
        this.f29816b = runnable;
        this.f29815a = j;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (this.f29816b != null) {
                this.f29816b.run();
                this.f29816b = null;
            }
        } catch (Throwable th) {
            if (!(th instanceof NoClassDefFoundError)) {
                th.printStackTrace();
            }
        }
    }
}
