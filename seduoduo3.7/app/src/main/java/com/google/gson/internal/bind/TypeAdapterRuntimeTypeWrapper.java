package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.bind.ReflectiveTypeAdapterFactory;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;

/* loaded from: classes2.dex */
public final class TypeAdapterRuntimeTypeWrapper<T> extends TypeAdapter<T> {

    /* renamed from: a */
    public final Gson f27826a;

    /* renamed from: b */
    public final TypeAdapter<T> f27827b;

    /* renamed from: c */
    public final Type f27828c;

    public TypeAdapterRuntimeTypeWrapper(Gson gson, TypeAdapter<T> typeAdapter, Type type) {
        this.f27826a = gson;
        this.f27827b = typeAdapter;
        this.f27828c = type;
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: a */
    public T mo15235a(JsonReader jsonReader) throws IOException {
        return this.f27827b.mo15235a(jsonReader);
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: a */
    public void mo15233a(JsonWriter jsonWriter, T t) throws IOException {
        TypeAdapter<T> typeAdapter = this.f27827b;
        Type a = m15271a(this.f27828c, t);
        if (a != this.f27828c) {
            typeAdapter = this.f27826a.m15443a((TypeToken) TypeToken.get(a));
            if (typeAdapter instanceof ReflectiveTypeAdapterFactory.Adapter) {
                TypeAdapter<T> typeAdapter2 = this.f27827b;
                if (!(typeAdapter2 instanceof ReflectiveTypeAdapterFactory.Adapter)) {
                    typeAdapter = typeAdapter2;
                }
            }
        }
        typeAdapter.mo15233a(jsonWriter, t);
    }

    /* renamed from: a */
    public final Type m15271a(Type type, Object obj) {
        return obj != null ? (type == Object.class || (type instanceof TypeVariable) || (type instanceof Class)) ? obj.getClass() : type : type;
    }
}
