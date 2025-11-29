package p006b.p028g.p034h;

import android.os.Build;
import android.os.CancellationSignal;

/* renamed from: b.g.h.a */
/* loaded from: classes.dex */
public final class C1020a {

    /* renamed from: a */
    private boolean f5530a;

    /* renamed from: b */
    private AbstractC1021a f5531b;

    /* renamed from: c */
    private Object f5532c;

    /* renamed from: d */
    private boolean f5533d;

    /* renamed from: b.g.h.a$a */
    /* loaded from: classes.dex */
    public interface AbstractC1021a {
        void onCancel();
    }

    /* renamed from: f */
    private void m5859f() {
        while (this.f5533d) {
            try {
                wait();
            } catch (InterruptedException unused) {
            }
        }
    }

    /* renamed from: a */
    public void mo5836a() {
        synchronized (this) {
            if (this.f5530a) {
                return;
            }
            this.f5530a = true;
            this.f5533d = true;
            AbstractC1021a abstractC1021a = this.f5531b;
            Object obj = this.f5532c;
            if (abstractC1021a != null) {
                try {
                    abstractC1021a.onCancel();
                } catch (Throwable th) {
                    synchronized (this) {
                        this.f5533d = false;
                        notifyAll();
                        throw th;
                    }
                }
            }
            if (obj != null && Build.VERSION.SDK_INT >= 16) {
                ((CancellationSignal) obj).cancel();
            }
            synchronized (this) {
                this.f5533d = false;
                notifyAll();
            }
        }
    }

    /* renamed from: b */
    public Object mo5837b() {
        Object obj;
        if (Build.VERSION.SDK_INT < 16) {
            return null;
        }
        synchronized (this) {
            if (this.f5532c == null) {
                CancellationSignal cancellationSignal = new CancellationSignal();
                this.f5532c = cancellationSignal;
                if (this.f5530a) {
                    cancellationSignal.cancel();
                }
            }
            obj = this.f5532c;
        }
        return obj;
    }

    /* renamed from: c */
    public boolean mo5838c() {
        boolean z;
        synchronized (this) {
            z = this.f5530a;
        }
        return z;
    }

    /* renamed from: d */
    public void mo5839d(AbstractC1021a abstractC1021a) {
        synchronized (this) {
            m5859f();
            if (this.f5531b == abstractC1021a) {
                return;
            }
            this.f5531b = abstractC1021a;
            if (this.f5530a && abstractC1021a != null) {
                abstractC1021a.onCancel();
            }
        }
    }

    /* renamed from: e */
    public void mo5840e() {
        if (!mo5838c()) {
            return;
        }
        throw new C1023c();
    }
}
