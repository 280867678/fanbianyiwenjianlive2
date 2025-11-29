package com.google.gson.internal.p220a;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.internal.LinkedTreeMap;
import com.google.gson.p219a.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.util.ArrayList;

/* renamed from: com.google.gson.internal.a.h */
/* loaded from: classes.dex */
public final class ObjectTypeAdapter extends TypeAdapter<Object> {

    /* renamed from: a */
    public static final TypeAdapterFactory f23384a = new TypeAdapterFactory() { // from class: com.google.gson.internal.a.h.1
        @Override // com.google.gson.TypeAdapterFactory
        /* renamed from: a */
        public <T> TypeAdapter<T> mo13421a(Gson eVar, TypeToken<T> aVar) {
            if (aVar.m13879a() == Object.class) {
                return new ObjectTypeAdapter(eVar);
            }
            return null;
        }
    };

    /* renamed from: b */
    private final Gson f23385b;

    ObjectTypeAdapter(Gson eVar) {
        this.f23385b = eVar;
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: b */
    public Object mo9774b(JsonReader aVar) throws IOException {
        switch (aVar.mo13473f()) {
            case BEGIN_ARRAY:
                ArrayList arrayList = new ArrayList();
                aVar.mo13487a();
                while (aVar.mo13474e()) {
                    arrayList.add(mo9774b(aVar));
                }
                aVar.mo13482b();
                return arrayList;
            case BEGIN_OBJECT:
                LinkedTreeMap linkedTreeMap = new LinkedTreeMap();
                aVar.mo13477c();
                while (aVar.mo13474e()) {
                    linkedTreeMap.put(aVar.mo13472g(), mo9774b(aVar));
                }
                aVar.mo13475d();
                return linkedTreeMap;
            case STRING:
                return aVar.mo13471h();
            case NUMBER:
                return Double.valueOf(aVar.mo13468k());
            case BOOLEAN:
                return Boolean.valueOf(aVar.mo13470i());
            case NULL:
                aVar.mo13469j();
                return null;
            default:
                throw new IllegalStateException();
        }
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: a */
    public void mo9776a(JsonWriter cVar, Object obj) throws IOException {
        if (obj == null) {
            cVar.mo13429f();
            return;
        }
        TypeAdapter a = this.f23385b.m13836a((Class) obj.getClass());
        if (a instanceof ObjectTypeAdapter) {
            cVar.mo13434d();
            cVar.mo13431e();
            return;
        }
        a.mo9776a(cVar, (JsonWriter) obj);
    }
}
