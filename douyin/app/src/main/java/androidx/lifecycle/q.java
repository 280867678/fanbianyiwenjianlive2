package androidx.lifecycle;

import android.os.Handler;
import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle;

/* compiled from: ServiceLifecycleDispatcher.java */
/* loaded from: classes.dex */
public class q {

    /* renamed from: a  reason: collision with root package name */
    private final j f1399a;

    /* renamed from: b  reason: collision with root package name */
    private final Handler f1400b = new Handler();

    /* renamed from: c  reason: collision with root package name */
    private a f1401c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ServiceLifecycleDispatcher.java */
    /* loaded from: classes.dex */
    public static class a implements Runnable {
        private final j o0;
        final Lifecycle.Event p0;
        private boolean q0 = false;

        a(@NonNull j jVar, Lifecycle.Event event) {
            this.o0 = jVar;
            this.p0 = event;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!this.q0) {
                this.o0.a(this.p0);
                this.q0 = true;
            }
        }
    }

    public q(@NonNull i iVar) {
        this.f1399a = new j(iVar);
    }

    private void a(Lifecycle.Event event) {
        a aVar = this.f1401c;
        if (aVar != null) {
            aVar.run();
        }
        this.f1401c = new a(this.f1399a, event);
        this.f1400b.postAtFrontOfQueue(this.f1401c);
    }

    public void b() {
        a(Lifecycle.Event.ON_START);
    }

    public void c() {
        a(Lifecycle.Event.ON_CREATE);
    }

    public void d() {
        a(Lifecycle.Event.ON_STOP);
        a(Lifecycle.Event.ON_DESTROY);
    }

    public void e() {
        a(Lifecycle.Event.ON_START);
    }

    @NonNull
    public Lifecycle a() {
        return this.f1399a;
    }
}
