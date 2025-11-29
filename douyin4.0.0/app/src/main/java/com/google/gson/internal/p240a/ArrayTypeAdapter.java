package com.google.gson.internal.p240a;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.internal.C$Gson$Types;
import com.google.gson.p239a.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.ArrayList;

/* renamed from: com.google.gson.internal.a.a */
/* loaded from: classes2.dex */
public final class ArrayTypeAdapter<E> extends TypeAdapter<Object> {

    /* renamed from: a */
    public static final TypeAdapterFactory f25382a = new TypeAdapterFactory() { // from class: com.google.gson.internal.a.a.1
        @Override // com.google.gson.TypeAdapterFactory
        /* renamed from: a */
        public <T> TypeAdapter<T> mo16006a(Gson eVar, TypeToken<T> aVar) {
            Type b = aVar.m16454b();
            if (!(b instanceof GenericArrayType) && (!(b instanceof Class) || !((Class) b).isArray())) {
                return null;
            }
            Type g = C$Gson$Types.m16184g(b);
            return new ArrayTypeAdapter(eVar, eVar.m16434a((TypeToken) TypeToken.m16452b(g)), C$Gson$Types.m16186e(g));
        }
    };

    /* renamed from: b */
    private final Class<E> f25383b;

    /* renamed from: c */
    private final TypeAdapter<E> f25384c;

    public ArrayTypeAdapter(Gson eVar, TypeAdapter<E> sVar, Class<E> cls) {
        this.f25384c = new TypeAdapterRuntimeTypeWrapper(eVar, sVar, cls);
        this.f25383b = cls;
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: b */
    public Object mo12164b(JsonReader aVar) throws IOException {
        if (aVar.mo16058f() == JsonToken.NULL) {
            aVar.mo16054j();
            return null;
        }
        ArrayList arrayList = new ArrayList();
        aVar.mo16072a();
        while (aVar.mo16059e()) {
            arrayList.add(this.f25384c.mo12164b(aVar));
        }
        aVar.mo16067b();
        int size = arrayList.size();
        Object newInstance = Array.newInstance((Class<?>) this.f25383b, size);
        for (int i = 0; i < size; i++) {
            Array.set(newInstance, i, arrayList.get(i));
        }
        return newInstance;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.gson.TypeAdapter
    /* renamed from: a */
    public void mo12166a(JsonWriter cVar, Object obj) throws IOException {
        if (obj == null) {
            cVar.mo16014f();
            return;
        }
        cVar.mo16026b();
        int length = Array.getLength(obj);
        for (int i = 0; i < length; i++) {
            this.f25384c.mo12166a(cVar, (JsonWriter) Array.get(obj, i));
        }
        cVar.mo16022c();
    }
}
