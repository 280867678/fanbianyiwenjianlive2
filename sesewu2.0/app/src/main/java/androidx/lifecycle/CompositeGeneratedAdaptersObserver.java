package androidx.lifecycle;

import tencent.p052b1.GeneratedAdapter;
import tencent.p052b1.Lifecycle;
import tencent.p052b1.LifecycleEventObserver;
import tencent.p052b1.LifecycleOwner;
import tencent.p052b1.MethodCallsLogger;

/* loaded from: classes.dex */
public class CompositeGeneratedAdaptersObserver implements LifecycleEventObserver {

    /* renamed from: a */
    public final GeneratedAdapter[] f943a;

    public CompositeGeneratedAdaptersObserver(GeneratedAdapter[] cVarArr) {
        this.f943a = cVarArr;
    }

    @Override // tencent.p052b1.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner gVar, Lifecycle.EnumC0983a aVar) {
        MethodCallsLogger kVar = new MethodCallsLogger();
        for (GeneratedAdapter cVar : this.f943a) {
            cVar.m9815a(gVar, aVar, false, kVar);
        }
        for (GeneratedAdapter cVar2 : this.f943a) {
            cVar2.m9815a(gVar, aVar, true, kVar);
        }
    }
}
