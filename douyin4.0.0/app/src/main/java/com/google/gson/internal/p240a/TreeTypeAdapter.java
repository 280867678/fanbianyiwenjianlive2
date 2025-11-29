package com.google.gson.internal.p240a;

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
import com.google.gson.p239a.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.lang.reflect.Type;

/* renamed from: com.google.gson.internal.a.l */
/* loaded from: classes2.dex */
public final class TreeTypeAdapter<T> extends TypeAdapter<T> {

    /* renamed from: a */
    final Gson f25434a;

    /* renamed from: b */
    private final JsonSerializer<T> f25435b;

    /* renamed from: c */
    private final JsonDeserializer<T> f25436c;

    /* renamed from: d */
    private final TypeToken<T> f25437d;

    /* renamed from: e */
    private final TypeAdapterFactory f25438e;

    /* renamed from: f */
    private final TreeTypeAdapter<T>.C4551a f25439f = new C4551a();

    /* renamed from: g */
    private TypeAdapter<T> f25440g;

    public TreeTypeAdapter(JsonSerializer<T> qVar, JsonDeserializer<T> jVar, Gson eVar, TypeToken<T> aVar, TypeAdapterFactory tVar) {
        this.f25435b = qVar;
        this.f25436c = jVar;
        this.f25434a = eVar;
        this.f25437d = aVar;
        this.f25438e = tVar;
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: b */
    public T mo12164b(JsonReader aVar) throws IOException {
        if (this.f25436c == null) {
            return m16272b().mo12164b(aVar);
        }
        JsonElement a = Streams.m16138a(aVar);
        if (a.m16129s()) {
            return null;
        }
        return this.f25436c.m16133a(a, this.f25437d.m16454b(), this.f25439f);
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: a */
    public void mo12166a(JsonWriter cVar, T t) throws IOException {
        JsonSerializer<T> qVar = this.f25435b;
        if (qVar == null) {
            m16272b().mo12166a(cVar, (JsonWriter) t);
        } else if (t == null) {
            cVar.mo16014f();
        } else {
            Streams.m16139a(qVar.m16081a(t, this.f25437d.m16454b(), this.f25439f), cVar);
        }
    }

    /* renamed from: b */
    private TypeAdapter<T> m16272b() {
        TypeAdapter<T> sVar = this.f25440g;
        if (sVar != null) {
            return sVar;
        }
        TypeAdapter<T> a = this.f25434a.m16426a(this.f25438e, this.f25437d);
        this.f25440g = a;
        return a;
    }

    /* renamed from: a */
    public static TypeAdapterFactory m16274a(TypeToken<?> aVar, Object obj) {
        return new C4552b(obj, aVar, false, null);
    }

    /* renamed from: b */
    public static TypeAdapterFactory m16271b(TypeToken<?> aVar, Object obj) {
        return new C4552b(obj, aVar, aVar.m16454b() == aVar.m16464a(), null);
    }

    /* renamed from: a */
    public static TypeAdapterFactory m16273a(Class<?> cls, Object obj) {
        return new C4552b(obj, null, false, cls);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: TreeTypeAdapter.java */
    /* renamed from: com.google.gson.internal.a.l$b */
    /* loaded from: classes2.dex */
    public static final class C4552b implements TypeAdapterFactory {

        /* renamed from: a */
        private final TypeToken<?> f25442a;

        /* renamed from: b */
        private final boolean f25443b;

        /* renamed from: c */
        private final Class<?> f25444c;

        /* renamed from: d */
        private final JsonSerializer<?> f25445d;

        /* renamed from: e */
        private final JsonDeserializer<?> f25446e;

        C4552b(Object obj, TypeToken<?> aVar, boolean z, Class<?> cls) {
            JsonDeserializer<?> jVar = null;
            this.f25445d = obj instanceof JsonSerializer ? (JsonSerializer) obj : null;
            this.f25446e = obj instanceof JsonDeserializer ? (JsonDeserializer) obj : jVar;
            C$Gson$Preconditions.m16314a((this.f25445d == null && this.f25446e == null) ? false : true);
            this.f25442a = aVar;
            this.f25443b = z;
            this.f25444c = cls;
        }

        @Override // com.google.gson.TypeAdapterFactory
        /* renamed from: a */
        public <T> TypeAdapter<T> mo16006a(Gson eVar, TypeToken<T> aVar) {
            boolean z;
            TypeToken<?> aVar2 = this.f25442a;
            if (aVar2 != null) {
                z = aVar2.equals(aVar) || (this.f25443b && this.f25442a.m16454b() == aVar.m16464a());
            } else {
                z = this.f25444c.isAssignableFrom(aVar.m16464a());
            }
            if (z) {
                return new TreeTypeAdapter(this.f25445d, this.f25446e, eVar, aVar, this);
            }
            return null;
        }
    }

    /* compiled from: TreeTypeAdapter.java */
    /* renamed from: com.google.gson.internal.a.l$a */
    /* loaded from: classes2.dex */
    private final class C4551a implements JsonDeserializationContext, JsonSerializationContext {
        private C4551a() {
        }

        @Override // com.google.gson.JsonSerializationContext
        /* renamed from: a */
        public JsonElement mo16083a(Object obj) {
            return TreeTypeAdapter.this.f25434a.m16420a(obj);
        }

        @Override // com.google.gson.JsonSerializationContext
        /* renamed from: a */
        public JsonElement mo16082a(Object obj, Type type) {
            return TreeTypeAdapter.this.f25434a.m16417a(obj, type);
        }

        @Override // com.google.gson.JsonDeserializationContext
        /* renamed from: a */
        public <R> R mo16270a(JsonElement kVar, Type type) throws JsonParseException {
            return (R) TreeTypeAdapter.this.f25434a.m16429a(kVar, type);
        }
    }
}
