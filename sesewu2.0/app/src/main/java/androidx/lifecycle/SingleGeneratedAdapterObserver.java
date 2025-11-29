package androidx.lifecycle;

import tencent.p052b1.GeneratedAdapter;
import tencent.p052b1.Lifecycle;
import tencent.p052b1.LifecycleEventObserver;
import tencent.p052b1.LifecycleOwner;

/* loaded from: classes.dex */
public class SingleGeneratedAdapterObserver implements LifecycleEventObserver {

    /* renamed from: a */
    public final GeneratedAdapter f965a;

    public SingleGeneratedAdapterObserver(GeneratedAdapter cVar) {
        this.f965a = cVar;
    }

    @Override // tencent.p052b1.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner gVar, Lifecycle.EnumC0983a aVar) {
        this.f965a.m9815a(gVar, aVar, false, null);
        this.f965a.m9815a(gVar, aVar, true, null);
    }
}
