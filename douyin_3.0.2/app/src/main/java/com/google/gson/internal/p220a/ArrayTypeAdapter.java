package com.google.gson.internal.p220a;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.internal.C$Gson$Types;
import com.google.gson.p219a.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.ArrayList;

/* renamed from: com.google.gson.internal.a.a */
/* loaded from: classes.dex */
public final class ArrayTypeAdapter<E> extends TypeAdapter<Object> {

    /* renamed from: a */
    public static final TypeAdapterFactory f23356a = new TypeAdapterFactory() { // from class: com.google.gson.internal.a.a.1
        @Override // com.google.gson.TypeAdapterFactory
        /* renamed from: a */
        public <T> TypeAdapter<T> mo13421a(Gson eVar, TypeToken<T> aVar) {
            Type b = aVar.m13869b();
            if (!(b instanceof GenericArrayType) && (!(b instanceof Class) || !((Class) b).isArray())) {
                return null;
            }
            Type g = C$Gson$Types.m13599g(b);
            return new ArrayTypeAdapter(eVar, eVar.m13849a((TypeToken) TypeToken.m13867b(g)), C$Gson$Types.m13601e(g));
        }
    };

    /* renamed from: b */
    private final Class<E> f23357b;

    /* renamed from: c */
    private final TypeAdapter<E> f23358c;

    public ArrayTypeAdapter(Gson eVar, TypeAdapter<E> sVar, Class<E> cls) {
        this.f23358c = new TypeAdapterRuntimeTypeWrapper(eVar, sVar, cls);
        this.f23357b = cls;
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: b */
    public Object mo9774b(JsonReader aVar) throws IOException {
        if (aVar.mo13473f() == JsonToken.NULL) {
            aVar.mo13469j();
            return null;
        }
        ArrayList arrayList = new ArrayList();
        aVar.mo13487a();
        while (aVar.mo13474e()) {
            arrayList.add(this.f23358c.mo9774b(aVar));
        }
        aVar.mo13482b();
        int size = arrayList.size();
        Object newInstance = Array.newInstance((Class<?>) this.f23357b, size);
        for (int i = 0; i < size; i++) {
            Array.set(newInstance, i, arrayList.get(i));
        }
        return newInstance;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.gson.TypeAdapter
    /* renamed from: a */
    public void mo9776a(JsonWriter cVar, Object obj) throws IOException {
        if (obj == null) {
            cVar.mo13429f();
            return;
        }
        cVar.mo13441b();
        int length = Array.getLength(obj);
        for (int i = 0; i < length; i++) {
            this.f23358c.mo9776a(cVar, (JsonWriter) Array.get(obj, i));
        }
        cVar.mo13437c();
    }
}
