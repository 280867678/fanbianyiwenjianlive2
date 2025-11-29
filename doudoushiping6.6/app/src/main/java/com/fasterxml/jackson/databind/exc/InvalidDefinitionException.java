package com.fasterxml.jackson.databind.exc;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.AbstractC4862b;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.introspect.AbstractC4949j;

/* loaded from: classes3.dex */
public class InvalidDefinitionException extends JsonMappingException {
    protected transient AbstractC4862b _beanDesc;
    protected transient AbstractC4949j _property;
    protected final JavaType _type;

    protected InvalidDefinitionException(JsonParser jsonParser, String str, JavaType javaType) {
        super(jsonParser, str);
        this._type = javaType;
        this._beanDesc = null;
        this._property = null;
    }

    protected InvalidDefinitionException(JsonGenerator jsonGenerator, String str, JavaType javaType) {
        super(jsonGenerator, str);
        this._type = javaType;
        this._beanDesc = null;
        this._property = null;
    }

    protected InvalidDefinitionException(JsonParser jsonParser, String str, AbstractC4862b bVar, AbstractC4949j jVar) {
        super(jsonParser, str);
        this._type = bVar == null ? null : bVar.m53818a();
        this._beanDesc = bVar;
        this._property = jVar;
    }

    protected InvalidDefinitionException(JsonGenerator jsonGenerator, String str, AbstractC4862b bVar, AbstractC4949j jVar) {
        super(jsonGenerator, str);
        this._type = bVar == null ? null : bVar.m53818a();
        this._beanDesc = bVar;
        this._property = jVar;
    }

    public static InvalidDefinitionException from(JsonParser jsonParser, String str, AbstractC4862b bVar, AbstractC4949j jVar) {
        return new InvalidDefinitionException(jsonParser, str, bVar, jVar);
    }

    public static InvalidDefinitionException from(JsonParser jsonParser, String str, JavaType javaType) {
        return new InvalidDefinitionException(jsonParser, str, javaType);
    }

    public static InvalidDefinitionException from(JsonGenerator jsonGenerator, String str, AbstractC4862b bVar, AbstractC4949j jVar) {
        return new InvalidDefinitionException(jsonGenerator, str, bVar, jVar);
    }

    public static InvalidDefinitionException from(JsonGenerator jsonGenerator, String str, JavaType javaType) {
        return new InvalidDefinitionException(jsonGenerator, str, javaType);
    }

    public JavaType getType() {
        return this._type;
    }

    public AbstractC4862b getBeanDescription() {
        return this._beanDesc;
    }

    public AbstractC4949j getProperty() {
        return this._property;
    }
}
