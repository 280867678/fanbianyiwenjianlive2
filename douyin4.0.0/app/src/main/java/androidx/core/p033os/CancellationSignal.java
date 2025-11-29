package androidx.core.p033os;

import android.os.Build;
import androidx.annotation.Nullable;

/* renamed from: androidx.core.os.b */
/* loaded from: classes.dex */
public final class CancellationSignal {

    /* renamed from: a */
    private boolean f4913a;

    /* renamed from: b */
    private AbstractC0539a f4914b;

    /* renamed from: c */
    private Object f4915c;

    /* renamed from: d */
    private boolean f4916d;

    /* compiled from: CancellationSignal.java */
    /* renamed from: androidx.core.os.b$a */
    /* loaded from: classes.dex */
    public interface AbstractC0539a {
        /* renamed from: a */
        void m39298a();
    }

    /* renamed from: a */
    public boolean m39304a() {
        boolean z;
        synchronized (this) {
            z = this.f4913a;
        }
        return z;
    }

    /* renamed from: b */
    public void m39302b() {
        if (m39304a()) {
            throw new OperationCanceledException();
        }
    }

    /* renamed from: c */
    public void m39301c() {
        synchronized (this) {
            if (!this.f4913a) {
                this.f4913a = true;
                this.f4916d = true;
                AbstractC0539a aVar = this.f4914b;
                Object obj = this.f4915c;
                if (aVar != null) {
                    try {
                        aVar.m39298a();
                    } catch (Throwable th) {
                        synchronized (this) {
                            this.f4916d = false;
                            notifyAll();
                            throw th;
                        }
                    }
                }
                if (obj != null && Build.VERSION.SDK_INT >= 16) {
                    ((android.os.CancellationSignal) obj).cancel();
                }
                synchronized (this) {
                    this.f4916d = false;
                    notifyAll();
                }
            }
        }
    }

    /* renamed from: a */
    public void m39303a(@Nullable AbstractC0539a aVar) {
        synchronized (this) {
            m39299e();
            if (this.f4914b != aVar) {
                this.f4914b = aVar;
                if (this.f4913a && aVar != null) {
                    aVar.m39298a();
                }
            }
        }
    }

    @Nullable
    /* renamed from: d */
    public Object m39300d() {
        Object obj;
        if (Build.VERSION.SDK_INT < 16) {
            return null;
        }
        synchronized (this) {
            if (this.f4915c == null) {
                this.f4915c = new android.os.CancellationSignal();
                if (this.f4913a) {
                    ((android.os.CancellationSignal) this.f4915c).cancel();
                }
            }
            obj = this.f4915c;
        }
        return obj;
    }

    /* renamed from: e */
    private void m39299e() {
        while (this.f4916d) {
            try {
                wait();
            } catch (InterruptedException unused) {
            }
        }
    }
}
