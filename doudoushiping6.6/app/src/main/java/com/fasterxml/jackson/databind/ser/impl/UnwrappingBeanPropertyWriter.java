package com.fasterxml.jackson.databind.ser.impl;

import com.fasterxml.jackson.core.AbstractC4813i;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.p168io.SerializedString;
import com.fasterxml.jackson.databind.AbstractC4920e;
import com.fasterxml.jackson.databind.AbstractC4926g;
import com.fasterxml.jackson.databind.AbstractC5020l;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.jsonFormatVisitors.AbstractC4983f;
import com.fasterxml.jackson.databind.jsonFormatVisitors.AbstractC4993k;
import com.fasterxml.jackson.databind.node.C5040q;
import com.fasterxml.jackson.databind.ser.BeanPropertyWriter;
import com.fasterxml.jackson.databind.util.NameTransformer;
import java.io.Serializable;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes4.dex */
public class UnwrappingBeanPropertyWriter extends BeanPropertyWriter implements Serializable {
    private static final long serialVersionUID = 1;
    protected final NameTransformer _nameTransformer;

    @Override // com.fasterxml.jackson.databind.ser.BeanPropertyWriter
    public boolean isUnwrapping() {
        return true;
    }

    public UnwrappingBeanPropertyWriter(BeanPropertyWriter beanPropertyWriter, NameTransformer nameTransformer) {
        super(beanPropertyWriter);
        this._nameTransformer = nameTransformer;
    }

    protected UnwrappingBeanPropertyWriter(UnwrappingBeanPropertyWriter unwrappingBeanPropertyWriter, NameTransformer nameTransformer, SerializedString serializedString) {
        super(unwrappingBeanPropertyWriter, serializedString);
        this._nameTransformer = nameTransformer;
    }

    @Override // com.fasterxml.jackson.databind.ser.BeanPropertyWriter
    public UnwrappingBeanPropertyWriter rename(NameTransformer nameTransformer) {
        return _new(NameTransformer.chainedTransformer(nameTransformer, this._nameTransformer), new SerializedString(nameTransformer.transform(this._name.getValue())));
    }

    protected UnwrappingBeanPropertyWriter _new(NameTransformer nameTransformer, SerializedString serializedString) {
        return new UnwrappingBeanPropertyWriter(this, nameTransformer, serializedString);
    }

    @Override // com.fasterxml.jackson.databind.ser.BeanPropertyWriter, com.fasterxml.jackson.databind.ser.PropertyWriter
    public void serializeAsField(Object obj, JsonGenerator jsonGenerator, AbstractC5020l lVar) throws Exception {
        Object obj2 = get(obj);
        if (obj2 != null) {
            AbstractC4926g<?> gVar = this._serializer;
            if (gVar == null) {
                Class<?> cls = obj2.getClass();
                AbstractC5062b bVar = this._dynamicSerializers;
                AbstractC4926g<?> a = bVar.mo52936a(cls);
                gVar = a == null ? _findAndAddDynamic(bVar, cls, lVar) : a;
            }
            if (this._suppressableValue != null) {
                if (MARKER_FOR_EMPTY == this._suppressableValue) {
                    if (gVar.isEmpty(lVar, obj2)) {
                        return;
                    }
                } else if (this._suppressableValue.equals(obj2)) {
                    return;
                }
            }
            if (obj2 != obj || !_handleSelfReference(obj, jsonGenerator, lVar, gVar)) {
                if (!gVar.isUnwrappingSerializer()) {
                    jsonGenerator.mo52621b((AbstractC4813i) this._name);
                }
                if (this._typeSerializer == null) {
                    gVar.serialize(obj2, jsonGenerator, lVar);
                } else {
                    gVar.serializeWithType(obj2, jsonGenerator, lVar, this._typeSerializer);
                }
            }
        }
    }

    @Override // com.fasterxml.jackson.databind.ser.BeanPropertyWriter
    public void assignSerializer(AbstractC4926g<Object> gVar) {
        if (gVar != null) {
            NameTransformer nameTransformer = this._nameTransformer;
            if (gVar.isUnwrappingSerializer() && (gVar instanceof UnwrappingBeanSerializer)) {
                nameTransformer = NameTransformer.chainedTransformer(nameTransformer, ((UnwrappingBeanSerializer) gVar)._nameTransformer);
            }
            gVar = gVar.unwrappingSerializer(nameTransformer);
        }
        super.assignSerializer(gVar);
    }

    @Override // com.fasterxml.jackson.databind.ser.BeanPropertyWriter, com.fasterxml.jackson.databind.ser.PropertyWriter, com.fasterxml.jackson.databind.BeanProperty
    public void depositSchemaProperty(final AbstractC4993k kVar, AbstractC5020l lVar) throws JsonMappingException {
        AbstractC4926g<Object> unwrappingSerializer = lVar.findValueSerializer(getType(), this).unwrappingSerializer(this._nameTransformer);
        if (unwrappingSerializer.isUnwrappingSerializer()) {
            unwrappingSerializer.acceptJsonFormatVisitor(new AbstractC4983f.C4984a(lVar) { // from class: com.fasterxml.jackson.databind.ser.impl.UnwrappingBeanPropertyWriter.1
                @Override // com.fasterxml.jackson.databind.jsonFormatVisitors.AbstractC4983f.C4984a, com.fasterxml.jackson.databind.jsonFormatVisitors.AbstractC4983f
                /* renamed from: a */
                public AbstractC4993k mo52952a(JavaType javaType) throws JsonMappingException {
                    return kVar;
                }
            }, getType());
        } else {
            super.depositSchemaProperty(kVar, lVar);
        }
    }

    @Override // com.fasterxml.jackson.databind.ser.BeanPropertyWriter
    protected void _depositSchemaProperty(C5040q qVar, AbstractC4920e eVar) {
        AbstractC4920e d = eVar.mo53022a("properties");
        if (d != null) {
            Iterator<Map.Entry<String, AbstractC4920e>> U = d.mo53105U();
            while (U.hasNext()) {
                Map.Entry<String, AbstractC4920e> next = U.next();
                String key = next.getKey();
                NameTransformer nameTransformer = this._nameTransformer;
                if (nameTransformer != null) {
                    key = nameTransformer.transform(key);
                }
                qVar.m53096a(key, next.getValue());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.fasterxml.jackson.databind.ser.BeanPropertyWriter
    public AbstractC4926g<Object> _findAndAddDynamic(AbstractC5062b bVar, Class<?> cls, AbstractC5020l lVar) throws JsonMappingException {
        AbstractC4926g<Object> gVar;
        if (this._nonTrivialBaseType != null) {
            gVar = lVar.findValueSerializer(lVar.constructSpecializedType(this._nonTrivialBaseType, cls), this);
        } else {
            gVar = lVar.findValueSerializer(cls, this);
        }
        NameTransformer nameTransformer = this._nameTransformer;
        if (gVar.isUnwrappingSerializer() && (gVar instanceof UnwrappingBeanSerializer)) {
            nameTransformer = NameTransformer.chainedTransformer(nameTransformer, ((UnwrappingBeanSerializer) gVar)._nameTransformer);
        }
        AbstractC4926g<Object> unwrappingSerializer = gVar.unwrappingSerializer(nameTransformer);
        this._dynamicSerializers = this._dynamicSerializers.mo52935b(cls, unwrappingSerializer);
        return unwrappingSerializer;
    }
}
