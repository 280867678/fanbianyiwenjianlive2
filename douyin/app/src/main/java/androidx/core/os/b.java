package androidx.core.os;

import android.os.Build;
import android.os.CancellationSignal;
import androidx.annotation.Nullable;

/* compiled from: CancellationSignal.java */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    private boolean f988a;

    /* renamed from: b  reason: collision with root package name */
    private a f989b;

    /* renamed from: c  reason: collision with root package name */
    private Object f990c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f991d;

    /* compiled from: CancellationSignal.java */
    /* loaded from: classes.dex */
    public interface a {
        void onCancel();
    }

    private void e() {
        while (this.f991d) {
            try {
                wait();
            } catch (InterruptedException unused) {
            }
        }
    }

    public void a() {
        synchronized (this) {
            if (!this.f988a) {
                this.f988a = true;
                this.f991d = true;
                a aVar = this.f989b;
                Object obj = this.f990c;
                if (aVar != null) {
                    try {
                        aVar.onCancel();
                    } catch (Throwable th) {
                        synchronized (this) {
                            this.f991d = false;
                            notifyAll();
                            throw th;
                        }
                    }
                }
                if (obj != null && Build.VERSION.SDK_INT >= 16) {
                    ((CancellationSignal) obj).cancel();
                }
                synchronized (this) {
                    this.f991d = false;
                    notifyAll();
                }
            }
        }
    }

    @Nullable
    public Object b() {
        Object obj;
        if (Build.VERSION.SDK_INT < 16) {
            return null;
        }
        synchronized (this) {
            if (this.f990c == null) {
                this.f990c = new CancellationSignal();
                if (this.f988a) {
                    ((CancellationSignal) this.f990c).cancel();
                }
            }
            obj = this.f990c;
        }
        return obj;
    }

    public boolean c() {
        boolean z;
        synchronized (this) {
            z = this.f988a;
        }
        return z;
    }

    public void d() {
        if (c()) {
            throw new OperationCanceledException();
        }
    }

    public void a(@Nullable a aVar) {
        synchronized (this) {
            e();
            if (this.f989b != aVar) {
                this.f989b = aVar;
                if (this.f988a && aVar != null) {
                    aVar.onCancel();
                }
            }
        }
    }
}
