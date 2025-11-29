package androidx.lifecycle;

import a.n.a;
import a.n.d;
import a.n.e;
import a.n.g;

/* loaded from: classes.dex */
public class ReflectiveGenericLifecycleObserver implements e {

    /* renamed from: a  reason: collision with root package name */
    public final Object f1783a;

    /* renamed from: b  reason: collision with root package name */
    public final a.C0022a f1784b;

    public ReflectiveGenericLifecycleObserver(Object obj) {
        this.f1783a = obj;
        this.f1784b = a.f1139c.b(obj.getClass());
    }

    @Override // a.n.e
    public void d(g gVar, d.a aVar) {
        a.C0022a aVar2 = this.f1784b;
        Object obj = this.f1783a;
        a.C0022a.a(aVar2.f1142a.get(aVar), gVar, aVar, obj);
        a.C0022a.a(aVar2.f1142a.get(d.a.ON_ANY), gVar, aVar, obj);
    }
}
