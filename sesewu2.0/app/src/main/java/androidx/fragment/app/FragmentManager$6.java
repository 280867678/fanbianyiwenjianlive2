package androidx.fragment.app;

import tencent.p052b1.Lifecycle;
import tencent.p052b1.LifecycleEventObserver;
import tencent.p052b1.LifecycleOwner;

/* loaded from: classes.dex */
public class FragmentManager$6 implements LifecycleEventObserver {
    @Override // tencent.p052b1.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner gVar, Lifecycle.EnumC0983a aVar) {
        if (aVar == Lifecycle.EnumC0983a.ON_START) {
            throw null;
        } else if (aVar == Lifecycle.EnumC0983a.ON_DESTROY) {
            throw null;
        }
    }
}
