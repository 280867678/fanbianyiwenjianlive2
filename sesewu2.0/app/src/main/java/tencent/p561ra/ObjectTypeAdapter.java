package tencent.p561ra;

import java.util.ArrayList;
import java.util.Objects;
import tencent.p468oa.AbstractC4102z;
import tencent.p468oa.C4098j;
import tencent.p468oa.TypeAdapterFactory;
import tencent.p530qa.LinkedTreeMap;
import tencent.p654ua.TypeToken;
import tencent.p685va.JsonReader;
import tencent.p685va.JsonWriter;

/* renamed from: tencent.ra.h */
/* loaded from: classes.dex */
public final class ObjectTypeAdapter extends AbstractC4102z<Object> {

    /* renamed from: b */
    public static final TypeAdapterFactory f19756b = new C5102a();

    /* renamed from: a */
    public final C4098j f19757a;

    /* compiled from: ObjectTypeAdapter.java */
    /* renamed from: tencent.ra.h$a */
    /* loaded from: classes.dex */
    public class C5102a implements TypeAdapterFactory {
        @Override // tencent.p468oa.TypeAdapterFactory
        /* renamed from: a */
        public <T> AbstractC4102z<T> mo3804a(C4098j jVar, TypeToken<T> aVar) {
            if (aVar.getRawType() == Object.class) {
                return new ObjectTypeAdapter(jVar);
            }
            return null;
        }
    }

    public ObjectTypeAdapter(C4098j jVar) {
        this.f19757a = jVar;
    }

    @Override // tencent.p468oa.AbstractC4102z
    /* renamed from: a */
    public Object mo3803a(JsonReader aVar) {
        int ordinal = aVar.mo2257w0().ordinal();
        if (ordinal == 0) {
            ArrayList arrayList = new ArrayList();
            aVar.mo2273b();
            while (aVar.mo2272d0()) {
                arrayList.add(mo3803a(aVar));
            }
            aVar.mo2277S();
            return arrayList;
        } else if (ordinal == 2) {
            LinkedTreeMap sVar = new LinkedTreeMap();
            aVar.mo2265q();
            while (aVar.mo2272d0()) {
                sVar.put(aVar.mo2264q0(), mo3803a(aVar));
            }
            aVar.mo2276T();
            return sVar;
        } else if (ordinal == 5) {
            return aVar.mo2259u0();
        } else {
            if (ordinal == 6) {
                return Double.valueOf(aVar.mo2268n0());
            }
            if (ordinal == 7) {
                return Boolean.valueOf(aVar.mo2269m0());
            }
            if (ordinal == 8) {
                aVar.mo2261s0();
                return null;
            }
            throw new IllegalStateException();
        }
    }

    @Override // tencent.p468oa.AbstractC4102z
    /* renamed from: b */
    public void mo3802b(JsonWriter cVar, Object obj) {
        if (obj == null) {
            cVar.mo2247d0();
            return;
        }
        C4098j jVar = this.f19757a;
        Class<?> cls = obj.getClass();
        Objects.requireNonNull(jVar);
        AbstractC4102z d = jVar.m5367d(TypeToken.get((Class) cls));
        if (d instanceof ObjectTypeAdapter) {
            cVar.mo2237s();
            cVar.mo2251T();
            return;
        }
        d.mo3802b(cVar, obj);
    }
}
