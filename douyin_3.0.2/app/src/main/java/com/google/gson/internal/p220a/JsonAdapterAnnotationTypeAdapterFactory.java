package com.google.gson.internal.p220a;

import com.google.gson.Gson;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonSerializer;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.internal.ConstructorConstructor;
import com.google.gson.p219a.TypeToken;

/* renamed from: com.google.gson.internal.a.d */
/* loaded from: classes.dex */
public final class JsonAdapterAnnotationTypeAdapterFactory implements TypeAdapterFactory {

    /* renamed from: a */
    private final ConstructorConstructor f23366a;

    public JsonAdapterAnnotationTypeAdapterFactory(ConstructorConstructor cVar) {
        this.f23366a = cVar;
    }

    @Override // com.google.gson.TypeAdapterFactory
    /* renamed from: a */
    public <T> TypeAdapter<T> mo13421a(Gson eVar, TypeToken<T> aVar) {
        JsonAdapter jsonAdapter = (JsonAdapter) aVar.m13879a().getAnnotation(JsonAdapter.class);
        if (jsonAdapter == null) {
            return null;
        }
        return (TypeAdapter<T>) m13715a(this.f23366a, eVar, aVar, jsonAdapter);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public TypeAdapter<?> m13715a(ConstructorConstructor cVar, Gson eVar, TypeToken<?> aVar, JsonAdapter jsonAdapter) {
        TypeAdapter<?> sVar;
        Object a = cVar.m13592a(TypeToken.m13866c((Class) jsonAdapter.value())).mo13565a();
        if (a instanceof TypeAdapter) {
            sVar = (TypeAdapter) a;
        } else if (a instanceof TypeAdapterFactory) {
            sVar = ((TypeAdapterFactory) a).mo13421a(eVar, aVar);
        } else {
            boolean z = a instanceof JsonSerializer;
            if (z || (a instanceof JsonDeserializer)) {
                JsonDeserializer jVar = null;
                JsonSerializer qVar = z ? (JsonSerializer) a : null;
                if (a instanceof JsonDeserializer) {
                    jVar = (JsonDeserializer) a;
                }
                sVar = new TreeTypeAdapter<>(qVar, jVar, eVar, aVar, null);
            } else {
                throw new IllegalArgumentException("Invalid attempt to bind an instance of " + a.getClass().getName() + " as a @JsonAdapter for " + aVar.toString() + ". @JsonAdapter value must be a TypeAdapter, TypeAdapterFactory, JsonSerializer or JsonDeserializer.");
            }
        }
        return (sVar == null || !jsonAdapter.nullSafe()) ? sVar : sVar.m13494a();
    }
}
