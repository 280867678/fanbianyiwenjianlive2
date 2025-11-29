package tencent.p561ra;

import tencent.p468oa.AbstractC4102z;
import tencent.p468oa.C4098j;
import tencent.p468oa.JsonDeserializer;
import tencent.p468oa.JsonSerializer;
import tencent.p468oa.TypeAdapter;
import tencent.p468oa.TypeAdapterFactory;
import tencent.p499pa.JsonAdapter;
import tencent.p530qa.C4569g;
import tencent.p583s1.outline;
import tencent.p654ua.TypeToken;

/* renamed from: tencent.ra.d */
/* loaded from: classes.dex */
public final class JsonAdapterAnnotationTypeAdapterFactory implements TypeAdapterFactory {

    /* renamed from: a */
    public final C4569g f19740a;

    public JsonAdapterAnnotationTypeAdapterFactory(C4569g gVar) {
        this.f19740a = gVar;
    }

    @Override // tencent.p468oa.TypeAdapterFactory
    /* renamed from: a */
    public <T> AbstractC4102z<T> mo3804a(C4098j jVar, TypeToken<T> aVar) {
        JsonAdapter aVar2 = (JsonAdapter) aVar.getRawType().getAnnotation(JsonAdapter.class);
        if (aVar2 == null) {
            return null;
        }
        return (AbstractC4102z<T>) m3818b(this.f19740a, jVar, aVar, aVar2);
    }

    /* renamed from: b */
    public AbstractC4102z<?> m3818b(C4569g gVar, C4098j jVar, TypeToken<?> aVar, JsonAdapter aVar2) {
        AbstractC4102z<?> zVar;
        Object a = gVar.m4563a(TypeToken.get((Class) aVar2.value())).mo4551a();
        if (a instanceof AbstractC4102z) {
            zVar = (AbstractC4102z) a;
        } else if (a instanceof TypeAdapterFactory) {
            zVar = ((TypeAdapterFactory) a).mo3804a(jVar, aVar);
        } else {
            boolean z = a instanceof JsonSerializer;
            if (z || (a instanceof JsonDeserializer)) {
                JsonDeserializer nVar = null;
                JsonSerializer vVar = z ? (JsonSerializer) a : null;
                if (a instanceof JsonDeserializer) {
                    nVar = (JsonDeserializer) a;
                }
                zVar = new TreeTypeAdapter<>(vVar, nVar, jVar, aVar, null);
            } else {
                StringBuilder T = outline.m3646T("Invalid attempt to bind an instance of ");
                T.append(a.getClass().getName());
                T.append(" as a @JsonAdapter for ");
                T.append(aVar.toString());
                T.append(". @JsonAdapter value must be a TypeAdapter, TypeAdapterFactory, JsonSerializer or JsonDeserializer.");
                throw new IllegalArgumentException(T.toString());
            }
        }
        return (zVar == null || !aVar2.nullSafe()) ? zVar : new TypeAdapter(zVar);
    }
}
