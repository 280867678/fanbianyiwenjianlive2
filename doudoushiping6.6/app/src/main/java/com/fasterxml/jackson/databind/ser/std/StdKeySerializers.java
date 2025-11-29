package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.AbstractC4926g;
import com.fasterxml.jackson.databind.AbstractC5020l;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.SerializationConfig;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.databind.jsonFormatVisitors.AbstractC4983f;
import com.fasterxml.jackson.databind.ser.impl.AbstractC5062b;
import com.fasterxml.jackson.databind.util.C5105g;
import com.fasterxml.jackson.databind.util.EnumValues;
import java.io.IOException;
import java.util.Calendar;
import java.util.Date;
import java.util.UUID;

/* loaded from: classes3.dex */
public abstract class StdKeySerializers {

    /* renamed from: a */
    protected static final AbstractC4926g<Object> f15000a = new StdKeySerializer();

    /* renamed from: b */
    protected static final AbstractC4926g<Object> f15001b = new StringKeySerializer();

    /* renamed from: a */
    public static AbstractC4926g<Object> m52873a(SerializationConfig serializationConfig, Class<?> cls, boolean z) {
        if (cls == null || cls == Object.class) {
            return new Dynamic();
        }
        if (cls == String.class) {
            return f15001b;
        }
        if (cls.isPrimitive()) {
            cls = C5105g.m52757k(cls);
        }
        if (cls == Integer.class) {
            return new Default(5, cls);
        }
        if (cls == Long.class) {
            return new Default(6, cls);
        }
        if (cls.isPrimitive() || Number.class.isAssignableFrom(cls)) {
            return new Default(8, cls);
        }
        if (cls == Class.class) {
            return new Default(3, cls);
        }
        if (Date.class.isAssignableFrom(cls)) {
            return new Default(1, cls);
        }
        if (Calendar.class.isAssignableFrom(cls)) {
            return new Default(2, cls);
        }
        if (cls == UUID.class) {
            return new Default(8, cls);
        }
        if (cls == byte[].class) {
            return new Default(7, cls);
        }
        if (z) {
            return new Default(8, cls);
        }
        return null;
    }

    /* renamed from: a */
    public static AbstractC4926g<Object> m52874a(SerializationConfig serializationConfig, Class<?> cls) {
        if (cls != null) {
            if (cls == Enum.class) {
                return new Dynamic();
            }
            if (cls.isEnum()) {
                return EnumKeySerializer.construct(cls, EnumValues.constructFromName(serializationConfig, cls));
            }
        }
        return new Default(8, cls);
    }

    @Deprecated
    /* renamed from: a */
    public static AbstractC4926g<Object> m52875a() {
        return f15000a;
    }

    /* loaded from: classes4.dex */
    public static class Default extends StdSerializer<Object> {
        static final int TYPE_BYTE_ARRAY = 7;
        static final int TYPE_CALENDAR = 2;
        static final int TYPE_CLASS = 3;
        static final int TYPE_DATE = 1;
        static final int TYPE_ENUM = 4;
        static final int TYPE_INTEGER = 5;
        static final int TYPE_LONG = 6;
        static final int TYPE_TO_STRING = 8;
        protected final int _typeId;

        public Default(int i, Class<?> cls) {
            super(cls, false);
            this._typeId = i;
        }

