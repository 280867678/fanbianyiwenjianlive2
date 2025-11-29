package tencent.p561ra;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Collection;
import tencent.p468oa.AbstractC4102z;
import tencent.p468oa.C4098j;
import tencent.p468oa.TypeAdapterFactory;
import tencent.p530qa.C$Gson$Types;
import tencent.p530qa.C4569g;
import tencent.p530qa.ObjectConstructor;
import tencent.p654ua.TypeToken;
import tencent.p685va.JsonReader;
import tencent.p685va.JsonToken;
import tencent.p685va.JsonWriter;

/* renamed from: tencent.ra.b */
/* loaded from: classes.dex */
public final class CollectionTypeAdapterFactory implements TypeAdapterFactory {

    /* renamed from: a */
    public final C4569g f19735a;

    /* compiled from: CollectionTypeAdapterFactory.java */
    /* renamed from: tencent.ra.b$a */
    /* loaded from: classes.dex */
    public static final class C5097a<E> extends AbstractC4102z<Collection<E>> {

        /* renamed from: a */
        public final AbstractC4102z<E> f19736a;

        /* renamed from: b */
        public final ObjectConstructor<? extends Collection<E>> f19737b;

        public C5097a(C4098j jVar, Type type, AbstractC4102z<E> zVar, ObjectConstructor<? extends Collection<E>> tVar) {
            this.f19736a = new TypeAdapterRuntimeTypeWrapper(jVar, zVar, type);
            this.f19737b = tVar;
        }

        @Override // tencent.p468oa.AbstractC4102z
        /* renamed from: a */
        public Object mo3803a(JsonReader aVar) {
            if (aVar.mo2257w0() == JsonToken.NULL) {
                aVar.mo2261s0();
                return null;
            }
            Collection<E> a = this.f19737b.mo4551a();
            aVar.mo2273b();
            while (aVar.mo2272d0()) {
                a.add(this.f19736a.mo3803a(aVar));
            }
            aVar.mo2277S();
            return a;
        }

        @Override // tencent.p468oa.AbstractC4102z
        /* renamed from: b */
        public void mo3802b(JsonWriter cVar, Object obj) {
            Collection<E> collection = (Collection) obj;
            if (collection == null) {
                cVar.mo2247d0();
                return;
            }
            cVar.mo2240q();
            for (E e : collection) {
                this.f19736a.mo3802b(cVar, e);
            }
            cVar.mo2252S();
        }
    }

    public CollectionTypeAdapterFactory(C4569g gVar) {
        this.f19735a = gVar;
    }

    @Override // tencent.p468oa.TypeAdapterFactory
    /* renamed from: a */
    public <T> AbstractC4102z<T> mo3804a(C4098j jVar, TypeToken<T> aVar) {
        Type type;
        Type type2 = aVar.getType();
        Class<? super T> rawType = aVar.getRawType();
        if (!Collection.class.isAssignableFrom(rawType)) {
            return null;
        }
        Type f = C$Gson$Types.m4567f(type2, rawType, Collection.class);
        if (f instanceof WildcardType) {
            f = ((WildcardType) f).getUpperBounds()[0];
        }
        if (f instanceof ParameterizedType) {
            type = ((ParameterizedType) f).getActualTypeArguments()[0];
        } else {
            type = Object.class;
        }
        return new C5097a(jVar, type, jVar.m5367d(TypeToken.get(type)), this.f19735a.m4563a(aVar));
    }
}
