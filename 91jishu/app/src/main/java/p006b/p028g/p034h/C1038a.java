package p006b.p028g.p034h;

import android.os.Build;
import android.os.CancellationSignal;

/* renamed from: b.g.h.a */
/* loaded from: classes.dex */
public final class C1038a {

    /* renamed from: a */
    private boolean f5536a;

    /* renamed from: b */
    private AbstractC1039a f5537b;

    /* renamed from: c */
    private Object f5538c;

    /* renamed from: d */
    private boolean f5539d;

    /* renamed from: b.g.h.a$a */
    /* loaded from: classes.dex */
    public interface AbstractC1039a {
        void onCancel();
    }

    /* renamed from: f */
    private void m21939f() {
        while (this.f5539d) {
            try {
                wait();
            } catch (InterruptedException unused) {
            }
        }
    }

    /* renamed from: a */
    public void m21944a() {
        synchronized (this) {
            if (this.f5536a) {
                return;
            }
            this.f5536a = true;
            this.f5539d = true;
            AbstractC1039a abstractC1039a = this.f5537b;
            Object obj = this.f5538c;
            if (abstractC1039a != null) {
                try {
                    abstractC1039a.onCancel();
                } catch (Throwable th) {
                    synchronized (this) {
                        this.f5539d = false;
                        notifyAll();
                        throw th;
                    }
                }
            }
            if (obj != null && Build.VERSION.SDK_INT >= 16) {
                ((CancellationSignal) obj).cancel();
            }
            synchronized (this) {
                this.f5539d = false;
                notifyAll();
            }
        }
    }

    /* renamed from: b */
    public Object m21943b() {
        Object obj;
        if (Build.VERSION.SDK_INT < 16) {
            return null;
        }
        synchronized (this) {
            if (this.f5538c == null) {
                CancellationSignal cancellationSignal = new CancellationSignal();
                this.f5538c = cancellationSignal;
                if (this.f5536a) {
                    cancellationSignal.cancel();
                }
            }
            obj = this.f5538c;
        }
        return obj;
    }

    /* renamed from: c */
    public boolean m21942c() {
        boolean z;
        synchronized (this) {
            z = this.f5536a;
        }
        return z;
    }

    /* renamed from: d */
    public void m21941d(AbstractC1039a abstractC1039a) {
        synchronized (this) {
            m21939f();
            if (this.f5537b == abstractC1039a) {
                return;
            }
            this.f5537b = abstractC1039a;
            if (this.f5536a && abstractC1039a != null) {
                abstractC1039a.onCancel();
            }
        }
    }

    /* renamed from: e */
    public void m21940e() {
        if (!m21942c()) {
            return;
        }
        throw new C1041c();
    }
}
