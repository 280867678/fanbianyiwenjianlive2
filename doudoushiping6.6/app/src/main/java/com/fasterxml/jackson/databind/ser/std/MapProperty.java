package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.AbstractC4926g;
import com.fasterxml.jackson.databind.AbstractC5020l;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.PropertyMetadata;
import com.fasterxml.jackson.databind.PropertyName;
import com.fasterxml.jackson.databind.introspect.AnnotatedMember;
import com.fasterxml.jackson.databind.jsonFormatVisitors.AbstractC4993k;
import com.fasterxml.jackson.databind.jsontype.AbstractC5004e;
import com.fasterxml.jackson.databind.node.C5040q;
import com.fasterxml.jackson.databind.ser.PropertyWriter;
import java.io.IOException;
import java.lang.annotation.Annotation;

/* loaded from: classes4.dex */
public class MapProperty extends PropertyWriter {

    /* renamed from: c */
    private static final BeanProperty f14988c = new BeanProperty.C4841a();
    private static final long serialVersionUID = 1;
    protected Object _key;
    protected AbstractC4926g<Object> _keySerializer;
    protected final BeanProperty _property;
    protected final AbstractC5004e _typeSerializer;
    protected Object _value;
    protected AbstractC4926g<Object> _valueSerializer;

    @Override // com.fasterxml.jackson.databind.ser.PropertyWriter
    @Deprecated
    public void depositSchemaProperty(C5040q qVar, AbstractC5020l lVar) throws JsonMappingException {
    }

    public MapProperty(AbstractC5004e eVar, BeanProperty beanProperty) {
        super(beanProperty == null ? PropertyMetadata.STD_REQUIRED_OR_OPTIONAL : beanProperty.getMetadata());
        this._typeSerializer = eVar;
        this._property = beanProperty == null ? f14988c : beanProperty;
    }

    public void reset(Object obj, Object obj2, AbstractC4926g<Object> gVar, AbstractC4926g<Object> gVar2) {
        this._key = obj;
        this._value = obj2;
        this._keySerializer = gVar;
        this._valueSerializer = gVar2;
    }

    @Deprecated
    public void reset(Object obj, AbstractC4926g<Object> gVar, AbstractC4926g<Object> gVar2) {
        reset(obj, this._value, gVar, gVar2);
    }

    @Override // com.fasterxml.jackson.databind.ser.PropertyWriter, com.fasterxml.jackson.databind.BeanProperty, com.fasterxml.jackson.databind.util.AbstractC5115n
    public String getName() {
        Object obj = this._key;
        if (obj instanceof String) {
            return (String) obj;
        }
        return String.valueOf(obj);
    }

    public Object getValue() {
        return this._value;
    }

    public void setValue(Object obj) {
        this._value = obj;
    }

    @Override // com.fasterxml.jackson.databind.ser.PropertyWriter, com.fasterxml.jackson.databind.BeanProperty
    public PropertyName getFullName() {
        return new PropertyName(getName());
    }

    @Override // com.fasterxml.jackson.databind.ser.PropertyWriter, com.fasterxml.jackson.databind.BeanProperty
    public <A extends Annotation> A getAnnotation(Class<A> cls) {
        return (A) this._property.getAnnotation(cls);
    }

    @Override // com.fasterxml.jackson.databind.ser.PropertyWriter, com.fasterxml.jackson.databind.BeanProperty
    public <A extends Annotation> A getContextAnnotation(Class<A> cls) {
        return (A) this._property.getContextAnnotation(cls);
    }

    @Override // com.fasterxml.jackson.databind.ser.PropertyWriter
    public void serializeAsField(Object obj, JsonGenerator jsonGenerator, AbstractC5020l lVar) throws IOException {
        this._keySerializer.serialize(this._key, jsonGenerator, lVar);
        AbstractC5004e eVar = this._typeSerializer;
        if (eVar == null) {
            this._valueSerializer.serialize(this._value, jsonGenerator, lVar);
        } else {
            this._valueSerializer.serializeWithType(this._value, jsonGenerator, lVar, eVar);
        }
    }

    @Override // com.fasterxml.jackson.databind.ser.PropertyWriter
    public void serializeAsOmittedField(Object obj, JsonGenerator jsonGenerator, AbstractC5020l lVar) throws Exception {
        if (!jsonGenerator.mo53978o()) {
            jsonGenerator.mo53981i(getName());
        }
    }

    @Override // com.fasterxml.jackson.databind.ser.PropertyWriter
    public void serializeAsElement(Object obj, JsonGenerator jsonGenerator, AbstractC5020l lVar) throws Exception {
        AbstractC5004e eVar = this._typeSerializer;
        if (eVar == null) {
            this._valueSerializer.serialize(this._value, jsonGenerator, lVar);
        } else {
            this._valueSerializer.serializeWithType(this._value, jsonGenerator, lVar, eVar);
        }
    }

    @Override // com.fasterxml.jackson.databind.ser.PropertyWriter
    public void serializeAsPlaceholder(Object obj, JsonGenerator jsonGenerator, AbstractC5020l lVar) throws Exception {
        jsonGenerator.mo52591u();
    }

    @Override // com.fasterxml.jackson.databind.ser.PropertyWriter, com.fasterxml.jackson.databind.BeanProperty
    public void depositSchemaProperty(AbstractC4993k kVar, AbstractC5020l lVar) throws JsonMappingException {
        this._property.depositSchemaProperty(kVar, lVar);
    }

    @Override // com.fasterxml.jackson.databind.BeanProperty
    public JavaType getType() {
        return this._property.getType();
    }

    @Override // com.fasterxml.jackson.databind.BeanProperty
    public PropertyName getWrapperName() {
        return this._property.getWrapperName();
    }

    @Override // com.fasterxml.jackson.databind.BeanProperty
    public AnnotatedMember getMember() {
        return this._property.getMember();
    }
}
