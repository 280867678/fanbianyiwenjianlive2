package com.google.gson.internal.p220a;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.p220a.ReflectiveTypeAdapterFactory;
import com.google.gson.p219a.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.gson.internal.a.m */
/* loaded from: classes.dex */
public final class TypeAdapterRuntimeTypeWrapper<T> extends TypeAdapter<T> {

    /* renamed from: a */
    private final Gson f23421a;

    /* renamed from: b */
    private final TypeAdapter<T> f23422b;

    /* renamed from: c */
    private final Type f23423c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public TypeAdapterRuntimeTypeWrapper(Gson eVar, TypeAdapter<T> sVar, Type type) {
        this.f23421a = eVar;
        this.f23422b = sVar;
        this.f23423c = type;
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: b */
    public T mo9774b(JsonReader aVar) throws IOException {
        return this.f23422b.mo9774b(aVar);
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: a */
    public void mo9776a(JsonWriter cVar, T t) throws IOException {
        TypeAdapter<T> sVar = this.f23422b;
        Type a = m13684a(this.f23423c, t);
        if (a != this.f23423c) {
            sVar = this.f23421a.m13849a((TypeToken) TypeToken.m13867b(a));
            if (sVar instanceof ReflectiveTypeAdapterFactory.C4183a) {
                TypeAdapter<T> sVar2 = this.f23422b;
                if (!(sVar2 instanceof ReflectiveTypeAdapterFactory.C4183a)) {
                    sVar = sVar2;
                }
            }
        }
        sVar.mo9776a(cVar, (JsonWriter) t);
    }

    /* renamed from: a */
    private Type m13684a(Type type, Object obj) {
        return obj != null ? (type == Object.class || (type instanceof TypeVariable) || (type instanceof Class)) ? obj.getClass() : type : type;
    }
}
