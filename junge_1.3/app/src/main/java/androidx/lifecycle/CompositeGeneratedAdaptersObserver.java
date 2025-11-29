package androidx.lifecycle;

import a.n.c;
import a.n.d;
import a.n.e;
import a.n.g;
import a.n.k;

/* loaded from: classes.dex */
public class CompositeGeneratedAdaptersObserver implements e {

    /* renamed from: a  reason: collision with root package name */
    public final c[] f1767a;

    public CompositeGeneratedAdaptersObserver(c[] cVarArr) {
        this.f1767a = cVarArr;
    }

    @Override // a.n.e
    public void d(g gVar, d.a aVar) {
        k kVar = new k();
        for (c cVar : this.f1767a) {
            cVar.a(gVar, aVar, false, kVar);
        }
        for (c cVar2 : this.f1767a) {
            cVar2.a(gVar, aVar, true, kVar);
        }
    }
}
