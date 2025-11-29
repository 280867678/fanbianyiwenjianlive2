package tencent.p561ra;

import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import tencent.p468oa.AbstractC4102z;
import tencent.p468oa.C4098j;
import tencent.p468oa.TypeAdapterFactory;
import tencent.p530qa.C$Gson$Types;
import tencent.p654ua.TypeToken;
import tencent.p685va.JsonReader;
import tencent.p685va.JsonToken;
import tencent.p685va.JsonWriter;

/* renamed from: tencent.ra.a */
/* loaded from: classes.dex */
public final class ArrayTypeAdapter<E> extends AbstractC4102z<Object> {

    /* renamed from: c */
    public static final TypeAdapterFactory f19732c = new C5096a();

    /* renamed from: a */
    public final Class<E> f19733a;

    /* renamed from: b */
    public final AbstractC4102z<E> f19734b;

    /* compiled from: ArrayTypeAdapter.java */
    /* renamed from: tencent.ra.a$a */
    /* loaded from: classes.dex */
    public class C5096a implements TypeAdapterFactory {
        @Override // tencent.p468oa.TypeAdapterFactory
        /* renamed from: a */
        public <T> AbstractC4102z<T> mo3804a(C4098j jVar, TypeToken<T> aVar) {
            Type type;
            Type type2 = aVar.getType();
            boolean z = type2 instanceof GenericArrayType;
            if (!z && (!(type2 instanceof Class) || !((Class) type2).isArray())) {
                return null;
            }
            if (z) {
                type = ((GenericArrayType) type2).getGenericComponentType();
            } else {
                type = ((Class) type2).getComponentType();
            }
            return new ArrayTypeAdapter(jVar, jVar.m5367d(TypeToken.get(type)), C$Gson$Types.m4568e(type));
        }
    }

    public ArrayTypeAdapter(C4098j jVar, AbstractC4102z<E> zVar, Class<E> cls) {
        this.f19734b = new TypeAdapterRuntimeTypeWrapper(jVar, zVar, cls);
        this.f19733a = cls;
    }

    @Override // tencent.p468oa.AbstractC4102z
    /* renamed from: a */
    public Object mo3803a(JsonReader aVar) {
        if (aVar.mo2257w0() == JsonToken.NULL) {
            aVar.mo2261s0();
            return null;
        }
        ArrayList arrayList = new ArrayList();
        aVar.mo2273b();
        while (aVar.mo2272d0()) {
            arrayList.add(this.f19734b.mo3803a(aVar));
        }
        aVar.mo2277S();
        int size = arrayList.size();
        Object newInstance = Array.newInstance((Class<?>) this.f19733a, size);
        for (int i = 0; i < size; i++) {
            Array.set(newInstance, i, arrayList.get(i));
        }
        return newInstance;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // tencent.p468oa.AbstractC4102z
    /* renamed from: b */
    public void mo3802b(JsonWriter cVar, Object obj) {
        if (obj == null) {
            cVar.mo2247d0();
            return;
        }
        cVar.mo2240q();
        int length = Array.getLength(obj);
        for (int i = 0; i < length; i++) {
            this.f19734b.mo3802b(cVar, Array.get(obj, i));
        }
        cVar.mo2252S();
    }
}
