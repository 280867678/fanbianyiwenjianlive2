package android.arch.lifecycle;

import android.arch.lifecycle.Lifecycle;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class FullLifecycleObserverAdapter implements GenericLifecycleObserver {

    /* renamed from: a */
    private final FullLifecycleObserver f27a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public FullLifecycleObserverAdapter(FullLifecycleObserver fullLifecycleObserver) {
        this.f27a = fullLifecycleObserver;
    }

    @Override // android.arch.lifecycle.GenericLifecycleObserver
    /* renamed from: a */
    public void mo26230a(LifecycleOwner eVar, Lifecycle.EnumC0015a aVar) {
        switch (aVar) {
            case ON_CREATE:
                this.f27a.m26261a(eVar);
                return;
            case ON_START:
                this.f27a.m26260b(eVar);
                return;
            case ON_RESUME:
                this.f27a.m26259c(eVar);
                return;
            case ON_PAUSE:
                this.f27a.m26258d(eVar);
                return;
            case ON_STOP:
                this.f27a.m26257e(eVar);
                return;
            case ON_DESTROY:
                this.f27a.m26256f(eVar);
                return;
            case ON_ANY:
                throw new IllegalArgumentException("ON_ANY must not been send by anybody");
            default:
                return;
        }
    }
}
