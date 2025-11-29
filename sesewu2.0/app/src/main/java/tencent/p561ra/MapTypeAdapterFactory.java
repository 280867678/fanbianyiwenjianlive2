package tencent.p561ra;

import java.io.IOException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Properties;
import tencent.p468oa.AbstractC4102z;
import tencent.p468oa.C4098j;
import tencent.p468oa.JsonArray;
import tencent.p468oa.JsonElement;
import tencent.p468oa.JsonIOException;
import tencent.p468oa.JsonNull;
import tencent.p468oa.JsonObject;
import tencent.p468oa.JsonPrimitive;
import tencent.p468oa.JsonSyntaxException;
import tencent.p468oa.TypeAdapterFactory;
import tencent.p530qa.C$Gson$Types;
import tencent.p530qa.C4569g;
import tencent.p530qa.JsonReaderInternalAccess;
import tencent.p530qa.ObjectConstructor;
import tencent.p583s1.outline;
import tencent.p654ua.TypeToken;
import tencent.p685va.JsonReader;
import tencent.p685va.JsonToken;
import tencent.p685va.JsonWriter;

/* renamed from: tencent.ra.g */
/* loaded from: classes.dex */
public final class MapTypeAdapterFactory implements TypeAdapterFactory {

    /* renamed from: a */
    public final C4569g f19751a;

    /* renamed from: b */
    public final boolean f19752b;

    /* compiled from: MapTypeAdapterFactory.java */
    /* renamed from: tencent.ra.g$a */
    /* loaded from: classes.dex */
    public final class C5101a<K, V> extends AbstractC4102z<Map<K, V>> {

        /* renamed from: a */
        public final AbstractC4102z<K> f19753a;

        /* renamed from: b */
        public final AbstractC4102z<V> f19754b;

        /* renamed from: c */
        public final ObjectConstructor<? extends Map<K, V>> f19755c;

        public C5101a(C4098j jVar, Type type, AbstractC4102z<K> zVar, Type type2, AbstractC4102z<V> zVar2, ObjectConstructor<? extends Map<K, V>> tVar) {
            this.f19753a = new TypeAdapterRuntimeTypeWrapper(jVar, zVar, type);
            this.f19754b = new TypeAdapterRuntimeTypeWrapper(jVar, zVar2, type2);
            this.f19755c = tVar;
        }

