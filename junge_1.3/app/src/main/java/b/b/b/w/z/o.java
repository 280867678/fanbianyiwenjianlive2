package b.b.b.w.z;

import b.b.b.i;
import b.b.b.t;
import b.b.b.u;
import b.b.b.x.a;

/* loaded from: classes.dex */
public final class o implements u {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Class f2531b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ t f2532c;

    public o(Class cls, t tVar) {
        this.f2531b = cls;
        this.f2532c = tVar;
    }

    @Override // b.b.b.u
    public <T> t<T> a(i iVar, a<T> aVar) {
        if (aVar.f2544a == this.f2531b) {
            return this.f2532c;
        }
        return null;
    }

    public String toString() {
        StringBuilder i = b.a.a.a.a.i("Factory[type=");
        i.append(this.f2531b.getName());
        i.append(",adapter=");
        i.append(this.f2532c);
        i.append("]");
        return i.toString();
    }
}
