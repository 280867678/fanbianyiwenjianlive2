package androidx.activity.result;

import tencent.p052b1.Lifecycle;
import tencent.p052b1.LifecycleEventObserver;
import tencent.p052b1.LifecycleOwner;

/* loaded from: classes.dex */
public class ActivityResultRegistry$1 implements LifecycleEventObserver {
    @Override // tencent.p052b1.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner gVar, Lifecycle.EnumC0983a aVar) {
        if (Lifecycle.EnumC0983a.ON_START.equals(aVar)) {
            throw null;
        } else if (Lifecycle.EnumC0983a.ON_STOP.equals(aVar)) {
            throw null;
        } else if (Lifecycle.EnumC0983a.ON_DESTROY.equals(aVar)) {
            throw null;
        }
    }
}