        @Override // tencent.p468oa.AbstractC4102z
        /* renamed from: a */
        public Object mo3803a(JsonReader aVar) {
            JsonToken w0 = aVar.mo2257w0();
            if (w0 == JsonToken.NULL) {
                aVar.mo2261s0();
                return null;
            }
            Map<K, V> a = this.f19755c.mo4551a();
            if (w0 == JsonToken.BEGIN_ARRAY) {
                aVar.mo2273b();
                while (aVar.mo2272d0()) {
                    aVar.mo2273b();
                    K a2 = this.f19753a.mo3803a(aVar);
                    if (a.put(a2, this.f19754b.mo3803a(aVar)) == null) {
                        aVar.mo2277S();
                    } else {
                        throw new JsonSyntaxException("duplicate key: " + a2);
                    }
                }
                aVar.mo2277S();
            } else {
                aVar.mo2265q();
                while (aVar.mo2272d0()) {
                    Objects.requireNonNull((JsonReader.C5854a) JsonReaderInternalAccess.f18082a);
                    if (aVar instanceof JsonTreeReader) {
                        JsonTreeReader eVar = (JsonTreeReader) aVar;
                        eVar.m3817D0(JsonToken.NAME);
                        Map.Entry entry = (Map.Entry) ((Iterator) eVar.m3816E0()).next();
                        eVar.m3814G0(entry.getValue());
                        eVar.m3814G0(new JsonPrimitive((String) entry.getKey()));
                    } else {
                        int i = aVar.f22524h;
                        if (i == 0) {
                            i = aVar.m2278Q();
                        }
                        if (i == 13) {
                            aVar.f22524h = 9;
                        } else if (i == 12) {
                            aVar.f22524h = 8;
                        } else if (i == 14) {
                            aVar.f22524h = 10;
                        } else {
                            StringBuilder T = outline.m3646T("Expected a name but was ");
                            T.append(aVar.mo2257w0());
                            T.append(aVar.m2270l0());
                            throw new IllegalStateException(T.toString());
                        }
                    }
                    K a3 = this.f19753a.mo3803a(aVar);
                    if (a.put(a3, this.f19754b.mo3803a(aVar)) != null) {
                        throw new JsonSyntaxException("duplicate key: " + a3);
                    }
                }
                aVar.mo2276T();
            }
            return a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // tencent.p468oa.AbstractC4102z
        /* renamed from: b */
        public void mo3802b(JsonWriter cVar, Object obj) {
            String str;
            Map map = (Map) obj;
            if (map == null) {
                cVar.mo2247d0();
            } else if (!MapTypeAdapterFactory.this.f19752b) {
                cVar.mo2237s();
                for (Map.Entry<K, V> entry : map.entrySet()) {
                    cVar.mo2250W(String.valueOf(entry.getKey()));
                    this.f19754b.mo3802b(cVar, entry.getValue());
                }
                cVar.mo2251T();
            } else {
                ArrayList arrayList = new ArrayList(map.size());
                ArrayList arrayList2 = new ArrayList(map.size());
                int i = 0;
                boolean z = false;
                for (Map.Entry<K, V> entry2 : map.entrySet()) {
                    AbstractC4102z<K> zVar = this.f19753a;
                    K key = entry2.getKey();
                    Objects.requireNonNull(zVar);
                    try {
                        JsonTreeWriter fVar = new JsonTreeWriter();
                        zVar.mo3802b(fVar, key);
                        if (fVar.f19748l.isEmpty()) {
                            JsonElement oVar = fVar.f19750n;
                            arrayList.add(oVar);
                            arrayList2.add(entry2.getValue());
                            Objects.requireNonNull(oVar);
                            z |= (oVar instanceof JsonArray) || (oVar instanceof JsonObject);
                        } else {
                            throw new IllegalStateException("Expected one JSON element but was " + fVar.f19748l);
                        }
                    } catch (IOException e) {
                        throw new JsonIOException(e);
                    }
                }
                if (z) {
                    cVar.mo2240q();
                    int size = arrayList.size();
                    while (i < size) {
                        cVar.mo2240q();
                        TypeAdapters.f19810X.mo3802b(cVar, (JsonElement) arrayList.get(i));
                        this.f19754b.mo3802b(cVar, arrayList2.get(i));
                        cVar.mo2252S();
                        i++;
                    }
                    cVar.mo2252S();
                    return;
                }
                cVar.mo2237s();
                int size2 = arrayList.size();
                while (i < size2) {
                    JsonElement oVar2 = (JsonElement) arrayList.get(i);
                    Objects.requireNonNull(oVar2);
                    if (oVar2 instanceof JsonPrimitive) {
                        JsonPrimitive f = oVar2.m5358f();
                        Object obj2 = f.f16363a;
                        if (obj2 instanceof Number) {
                            str = String.valueOf(f.m5355h());
                        } else if (obj2 instanceof Boolean) {
                            str = Boolean.toString(f.m5356g());
                        } else if (obj2 instanceof String) {
                            str = f.m5354i();
                        } else {
                            throw new AssertionError();
                        }
                    } else if (oVar2 instanceof JsonNull) {
                        str = "null";
                    } else {
                        throw new AssertionError();
                    }
                    cVar.mo2250W(str);
                    this.f19754b.mo3802b(cVar, arrayList2.get(i));
                    i++;
                }
                cVar.mo2251T();
            }
        }
    }

    public MapTypeAdapterFactory(C4569g gVar, boolean z) {
        this.f19751a = gVar;
        this.f19752b = z;
    }

    @Override // tencent.p468oa.TypeAdapterFactory
    /* renamed from: a */
    public <T> AbstractC4102z<T> mo3804a(C4098j jVar, TypeToken<T> aVar) {
        Type[] typeArr;
        AbstractC4102z<Boolean> zVar;
        Type type = aVar.getType();
        if (!Map.class.isAssignableFrom(aVar.getRawType())) {
            return null;
        }
        Class<?> e = C$Gson$Types.m4568e(type);
        if (type == Properties.class) {
            typeArr = new Type[]{String.class, String.class};
        } else {
            Type f = C$Gson$Types.m4567f(type, e, Map.class);
            typeArr = f instanceof ParameterizedType ? ((ParameterizedType) f).getActualTypeArguments() : new Type[]{Object.class, Object.class};
        }
        Type type2 = typeArr[0];
        if (type2 == Boolean.TYPE || type2 == Boolean.class) {
            zVar = TypeAdapters.f19818f;
        } else {
            zVar = jVar.m5367d(TypeToken.get(type2));
        }
        return new C5101a(jVar, typeArr[0], zVar, typeArr[1], jVar.m5367d(TypeToken.get(typeArr[1])), this.f19751a.m4563a(aVar));
    }
}
