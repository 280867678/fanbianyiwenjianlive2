package b.b.b.w.z;

import b.b.b.i;
import b.b.b.t;
import b.b.b.u;
import b.b.b.x.a;

/* loaded from: classes.dex */
public final class p implements u {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Class f2533b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Class f2534c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ t f2535d;

    public p(Class cls, Class cls2, t tVar) {
        this.f2533b = cls;
        this.f2534c = cls2;
        this.f2535d = tVar;
    }

    @Override // b.b.b.u
    public <T> t<T> a(i iVar, a<T> aVar) {
        Class<? super T> cls = aVar.f2544a;
        if (cls == this.f2533b || cls == this.f2534c) {
            return this.f2535d;
        }
        return null;
    }

    public String toString() {
        StringBuilder i = b.a.a.a.a.i("Factory[type=");
        i.append(this.f2534c.getName());
        i.append("+");
        i.append(this.f2533b.getName());
        i.append(",adapter=");
        i.append(this.f2535d);
        i.append("]");
        return i.toString();
    }
}
