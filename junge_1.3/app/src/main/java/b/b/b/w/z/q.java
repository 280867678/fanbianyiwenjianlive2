package b.b.b.w.z;

import b.b.b.i;
import b.b.b.t;
import b.b.b.u;
import b.b.b.x.a;

/* loaded from: classes.dex */
public final class q implements u {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Class f2536b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Class f2537c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ t f2538d;

    public q(Class cls, Class cls2, t tVar) {
        this.f2536b = cls;
        this.f2537c = cls2;
        this.f2538d = tVar;
    }

    @Override // b.b.b.u
    public <T> t<T> a(i iVar, a<T> aVar) {
        Class<? super T> cls = aVar.f2544a;
        if (cls == this.f2536b || cls == this.f2537c) {
            return this.f2538d;
        }
        return null;
    }

    public String toString() {
        StringBuilder i = b.a.a.a.a.i("Factory[type=");
        i.append(this.f2536b.getName());
        i.append("+");
        i.append(this.f2537c.getName());
        i.append(",adapter=");
        i.append(this.f2538d);
        i.append("]");
        return i.toString();
    }
}
