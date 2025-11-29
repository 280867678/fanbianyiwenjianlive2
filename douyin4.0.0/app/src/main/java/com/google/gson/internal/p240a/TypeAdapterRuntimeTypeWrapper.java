package com.google.gson.internal.p240a;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.p240a.ReflectiveTypeAdapterFactory;
import com.google.gson.p239a.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.gson.internal.a.m */
/* loaded from: classes2.dex */
public final class TypeAdapterRuntimeTypeWrapper<T> extends TypeAdapter<T> {

    /* renamed from: a */
    private final Gson f25447a;

    /* renamed from: b */
    private final TypeAdapter<T> f25448b;

    /* renamed from: c */
    private final Type f25449c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public TypeAdapterRuntimeTypeWrapper(Gson eVar, TypeAdapter<T> sVar, Type type) {
        this.f25447a = eVar;
        this.f25448b = sVar;
        this.f25449c = type;
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: b */
    public T mo12164b(JsonReader aVar) throws IOException {
        return this.f25448b.mo12164b(aVar);
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: a */
    public void mo12166a(JsonWriter cVar, T t) throws IOException {
        TypeAdapter<T> sVar = this.f25448b;
        Type a = m16269a(this.f25449c, t);
        if (a != this.f25449c) {
            sVar = this.f25447a.m16434a((TypeToken) TypeToken.m16452b(a));
            if (sVar instanceof ReflectiveTypeAdapterFactory.C4546a) {
                TypeAdapter<T> sVar2 = this.f25448b;
                if (!(sVar2 instanceof ReflectiveTypeAdapterFactory.C4546a)) {
                    sVar = sVar2;
                }
            }
        }
        sVar.mo12166a(cVar, (JsonWriter) t);
    }

    /* renamed from: a */
    private Type m16269a(Type type, Object obj) {
        return obj != null ? (type == Object.class || (type instanceof TypeVariable) || (type instanceof Class)) ? obj.getClass() : type : type;
    }
}
