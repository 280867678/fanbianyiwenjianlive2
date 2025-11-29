package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.AbstractC4920e;
import com.fasterxml.jackson.databind.AbstractC4926g;
import com.fasterxml.jackson.databind.AbstractC5020l;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.jsonFormatVisitors.AbstractC4981d;
import com.fasterxml.jackson.databind.jsonFormatVisitors.AbstractC4983f;
import com.fasterxml.jackson.databind.jsontype.AbstractC5004e;
import com.fasterxml.jackson.databind.p169a.AbstractC4849c;
import com.fasterxml.jackson.databind.ser.AbstractC5052e;
import com.fasterxml.jackson.databind.ser.AbstractC5057i;
import com.fasterxml.jackson.databind.util.AbstractC5109i;
import com.fasterxml.jackson.databind.util.C5105g;
import java.io.IOException;
import java.lang.reflect.Type;

/* loaded from: classes3.dex */
public class StdDelegatingSerializer extends StdSerializer<Object> implements AbstractC4849c, AbstractC4981d, AbstractC5052e, AbstractC5057i {
    protected final AbstractC5109i<Object, ?> _converter;
    protected final AbstractC4926g<Object> _delegateSerializer;
    protected final JavaType _delegateType;

    public StdDelegatingSerializer(AbstractC5109i<?, ?> iVar) {
        super(Object.class);
        this._converter = iVar;
        this._delegateType = null;
        this._delegateSerializer = null;
    }

    public <T> StdDelegatingSerializer(Class<T> cls, AbstractC5109i<T, ?> iVar) {
        super(cls, false);
        this._converter = iVar;
        this._delegateType = null;
        this._delegateSerializer = null;
    }

    public StdDelegatingSerializer(AbstractC5109i<Object, ?> iVar, JavaType javaType, AbstractC4926g<?> gVar) {
        super(javaType);
        this._converter = iVar;
        this._delegateType = javaType;
        this._delegateSerializer = gVar;
    }

    protected StdDelegatingSerializer withDelegate(AbstractC5109i<Object, ?> iVar, JavaType javaType, AbstractC4926g<?> gVar) {
        C5105g.m52799a(StdDelegatingSerializer.class, this, "withDelegate");
        return new StdDelegatingSerializer(iVar, javaType, gVar);
    }

    @Override // com.fasterxml.jackson.databind.ser.AbstractC5057i
    public void resolve(AbstractC5020l lVar) throws JsonMappingException {
        AbstractC4926g<Object> gVar = this._delegateSerializer;
        if (gVar != null && (gVar instanceof AbstractC5057i)) {
            ((AbstractC5057i) gVar).resolve(lVar);
        }
    }

    @Override // com.fasterxml.jackson.databind.ser.AbstractC5052e
    public AbstractC4926g<?> createContextual(AbstractC5020l lVar, BeanProperty beanProperty) throws JsonMappingException {
        AbstractC4926g<?> gVar = this._delegateSerializer;
        JavaType javaType = this._delegateType;
        if (gVar == null) {
            if (javaType == null) {
                javaType = this._converter.mo52660b(lVar.getTypeFactory());
            }
            if (!javaType.isJavaLangObject()) {
                gVar = lVar.findValueSerializer(javaType);
            }
        }
        if (gVar instanceof AbstractC5052e) {
            gVar = lVar.handleSecondaryContextualization(gVar, beanProperty);
        }
        return (gVar == this._delegateSerializer && javaType == this._delegateType) ? this : withDelegate(this._converter, javaType, gVar);
    }

    protected AbstractC5109i<Object, ?> getConverter() {
        return this._converter;
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4926g
    public AbstractC4926g<?> getDelegatee() {
        return this._delegateSerializer;
    }

    @Override // com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.AbstractC4926g
    public void serialize(Object obj, JsonGenerator jsonGenerator, AbstractC5020l lVar) throws IOException {
        Object convertValue = convertValue(obj);
        if (convertValue == null) {
            lVar.defaultSerializeNull(jsonGenerator);
            return;
        }
        AbstractC4926g<Object> gVar = this._delegateSerializer;
        if (gVar == null) {
            gVar = _findSerializer(convertValue, lVar);
        }
        gVar.serialize(convertValue, jsonGenerator, lVar);
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4926g
    public void serializeWithType(Object obj, JsonGenerator jsonGenerator, AbstractC5020l lVar, AbstractC5004e eVar) throws IOException {
        Object convertValue = convertValue(obj);
        AbstractC4926g<Object> gVar = this._delegateSerializer;
        if (gVar == null) {
            gVar = _findSerializer(obj, lVar);
        }
        gVar.serializeWithType(convertValue, jsonGenerator, lVar, eVar);
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4926g
    public boolean isEmpty(AbstractC5020l lVar, Object obj) {
        Object convertValue = convertValue(obj);
        if (convertValue == null) {
            return true;
        }
        AbstractC4926g<Object> gVar = this._delegateSerializer;
        if (gVar == null) {
            return obj == null;
        }
        return gVar.isEmpty(lVar, convertValue);
    }

    @Override // com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.p169a.AbstractC4849c
    public AbstractC4920e getSchema(AbstractC5020l lVar, Type type) throws JsonMappingException {
        AbstractC4926g<Object> gVar = this._delegateSerializer;
        if (gVar instanceof AbstractC4849c) {
            return ((AbstractC4849c) gVar).getSchema(lVar, type);
        }
        return super.getSchema(lVar, type);
    }

    @Override // com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.p169a.AbstractC4849c
    public AbstractC4920e getSchema(AbstractC5020l lVar, Type type, boolean z) throws JsonMappingException {
        AbstractC4926g<Object> gVar = this._delegateSerializer;
        if (gVar instanceof AbstractC4849c) {
            return ((AbstractC4849c) gVar).getSchema(lVar, type, z);
        }
        return super.getSchema(lVar, type);
    }

    @Override // com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.AbstractC4926g, com.fasterxml.jackson.databind.jsonFormatVisitors.AbstractC4981d
    public void acceptJsonFormatVisitor(AbstractC4983f fVar, JavaType javaType) throws JsonMappingException {
        AbstractC4926g<Object> gVar = this._delegateSerializer;
        if (gVar != null) {
            gVar.acceptJsonFormatVisitor(fVar, javaType);
        }
    }

    protected Object convertValue(Object obj) {
        return this._converter.mo52661a((AbstractC5109i<Object, ?>) obj);
    }

    protected AbstractC4926g<Object> _findSerializer(Object obj, AbstractC5020l lVar) throws JsonMappingException {
        return lVar.findValueSerializer(obj.getClass());
    }
}
