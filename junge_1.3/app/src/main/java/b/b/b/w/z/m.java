package b.b.b.w.z;

import b.b.b.i;
import b.b.b.t;
import b.b.b.w.z.j;
import b.b.b.y.a;
import b.b.b.y.c;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;

/* loaded from: classes.dex */
public final class m<T> extends t<T> {

    /* renamed from: a  reason: collision with root package name */
    public final i f2518a;

    /* renamed from: b  reason: collision with root package name */
    public final t<T> f2519b;

    /* renamed from: c  reason: collision with root package name */
    public final Type f2520c;

    public m(i iVar, t<T> tVar, Type type) {
        this.f2518a = iVar;
        this.f2519b = tVar;
        this.f2520c = type;
    }

    @Override // b.b.b.t
    public T a(a aVar) {
        return this.f2519b.a(aVar);
    }

    @Override // b.b.b.t
    public void b(c cVar, T t) {
        t<T> tVar = this.f2519b;
        Type type = this.f2520c;
        if (t != null && (type == Object.class || (type instanceof TypeVariable) || (type instanceof Class))) {
            type = t.getClass();
        }
        if (type != this.f2520c) {
            tVar = this.f2518a.c(new b.b.b.x.a<>(type));
            if (tVar instanceof j.a) {
                t<T> tVar2 = this.f2519b;
                if (!(tVar2 instanceof j.a)) {
                    tVar = tVar2;
                }
            }
        }
        tVar.b(cVar, t);
    }
}
