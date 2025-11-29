package androidx.lifecycle;

import androidx.lifecycle.Lifecycle;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class FullLifecycleObserverAdapter implements LifecycleEventObserver {

    /* renamed from: a */
    private final FullLifecycleObserver f6941a;

    /* renamed from: b */
    private final LifecycleEventObserver f6942b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public FullLifecycleObserverAdapter(FullLifecycleObserver dVar, LifecycleEventObserver gVar) {
        this.f6941a = dVar;
        this.f6942b = gVar;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner iVar, Lifecycle.Event event) {
        switch (event) {
            case ON_CREATE:
                this.f6941a.m37166a(iVar);
                break;
            case ON_START:
                this.f6941a.m37165b(iVar);
                break;
            case ON_RESUME:
                this.f6941a.m37164c(iVar);
                break;
            case ON_PAUSE:
                this.f6941a.m37163d(iVar);
                break;
            case ON_STOP:
                this.f6941a.m37162e(iVar);
                break;
            case ON_DESTROY:
                this.f6941a.m37161f(iVar);
                break;
            case ON_ANY:
                throw new IllegalArgumentException("ON_ANY must not been send by anybody");
        }
        LifecycleEventObserver gVar = this.f6942b;
        if (gVar != null) {
            gVar.onStateChanged(iVar, event);
        }
    }
}
