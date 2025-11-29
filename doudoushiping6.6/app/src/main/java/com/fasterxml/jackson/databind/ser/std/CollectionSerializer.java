package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.AbstractC4926g;
import com.fasterxml.jackson.databind.AbstractC5020l;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.databind.jsontype.AbstractC5004e;
import com.fasterxml.jackson.databind.ser.ContainerSerializer;
import com.fasterxml.jackson.databind.ser.impl.AbstractC5062b;
import java.io.IOException;
import java.util.Collection;
import java.util.Iterator;

/* loaded from: classes3.dex */
public class CollectionSerializer extends AsArraySerializerBase<Collection<?>> {
    private static final long serialVersionUID = 1;

    public CollectionSerializer(JavaType javaType, boolean z, AbstractC5004e eVar, AbstractC4926g<Object> gVar) {
        super(Collection.class, javaType, z, eVar, gVar);
    }

    @Deprecated
    public CollectionSerializer(JavaType javaType, boolean z, AbstractC5004e eVar, BeanProperty beanProperty, AbstractC4926g<Object> gVar) {
        this(javaType, z, eVar, gVar);
    }

    public CollectionSerializer(CollectionSerializer collectionSerializer, BeanProperty beanProperty, AbstractC5004e eVar, AbstractC4926g<?> gVar, Boolean bool) {
        super(collectionSerializer, beanProperty, eVar, gVar, bool);
    }

    @Override // com.fasterxml.jackson.databind.ser.ContainerSerializer
    public ContainerSerializer<?> _withValueTypeSerializer(AbstractC5004e eVar) {
        return new CollectionSerializer(this, this._property, eVar, this._elementSerializer, this._unwrapSingle);
    }

    @Override // com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase
    /* renamed from: withResolved  reason: avoid collision after fix types in other method */
    public AsArraySerializerBase<Collection<?>> withResolved2(BeanProperty beanProperty, AbstractC5004e eVar, AbstractC4926g<?> gVar, Boolean bool) {
        return new CollectionSerializer(this, beanProperty, eVar, gVar, bool);
    }

    public boolean isEmpty(AbstractC5020l lVar, Collection<?> collection) {
        return collection.isEmpty();
    }

    public boolean hasSingleElement(Collection<?> collection) {
        return collection.size() == 1;
    }

    public final void serialize(Collection<?> collection, JsonGenerator jsonGenerator, AbstractC5020l lVar) throws IOException {
        int size = collection.size();
        if (size != 1 || ((this._unwrapSingle != null || !lVar.isEnabled(SerializationFeature.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED)) && this._unwrapSingle != Boolean.TRUE)) {
            jsonGenerator.mo53988c(size);
            serializeContents(collection, jsonGenerator, lVar);
            jsonGenerator.mo52594r();
            return;
        }
        serializeContents(collection, jsonGenerator, lVar);
    }

    public void serializeContents(Collection<?> collection, JsonGenerator jsonGenerator, AbstractC5020l lVar) throws IOException {
        AbstractC4926g<Object> gVar;
        jsonGenerator.mo53995a(collection);
        if (this._elementSerializer != null) {
            serializeContentsUsing(collection, jsonGenerator, lVar, this._elementSerializer);
            return;
        }
        Iterator<?> it2 = collection.iterator();
        if (it2.hasNext()) {
            AbstractC5062b bVar = this._dynamicSerializers;
            AbstractC5004e eVar = this._valueTypeSerializer;
            int i = 0;
            do {
                try {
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
                    i++;
                } catch (Exception e) {
                    wrapAndThrow(lVar, e, collection, i);
                    return;
                }
            } while (it2.hasNext());
        }
    }

    public void serializeContentsUsing(Collection<?> collection, JsonGenerator jsonGenerator, AbstractC5020l lVar, AbstractC4926g<Object> gVar) throws IOException {
        Iterator<?> it2 = collection.iterator();
        if (it2.hasNext()) {
            AbstractC5004e eVar = this._valueTypeSerializer;
            int i = 0;
            do {
                Object next = it2.next();
                if (next == null) {
                    try {
                        lVar.defaultSerializeNull(jsonGenerator);
                    } catch (Exception e) {
                        wrapAndThrow(lVar, e, collection, i);
                    }
                } else if (eVar == null) {
                    gVar.serialize(next, jsonGenerator, lVar);
                } else {
                    gVar.serializeWithType(next, jsonGenerator, lVar, eVar);
                }
                i++;
            } while (it2.hasNext());
        }
    }
}
