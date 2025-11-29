package com.fasterxml.jackson.databind.module;

import com.fasterxml.jackson.databind.AbstractC4862b;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.deser.AbstractC4908m;
import com.fasterxml.jackson.databind.deser.AbstractC4911n;
import com.fasterxml.jackson.databind.type.ClassKey;
import java.io.Serializable;
import java.util.HashMap;

/* loaded from: classes4.dex */
public class SimpleValueInstantiators extends AbstractC4911n.C4912a implements Serializable {
    private static final long serialVersionUID = -8929386427526115130L;
    protected HashMap<ClassKey, AbstractC4908m> _classMappings = new HashMap<>();

    public SimpleValueInstantiators addValueInstantiator(Class<?> cls, AbstractC4908m mVar) {
        this._classMappings.put(new ClassKey(cls), mVar);
        return this;
    }

    @Override // com.fasterxml.jackson.databind.deser.AbstractC4911n.C4912a, com.fasterxml.jackson.databind.deser.AbstractC4911n
    public AbstractC4908m findValueInstantiator(DeserializationConfig deserializationConfig, AbstractC4862b bVar, AbstractC4908m mVar) {
        AbstractC4908m mVar2 = this._classMappings.get(new ClassKey(bVar.m53817b()));
        return mVar2 == null ? mVar : mVar2;
    }
}
