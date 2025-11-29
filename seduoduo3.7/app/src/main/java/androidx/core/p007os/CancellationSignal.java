package androidx.core.p007os;

import android.os.Build;
import androidx.annotation.Nullable;

/* renamed from: androidx.core.os.CancellationSignal */
/* loaded from: classes.dex */
public final class CancellationSignal {

    /* renamed from: a */
    public boolean f3370a;

    /* renamed from: b */
    public OnCancelListener f3371b;

    /* renamed from: c */
    public Object f3372c;

    /* renamed from: d */
    public boolean f3373d;

    /* renamed from: androidx.core.os.CancellationSignal$OnCancelListener */
    /* loaded from: classes.dex */
    public interface OnCancelListener {
        void onCancel();
    }

    /* renamed from: a */
    public void m39898a() {
        synchronized (this) {
            if (!this.f3370a) {
                this.f3370a = true;
                this.f3373d = true;
                OnCancelListener onCancelListener = this.f3371b;
                Object obj = this.f3372c;
                if (onCancelListener != null) {
                    try {
                        onCancelListener.onCancel();
                    } catch (Throwable th) {
                        synchronized (this) {
                            this.f3373d = false;
                            notifyAll();
                            throw th;
                        }
                    }
                }
                if (obj != null && Build.VERSION.SDK_INT >= 16) {
                    ((android.os.CancellationSignal) obj).cancel();
                }
                synchronized (this) {
                    this.f3373d = false;
                    notifyAll();
                }
            }
        }
    }

    @Nullable
    /* renamed from: b */
    public Object m39896b() {
        Object obj;
        if (Build.VERSION.SDK_INT < 16) {
            return null;
        }
        synchronized (this) {
            if (this.f3372c == null) {
                this.f3372c = new android.os.CancellationSignal();
                if (this.f3370a) {
                    ((android.os.CancellationSignal) this.f3372c).cancel();
                }
            }
            obj = this.f3372c;
        }
        return obj;
    }

    /* renamed from: c */
    public boolean m39895c() {
        boolean z;
        synchronized (this) {
            z = this.f3370a;
        }
        return z;
    }

    /* renamed from: d */
    public void m39894d() {
        if (m39895c()) {
            throw new OperationCanceledException();
        }
    }

    /* renamed from: e */
    public final void m39893e() {
        while (this.f3373d) {
            try {
                wait();
            } catch (InterruptedException unused) {
            }
        }
    }

    /* renamed from: a */
    public void m39897a(@Nullable OnCancelListener onCancelListener) {
        synchronized (this) {
            m39893e();
            if (this.f3371b != onCancelListener) {
                this.f3371b = onCancelListener;
                if (this.f3370a && onCancelListener != null) {
                    onCancelListener.onCancel();
                }
            }
        }
    }
}