        @Override // com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.AbstractC4926g
        public void serialize(Object obj, JsonGenerator jsonGenerator, AbstractC5020l lVar) throws IOException {
            String str;
            switch (this._typeId) {
                case 1:
                    lVar.defaultSerializeDateKey((Date) obj, jsonGenerator);
                    return;
                case 2:
                    lVar.defaultSerializeDateKey(((Calendar) obj).getTimeInMillis(), jsonGenerator);
                    return;
                case 3:
                    jsonGenerator.mo52637a(((Class) obj).getName());
                    return;
                case 4:
                    if (lVar.isEnabled(SerializationFeature.WRITE_ENUMS_USING_TO_STRING)) {
                        str = obj.toString();
                    } else {
                        Enum r3 = (Enum) obj;
                        if (lVar.isEnabled(SerializationFeature.WRITE_ENUMS_USING_INDEX)) {
                            str = String.valueOf(r3.ordinal());
                        } else {
                            str = r3.name();
                        }
                    }
                    jsonGenerator.mo52637a(str);
                    return;
                case 5:
                case 6:
                    jsonGenerator.mo54001a(((Number) obj).longValue());
                    return;
                case 7:
                    jsonGenerator.mo52637a(lVar.getConfig().getBase64Variant().encode((byte[]) obj));
                    return;
                default:
                    jsonGenerator.mo52637a(obj.toString());
                    return;
            }
        }
    }

    /* loaded from: classes4.dex */
    public static class Dynamic extends StdSerializer<Object> {
        protected transient AbstractC5062b _dynamicSerializers = AbstractC5062b.m52941b();

        public Dynamic() {
            super(String.class, false);
        }

        Object readResolve() {
            this._dynamicSerializers = AbstractC5062b.m52941b();
            return this;
        }

        @Override // com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.AbstractC4926g
        public void serialize(Object obj, JsonGenerator jsonGenerator, AbstractC5020l lVar) throws IOException {
            Class<?> cls = obj.getClass();
            AbstractC5062b bVar = this._dynamicSerializers;
            AbstractC4926g<Object> a = bVar.mo52936a(cls);
            if (a == null) {
                a = _findAndAddDynamic(bVar, cls, lVar);
            }
            a.serialize(obj, jsonGenerator, lVar);
        }

        @Override // com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.AbstractC4926g, com.fasterxml.jackson.databind.jsonFormatVisitors.AbstractC4981d
        public void acceptJsonFormatVisitor(AbstractC4983f fVar, JavaType javaType) throws JsonMappingException {
            visitStringFormat(fVar, javaType);
        }

        protected AbstractC4926g<Object> _findAndAddDynamic(AbstractC5062b bVar, Class<?> cls, AbstractC5020l lVar) throws JsonMappingException {
            if (cls == Object.class) {
                Default r4 = new Default(8, cls);
                this._dynamicSerializers = bVar.mo52935b(cls, r4);
                return r4;
            }
            AbstractC5062b.C5066d c = bVar.m52937c(cls, lVar, null);
            if (bVar != c.f14965b) {
                this._dynamicSerializers = c.f14965b;
            }
            return c.f14964a;
        }
    }

    /* loaded from: classes4.dex */
    public static class StringKeySerializer extends StdSerializer<Object> {
        public StringKeySerializer() {
            super(String.class, false);
        }

        @Override // com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.AbstractC4926g
        public void serialize(Object obj, JsonGenerator jsonGenerator, AbstractC5020l lVar) throws IOException {
            jsonGenerator.mo52637a((String) obj);
        }
    }

    /* loaded from: classes4.dex */
    public static class EnumKeySerializer extends StdSerializer<Object> {
        protected final EnumValues _values;

        protected EnumKeySerializer(Class<?> cls, EnumValues enumValues) {
            super(cls, false);
            this._values = enumValues;
        }

        public static EnumKeySerializer construct(Class<?> cls, EnumValues enumValues) {
            return new EnumKeySerializer(cls, enumValues);
        }

        @Override // com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.AbstractC4926g
        public void serialize(Object obj, JsonGenerator jsonGenerator, AbstractC5020l lVar) throws IOException {
            if (lVar.isEnabled(SerializationFeature.WRITE_ENUMS_USING_TO_STRING)) {
                jsonGenerator.mo52637a(obj.toString());
                return;
            }
            Enum<?> r2 = (Enum) obj;
            if (lVar.isEnabled(SerializationFeature.WRITE_ENUMS_USING_INDEX)) {
                jsonGenerator.mo52637a(String.valueOf(r2.ordinal()));
            } else {
                jsonGenerator.mo52621b(this._values.serializedValueFor(r2));
            }
        }
    }
}
