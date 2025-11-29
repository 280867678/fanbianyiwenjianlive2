package com.google.gson.internal.p220a;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.internal.C$Gson$Types;
import com.google.gson.internal.ConstructorConstructor;
import com.google.gson.internal.ObjectConstructor;
import com.google.gson.p219a.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.Collection;

/* renamed from: com.google.gson.internal.a.b */
/* loaded from: classes.dex */
public final class CollectionTypeAdapterFactory implements TypeAdapterFactory {

    /* renamed from: a */
    private final ConstructorConstructor f23361a;

    public CollectionTypeAdapterFactory(ConstructorConstructor cVar) {
        this.f23361a = cVar;
    }

    @Override // com.google.gson.TypeAdapterFactory
    /* renamed from: a */
    public <T> TypeAdapter<T> mo13421a(Gson eVar, TypeToken<T> aVar) {
        Type b = aVar.m13869b();
        Class<? super T> a = aVar.m13879a();
        if (!Collection.class.isAssignableFrom(a)) {
            return null;
        }
        Type a2 = C$Gson$Types.m13615a(b, (Class<?>) a);
        return new C4175a(eVar, a2, eVar.m13849a((TypeToken) TypeToken.m13867b(a2)), this.f23361a.m13592a(aVar));
    }

    /* compiled from: CollectionTypeAdapterFactory.java */
    /* renamed from: com.google.gson.internal.a.b$a */
    /* loaded from: classes.dex */
    private static final class C4175a<E> extends TypeAdapter<Collection<E>> {

        /* renamed from: a */
        private final TypeAdapter<E> f23362a;

        /* renamed from: b */
        private final ObjectConstructor<? extends Collection<E>> f23363b;

        @Override // com.google.gson.TypeAdapter
        /* renamed from: a */
        public /* bridge */ /* synthetic */ void mo9776a(JsonWriter cVar, Object obj) throws IOException {
            m13719a(cVar, (Collection) ((Collection) obj));
        }

        public C4175a(Gson eVar, Type type, TypeAdapter<E> sVar, ObjectConstructor<? extends Collection<E>> hVar) {
            this.f23362a = new TypeAdapterRuntimeTypeWrapper(eVar, sVar, type);
            this.f23363b = hVar;
        }

        /* renamed from: a */
        public Collection<E> mo9774b(JsonReader aVar) throws IOException {
            if (aVar.mo13473f() == JsonToken.NULL) {
                aVar.mo13469j();
                return null;
            }
            Collection<E> collection = (Collection) this.f23363b.mo13565a();
            aVar.mo13487a();
            while (aVar.mo13474e()) {
                collection.add(this.f23362a.mo9774b(aVar));
            }
            aVar.mo13482b();
            return collection;
        }

        /* renamed from: a */
        public void m13719a(JsonWriter cVar, Collection<E> collection) throws IOException {
            if (collection == null) {
                cVar.mo13429f();
                return;
            }
            cVar.mo13441b();
            for (E e : collection) {
                this.f23362a.mo9776a(cVar, (JsonWriter) e);
            }
            cVar.mo13437c();
        }
    }
}
