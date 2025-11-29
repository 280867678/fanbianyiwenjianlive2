package androidx.lifecycle;

import tencent.p052b1.ClassesInfoCache;
import tencent.p052b1.Lifecycle;
import tencent.p052b1.LifecycleEventObserver;
import tencent.p052b1.LifecycleOwner;

/* loaded from: classes.dex */
public class ReflectiveGenericLifecycleObserver implements LifecycleEventObserver {

    /* renamed from: a */
    public final Object f960a;

    /* renamed from: b */
    public final ClassesInfoCache.C0981a f961b;

    public ReflectiveGenericLifecycleObserver(Object obj) {
        this.f960a = obj;
        this.f961b = ClassesInfoCache.f5689c.m9820b(obj.getClass());
    }

    @Override // tencent.p052b1.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner gVar, Lifecycle.EnumC0983a aVar) {
        ClassesInfoCache.C0981a aVar2 = this.f961b;
        Object obj = this.f960a;
        ClassesInfoCache.C0981a.m9818a(aVar2.f5692a.get(aVar), gVar, aVar, obj);
        ClassesInfoCache.C0981a.m9818a(aVar2.f5692a.get(Lifecycle.EnumC0983a.ON_ANY), gVar, aVar, obj);
    }
}
