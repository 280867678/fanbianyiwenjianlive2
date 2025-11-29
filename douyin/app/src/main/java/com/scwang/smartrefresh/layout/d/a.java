package com.scwang.smartrefresh.layout.d;

/* compiled from: DelayedRunnable.java */
/* loaded from: classes2.dex */
public class a implements Runnable {
    public long o0;
    private Runnable p0;

    public a(Runnable runnable, long j) {
        this.p0 = runnable;
        this.o0 = j;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (this.p0 != null) {
                this.p0.run();
                this.p0 = null;
            }
        } catch (Throwable th) {
            if (!(th instanceof NoClassDefFoundError)) {
                th.printStackTrace();
            }
        }
    }
}
