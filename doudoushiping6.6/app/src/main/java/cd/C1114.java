package cd;

import android.os.Handler;
import android.os.Looper;
import android.support.annotation.RestrictTo;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@RestrictTo(̙̗̖ = {RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: cd.̙̙ */
/* loaded from: classes6.dex */
public class C1114 extends AbstractC1113 {
    private final Object mLock = new Object();

    /* renamed from: ̖̗ */
    private ExecutorService f3472 = Executors.newFixedThreadPool(2);
    @AbstractC22926

    /* renamed from: ̗̖̗  reason: not valid java name and contains not printable characters */
    private volatile Handler f69772;

    @Override // cd.AbstractC1113
    /* renamed from: ̗ */
    public void mo68659(Runnable runnable) {
        this.f3472.execute(runnable);
    }

    @Override // cd.AbstractC1113
    /* renamed from: ̖ */
    public void mo68660(Runnable runnable) {
        if (this.f69772 == null) {
            synchronized (this.mLock) {
                if (this.f69772 == null) {
                    this.f69772 = new Handler(Looper.getMainLooper());
                }
            }
        }
        this.f69772.post(runnable);
    }

    @Override // cd.AbstractC1113
    /* renamed from: ̗̗ */
    public boolean mo68658() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }
}
