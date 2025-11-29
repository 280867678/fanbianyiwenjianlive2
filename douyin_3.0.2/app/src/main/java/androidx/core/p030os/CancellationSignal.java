package androidx.core.p030os;

import android.os.Build;
import androidx.annotation.Nullable;

/* renamed from: androidx.core.os.b */
/* loaded from: classes.dex */
public final class CancellationSignal {

    /* renamed from: a */
    private boolean f3539a;

    /* renamed from: b */
    private AbstractC0419a f3540b;

    /* renamed from: c */
    private Object f3541c;

    /* renamed from: d */
    private boolean f3542d;

    /* compiled from: CancellationSignal.java */
    /* renamed from: androidx.core.os.b$a */
    /* loaded from: classes.dex */
    public interface AbstractC0419a {
        /* renamed from: a */
        void m35526a();
    }

    /* renamed from: a */
    public boolean m35532a() {
        boolean z;
        synchronized (this) {
            z = this.f3539a;
        }
        return z;
    }

    /* renamed from: b */
    public void m35530b() {
        if (m35532a()) {
            throw new OperationCanceledException();
        }
    }

    /* renamed from: c */
    public void m35529c() {
        synchronized (this) {
            if (!this.f3539a) {
                this.f3539a = true;
                this.f3542d = true;
                AbstractC0419a aVar = this.f3540b;
                Object obj = this.f3541c;
                if (aVar != null) {
                    try {
                        aVar.m35526a();
                    } catch (Throwable th) {
                        synchronized (this) {
                            this.f3542d = false;
                            notifyAll();
                            throw th;
                        }
                    }
                }
                if (obj != null && Build.VERSION.SDK_INT >= 16) {
                    ((android.os.CancellationSignal) obj).cancel();
                }
                synchronized (this) {
                    this.f3542d = false;
                    notifyAll();
                }
            }
        }
    }

    /* renamed from: a */
    public void m35531a(@Nullable AbstractC0419a aVar) {
        synchronized (this) {
            m35527e();
            if (this.f3540b != aVar) {
                this.f3540b = aVar;
                if (this.f3539a && aVar != null) {
                    aVar.m35526a();
                }
            }
        }
    }

    @Nullable
    /* renamed from: d */
    public Object m35528d() {
        Object obj;
        if (Build.VERSION.SDK_INT < 16) {
            return null;
        }
        synchronized (this) {
            if (this.f3541c == null) {
                this.f3541c = new android.os.CancellationSignal();
                if (this.f3539a) {
                    ((android.os.CancellationSignal) this.f3541c).cancel();
                }
            }
            obj = this.f3541c;
        }
        return obj;
    }

    /* renamed from: e */
    private void m35527e() {
        while (this.f3542d) {
            try {
                wait();
            } catch (InterruptedException unused) {
            }
        }
    }
}
