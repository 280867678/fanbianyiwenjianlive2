package com.fasterxml.jackson.databind.ser.impl;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.AbstractC4926g;
import com.fasterxml.jackson.databind.AbstractC5020l;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.annotation.AbstractC4850a;
import com.fasterxml.jackson.databind.jsontype.AbstractC5004e;
import com.fasterxml.jackson.databind.ser.ContainerSerializer;
import com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase;
import java.io.IOException;
import java.util.Iterator;

@AbstractC4850a
/* loaded from: classes3.dex */
public class IteratorSerializer extends AsArraySerializerBase<Iterator<?>> {
    public boolean hasSingleElement(Iterator<?> it2) {
        return false;
    }

    public IteratorSerializer(JavaType javaType, boolean z, AbstractC5004e eVar) {
        super(Iterator.class, javaType, z, eVar, (AbstractC4926g<Object>) null);
    }

    public IteratorSerializer(IteratorSerializer iteratorSerializer, BeanProperty beanProperty, AbstractC5004e eVar, AbstractC4926g<?> gVar, Boolean bool) {
        super(iteratorSerializer, beanProperty, eVar, gVar, bool);
    }

    public boolean isEmpty(AbstractC5020l lVar, Iterator<?> it2) {
        return !it2.hasNext();
    }

    @Override // com.fasterxml.jackson.databind.ser.ContainerSerializer
    public ContainerSerializer<?> _withValueTypeSerializer(AbstractC5004e eVar) {
        return new IteratorSerializer(this, this._property, eVar, this._elementSerializer, this._unwrapSingle);
    }

    @Override // com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase
    public AsArraySerializerBase<Iterator<?>> withResolved(BeanProperty beanProperty, AbstractC5004e eVar, AbstractC4926g<?> gVar, Boolean bool) {
        return new IteratorSerializer(this, beanProperty, eVar, gVar, bool);
    }

    public final void serialize(Iterator<?> it2, JsonGenerator jsonGenerator, AbstractC5020l lVar) throws IOException {
        jsonGenerator.mo52595q();
        serializeContents(it2, jsonGenerator, lVar);
        jsonGenerator.mo52594r();
    }

    public void serializeContents(Iterator<?> it2, JsonGenerator jsonGenerator, AbstractC5020l lVar) throws IOException {
        if (it2.hasNext()) {
            AbstractC4926g<Object> gVar = this._elementSerializer;
            if (gVar == null) {
                _serializeDynamicContents(it2, jsonGenerator, lVar);
                return;
            }
            AbstractC5004e eVar = this._valueTypeSerializer;
            do {
                Object next = it2.next();
                if (next == null) {
                    lVar.defaultSerializeNull(jsonGenerator);
                } else if (eVar == null) {
                    gVar.serialize(next, jsonGenerator, lVar);
                } else {
                    gVar.serializeWithType(next, jsonGenerator, lVar, eVar);
                }
            } while (it2.hasNext());
        }
    }

    protected void _serializeDynamicContents(Iterator<?> it2, JsonGenerator jsonGenerator, AbstractC5020l lVar) throws IOException {
        AbstractC4926g<Object> gVar;
        AbstractC5004e eVar = this._valueTypeSerializer;
        AbstractC5062b bVar = this._dynamicSerializers;
        do {
            Object next = it2.next();
            if (next == null) {
                lVar.defaultSerializeNull(jsonGenerator);
            } else {
                Class<?> cls = next.getClass();
                AbstractC4926g<Object> a = bVar.mo52936a(cls);
                if (a == null) {
                    if (this._elementType.hasGenericTypes()) {
                        gVar = _findAndAddDynamic(bVar, lVar.constructSpecializedType(this._elementType, cls), lVar);
                    } else {
                        gVar = _findAndAddDynamic(bVar, cls, lVar);
                    }
                    a = gVar;
                    bVar = this._dynamicSerializers;
                }
                if (eVar == null) {
                    a.serialize(next, jsonGenerator, lVar);
                } else {
                    a.serializeWithType(next, jsonGenerator, lVar, eVar);
                }
            }
        } while (it2.hasNext());
    }
}
