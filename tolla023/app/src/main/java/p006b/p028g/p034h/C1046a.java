package p006b.p028g.p034h;

import android.os.Build;
import android.os.CancellationSignal;

/* renamed from: b.g.h.a */
/* loaded from: classes.dex */
public final class C1046a {

    /* renamed from: a */
    private boolean f5521a;

    /* renamed from: b */
    private AbstractC1047a f5522b;

    /* renamed from: c */
    private Object f5523c;

    /* renamed from: d */
    private boolean f5524d;

    /* renamed from: b.g.h.a$a */
    /* loaded from: classes.dex */
    public interface AbstractC1047a {
        void onCancel();
    }

    /* renamed from: f */
    private void m22984f() {
        while (this.f5524d) {
            try {
                wait();
            } catch (InterruptedException unused) {
            }
        }
    }

    /* renamed from: a */
    public void m22989a() {
        synchronized (this) {
            if (this.f5521a) {
                return;
            }
            this.f5521a = true;
            this.f5524d = true;
            AbstractC1047a abstractC1047a = this.f5522b;
            Object obj = this.f5523c;
            if (abstractC1047a != null) {
                try {
                    abstractC1047a.onCancel();
                } catch (Throwable th) {
                    synchronized (this) {
                        this.f5524d = false;
                        notifyAll();
                        throw th;
                    }
                }
            }
            if (obj != null && Build.VERSION.SDK_INT >= 16) {
                ((CancellationSignal) obj).cancel();
            }
            synchronized (this) {
                this.f5524d = false;
                notifyAll();
            }
        }
    }

    /* renamed from: b */
    public Object m22988b() {
        Object obj;
        if (Build.VERSION.SDK_INT < 16) {
            return null;
        }
        synchronized (this) {
            if (this.f5523c == null) {
                CancellationSignal cancellationSignal = new CancellationSignal();
                this.f5523c = cancellationSignal;
                if (this.f5521a) {
                    cancellationSignal.cancel();
                }
            }
            obj = this.f5523c;
        }
        return obj;
    }

    /* renamed from: c */
    public boolean m22987c() {
        boolean z;
        synchronized (this) {
            z = this.f5521a;
        }
        return z;
    }

    /* renamed from: d */
    public void m22986d(AbstractC1047a abstractC1047a) {
        synchronized (this) {
            m22984f();
            if (this.f5522b == abstractC1047a) {
                return;
            }
            this.f5522b = abstractC1047a;
            if (this.f5521a && abstractC1047a != null) {
                abstractC1047a.onCancel();
            }
        }
    }

    /* renamed from: e */
    public void m22985e() {
        if (!m22987c()) {
            return;
        }
        throw new C1049c();
    }
}
