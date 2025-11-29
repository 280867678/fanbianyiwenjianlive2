package com.google.gson.internal.bind;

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
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes2.dex */
public final class MapTypeAdapterFactory implements TypeAdapterFactory {

    /* renamed from: a */
    public final ConstructorConstructor f27786a;

    /* renamed from: b */
    public final boolean f27787b;

    /* loaded from: classes2.dex */
    private final class Adapter<K, V> extends TypeAdapter<Map<K, V>> {

        /* renamed from: a */
        public final TypeAdapter<K> f27788a;

        /* renamed from: b */
        public final TypeAdapter<V> f27789b;

        /* renamed from: c */
        public final ObjectConstructor<? extends Map<K, V>> f27790c;

        public Adapter(Gson gson, Type type, TypeAdapter<K> typeAdapter, Type type2, TypeAdapter<V> typeAdapter2, ObjectConstructor<? extends Map<K, V>> objectConstructor) {
            this.f27788a = new TypeAdapterRuntimeTypeWrapper(gson, typeAdapter, type);
            this.f27789b = new TypeAdapterRuntimeTypeWrapper(gson, typeAdapter2, type2);
            this.f27790c = objectConstructor;
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: a */
        public /* bridge */ /* synthetic */ void mo15233a(JsonWriter jsonWriter, Object obj) throws IOException {
            m15284a(jsonWriter, (Map) ((Map) obj));
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: a */
        public Map<K, V> mo15235a(JsonReader jsonReader) throws IOException {
            JsonToken aa = jsonReader.mo15209aa();
            if (aa == JsonToken.NULL) {
                jsonReader.mo15217X();
                return null;
            }
            Map<K, V> a = this.f27790c.mo15310a();
            if (aa == JsonToken.BEGIN_ARRAY) {
                jsonReader.mo15214a();
                while (jsonReader.mo15191h()) {
                    jsonReader.mo15214a();
                    K a2 = this.f27788a.mo15235a(jsonReader);
                    if (a.put(a2, this.f27789b.mo15235a(jsonReader)) == null) {
                        jsonReader.mo15195f();
                    } else {
                        throw new JsonSyntaxException("duplicate key: " + a2);
                    }
                }
                jsonReader.mo15195f();
            } else {
                jsonReader.mo15208b();
                while (jsonReader.mo15191h()) {
                    JsonReaderInternalAccess.f27711a.mo15188a(jsonReader);
                    K a3 = this.f27788a.mo15235a(jsonReader);
                    if (a.put(a3, this.f27789b.mo15235a(jsonReader)) != null) {
                        throw new JsonSyntaxException("duplicate key: " + a3);
                    }
                }
                jsonReader.mo15193g();
            }
            return a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: a */
        public void m15284a(JsonWriter jsonWriter, Map<K, V> map) throws IOException {
            if (map == null) {
                jsonWriter.mo15187S();
            } else if (!MapTypeAdapterFactory.this.f27787b) {
                jsonWriter.mo15171d();
                for (Map.Entry<K, V> entry : map.entrySet()) {
                    jsonWriter.mo15177a(String.valueOf(entry.getKey()));
                    this.f27789b.mo15233a(jsonWriter, entry.getValue());
                }
                jsonWriter.mo15166f();
            } else {
                ArrayList arrayList = new ArrayList(map.size());
                ArrayList arrayList2 = new ArrayList(map.size());
                int i = 0;
                boolean z = false;
                for (Map.Entry<K, V> entry2 : map.entrySet()) {
                    JsonElement a = this.f27788a.m15391a((TypeAdapter<K>) entry2.getKey());
                    arrayList.add(a);
                    arrayList2.add(entry2.getValue());
                    z |= a.m15410i() || a.m15408k();
                }
                if (z) {
                    jsonWriter.mo15173c();
                    int size = arrayList.size();
                    while (i < size) {
                        jsonWriter.mo15173c();
                        Streams.m15304a((JsonElement) arrayList.get(i), jsonWriter);
                        this.f27789b.mo15233a(jsonWriter, arrayList2.get(i));
                        jsonWriter.mo15169e();
                        i++;
                    }
                    jsonWriter.mo15169e();
                    return;
                }
                jsonWriter.mo15171d();
                int size2 = arrayList.size();
                while (i < size2) {
                    jsonWriter.mo15177a(m15285a((JsonElement) arrayList.get(i)));
                    this.f27789b.mo15233a(jsonWriter, arrayList2.get(i));
                    i++;
                }
                jsonWriter.mo15166f();
            }
        }

        /* renamed from: a */
        public final String m15285a(JsonElement jsonElement) {
            if (jsonElement.m15407m()) {
                JsonPrimitive h = jsonElement.m15411h();
                if (h.m15395u()) {
                    return String.valueOf(h.m15398r());
                }
                if (h.m15396t()) {
                    return Boolean.toString(h.m15402n());
                }
                if (h.m15394v()) {
                    return h.m15397s();
                }
                throw new AssertionError();
            } else if (jsonElement.m15409j()) {
                return "null";
            } else {
                throw new AssertionError();
            }
        }
    }

    public MapTypeAdapterFactory(ConstructorConstructor constructorConstructor, boolean z) {
        this.f27786a = constructorConstructor;
        this.f27787b = z;
    }

    @Override // com.google.gson.TypeAdapterFactory
    /* renamed from: a */
    public <T> TypeAdapter<T> mo15242a(Gson gson, TypeToken<T> typeToken) {
        Type type = typeToken.getType();
        if (!Map.class.isAssignableFrom(typeToken.getRawType())) {
            return null;
        }
        Type[] b = C$Gson$Types.m15375b(type, C$Gson$Types.m15371e(type));
        return new Adapter(gson, b[0], m15286a(gson, b[0]), b[1], gson.m15443a((TypeToken) TypeToken.get(b[1])), this.f27786a.m15367a(typeToken));
    }

    /* renamed from: a */
    public final TypeAdapter<?> m15286a(Gson gson, Type type) {
        if (type == Boolean.TYPE || type == Boolean.class) {
            return TypeAdapters.f27860f;
        }
        return gson.m15443a((TypeToken) TypeToken.get(type));
    }
}
