package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.internal.C$Gson$Types;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class ArrayTypeAdapter<E> extends TypeAdapter<Object> {

    /* renamed from: a */
    public static final TypeAdapterFactory f27766a = new TypeAdapterFactory() { // from class: com.google.gson.internal.bind.ArrayTypeAdapter.1
        @Override // com.google.gson.TypeAdapterFactory
        /* renamed from: a */
        public <T> TypeAdapter<T> mo15242a(Gson gson, TypeToken<T> typeToken) {
            Type type = typeToken.getType();
            if (!(type instanceof GenericArrayType) && (!(type instanceof Class) || !((Class) type).isArray())) {
                return null;
            }
            Type d = C$Gson$Types.m15372d(type);
            return new ArrayTypeAdapter(gson, gson.m15443a((TypeToken) TypeToken.get(d)), C$Gson$Types.m15371e(d));
        }
    };

    /* renamed from: b */
    public final Class<E> f27767b;

    /* renamed from: c */
    public final TypeAdapter<E> f27768c;

    public ArrayTypeAdapter(Gson gson, TypeAdapter<E> typeAdapter, Class<E> cls) {
        this.f27768c = new TypeAdapterRuntimeTypeWrapper(gson, typeAdapter, cls);
        this.f27767b = cls;
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: a */
    public Object mo15235a(JsonReader jsonReader) throws IOException {
        if (jsonReader.mo15209aa() == JsonToken.NULL) {
            jsonReader.mo15217X();
            return null;
        }
        ArrayList arrayList = new ArrayList();
        jsonReader.mo15214a();
        while (jsonReader.mo15191h()) {
            arrayList.add(this.f27768c.mo15235a(jsonReader));
        }
        jsonReader.mo15195f();
        int size = arrayList.size();
        Object newInstance = Array.newInstance((Class<?>) this.f27767b, size);
        for (int i = 0; i < size; i++) {
            Array.set(newInstance, i, arrayList.get(i));
        }
        return newInstance;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.gson.TypeAdapter
    /* renamed from: a */
    public void mo15233a(JsonWriter jsonWriter, Object obj) throws IOException {
        if (obj == null) {
            jsonWriter.mo15187S();
            return;
        }
        jsonWriter.mo15173c();
        int length = Array.getLength(obj);
        for (int i = 0; i < length; i++) {
            this.f27768c.mo15233a(jsonWriter, Array.get(obj, i));
        }
        jsonWriter.mo15169e();
    }
}
