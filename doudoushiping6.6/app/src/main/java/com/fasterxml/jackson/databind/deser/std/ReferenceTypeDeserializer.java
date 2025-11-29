package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.AbstractC4869d;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.deser.AbstractC4877c;
import com.fasterxml.jackson.databind.deser.AbstractC4908m;
import com.fasterxml.jackson.databind.jsontype.AbstractC5000b;
import com.fasterxml.jackson.databind.util.AccessPattern;
import java.io.IOException;

/* loaded from: classes3.dex */
public abstract class ReferenceTypeDeserializer<T> extends StdDeserializer<T> implements AbstractC4877c {
    private static final long serialVersionUID = 2;
    protected final JavaType _fullType;
    protected final AbstractC4869d<Object> _valueDeserializer;
    protected final AbstractC4908m _valueInstantiator;
    protected final AbstractC5000b _valueTypeDeserializer;

    @Override // com.fasterxml.jackson.databind.AbstractC4869d, com.fasterxml.jackson.databind.deser.AbstractC4905j
    public abstract T getNullValue(DeserializationContext deserializationContext);

    public abstract Object getReferenced(T t);

    public abstract T referenceValue(Object obj);

    public abstract T updateReference(T t, Object obj);

    protected abstract ReferenceTypeDeserializer<T> withResolved(AbstractC5000b bVar, AbstractC4869d<?> dVar);

    public ReferenceTypeDeserializer(JavaType javaType, AbstractC4908m mVar, AbstractC5000b bVar, AbstractC4869d<?> dVar) {
        super(javaType);
        this._valueInstantiator = mVar;
        this._fullType = javaType;
        this._valueDeserializer = dVar;
        this._valueTypeDeserializer = bVar;
    }

    @Deprecated
    public ReferenceTypeDeserializer(JavaType javaType, AbstractC5000b bVar, AbstractC4869d<?> dVar) {
        this(javaType, null, bVar, dVar);
    }

    @Override // com.fasterxml.jackson.databind.deser.AbstractC4877c
    public AbstractC4869d<?> createContextual(DeserializationContext deserializationContext, BeanProperty beanProperty) throws JsonMappingException {
        AbstractC4869d<?> dVar;
        AbstractC4869d<?> dVar2 = this._valueDeserializer;
        if (dVar2 == null) {
            dVar = deserializationContext.findContextualValueDeserializer(this._fullType.getReferencedType(), beanProperty);
        } else {
            dVar = deserializationContext.handleSecondaryContextualization(dVar2, beanProperty, this._fullType.getReferencedType());
        }
        AbstractC5000b bVar = this._valueTypeDeserializer;
        if (bVar != null) {
            bVar = bVar.forProperty(beanProperty);
        }
        return (dVar == this._valueDeserializer && bVar == this._valueTypeDeserializer) ? this : withResolved(bVar, dVar);
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4869d, com.fasterxml.jackson.databind.deser.AbstractC4905j
    public AccessPattern getNullAccessPattern() {
        return AccessPattern.DYNAMIC;
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4869d
    public AccessPattern getEmptyAccessPattern() {
        return AccessPattern.DYNAMIC;
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4869d
    public Object getEmptyValue(DeserializationContext deserializationContext) {
        return getNullValue(deserializationContext);
    }

    @Override // com.fasterxml.jackson.databind.deser.std.StdDeserializer
    public JavaType getValueType() {
        return this._fullType;
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4869d
    public Boolean supportsUpdate(DeserializationConfig deserializationConfig) {
        AbstractC4869d<Object> dVar = this._valueDeserializer;
        if (dVar == null) {
            return null;
        }
        return dVar.supportsUpdate(deserializationConfig);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.fasterxml.jackson.databind.AbstractC4869d
    public T deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        Object obj;
        AbstractC4908m mVar = this._valueInstantiator;
        if (mVar != null) {
            return (T) deserialize(jsonParser, deserializationContext, mVar.createUsingDefault(deserializationContext));
        }
        AbstractC5000b bVar = this._valueTypeDeserializer;
        if (bVar == null) {
            obj = this._valueDeserializer.deserialize(jsonParser, deserializationContext);
        } else {
            obj = this._valueDeserializer.deserializeWithType(jsonParser, deserializationContext, bVar);
        }
        return (T) referenceValue(obj);
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4869d
    public T deserialize(JsonParser jsonParser, DeserializationContext deserializationContext, T t) throws IOException {
        Object obj;
        Object obj2;
        if (this._valueDeserializer.supportsUpdate(deserializationContext.getConfig()).equals(Boolean.FALSE) || this._valueTypeDeserializer != null) {
            AbstractC5000b bVar = this._valueTypeDeserializer;
            if (bVar == null) {
                obj = this._valueDeserializer.deserialize(jsonParser, deserializationContext);
            } else {
                obj = this._valueDeserializer.deserializeWithType(jsonParser, deserializationContext, bVar);
            }
        } else {
            Object referenced = getReferenced(t);
            if (referenced == null) {
                AbstractC5000b bVar2 = this._valueTypeDeserializer;
                if (bVar2 == null) {
                    obj2 = this._valueDeserializer.deserialize(jsonParser, deserializationContext);
                } else {
                    obj2 = this._valueDeserializer.deserializeWithType(jsonParser, deserializationContext, bVar2);
                }
                return referenceValue(obj2);
            }
            obj = this._valueDeserializer.deserialize(jsonParser, deserializationContext, referenced);
        }
        return updateReference(t, obj);
    }

    @Override // com.fasterxml.jackson.databind.deser.std.StdDeserializer, com.fasterxml.jackson.databind.AbstractC4869d
    public Object deserializeWithType(JsonParser jsonParser, DeserializationContext deserializationContext, AbstractC5000b bVar) throws IOException {
        if (jsonParser.mo53940w() == JsonToken.VALUE_NULL) {
            return getNullValue(deserializationContext);
        }
        AbstractC5000b bVar2 = this._valueTypeDeserializer;
        if (bVar2 == null) {
            return deserialize(jsonParser, deserializationContext);
        }
        return referenceValue(bVar2.deserializeTypedFromAny(jsonParser, deserializationContext));
    }
}
