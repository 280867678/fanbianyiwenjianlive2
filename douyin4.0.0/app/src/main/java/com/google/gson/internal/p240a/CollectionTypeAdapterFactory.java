package com.google.gson.internal.p240a;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.internal.C$Gson$Types;
import com.google.gson.internal.ConstructorConstructor;
import com.google.gson.internal.ObjectConstructor;
import com.google.gson.p239a.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.Collection;

/* renamed from: com.google.gson.internal.a.b */
/* loaded from: classes2.dex */
public final class CollectionTypeAdapterFactory implements TypeAdapterFactory {

    /* renamed from: a */
    private final ConstructorConstructor f25387a;

    public CollectionTypeAdapterFactory(ConstructorConstructor cVar) {
        this.f25387a = cVar;
    }

    @Override // com.google.gson.TypeAdapterFactory
    /* renamed from: a */
    public <T> TypeAdapter<T> mo16006a(Gson eVar, TypeToken<T> aVar) {
        Type b = aVar.m16454b();
        Class<? super T> a = aVar.m16464a();
        if (!Collection.class.isAssignableFrom(a)) {
            return null;
        }
        Type a2 = C$Gson$Types.m16200a(b, (Class<?>) a);
        return new C4538a(eVar, a2, eVar.m16434a((TypeToken) TypeToken.m16452b(a2)), this.f25387a.m16177a(aVar));
    }

    /* compiled from: CollectionTypeAdapterFactory.java */
    /* renamed from: com.google.gson.internal.a.b$a */
    /* loaded from: classes2.dex */
    private static final class C4538a<E> extends TypeAdapter<Collection<E>> {

        /* renamed from: a */
        private final TypeAdapter<E> f25388a;

        /* renamed from: b */
        private final ObjectConstructor<? extends Collection<E>> f25389b;

        @Override // com.google.gson.TypeAdapter
        /* renamed from: a */
        public /* bridge */ /* synthetic */ void mo12166a(JsonWriter cVar, Object obj) throws IOException {
            m16304a(cVar, (Collection) ((Collection) obj));
        }

        public C4538a(Gson eVar, Type type, TypeAdapter<E> sVar, ObjectConstructor<? extends Collection<E>> hVar) {
            this.f25388a = new TypeAdapterRuntimeTypeWrapper(eVar, sVar, type);
            this.f25389b = hVar;
        }

        /* renamed from: a */
        public Collection<E> mo12164b(JsonReader aVar) throws IOException {
            if (aVar.mo16058f() == JsonToken.NULL) {
                aVar.mo16054j();
                return null;
            }
            Collection<E> collection = (Collection) this.f25389b.mo16150a();
            aVar.mo16072a();
            while (aVar.mo16059e()) {
                collection.add(this.f25388a.mo12164b(aVar));
            }
            aVar.mo16067b();
            return collection;
        }

        /* renamed from: a */
        public void m16304a(JsonWriter cVar, Collection<E> collection) throws IOException {
            if (collection == null) {
                cVar.mo16014f();
                return;
            }
            cVar.mo16026b();
            for (E e : collection) {
                this.f25388a.mo12166a(cVar, (JsonWriter) e);
            }
            cVar.mo16022c();
        }
    }
}
