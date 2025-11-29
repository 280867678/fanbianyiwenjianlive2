package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.AbstractC4926g;
import com.fasterxml.jackson.databind.AbstractC5020l;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.databind.annotation.AbstractC4850a;
import com.fasterxml.jackson.databind.jsontype.AbstractC5004e;
import com.fasterxml.jackson.databind.ser.ContainerSerializer;
import java.io.IOException;
import java.util.Iterator;

@AbstractC4850a
/* loaded from: classes3.dex */
public class IterableSerializer extends AsArraySerializerBase<Iterable<?>> {
    public IterableSerializer(JavaType javaType, boolean z, AbstractC5004e eVar) {
        super(Iterable.class, javaType, z, eVar, (AbstractC4926g<Object>) null);
    }

    public IterableSerializer(IterableSerializer iterableSerializer, BeanProperty beanProperty, AbstractC5004e eVar, AbstractC4926g<?> gVar, Boolean bool) {
        super(iterableSerializer, beanProperty, eVar, gVar, bool);
    }

    @Override // com.fasterxml.jackson.databind.ser.ContainerSerializer
    public ContainerSerializer<?> _withValueTypeSerializer(AbstractC5004e eVar) {
        return new IterableSerializer(this, this._property, eVar, this._elementSerializer, this._unwrapSingle);
    }

    @Override // com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase
    /* renamed from: withResolved  reason: avoid collision after fix types in other method */
    public AsArraySerializerBase<Iterable<?>> withResolved2(BeanProperty beanProperty, AbstractC5004e eVar, AbstractC4926g<?> gVar, Boolean bool) {
        return new IterableSerializer(this, beanProperty, eVar, gVar, bool);
    }

    public boolean isEmpty(AbstractC5020l lVar, Iterable<?> iterable) {
        return !iterable.iterator().hasNext();
    }

    public boolean hasSingleElement(Iterable<?> iterable) {
        if (iterable == null) {
            return false;
        }
        Iterator<?> it2 = iterable.iterator();
        if (!it2.hasNext()) {
            return false;
        }
        it2.next();
        return !it2.hasNext();
    }

    public final void serialize(Iterable<?> iterable, JsonGenerator jsonGenerator, AbstractC5020l lVar) throws IOException {
        if (((this._unwrapSingle != null || !lVar.isEnabled(SerializationFeature.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED)) && this._unwrapSingle != Boolean.TRUE) || !hasSingleElement(iterable)) {
            jsonGenerator.mo52595q();
            serializeContents(iterable, jsonGenerator, lVar);
            jsonGenerator.mo52594r();
            return;
        }
        serializeContents(iterable, jsonGenerator, lVar);
    }

    public void serializeContents(Iterable<?> iterable, JsonGenerator jsonGenerator, AbstractC5020l lVar) throws IOException {
        Class<?> cls;
        AbstractC4926g<Object> gVar;
        Iterator<?> it2 = iterable.iterator();
        if (it2.hasNext()) {
            AbstractC5004e eVar = this._valueTypeSerializer;
            Class<?> cls2 = null;
            AbstractC4926g<Object> gVar2 = null;
            do {
                Object next = it2.next();
                if (next == null) {
                    lVar.defaultSerializeNull(jsonGenerator);
                } else {
                    AbstractC4926g<Object> gVar3 = this._elementSerializer;
                    if (gVar3 == null) {
                        cls = next.getClass();
                        if (cls == cls2) {
                            cls = cls2;
                        } else {
                            gVar2 = lVar.findValueSerializer(cls, this._property);
                        }
                        gVar = gVar2;
                    } else {
                        cls = cls2;
                        gVar = gVar2;
                        gVar2 = gVar3;
                    }
                    if (eVar == null) {
                        gVar2.serialize(next, jsonGenerator, lVar);
                    } else {
                        gVar2.serializeWithType(next, jsonGenerator, lVar, eVar);
                    }
                    gVar2 = gVar;
                    cls2 = cls;
                }
            } while (it2.hasNext());
        }
    }
}
