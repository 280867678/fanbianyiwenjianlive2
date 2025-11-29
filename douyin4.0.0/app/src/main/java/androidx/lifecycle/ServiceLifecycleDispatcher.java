package androidx.lifecycle;

import android.os.Handler;
import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle;

/* renamed from: androidx.lifecycle.r */
/* loaded from: classes.dex */
public class ServiceLifecycleDispatcher {

    /* renamed from: a */
    private final LifecycleRegistry f7006a;

    /* renamed from: b */
    private final Handler f7007b = new Handler();

    /* renamed from: c */
    private RunnableC0819a f7008c;

    public ServiceLifecycleDispatcher(@NonNull LifecycleOwner iVar) {
        this.f7006a = new LifecycleRegistry(iVar);
    }

    /* renamed from: a */
    private void m37123a(Lifecycle.Event event) {
        RunnableC0819a aVar = this.f7008c;
        if (aVar != null) {
            aVar.run();
        }
        this.f7008c = new RunnableC0819a(this.f7006a, event);
        this.f7007b.postAtFrontOfQueue(this.f7008c);
    }

    /* renamed from: a */
    public void m37124a() {
        m37123a(Lifecycle.Event.ON_CREATE);
    }

    /* renamed from: b */
    public void m37122b() {
        m37123a(Lifecycle.Event.ON_START);
    }

    /* renamed from: c */
    public void m37121c() {
        m37123a(Lifecycle.Event.ON_START);
    }

    /* renamed from: d */
    public void m37120d() {
        m37123a(Lifecycle.Event.ON_STOP);
        m37123a(Lifecycle.Event.ON_DESTROY);
    }

    @NonNull
    /* renamed from: e */
    public Lifecycle m37119e() {
        return this.f7006a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ServiceLifecycleDispatcher.java */
    /* renamed from: androidx.lifecycle.r$a */
    /* loaded from: classes.dex */
    public static class RunnableC0819a implements Runnable {

        /* renamed from: a */
        final Lifecycle.Event f7009a;

        /* renamed from: b */
        private final LifecycleRegistry f7010b;

        /* renamed from: c */
        private boolean f7011c = false;

        RunnableC0819a(@NonNull LifecycleRegistry jVar, Lifecycle.Event event) {
            this.f7010b = jVar;
            this.f7009a = event;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!this.f7011c) {
                this.f7010b.m37158a(this.f7009a);
                this.f7011c = true;
            }
        }
    }
}
