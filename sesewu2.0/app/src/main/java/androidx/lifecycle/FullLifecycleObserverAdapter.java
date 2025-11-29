package androidx.lifecycle;

import tencent.p052b1.FullLifecycleObserver;
import tencent.p052b1.Lifecycle;
import tencent.p052b1.LifecycleEventObserver;
import tencent.p052b1.LifecycleOwner;

/* loaded from: classes.dex */
public class FullLifecycleObserverAdapter implements LifecycleEventObserver {

    /* renamed from: a */
    public final FullLifecycleObserver f944a;

    /* renamed from: b */
    public final LifecycleEventObserver f945b;

    public FullLifecycleObserverAdapter(FullLifecycleObserver bVar, LifecycleEventObserver eVar) {
        this.f944a = bVar;
        this.f945b = eVar;
    }

    @Override // tencent.p052b1.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner gVar, Lifecycle.EnumC0983a aVar) {
        switch (aVar.ordinal()) {
            case 0:
                this.f944a.m9817a(gVar);
                break;
            case 1:
                this.f944a.onStart(gVar);
                break;
            case 2:
                this.f944a.onResume(gVar);
                break;
            case 3:
                this.f944a.m9816b(gVar);
                break;
            case 4:
                this.f944a.onStop(gVar);
                break;
            case 5:
                this.f944a.onDestroy(gVar);
                break;
            case 6:
                throw new IllegalArgumentException("ON_ANY must not been send by anybody");
        }
        LifecycleEventObserver eVar = this.f945b;
        if (eVar != null) {
            eVar.onStateChanged(gVar, aVar);
        }
    }
}
