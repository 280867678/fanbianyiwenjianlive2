package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.AbstractC4869d;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.deser.AbstractC4877c;
import com.fasterxml.jackson.databind.deser.AbstractC4906k;
import com.fasterxml.jackson.databind.deser.SettableBeanProperty;
import com.fasterxml.jackson.databind.deser.impl.ObjectIdReader;
import com.fasterxml.jackson.databind.jsontype.AbstractC5000b;
import com.fasterxml.jackson.databind.util.AccessPattern;
import java.io.IOException;
import java.util.Collection;

/* loaded from: classes4.dex */
public abstract class DelegatingDeserializer extends StdDeserializer<Object> implements AbstractC4877c, AbstractC4906k {
    private static final long serialVersionUID = 1;
    protected final AbstractC4869d<?> _delegatee;

    protected abstract AbstractC4869d<?> newDelegatingInstance(AbstractC4869d<?> dVar);

    public DelegatingDeserializer(AbstractC4869d<?> dVar) {
        super(dVar.handledType());
        this._delegatee = dVar;
    }

    @Override // com.fasterxml.jackson.databind.deser.AbstractC4906k
    public void resolve(DeserializationContext deserializationContext) throws JsonMappingException {
        AbstractC4869d<?> dVar = this._delegatee;
        if (dVar instanceof AbstractC4906k) {
            ((AbstractC4906k) dVar).resolve(deserializationContext);
        }
    }

    @Override // com.fasterxml.jackson.databind.deser.AbstractC4877c
    public AbstractC4869d<?> createContextual(DeserializationContext deserializationContext, BeanProperty beanProperty) throws JsonMappingException {
        AbstractC4869d<?> handleSecondaryContextualization = deserializationContext.handleSecondaryContextualization(this._delegatee, beanProperty, deserializationContext.constructType(this._delegatee.handledType()));
        return handleSecondaryContextualization == this._delegatee ? this : newDelegatingInstance(handleSecondaryContextualization);
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4869d
    public AbstractC4869d<?> replaceDelegatee(AbstractC4869d<?> dVar) {
        return dVar == this._delegatee ? this : newDelegatingInstance(dVar);
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4869d
    public Object deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        return this._delegatee.deserialize(jsonParser, deserializationContext);
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4869d
    public Object deserialize(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj) throws IOException {
        return this._delegatee.deserialize(jsonParser, deserializationContext, obj);
    }

    @Override // com.fasterxml.jackson.databind.deser.std.StdDeserializer, com.fasterxml.jackson.databind.AbstractC4869d
    public Object deserializeWithType(JsonParser jsonParser, DeserializationContext deserializationContext, AbstractC5000b bVar) throws IOException {
        return this._delegatee.deserializeWithType(jsonParser, deserializationContext, bVar);
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4869d
    public boolean isCachable() {
        return this._delegatee.isCachable();
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4869d
    public Boolean supportsUpdate(DeserializationConfig deserializationConfig) {
        return this._delegatee.supportsUpdate(deserializationConfig);
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4869d
    public AbstractC4869d<?> getDelegatee() {
        return this._delegatee;
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4869d
    public SettableBeanProperty findBackReference(String str) {
        return this._delegatee.findBackReference(str);
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4869d, com.fasterxml.jackson.databind.deser.AbstractC4905j
    public AccessPattern getNullAccessPattern() {
        return this._delegatee.getNullAccessPattern();
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4869d, com.fasterxml.jackson.databind.deser.AbstractC4905j
    public Object getNullValue(DeserializationContext deserializationContext) throws JsonMappingException {
        return this._delegatee.getNullValue(deserializationContext);
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4869d
    public Object getEmptyValue(DeserializationContext deserializationContext) throws JsonMappingException {
        return this._delegatee.getEmptyValue(deserializationContext);
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4869d
    public Collection<Object> getKnownPropertyNames() {
        return this._delegatee.getKnownPropertyNames();
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4869d
    public ObjectIdReader getObjectIdReader() {
        return this._delegatee.getObjectIdReader();
    }
}
