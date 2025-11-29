package androidx.lifecycle;

import android.os.Handler;
import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle;

/* renamed from: androidx.lifecycle.u */
/* loaded from: classes.dex */
public class ServiceLifecycleDispatcher {

    /* renamed from: a */
    private final LifecycleRegistry f5565a;

    /* renamed from: b */
    private final Handler f5566b = new Handler();

    /* renamed from: c */
    private RunnableC0693a f5567c;

    public ServiceLifecycleDispatcher(@NonNull LifecycleOwner kVar) {
        this.f5565a = new LifecycleRegistry(kVar);
    }

    /* renamed from: a */
    private void m33430a(Lifecycle.Event event) {
        RunnableC0693a aVar = this.f5567c;
        if (aVar != null) {
            aVar.run();
        }
        this.f5567c = new RunnableC0693a(this.f5565a, event);
        this.f5566b.postAtFrontOfQueue(this.f5567c);
    }

    /* renamed from: a */
    public void m33431a() {
        m33430a(Lifecycle.Event.ON_CREATE);
    }

    /* renamed from: b */
    public void m33429b() {
        m33430a(Lifecycle.Event.ON_START);
    }

    /* renamed from: c */
    public void m33428c() {
        m33430a(Lifecycle.Event.ON_START);
    }

    /* renamed from: d */
    public void m33427d() {
        m33430a(Lifecycle.Event.ON_STOP);
        m33430a(Lifecycle.Event.ON_DESTROY);
    }

    /* renamed from: e */
    public Lifecycle m33426e() {
        return this.f5565a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ServiceLifecycleDispatcher.java */
    /* renamed from: androidx.lifecycle.u$a */
    /* loaded from: classes.dex */
    public static class RunnableC0693a implements Runnable {

        /* renamed from: a */
        final Lifecycle.Event f5568a;

        /* renamed from: b */
        private final LifecycleRegistry f5569b;

        /* renamed from: c */
        private boolean f5570c = false;

        RunnableC0693a(@NonNull LifecycleRegistry lVar, Lifecycle.Event event) {
            this.f5569b = lVar;
            this.f5568a = event;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!this.f5570c) {
                this.f5569b.m33477a(this.f5568a);
                this.f5570c = true;
            }
        }
    }
}
