package com.google.gson.internal.p220a;

import com.google.gson.Gson;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.internal.C$Gson$Preconditions;
import com.google.gson.internal.Streams;
import com.google.gson.p219a.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.lang.reflect.Type;

/* renamed from: com.google.gson.internal.a.l */
/* loaded from: classes.dex */
public final class TreeTypeAdapter<T> extends TypeAdapter<T> {

    /* renamed from: a */
    final Gson f23408a;

    /* renamed from: b */
    private final JsonSerializer<T> f23409b;

    /* renamed from: c */
    private final JsonDeserializer<T> f23410c;

    /* renamed from: d */
    private final TypeToken<T> f23411d;

    /* renamed from: e */
    private final TypeAdapterFactory f23412e;

    /* renamed from: f */
    private final TreeTypeAdapter<T>.C4188a f23413f = new C4188a();

    /* renamed from: g */
    private TypeAdapter<T> f23414g;

    public TreeTypeAdapter(JsonSerializer<T> qVar, JsonDeserializer<T> jVar, Gson eVar, TypeToken<T> aVar, TypeAdapterFactory tVar) {
        this.f23409b = qVar;
        this.f23410c = jVar;
        this.f23408a = eVar;
        this.f23411d = aVar;
        this.f23412e = tVar;
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: b */
    public T mo9774b(JsonReader aVar) throws IOException {
        if (this.f23410c == null) {
            return m13687b().mo9774b(aVar);
        }
        JsonElement a = Streams.m13553a(aVar);
        if (a.m13544s()) {
            return null;
        }
        return this.f23410c.m13548a(a, this.f23411d.m13869b(), this.f23413f);
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: a */
    public void mo9776a(JsonWriter cVar, T t) throws IOException {
        JsonSerializer<T> qVar = this.f23409b;
        if (qVar == null) {
            m13687b().mo9776a(cVar, (JsonWriter) t);
        } else if (t == null) {
            cVar.mo13429f();
        } else {
            Streams.m13554a(qVar.m13496a(t, this.f23411d.m13869b(), this.f23413f), cVar);
        }
    }

    /* renamed from: b */
    private TypeAdapter<T> m13687b() {
        TypeAdapter<T> sVar = this.f23414g;
        if (sVar != null) {
            return sVar;
        }
        TypeAdapter<T> a = this.f23408a.m13841a(this.f23412e, this.f23411d);
        this.f23414g = a;
        return a;
    }

    /* renamed from: a */
    public static TypeAdapterFactory m13689a(TypeToken<?> aVar, Object obj) {
        return new C4189b(obj, aVar, false, null);
    }

    /* renamed from: b */
    public static TypeAdapterFactory m13686b(TypeToken<?> aVar, Object obj) {
        return new C4189b(obj, aVar, aVar.m13869b() == aVar.m13879a(), null);
    }

    /* renamed from: a */
    public static TypeAdapterFactory m13688a(Class<?> cls, Object obj) {
        return new C4189b(obj, null, false, cls);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: TreeTypeAdapter.java */
    /* renamed from: com.google.gson.internal.a.l$b */
    /* loaded from: classes.dex */
    public static final class C4189b implements TypeAdapterFactory {

        /* renamed from: a */
        private final TypeToken<?> f23416a;

        /* renamed from: b */
        private final boolean f23417b;

        /* renamed from: c */
        private final Class<?> f23418c;

        /* renamed from: d */
        private final JsonSerializer<?> f23419d;

        /* renamed from: e */
        private final JsonDeserializer<?> f23420e;

        C4189b(Object obj, TypeToken<?> aVar, boolean z, Class<?> cls) {
            JsonDeserializer<?> jVar = null;
            this.f23419d = obj instanceof JsonSerializer ? (JsonSerializer) obj : null;
            this.f23420e = obj instanceof JsonDeserializer ? (JsonDeserializer) obj : jVar;
            C$Gson$Preconditions.m13729a((this.f23419d == null && this.f23420e == null) ? false : true);
            this.f23416a = aVar;
            this.f23417b = z;
            this.f23418c = cls;
        }

        @Override // com.google.gson.TypeAdapterFactory
        /* renamed from: a */
        public <T> TypeAdapter<T> mo13421a(Gson eVar, TypeToken<T> aVar) {
            boolean z;
            TypeToken<?> aVar2 = this.f23416a;
            if (aVar2 != null) {
                z = aVar2.equals(aVar) || (this.f23417b && this.f23416a.m13869b() == aVar.m13879a());
            } else {
                z = this.f23418c.isAssignableFrom(aVar.m13879a());
            }
            if (z) {
                return new TreeTypeAdapter(this.f23419d, this.f23420e, eVar, aVar, this);
            }
            return null;
        }
    }

    /* compiled from: TreeTypeAdapter.java */
    /* renamed from: com.google.gson.internal.a.l$a */
    /* loaded from: classes.dex */
    private final class C4188a implements JsonDeserializationContext, JsonSerializationContext {
        private C4188a() {
        }

        @Override // com.google.gson.JsonSerializationContext
        /* renamed from: a */
        public JsonElement mo13498a(Object obj) {
            return TreeTypeAdapter.this.f23408a.m13835a(obj);
        }

        @Override // com.google.gson.JsonSerializationContext
        /* renamed from: a */
        public JsonElement mo13497a(Object obj, Type type) {
            return TreeTypeAdapter.this.f23408a.m13832a(obj, type);
        }

        @Override // com.google.gson.JsonDeserializationContext
        /* renamed from: a */
        public <R> R mo13685a(JsonElement kVar, Type type) throws JsonParseException {
            return (R) TreeTypeAdapter.this.f23408a.m13844a(kVar, type);
        }
    }
}
