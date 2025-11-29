package b.b.b.w.z;

import b.b.b.i;
import b.b.b.t;
import b.b.b.u;
import b.b.b.y.b;
import b.b.b.y.c;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class a<E> extends t<Object> {

    /* renamed from: c  reason: collision with root package name */
    public static final u f2484c = new C0051a();

    /* renamed from: a  reason: collision with root package name */
    public final Class<E> f2485a;

    /* renamed from: b  reason: collision with root package name */
    public final t<E> f2486b;

    /* renamed from: b.b.b.w.z.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0051a implements u {
        @Override // b.b.b.u
        public <T> t<T> a(i iVar, b.b.b.x.a<T> aVar) {
            Type type = aVar.f2545b;
            boolean z = type instanceof GenericArrayType;
            if (!z && (!(type instanceof Class) || !((Class) type).isArray())) {
                return null;
            }
            Type genericComponentType = z ? ((GenericArrayType) type).getGenericComponentType() : ((Class) type).getComponentType();
            return new a(iVar, iVar.c(new b.b.b.x.a<>(genericComponentType)), b.b.b.w.a.e(genericComponentType));
        }
    }

    public a(i iVar, t<E> tVar, Class<E> cls) {
        this.f2486b = new m(iVar, tVar, cls);
        this.f2485a = cls;
    }

    @Override // b.b.b.t
    public Object a(b.b.b.y.a aVar) {
        if (aVar.T() == b.NULL) {
            aVar.P();
            return null;
        }
        ArrayList arrayList = new ArrayList();
        aVar.y();
        while (aVar.H()) {
            arrayList.add(this.f2486b.a(aVar));
        }
        aVar.C();
        Object newInstance = Array.newInstance((Class<?>) this.f2485a, arrayList.size());
        for (int i = 0; i < arrayList.size(); i++) {
            Array.set(newInstance, i, arrayList.get(i));
        }
        return newInstance;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // b.b.b.t
    public void b(c cVar, Object obj) {
        if (obj == null) {
            cVar.G();
            return;
        }
        cVar.z();
        int length = Array.getLength(obj);
        for (int i = 0; i < length; i++) {
            this.f2486b.b(cVar, Array.get(obj, i));
        }
        cVar.C();
    }
}
