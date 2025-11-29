package p063c.p245l.p246a;

import android.os.Handler;
import android.os.SystemClock;

/* renamed from: c.l.a.a */
/* loaded from: classes.dex */
public final class RunnableC3161a implements Runnable {

    /* renamed from: a */
    private final Runnable f13181a;

    /* renamed from: b */
    private boolean f13182b;

    public RunnableC3161a(Runnable runnable) {
        this.f13181a = runnable;
    }

    /* renamed from: a */
    public boolean m14922a(Handler handler, long j) {
        if (!handler.post(this)) {
            return false;
        }
        synchronized (this) {
            if (j > 0) {
                long uptimeMillis = SystemClock.uptimeMillis() + j;
                while (!this.f13182b) {
                    long uptimeMillis2 = uptimeMillis - SystemClock.uptimeMillis();
                    if (uptimeMillis2 <= 0) {
                        return false;
                    }
                    try {
                        wait(uptimeMillis2);
                    } catch (InterruptedException unused) {
                    }
                }
            } else {
                while (!this.f13182b) {
                    try {
                        wait();
                    } catch (InterruptedException unused2) {
                    }
                }
            }
            return true;
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f13181a.run();
            synchronized (this) {
                this.f13182b = true;
                notifyAll();
            }
        } catch (Throwable th) {
            synchronized (this) {
                this.f13182b = true;
                notifyAll();
                throw th;
            }
        }
    }
}
