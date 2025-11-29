package p063c.p245l.p246a;

import android.os.Handler;
import android.os.SystemClock;

/* renamed from: c.l.a.a */
/* loaded from: classes.dex */
public final class RunnableC3143a implements Runnable {

    /* renamed from: a */
    private final Runnable f13175a;

    /* renamed from: b */
    private boolean f13176b;

    public RunnableC3143a(Runnable runnable) {
        this.f13175a = runnable;
    }

    /* renamed from: a */
    public boolean mo10600a(Handler handler, long j) {
        if (!handler.post(this)) {
            return false;
        }
        synchronized (this) {
            if (j > 0) {
                long uptimeMillis = SystemClock.uptimeMillis() + j;
                while (!this.f13176b) {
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
                while (!this.f13176b) {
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
            this.f13175a.run();
            synchronized (this) {
                this.f13176b = true;
                notifyAll();
            }
        } catch (Throwable th) {
            synchronized (this) {
                this.f13176b = true;
                notifyAll();
                throw th;
            }
        }
    }
}
