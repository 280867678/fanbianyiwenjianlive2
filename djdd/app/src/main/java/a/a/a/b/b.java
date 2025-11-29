package a.a.a.b;

import a.b.a.h0;
import a.b.a.o0;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: DefaultTaskExecutor.java */
@o0({o0.a.LIBRARY_GROUP})
/* loaded from: classes.dex */
public class b extends c {

    /* renamed from: a  reason: collision with root package name */
    private final Object f93a = new Object();

    /* renamed from: b  reason: collision with root package name */
    private ExecutorService f94b = Executors.newFixedThreadPool(2);
    @h0

    /* renamed from: c  reason: collision with root package name */
    private volatile Handler f95c;

    @Override // a.a.a.b.c
    public void a(Runnable runnable) {
        this.f94b.execute(runnable);
    }

    @Override // a.a.a.b.c
    public void c(Runnable runnable) {
        if (this.f95c == null) {
            synchronized (this.f93a) {
                if (this.f95c == null) {
                    this.f95c = new Handler(Looper.getMainLooper());
                }
            }
        }
        this.f95c.post(runnable);
    }

    @Override // a.a.a.b.c
    public boolean a() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }
}
