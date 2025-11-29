package com.google.gson.internal.p220a;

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
import com.google.gson.p219a.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Map;

/* renamed from: com.google.gson.internal.a.g */
/* loaded from: classes.dex */
public final class MapTypeAdapterFactory implements TypeAdapterFactory {

    /* renamed from: a */
    final boolean f23378a;

    /* renamed from: b */
    private final ConstructorConstructor f23379b;

    public MapTypeAdapterFactory(ConstructorConstructor cVar, boolean z) {
        this.f23379b = cVar;
        this.f23378a = z;
    }

    @Override // com.google.gson.TypeAdapterFactory
    /* renamed from: a */
    public <T> TypeAdapter<T> mo13421a(Gson eVar, TypeToken<T> aVar) {
        Type b = aVar.m13869b();
        if (!Map.class.isAssignableFrom(aVar.m13879a())) {
            return null;
        }
        Type[] b2 = C$Gson$Types.m13605b(b, C$Gson$Types.m13601e(b));
        return new C4179a(eVar, b2[0], m13705a(eVar, b2[0]), b2[1], eVar.m13849a((TypeToken) TypeToken.m13867b(b2[1])), this.f23379b.m13592a(aVar));
    }

    /* renamed from: a */
    private TypeAdapter<?> m13705a(Gson eVar, Type type) {
        if (type == Boolean.TYPE || type == Boolean.class) {
            return TypeAdapters.f23455f;
        }
        return eVar.m13849a((TypeToken) TypeToken.m13867b(type));
    }

    /* compiled from: MapTypeAdapterFactory.java */
    /* renamed from: com.google.gson.internal.a.g$a */
    /* loaded from: classes.dex */
    private final class C4179a<K, V> extends TypeAdapter<Map<K, V>> {

        /* renamed from: b */
        private final TypeAdapter<K> f23381b;

        /* renamed from: c */
        private final TypeAdapter<V> f23382c;

        /* renamed from: d */
        private final ObjectConstructor<? extends Map<K, V>> f23383d;

        @Override // com.google.gson.TypeAdapter
        /* renamed from: a */
        public /* bridge */ /* synthetic */ void mo9776a(JsonWriter cVar, Object obj) throws IOException {
            m13703a(cVar, (Map) ((Map) obj));
        }

        public C4179a(Gson eVar, Type type, TypeAdapter<K> sVar, Type type2, TypeAdapter<V> sVar2, ObjectConstructor<? extends Map<K, V>> hVar) {
            this.f23381b = new TypeAdapterRuntimeTypeWrapper(eVar, sVar, type);
            this.f23382c = new TypeAdapterRuntimeTypeWrapper(eVar, sVar2, type2);
            this.f23383d = hVar;
        }

        /* renamed from: a */
        public Map<K, V> mo9774b(JsonReader aVar) throws IOException {
            JsonToken f = aVar.mo13473f();
            if (f == JsonToken.NULL) {
                aVar.mo13469j();
                return null;
            }
            Map<K, V> map = (Map) this.f23383d.mo13565a();
            if (f == JsonToken.BEGIN_ARRAY) {
                aVar.mo13487a();
                while (aVar.mo13474e()) {
                    aVar.mo13487a();
                    K b = this.f23381b.mo9774b(aVar);
                    if (map.put(b, this.f23382c.mo9774b(aVar)) == null) {
                        aVar.mo13482b();
                    } else {
                        throw new JsonSyntaxException("duplicate key: " + b);
                    }
                }
                aVar.mo13482b();
            } else {
                aVar.mo13477c();
                while (aVar.mo13474e()) {
                    JsonReaderInternalAccess.f23547a.mo13452a(aVar);
                    K b2 = this.f23381b.mo9774b(aVar);
                    if (map.put(b2, this.f23382c.mo9774b(aVar)) != null) {
                        throw new JsonSyntaxException("duplicate key: " + b2);
                    }
                }
                aVar.mo13475d();
            }
            return map;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: a */
        public void m13703a(JsonWriter cVar, Map<K, V> map) throws IOException {
            if (map == null) {
                cVar.mo13429f();
            } else if (!MapTypeAdapterFactory.this.f23378a) {
                cVar.mo13434d();
                for (Map.Entry<K, V> entry : map.entrySet()) {
                    cVar.mo13443a(String.valueOf(entry.getKey()));
                    this.f23382c.mo9776a(cVar, (JsonWriter) entry.getValue());
                }
                cVar.mo13431e();
            } else {
                ArrayList arrayList = new ArrayList(map.size());
                ArrayList arrayList2 = new ArrayList(map.size());
                int i = 0;
                boolean z = false;
                for (Map.Entry<K, V> entry2 : map.entrySet()) {
                    JsonElement b = this.f23381b.m13488b((TypeAdapter<K>) entry2.getKey());
                    arrayList.add(b);
                    arrayList2.add(entry2.getValue());
                    z |= b.m13547p() || b.m13546q();
                }
                if (z) {
                    cVar.mo13441b();
                    int size = arrayList.size();
                    while (i < size) {
                        cVar.mo13441b();
                        Streams.m13554a((JsonElement) arrayList.get(i), cVar);
                        this.f23382c.mo9776a(cVar, (JsonWriter) arrayList2.get(i));
                        cVar.mo13437c();
                        i++;
                    }
                    cVar.mo13437c();
                    return;
                }
                cVar.mo13434d();
                int size2 = arrayList.size();
                while (i < size2) {
                    cVar.mo13443a(m13702b((JsonElement) arrayList.get(i)));
                    this.f23382c.mo9776a(cVar, (JsonWriter) arrayList2.get(i));
                    i++;
                }
                cVar.mo13431e();
            }
        }

        /* renamed from: b */
        private String m13702b(JsonElement kVar) {
            if (kVar.m13545r()) {
                JsonPrimitive v = kVar.m13541v();
                if (v.m13500y()) {
                    return String.valueOf(v.mo13514c());
                }
                if (v.m13516b()) {
                    return Boolean.toString(v.mo13503n());
                }
                if (v.m13499z()) {
                    return v.mo13513d();
                }
                throw new AssertionError();
            } else if (kVar.m13544s()) {
                return "null";
            } else {
                throw new AssertionError();
            }
        }
    }
}
