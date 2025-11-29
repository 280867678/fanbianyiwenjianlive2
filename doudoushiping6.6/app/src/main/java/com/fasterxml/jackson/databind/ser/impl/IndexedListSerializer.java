package com.fasterxml.jackson.databind.ser.impl;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.AbstractC4926g;
import com.fasterxml.jackson.databind.AbstractC5020l;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.databind.annotation.AbstractC4850a;
import com.fasterxml.jackson.databind.jsontype.AbstractC5004e;
import com.fasterxml.jackson.databind.ser.ContainerSerializer;
import com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase;
import java.io.IOException;
import java.util.List;

@AbstractC4850a
/* loaded from: classes3.dex */
public final class IndexedListSerializer extends AsArraySerializerBase<List<?>> {
    private static final long serialVersionUID = 1;

    public IndexedListSerializer(JavaType javaType, boolean z, AbstractC5004e eVar, AbstractC4926g<Object> gVar) {
        super(List.class, javaType, z, eVar, gVar);
    }

    public IndexedListSerializer(IndexedListSerializer indexedListSerializer, BeanProperty beanProperty, AbstractC5004e eVar, AbstractC4926g<?> gVar, Boolean bool) {
        super(indexedListSerializer, beanProperty, eVar, gVar, bool);
    }

    @Override // com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase
    public AsArraySerializerBase<List<?>> withResolved(BeanProperty beanProperty, AbstractC5004e eVar, AbstractC4926g<?> gVar, Boolean bool) {
        return new IndexedListSerializer(this, beanProperty, eVar, gVar, bool);
    }

    public boolean isEmpty(AbstractC5020l lVar, List<?> list) {
        return list.isEmpty();
    }

    public boolean hasSingleElement(List<?> list) {
        return list.size() == 1;
    }

    @Override // com.fasterxml.jackson.databind.ser.ContainerSerializer
    public ContainerSerializer<?> _withValueTypeSerializer(AbstractC5004e eVar) {
        return new IndexedListSerializer(this, this._property, eVar, this._elementSerializer, this._unwrapSingle);
    }

    public final void serialize(List<?> list, JsonGenerator jsonGenerator, AbstractC5020l lVar) throws IOException {
        int size = list.size();
        if (size != 1 || ((this._unwrapSingle != null || !lVar.isEnabled(SerializationFeature.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED)) && this._unwrapSingle != Boolean.TRUE)) {
            jsonGenerator.mo53988c(size);
            serializeContents(list, jsonGenerator, lVar);
            jsonGenerator.mo52594r();
            return;
        }
        serializeContents(list, jsonGenerator, lVar);
    }

    public void serializeContents(List<?> list, JsonGenerator jsonGenerator, AbstractC5020l lVar) throws IOException {
        AbstractC4926g<Object> gVar;
        if (this._elementSerializer != null) {
            serializeContentsUsing(list, jsonGenerator, lVar, this._elementSerializer);
        } else if (this._valueTypeSerializer != null) {
            serializeTypedContents(list, jsonGenerator, lVar);
        } else {
            int size = list.size();
            if (size != 0) {
                int i = 0;
                try {
                    AbstractC5062b bVar = this._dynamicSerializers;
                    while (i < size) {
                        Object obj = list.get(i);
                        if (obj == null) {
                            lVar.defaultSerializeNull(jsonGenerator);
                        } else {
                            Class<?> cls = obj.getClass();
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
                            a.serialize(obj, jsonGenerator, lVar);
                        }
                        i++;
                    }
                } catch (Exception e) {
                    wrapAndThrow(lVar, e, list, i);
                }
            }
        }
    }

    public void serializeContentsUsing(List<?> list, JsonGenerator jsonGenerator, AbstractC5020l lVar, AbstractC4926g<Object> gVar) throws IOException {
        int size = list.size();
        if (size != 0) {
            AbstractC5004e eVar = this._valueTypeSerializer;
            for (int i = 0; i < size; i++) {
                Object obj = list.get(i);
                if (obj == null) {
                    try {
                        lVar.defaultSerializeNull(jsonGenerator);
                    } catch (Exception e) {
                        wrapAndThrow(lVar, e, list, i);
                    }
                } else if (eVar == null) {
                    gVar.serialize(obj, jsonGenerator, lVar);
                } else {
                    gVar.serializeWithType(obj, jsonGenerator, lVar, eVar);
                }
            }
        }
    }

    public void serializeTypedContents(List<?> list, JsonGenerator jsonGenerator, AbstractC5020l lVar) throws IOException {
        AbstractC4926g<Object> gVar;
        int size = list.size();
        if (size != 0) {
            int i = 0;
            try {
                AbstractC5004e eVar = this._valueTypeSerializer;
                AbstractC5062b bVar = this._dynamicSerializers;
                while (i < size) {
                    Object obj = list.get(i);
                    if (obj == null) {
                        lVar.defaultSerializeNull(jsonGenerator);
                    } else {
                        Class<?> cls = obj.getClass();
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
                        a.serializeWithType(obj, jsonGenerator, lVar, eVar);
                    }
                    i++;
                }
            } catch (Exception e) {
                wrapAndThrow(lVar, e, list, i);
            }
        }
    }
}
