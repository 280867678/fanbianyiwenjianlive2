package com.fasterxml.jackson.databind.module;

import com.fasterxml.jackson.databind.AbstractC4862b;
import com.fasterxml.jackson.databind.AbstractC4928h;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.deser.AbstractC4886i;
import com.fasterxml.jackson.databind.type.ClassKey;
import java.io.Serializable;
import java.util.HashMap;

/* loaded from: classes4.dex */
public class SimpleKeyDeserializers implements AbstractC4886i, Serializable {
    private static final long serialVersionUID = 1;
    protected HashMap<ClassKey, AbstractC4928h> _classMappings = null;

    public SimpleKeyDeserializers addDeserializer(Class<?> cls, AbstractC4928h hVar) {
        if (this._classMappings == null) {
            this._classMappings = new HashMap<>();
        }
        this._classMappings.put(new ClassKey(cls), hVar);
        return this;
    }

    @Override // com.fasterxml.jackson.databind.deser.AbstractC4886i
    public AbstractC4928h findKeyDeserializer(JavaType javaType, DeserializationConfig deserializationConfig, AbstractC4862b bVar) {
        HashMap<ClassKey, AbstractC4928h> hashMap = this._classMappings;
        if (hashMap == null) {
            return null;
        }
        return hashMap.get(new ClassKey(javaType.getRawClass()));
    }
}
