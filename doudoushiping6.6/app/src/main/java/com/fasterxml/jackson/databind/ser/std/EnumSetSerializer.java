package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.AbstractC4926g;
import com.fasterxml.jackson.databind.AbstractC5020l;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.databind.jsontype.AbstractC5004e;
import java.io.IOException;
import java.util.EnumSet;
import java.util.Iterator;

/* loaded from: classes3.dex */
public class EnumSetSerializer extends AsArraySerializerBase<EnumSet<? extends Enum<?>>> {
    @Override // com.fasterxml.jackson.databind.ser.ContainerSerializer
    public EnumSetSerializer _withValueTypeSerializer(AbstractC5004e eVar) {
        return this;
    }

    public EnumSetSerializer(JavaType javaType) {
        super((Class<?>) EnumSet.class, javaType, true, (AbstractC5004e) null, (AbstractC4926g<Object>) null);
    }

    public EnumSetSerializer(EnumSetSerializer enumSetSerializer, BeanProperty beanProperty, AbstractC5004e eVar, AbstractC4926g<?> gVar, Boolean bool) {
        super(enumSetSerializer, beanProperty, eVar, gVar, bool);
    }

    @Override // com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase
    /* renamed from: withResolved  reason: avoid collision after fix types in other method */
    public AsArraySerializerBase<EnumSet<? extends Enum<?>>> withResolved2(BeanProperty beanProperty, AbstractC5004e eVar, AbstractC4926g<?> gVar, Boolean bool) {
        return new EnumSetSerializer(this, beanProperty, eVar, gVar, bool);
    }

    public boolean isEmpty(AbstractC5020l lVar, EnumSet<? extends Enum<?>> enumSet) {
        return enumSet.isEmpty();
    }

    public boolean hasSingleElement(EnumSet<? extends Enum<?>> enumSet) {
        return enumSet.size() == 1;
    }

    public final void serialize(EnumSet<? extends Enum<?>> enumSet, JsonGenerator jsonGenerator, AbstractC5020l lVar) throws IOException {
        int size = enumSet.size();
        if (size != 1 || ((this._unwrapSingle != null || !lVar.isEnabled(SerializationFeature.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED)) && this._unwrapSingle != Boolean.TRUE)) {
            jsonGenerator.mo53988c(size);
            serializeContents(enumSet, jsonGenerator, lVar);
            jsonGenerator.mo52594r();
            return;
        }
        serializeContents(enumSet, jsonGenerator, lVar);
    }

    public void serializeContents(EnumSet<? extends Enum<?>> enumSet, JsonGenerator jsonGenerator, AbstractC5020l lVar) throws IOException {
        AbstractC4926g<Object> gVar = this._elementSerializer;
        Iterator it2 = enumSet.iterator();
        while (it2.hasNext()) {
            Enum r1 = (Enum) it2.next();
            if (gVar == null) {
                gVar = lVar.findValueSerializer(r1.getDeclaringClass(), this._property);
            }
            gVar.serialize(r1, jsonGenerator, lVar);
        }
    }
}
