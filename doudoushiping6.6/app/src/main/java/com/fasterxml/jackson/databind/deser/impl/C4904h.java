package com.fasterxml.jackson.databind.deser.impl;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.AbstractC4869d;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.deser.SettableBeanProperty;
import com.fasterxml.jackson.databind.util.C5122t;
import com.fasterxml.jackson.databind.util.NameTransformer;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.fasterxml.jackson.databind.deser.impl.h */
/* loaded from: classes4.dex */
public class C4904h {

    /* renamed from: a */
    protected final List<SettableBeanProperty> f14654a;

    public C4904h() {
        this.f14654a = new ArrayList();
    }

    protected C4904h(List<SettableBeanProperty> list) {
        this.f14654a = list;
    }

    /* renamed from: a */
    public void m53616a(SettableBeanProperty settableBeanProperty) {
        this.f14654a.add(settableBeanProperty);
    }

    /* renamed from: a */
    public C4904h m53615a(NameTransformer nameTransformer) {
        AbstractC4869d<Object> unwrappingDeserializer;
        ArrayList arrayList = new ArrayList(this.f14654a.size());
        for (SettableBeanProperty settableBeanProperty : this.f14654a) {
            SettableBeanProperty withSimpleName = settableBeanProperty.withSimpleName(nameTransformer.transform(settableBeanProperty.getName()));
            AbstractC4869d<Object> valueDeserializer = withSimpleName.getValueDeserializer();
            if (!(valueDeserializer == null || (unwrappingDeserializer = valueDeserializer.unwrappingDeserializer(nameTransformer)) == valueDeserializer)) {
                withSimpleName = withSimpleName.withValueDeserializer(unwrappingDeserializer);
            }
            arrayList.add(withSimpleName);
        }
        return new C4904h(arrayList);
    }

    /* renamed from: a */
    public Object m53617a(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj, C5122t tVar) throws IOException {
        int size = this.f14654a.size();
        for (int i = 0; i < size; i++) {
            JsonParser z = tVar.m52587z();
            z.mo52548n();
            this.f14654a.get(i).deserializeAndSet(z, deserializationContext, obj);
        }
        return obj;
    }
}
