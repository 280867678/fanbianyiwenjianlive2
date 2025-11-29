package b.b.b.w.z;

import b.b.b.i;
import b.b.b.t;
import b.b.b.u;
import b.b.b.w.r;
import b.b.b.y.c;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class h extends t<Object> {

    /* renamed from: b  reason: collision with root package name */
    public static final u f2500b = new a();

    /* renamed from: a  reason: collision with root package name */
    public final i f2501a;

    /* loaded from: classes.dex */
    public static class a implements u {
        @Override // b.b.b.u
        public <T> t<T> a(i iVar, b.b.b.x.a<T> aVar) {
            if (aVar.f2544a == Object.class) {
                return new h(iVar);
            }
            return null;
        }
    }

    public h(i iVar) {
        this.f2501a = iVar;
    }

    @Override // b.b.b.t
    public Object a(b.b.b.y.a aVar) {
        int ordinal = aVar.T().ordinal();
        if (ordinal == 0) {
            ArrayList arrayList = new ArrayList();
            aVar.y();
            while (aVar.H()) {
                arrayList.add(a(aVar));
            }
            aVar.C();
            return arrayList;
        } else if (ordinal == 2) {
            r rVar = new r();
            aVar.z();
            while (aVar.H()) {
                rVar.put(aVar.N(), a(aVar));
            }
            aVar.D();
            return rVar;
        } else if (ordinal == 5) {
            return aVar.R();
        } else {
            if (ordinal == 6) {
                return Double.valueOf(aVar.K());
            }
            if (ordinal == 7) {
                return Boolean.valueOf(aVar.J());
            }
            if (ordinal == 8) {
                aVar.P();
                return null;
            }
            throw new IllegalStateException();
        }
    }

    @Override // b.b.b.t
    public void b(c cVar, Object obj) {
        if (obj == null) {
            cVar.G();
            return;
        }
        i iVar = this.f2501a;
        Class<?> cls = obj.getClass();
        iVar.getClass();
        t c2 = iVar.c(new b.b.b.x.a(cls));
        if (c2 instanceof h) {
            cVar.A();
            cVar.D();
            return;
        }
        c2.b(cVar, obj);
    }
}
