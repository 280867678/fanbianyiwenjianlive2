package androidx.lifecycle;

import androidx.lifecycle.Lifecycle;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class FullLifecycleObserverAdapter implements LifecycleEventObserver {

    /* renamed from: a */
    private final FullLifecycleObserver f5486a;

    /* renamed from: b */
    private final LifecycleEventObserver f5487b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public FullLifecycleObserverAdapter(FullLifecycleObserver eVar, LifecycleEventObserver iVar) {
        this.f5486a = eVar;
        this.f5487b = iVar;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    /* renamed from: a */
    public void mo31869a(LifecycleOwner kVar, Lifecycle.Event event) {
        switch (event) {
            case ON_CREATE:
                this.f5486a.m33486a(kVar);
                break;
            case ON_START:
                this.f5486a.m33485b(kVar);
                break;
            case ON_RESUME:
                this.f5486a.m33484c(kVar);
                break;
            case ON_PAUSE:
                this.f5486a.m33483d(kVar);
                break;
            case ON_STOP:
                this.f5486a.m33482e(kVar);
                break;
            case ON_DESTROY:
                this.f5486a.m33481f(kVar);
                break;
            case ON_ANY:
                throw new IllegalArgumentException("ON_ANY must not been send by anybody");
        }
        LifecycleEventObserver iVar = this.f5487b;
        if (iVar != null) {
            iVar.mo31869a(kVar, event);
        }
    }
}
