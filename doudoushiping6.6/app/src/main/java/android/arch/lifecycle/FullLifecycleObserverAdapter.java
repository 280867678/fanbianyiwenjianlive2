package android.arch.lifecycle;

import android.arch.lifecycle.Lifecycle;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public class FullLifecycleObserverAdapter implements GenericLifecycleObserver {

    /* renamed from: a */
    private final FullLifecycleObserver f43a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public FullLifecycleObserverAdapter(FullLifecycleObserver fullLifecycleObserver) {
        this.f43a = fullLifecycleObserver;
    }

    @Override // android.arch.lifecycle.GenericLifecycleObserver
    /* renamed from: a */
    public void mo72545a(AbstractC0034e eVar, Lifecycle.Event event) {
        switch (event) {
            case ON_CREATE:
                this.f43a.m72565a(eVar);
                return;
            case ON_START:
                this.f43a.m72564b(eVar);
                return;
            case ON_RESUME:
                this.f43a.m72563c(eVar);
                return;
            case ON_PAUSE:
                this.f43a.m72562d(eVar);
                return;
            case ON_STOP:
                this.f43a.m72561e(eVar);
                return;
            case ON_DESTROY:
                this.f43a.m72560f(eVar);
                return;
            case ON_ANY:
                throw new IllegalArgumentException("ON_ANY must not been send by anybody");
            default:
                return;
        }
    }
}
