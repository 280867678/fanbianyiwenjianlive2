package com.google.gson.internal.p240a;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSyntaxException;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.internal.C$Gson$Types;
import com.google.gson.internal.ConstructorConstructor;
import com.google.gson.internal.JsonReaderInternalAccess;
import com.google.gson.internal.ObjectConstructor;
import com.google.gson.internal.Streams;
import com.google.gson.p239a.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Map;

/* renamed from: com.google.gson.internal.a.g */
/* loaded from: classes2.dex */
public final class MapTypeAdapterFactory implements TypeAdapterFactory {

    /* renamed from: a */
    final boolean f25404a;

    /* renamed from: b */
    private final ConstructorConstructor f25405b;

    public MapTypeAdapterFactory(ConstructorConstructor cVar, boolean z) {
        this.f25405b = cVar;
        this.f25404a = z;
    }

    @Override // com.google.gson.TypeAdapterFactory
    /* renamed from: a */
    public <T> TypeAdapter<T> mo16006a(Gson eVar, TypeToken<T> aVar) {
        Type b = aVar.m16454b();
        if (!Map.class.isAssignableFrom(aVar.m16464a())) {
            return null;
        }
        Type[] b2 = C$Gson$Types.m16190b(b, C$Gson$Types.m16186e(b));
        return new C4542a(eVar, b2[0], m16290a(eVar, b2[0]), b2[1], eVar.m16434a((TypeToken) TypeToken.m16452b(b2[1])), this.f25405b.m16177a(aVar));
    }

    /* renamed from: a */
    private TypeAdapter<?> m16290a(Gson eVar, Type type) {
        if (type == Boolean.TYPE || type == Boolean.class) {
            return TypeAdapters.f25481f;
        }
        return eVar.m16434a((TypeToken) TypeToken.m16452b(type));
    }

    /* compiled from: MapTypeAdapterFactory.java */
    /* renamed from: com.google.gson.internal.a.g$a */
    /* loaded from: classes2.dex */
    private final class C4542a<K, V> extends TypeAdapter<Map<K, V>> {

        /* renamed from: b */
        private final TypeAdapter<K> f25407b;

        /* renamed from: c */
        private final TypeAdapter<V> f25408c;

        /* renamed from: d */
        private final ObjectConstructor<? extends Map<K, V>> f25409d;

        @Override // com.google.gson.TypeAdapter
        /* renamed from: a */
        public /* bridge */ /* synthetic */ void mo12166a(JsonWriter cVar, Object obj) throws IOException {
            m16288a(cVar, (Map) ((Map) obj));
        }

        public C4542a(Gson eVar, Type type, TypeAdapter<K> sVar, Type type2, TypeAdapter<V> sVar2, ObjectConstructor<? extends Map<K, V>> hVar) {
            this.f25407b = new TypeAdapterRuntimeTypeWrapper(eVar, sVar, type);
            this.f25408c = new TypeAdapterRuntimeTypeWrapper(eVar, sVar2, type2);
            this.f25409d = hVar;
        }

        /* renamed from: a */
        public Map<K, V> mo12164b(JsonReader aVar) throws IOException {
            JsonToken f = aVar.mo16058f();
            if (f == JsonToken.NULL) {
                aVar.mo16054j();
                return null;
            }
            Map<K, V> map = (Map) this.f25409d.mo16150a();
            if (f == JsonToken.BEGIN_ARRAY) {
                aVar.mo16072a();
                while (aVar.mo16059e()) {
                    aVar.mo16072a();
                    K b = this.f25407b.mo12164b(aVar);
                    if (map.put(b, this.f25408c.mo12164b(aVar)) == null) {
                        aVar.mo16067b();
                    } else {
                        throw new JsonSyntaxException("duplicate key: " + b);
                    }
                }
                aVar.mo16067b();
            } else {
                aVar.mo16062c();
                while (aVar.mo16059e()) {
                    JsonReaderInternalAccess.f25573a.mo16037a(aVar);
                    K b2 = this.f25407b.mo12164b(aVar);
                    if (map.put(b2, this.f25408c.mo12164b(aVar)) != null) {
                        throw new JsonSyntaxException("duplicate key: " + b2);
                    }
                }
                aVar.mo16060d();
            }
            return map;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: a */
        public void m16288a(JsonWriter cVar, Map<K, V> map) throws IOException {
            if (map == null) {
                cVar.mo16014f();
            } else if (!MapTypeAdapterFactory.this.f25404a) {
                cVar.mo16019d();
                for (Map.Entry<K, V> entry : map.entrySet()) {
                    cVar.mo16028a(String.valueOf(entry.getKey()));
                    this.f25408c.mo12166a(cVar, (JsonWriter) entry.getValue());
                }
                cVar.mo16016e();
            } else {
                ArrayList arrayList = new ArrayList(map.size());
                ArrayList arrayList2 = new ArrayList(map.size());
                int i = 0;
                boolean z = false;
                for (Map.Entry<K, V> entry2 : map.entrySet()) {
                    JsonElement b = this.f25407b.m16073b((TypeAdapter<K>) entry2.getKey());
                    arrayList.add(b);
                    arrayList2.add(entry2.getValue());
                    z |= b.m16132p() || b.m16131q();
                }
                if (z) {
                    cVar.mo16026b();
                    int size = arrayList.size();
                    while (i < size) {
                        cVar.mo16026b();
                        Streams.m16139a((JsonElement) arrayList.get(i), cVar);
                        this.f25408c.mo12166a(cVar, (JsonWriter) arrayList2.get(i));
                        cVar.mo16022c();
                        i++;
                    }
                    cVar.mo16022c();
                    return;
                }
                cVar.mo16019d();
                int size2 = arrayList.size();
                while (i < size2) {
                    cVar.mo16028a(m16287b((JsonElement) arrayList.get(i)));
                    this.f25408c.mo12166a(cVar, (JsonWriter) arrayList2.get(i));
                    i++;
                }
                cVar.mo16016e();
            }
        }

        /* renamed from: b */
        private String m16287b(JsonElement kVar) {
            if (kVar.m16130r()) {
                JsonPrimitive v = kVar.m16126v();
                if (v.m16085y()) {
                    return String.valueOf(v.mo16099c());
                }
                if (v.m16101b()) {
                    return Boolean.toString(v.mo16088n());
                }
                if (v.m16084z()) {
                    return v.mo16098d();
                }
                throw new AssertionError();
            } else if (kVar.m16129s()) {
                return "null";
            } else {
                throw new AssertionError();
            }
        }
    }
}
