package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.internal.C$Gson$Preconditions;
import com.google.gson.internal.Streams;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;

/* loaded from: classes2.dex */
public final class TreeTypeAdapter<T> extends TypeAdapter<T> {

    /* renamed from: a */
    public final JsonSerializer<T> f27814a;

    /* renamed from: b */
    public final JsonDeserializer<T> f27815b;

    /* renamed from: c */
    public final Gson f27816c;

    /* renamed from: d */
    public final TypeToken<T> f27817d;

    /* renamed from: e */
    public final TypeAdapterFactory f27818e;

    /* renamed from: f */
    public final TreeTypeAdapter<T>.GsonContextImpl f27819f = new GsonContextImpl();

    /* renamed from: g */
    public TypeAdapter<T> f27820g;

    /* loaded from: classes2.dex */
    private final class GsonContextImpl implements JsonSerializationContext, JsonDeserializationContext {
        public GsonContextImpl() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static final class SingleTypeFactory implements TypeAdapterFactory {

        /* renamed from: a */
        public final TypeToken<?> f27821a;

        /* renamed from: b */
        public final boolean f27822b;

        /* renamed from: c */
        public final Class<?> f27823c;

        /* renamed from: d */
        public final JsonSerializer<?> f27824d;

        /* renamed from: e */
        public final JsonDeserializer<?> f27825e;

        public SingleTypeFactory(Object obj, TypeToken<?> typeToken, boolean z, Class<?> cls) {
            JsonDeserializer<?> jsonDeserializer = null;
            this.f27824d = obj instanceof JsonSerializer ? (JsonSerializer) obj : null;
            this.f27825e = obj instanceof JsonDeserializer ? (JsonDeserializer) obj : jsonDeserializer;
            C$Gson$Preconditions.m15389a((this.f27824d == null && this.f27825e == null) ? false : true);
            this.f27821a = typeToken;
            this.f27822b = z;
            this.f27823c = cls;
        }

        @Override // com.google.gson.TypeAdapterFactory
        /* renamed from: a */
        public <T> TypeAdapter<T> mo15242a(Gson gson, TypeToken<T> typeToken) {
            boolean z;
            TypeToken<?> typeToken2 = this.f27821a;
            if (typeToken2 != null) {
                z = typeToken2.equals(typeToken) || (this.f27822b && this.f27821a.getType() == typeToken.getRawType());
            } else {
                z = this.f27823c.isAssignableFrom(typeToken.getRawType());
            }
            if (z) {
                return new TreeTypeAdapter(this.f27824d, this.f27825e, gson, typeToken, this);
            }
            return null;
        }
    }

    public TreeTypeAdapter(JsonSerializer<T> jsonSerializer, JsonDeserializer<T> jsonDeserializer, Gson gson, TypeToken<T> typeToken, TypeAdapterFactory typeAdapterFactory) {
        this.f27814a = jsonSerializer;
        this.f27815b = jsonDeserializer;
        this.f27816c = gson;
        this.f27817d = typeToken;
        this.f27818e = typeAdapterFactory;
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: a */
    public T mo15235a(JsonReader jsonReader) throws IOException {
        if (this.f27815b == null) {
            return m15272b().mo15235a(jsonReader);
        }
        JsonElement a = Streams.m15303a(jsonReader);
        if (a.m15409j()) {
            return null;
        }
        return this.f27815b.mo14845a(a, this.f27817d.getType(), this.f27819f);
    }

    /* renamed from: b */
    public final TypeAdapter<T> m15272b() {
        TypeAdapter<T> typeAdapter = this.f27820g;
        if (typeAdapter != null) {
            return typeAdapter;
        }
        TypeAdapter<T> a = this.f27816c.m15444a(this.f27818e, this.f27817d);
        this.f27820g = a;
        return a;
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: a */
    public void mo15233a(JsonWriter jsonWriter, T t) throws IOException {
        JsonSerializer<T> jsonSerializer = this.f27814a;
        if (jsonSerializer == null) {
            m15272b().mo15233a(jsonWriter, t);
        } else if (t == null) {
            jsonWriter.mo15187S();
        } else {
            Streams.m15304a(jsonSerializer.m15393a(t, this.f27817d.getType(), this.f27819f), jsonWriter);
        }
    }

    /* renamed from: a */
    public static TypeAdapterFactory m15273a(TypeToken<?> typeToken, Object obj) {
        return new SingleTypeFactory(obj, typeToken, typeToken.getType() == typeToken.getRawType(), null);
    }
}
