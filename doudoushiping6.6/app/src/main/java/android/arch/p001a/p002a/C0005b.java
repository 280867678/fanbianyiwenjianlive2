package android.arch.p001a.p002a;

import android.os.Handler;
import android.os.Looper;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.RestrictTo;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: android.arch.a.a.b */
/* loaded from: classes3.dex */
public class C0005b extends AbstractC0006c {

    /* renamed from: a */
    private final Object f24a = new Object();

    /* renamed from: b */
    private ExecutorService f25b = Executors.newFixedThreadPool(2);
    @AbstractC0209ag

    /* renamed from: c */
    private volatile Handler f26c;

    @Override // android.arch.p001a.p002a.AbstractC0006c
    /* renamed from: a */
    public void mo72589a(Runnable runnable) {
        this.f25b.execute(runnable);
    }

    @Override // android.arch.p001a.p002a.AbstractC0006c
    /* renamed from: b */
    public void mo72588b(Runnable runnable) {
        if (this.f26c == null) {
            synchronized (this.f24a) {
                if (this.f26c == null) {
                    this.f26c = new Handler(Looper.getMainLooper());
                }
            }
        }
        this.f26c.post(runnable);
    }

    @Override // android.arch.p001a.p002a.AbstractC0006c
    /* renamed from: d */
    public boolean mo72586d() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }
}
