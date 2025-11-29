package b.b.b.w.z;

import b.b.b.i;
import b.b.b.s;
import b.b.b.t;
import b.b.b.u;
import b.b.b.w.g;
import b.b.b.x.a;

/* loaded from: classes.dex */
public final class d implements u {

    /* renamed from: b  reason: collision with root package name */
    public final g f2493b;

    public d(g gVar) {
        this.f2493b = gVar;
    }

    public static t<?> b(g gVar, i iVar, a<?> aVar, b.b.b.v.a aVar2) {
        t<?> tVar;
        Class<?> value = aVar2.value();
        if (t.class.isAssignableFrom(value)) {
            tVar = (t) gVar.a(new a(value)).a();
        } else if (u.class.isAssignableFrom(value)) {
            tVar = ((u) gVar.a(new a(value)).a()).a(iVar, aVar);
        } else {
            throw new IllegalArgumentException("@JsonAdapter value must be TypeAdapter or TypeAdapterFactory reference.");
        }
        return tVar != null ? new s(tVar) : tVar;
    }

    @Override // b.b.b.u
    public <T> t<T> a(i iVar, a<T> aVar) {
        b.b.b.v.a aVar2 = (b.b.b.v.a) aVar.f2544a.getAnnotation(b.b.b.v.a.class);
        if (aVar2 == null) {
            return null;
        }
        return (t<T>) b(this.f2493b, iVar, aVar, aVar2);
    }
}
