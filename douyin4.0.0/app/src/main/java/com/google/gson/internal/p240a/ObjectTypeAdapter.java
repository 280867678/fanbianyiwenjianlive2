package com.google.gson.internal.p240a;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.internal.LinkedTreeMap;
import com.google.gson.p239a.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.util.ArrayList;

/* renamed from: com.google.gson.internal.a.h */
/* loaded from: classes2.dex */
public final class ObjectTypeAdapter extends TypeAdapter<Object> {

    /* renamed from: a */
    public static final TypeAdapterFactory f25410a = new TypeAdapterFactory() { // from class: com.google.gson.internal.a.h.1
        @Override // com.google.gson.TypeAdapterFactory
        /* renamed from: a */
        public <T> TypeAdapter<T> mo16006a(Gson eVar, TypeToken<T> aVar) {
            if (aVar.m16464a() == Object.class) {
                return new ObjectTypeAdapter(eVar);
            }
            return null;
        }
    };

    /* renamed from: b */
    private final Gson f25411b;

    ObjectTypeAdapter(Gson eVar) {
        this.f25411b = eVar;
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: b */
    public Object mo12164b(JsonReader aVar) throws IOException {
        switch (aVar.mo16058f()) {
            case BEGIN_ARRAY:
                ArrayList arrayList = new ArrayList();
                aVar.mo16072a();
                while (aVar.mo16059e()) {
                    arrayList.add(mo12164b(aVar));
                }
                aVar.mo16067b();
                return arrayList;
            case BEGIN_OBJECT:
                LinkedTreeMap linkedTreeMap = new LinkedTreeMap();
                aVar.mo16062c();
                while (aVar.mo16059e()) {
                    linkedTreeMap.put(aVar.mo16057g(), mo12164b(aVar));
                }
                aVar.mo16060d();
                return linkedTreeMap;
            case STRING:
                return aVar.mo16056h();
            case NUMBER:
                return Double.valueOf(aVar.mo16053k());
            case BOOLEAN:
                return Boolean.valueOf(aVar.mo16055i());
            case NULL:
                aVar.mo16054j();
                return null;
            default:
                throw new IllegalStateException();
        }
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: a */
    public void mo12166a(JsonWriter cVar, Object obj) throws IOException {
        if (obj == null) {
            cVar.mo16014f();
            return;
        }
        TypeAdapter a = this.f25411b.m16421a((Class) obj.getClass());
        if (a instanceof ObjectTypeAdapter) {
            cVar.mo16019d();
            cVar.mo16016e();
            return;
        }
        a.mo12166a(cVar, (JsonWriter) obj);
    }
}
