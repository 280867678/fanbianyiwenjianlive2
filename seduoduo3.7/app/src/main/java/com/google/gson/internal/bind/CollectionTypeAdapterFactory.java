package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.internal.C$Gson$Types;
import com.google.gson.internal.ConstructorConstructor;
import com.google.gson.internal.ObjectConstructor;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.Collection;

/* loaded from: classes2.dex */
public final class CollectionTypeAdapterFactory implements TypeAdapterFactory {

    /* renamed from: a */
    public final ConstructorConstructor f27769a;

    /* loaded from: classes2.dex */
    private static final class Adapter<E> extends TypeAdapter<Collection<E>> {

        /* renamed from: a */
        public final TypeAdapter<E> f27770a;

        /* renamed from: b */
        public final ObjectConstructor<? extends Collection<E>> f27771b;

        public Adapter(Gson gson, Type type, TypeAdapter<E> typeAdapter, ObjectConstructor<? extends Collection<E>> objectConstructor) {
            this.f27770a = new TypeAdapterRuntimeTypeWrapper(gson, typeAdapter, type);
            this.f27771b = objectConstructor;
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: a */
        public /* bridge */ /* synthetic */ void mo15233a(JsonWriter jsonWriter, Object obj) throws IOException {
            m15298a(jsonWriter, (Collection) ((Collection) obj));
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: a */
        public Collection<E> mo15235a(JsonReader jsonReader) throws IOException {
            if (jsonReader.mo15209aa() == JsonToken.NULL) {
                jsonReader.mo15217X();
                return null;
            }
            Collection<E> a = this.f27771b.mo15310a();
            jsonReader.mo15214a();
            while (jsonReader.mo15191h()) {
                a.add(this.f27770a.mo15235a(jsonReader));
            }
            jsonReader.mo15195f();
            return a;
        }

        /* renamed from: a */
        public void m15298a(JsonWriter jsonWriter, Collection<E> collection) throws IOException {
            if (collection == null) {
                jsonWriter.mo15187S();
                return;
            }
            jsonWriter.mo15173c();
            for (E e : collection) {
                this.f27770a.mo15233a(jsonWriter, e);
            }
            jsonWriter.mo15169e();
        }
    }

    public CollectionTypeAdapterFactory(ConstructorConstructor constructorConstructor) {
        this.f27769a = constructorConstructor;
    }

    @Override // com.google.gson.TypeAdapterFactory
    /* renamed from: a */
    public <T> TypeAdapter<T> mo15242a(Gson gson, TypeToken<T> typeToken) {
        Type type = typeToken.getType();
        Class<? super T> rawType = typeToken.getRawType();
        if (!Collection.class.isAssignableFrom(rawType)) {
            return null;
        }
        Type a = C$Gson$Types.m15385a(type, (Class<?>) rawType);
        return new Adapter(gson, a, gson.m15443a((TypeToken) TypeToken.get(a)), this.f27769a.m15367a(typeToken));
    }
}
