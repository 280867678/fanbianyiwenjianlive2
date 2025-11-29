package android.support.p025v4.p029c;

import android.os.Build;

/* renamed from: android.support.v4.c.a */
/* loaded from: classes.dex */
public final class CancellationSignal {

    /* renamed from: a */
    private boolean f1890a;

    /* renamed from: b */
    private AbstractC0301a f1891b;

    /* renamed from: c */
    private Object f1892c;

    /* renamed from: d */
    private boolean f1893d;

    /* compiled from: CancellationSignal.java */
    /* renamed from: android.support.v4.c.a$a */
    /* loaded from: classes.dex */
    public interface AbstractC0301a {
        /* renamed from: a */
        void m24480a();
    }

    /* renamed from: a */
    public boolean m24484a() {
        boolean z;
        synchronized (this) {
            z = this.f1890a;
        }
        return z;
    }

    /* renamed from: b */
    public void m24483b() {
        if (m24484a()) {
            throw new OperationCanceledException();
        }
    }

    /* renamed from: c */
    public void m24482c() {
        synchronized (this) {
            if (!this.f1890a) {
                this.f1890a = true;
                this.f1893d = true;
                AbstractC0301a aVar = this.f1891b;
                Object obj = this.f1892c;
                if (aVar != null) {
                    try {
                        aVar.m24480a();
                    } catch (Throwable th) {
                        synchronized (this) {
                            this.f1893d = false;
                            notifyAll();
                            throw th;
                        }
                    }
                }
                if (obj != null && Build.VERSION.SDK_INT >= 16) {
                    ((android.os.CancellationSignal) obj).cancel();
                }
                synchronized (this) {
                    this.f1893d = false;
                    notifyAll();
                }
            }
        }
    }

    /* renamed from: d */
    public Object m24481d() {
        Object obj;
        if (Build.VERSION.SDK_INT < 16) {
            return null;
        }
        synchronized (this) {
            if (this.f1892c == null) {
                this.f1892c = new android.os.CancellationSignal();
                if (this.f1890a) {
                    ((android.os.CancellationSignal) this.f1892c).cancel();
                }
            }
            obj = this.f1892c;
        }
        return obj;
    }
}
