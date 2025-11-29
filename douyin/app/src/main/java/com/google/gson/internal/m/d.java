package com.google.gson.internal.m;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.e;
import com.google.gson.internal.c;
import com.google.gson.j;
import com.google.gson.q;
import com.google.gson.s;
import com.google.gson.t;
import com.google.gson.u.a;

/* compiled from: JsonAdapterAnnotationTypeAdapterFactory.java */
/* loaded from: classes.dex */
public final class d implements t {
    private final c o0;

    public d(c cVar) {
        this.o0 = cVar;
    }

    @Override // com.google.gson.t
    public <T> s<T> a(e eVar, a<T> aVar) {
        JsonAdapter jsonAdapter = (JsonAdapter) aVar.a().getAnnotation(JsonAdapter.class);
        if (jsonAdapter == null) {
            return null;
        }
        return (s<T>) a(this.o0, eVar, aVar, jsonAdapter);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public s<?> a(c cVar, e eVar, a<?> aVar, JsonAdapter jsonAdapter) {
        s<?> sVar;
        Object a2 = cVar.a(a.b((Class) jsonAdapter.value())).a();
        if (a2 instanceof s) {
            sVar = (s) a2;
        } else if (a2 instanceof t) {
            sVar = ((t) a2).a(eVar, aVar);
        } else {
            boolean z = a2 instanceof q;
            if (z || (a2 instanceof j)) {
                j jVar = null;
                q qVar = z ? (q) a2 : null;
                if (a2 instanceof j) {
                    jVar = (j) a2;
                }
                sVar = new l<>(qVar, jVar, eVar, aVar, null);
            } else {
                throw new IllegalArgumentException("Invalid attempt to bind an instance of " + a2.getClass().getName() + " as a @JsonAdapter for " + aVar.toString() + ". @JsonAdapter value must be a TypeAdapter, TypeAdapterFactory, JsonSerializer or JsonDeserializer.");
            }
        }
        return (sVar == null || !jsonAdapter.nullSafe()) ? sVar : sVar.a();
    }
}
