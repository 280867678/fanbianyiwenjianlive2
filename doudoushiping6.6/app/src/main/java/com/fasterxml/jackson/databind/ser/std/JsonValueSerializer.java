package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.type.WritableTypeId;
import com.fasterxml.jackson.databind.AbstractC4920e;
import com.fasterxml.jackson.databind.AbstractC4926g;
import com.fasterxml.jackson.databind.AbstractC5020l;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.annotation.AbstractC4850a;
import com.fasterxml.jackson.databind.introspect.AnnotatedMember;
import com.fasterxml.jackson.databind.jsonFormatVisitors.AbstractC4981d;
import com.fasterxml.jackson.databind.jsonFormatVisitors.AbstractC4983f;
import com.fasterxml.jackson.databind.jsonFormatVisitors.AbstractC4995l;
import com.fasterxml.jackson.databind.jsontype.AbstractC5002c;
import com.fasterxml.jackson.databind.jsontype.AbstractC5004e;
import com.fasterxml.jackson.databind.p169a.AbstractC4849c;
import com.fasterxml.jackson.databind.p169a.C4847a;
import com.fasterxml.jackson.databind.ser.AbstractC5052e;
import com.fasterxml.jackson.databind.util.C5105g;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Type;
import java.util.LinkedHashSet;

@AbstractC4850a
/* loaded from: classes3.dex */
public class JsonValueSerializer extends StdSerializer<Object> implements AbstractC4849c, AbstractC4981d, AbstractC5052e {
    protected final AnnotatedMember _accessor;
    protected final boolean _forceTypeInformation;
    protected final BeanProperty _property;
    protected final AbstractC4926g<Object> _valueSerializer;

    public JsonValueSerializer(AnnotatedMember annotatedMember, AbstractC4926g<?> gVar) {
        super(annotatedMember.getType());
        this._accessor = annotatedMember;
        this._valueSerializer = gVar;
        this._property = null;
        this._forceTypeInformation = true;
    }

    public JsonValueSerializer(JsonValueSerializer jsonValueSerializer, BeanProperty beanProperty, AbstractC4926g<?> gVar, boolean z) {
        super(m52904a(jsonValueSerializer.handledType()));
        this._accessor = jsonValueSerializer._accessor;
        this._valueSerializer = gVar;
        this._property = beanProperty;
        this._forceTypeInformation = z;
    }

    /* renamed from: a */
    private static final Class<Object> m52904a(Class<?> cls) {
        return cls == null ? Object.class : cls;
    }

    public JsonValueSerializer withResolved(BeanProperty beanProperty, AbstractC4926g<?> gVar, boolean z) {
        return (this._property == beanProperty && this._valueSerializer == gVar && z == this._forceTypeInformation) ? this : new JsonValueSerializer(this, beanProperty, gVar, z);
    }

    @Override // com.fasterxml.jackson.databind.ser.AbstractC5052e
    public AbstractC4926g<?> createContextual(AbstractC5020l lVar, BeanProperty beanProperty) throws JsonMappingException {
        AbstractC4926g<?> gVar = this._valueSerializer;
        if (gVar != null) {
            return withResolved(beanProperty, lVar.handlePrimaryContextualization(gVar, beanProperty), this._forceTypeInformation);
        }
        JavaType type = this._accessor.getType();
        if (!lVar.isEnabled(MapperFeature.USE_STATIC_TYPING) && !type.isFinal()) {
            return this;
        }
        AbstractC4926g<Object> findPrimaryPropertySerializer = lVar.findPrimaryPropertySerializer(type, beanProperty);
        return withResolved(beanProperty, findPrimaryPropertySerializer, isNaturalTypeWithStdHandling(type.getRawClass(), findPrimaryPropertySerializer));
    }

    @Override // com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.AbstractC4926g
    public void serialize(Object obj, JsonGenerator jsonGenerator, AbstractC5020l lVar) throws IOException {
        try {
            Object value = this._accessor.getValue(obj);
            if (value == null) {
                lVar.defaultSerializeNull(jsonGenerator);
                return;
            }
            AbstractC4926g<Object> gVar = this._valueSerializer;
            if (gVar == null) {
                gVar = lVar.findTypedValueSerializer(value.getClass(), true, this._property);
            }
            gVar.serialize(value, jsonGenerator, lVar);
        } catch (Exception e) {
            wrapAndThrow(lVar, e, obj, this._accessor.getName() + "()");
        }
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4926g
    public void serializeWithType(Object obj, JsonGenerator jsonGenerator, AbstractC5020l lVar, AbstractC5004e eVar) throws IOException {
        try {
            Object value = this._accessor.getValue(obj);
            if (value == null) {
                lVar.defaultSerializeNull(jsonGenerator);
                return;
            }
            AbstractC4926g<Object> gVar = this._valueSerializer;
            if (gVar == null) {
                gVar = lVar.findValueSerializer(value.getClass(), this._property);
            } else if (this._forceTypeInformation) {
                WritableTypeId a = eVar.mo52902a(jsonGenerator, eVar.m53253a(obj, JsonToken.VALUE_STRING));
                gVar.serialize(value, jsonGenerator, lVar);
                eVar.mo52896b(jsonGenerator, a);
                return;
            }
            gVar.serializeWithType(value, jsonGenerator, lVar, new C5078a(eVar, obj));
        } catch (Exception e) {
            wrapAndThrow(lVar, e, obj, this._accessor.getName() + "()");
        }
    }

    @Override // com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.p169a.AbstractC4849c
    public AbstractC4920e getSchema(AbstractC5020l lVar, Type type) throws JsonMappingException {
        AbstractC4926g<Object> gVar = this._valueSerializer;
        if (gVar instanceof AbstractC4849c) {
            return ((AbstractC4849c) gVar).getSchema(lVar, null);
        }
        return C4847a.m53863b();
    }

    @Override // com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.AbstractC4926g, com.fasterxml.jackson.databind.jsonFormatVisitors.AbstractC4981d
    public void acceptJsonFormatVisitor(AbstractC4983f fVar, JavaType javaType) throws JsonMappingException {
        JavaType type = this._accessor.getType();
        Class<?> declaringClass = this._accessor.getDeclaringClass();
        if (declaringClass == null || !declaringClass.isEnum() || !_acceptJsonFormatVisitorForEnum(fVar, javaType, declaringClass)) {
            AbstractC4926g<Object> gVar = this._valueSerializer;
            if (gVar == null && (gVar = fVar.mo53261a().findTypedValueSerializer(type, false, this._property)) == null) {
                fVar.mo53267h(javaType);
            } else {
                gVar.acceptJsonFormatVisitor(fVar, type);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected boolean _acceptJsonFormatVisitorForEnum(AbstractC4983f fVar, JavaType javaType, Class<?> cls) throws JsonMappingException {
        Object[] enumConstants;
        AbstractC4995l c = fVar.mo53272c(javaType);
        if (c == null) {
            return true;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Object obj : cls.getEnumConstants()) {
            try {
                linkedHashSet.add(String.valueOf(this._accessor.getValue(obj)));
            } catch (Exception e) {
                e = e;
                while ((e instanceof InvocationTargetException) && e.getCause() != null) {
                    e = e.getCause();
                }
                C5105g.m52791a(e);
                throw JsonMappingException.wrapWithPath(e, obj, this._accessor.getName() + "()");
            }
        }
        c.mo53254a(linkedHashSet);
        return true;
    }

    protected boolean isNaturalTypeWithStdHandling(Class<?> cls, AbstractC4926g<?> gVar) {
        if (cls.isPrimitive()) {
            if (!(cls == Integer.TYPE || cls == Boolean.TYPE || cls == Double.TYPE)) {
                return false;
            }
        } else if (!(cls == String.class || cls == Integer.class || cls == Boolean.class || cls == Double.class)) {
            return false;
        }
        return isDefaultSerializer(gVar);
    }

    public String toString() {
        return "(@JsonValue serializer for method " + this._accessor.getDeclaringClass() + "#" + this._accessor.getName() + ")";
    }

    /* renamed from: com.fasterxml.jackson.databind.ser.std.JsonValueSerializer$a */
    /* loaded from: classes4.dex */
    static class C5078a extends AbstractC5004e {

        /* renamed from: a */
        protected final AbstractC5004e f14986a;

        /* renamed from: b */
        protected final Object f14987b;

        public C5078a(AbstractC5004e eVar, Object obj) {
            this.f14986a = eVar;
            this.f14987b = obj;
        }

        @Override // com.fasterxml.jackson.databind.jsontype.AbstractC5004e
        /* renamed from: a */
        public AbstractC5004e mo52901a(BeanProperty beanProperty) {
            throw new UnsupportedOperationException();
        }

        @Override // com.fasterxml.jackson.databind.jsontype.AbstractC5004e
        /* renamed from: a */
        public JsonTypeInfo.EnumC4733As mo52903a() {
            return this.f14986a.mo52903a();
        }

        @Override // com.fasterxml.jackson.databind.jsontype.AbstractC5004e
        /* renamed from: b */
        public String mo52897b() {
            return this.f14986a.mo52897b();
        }

        @Override // com.fasterxml.jackson.databind.jsontype.AbstractC5004e
        /* renamed from: c */
        public AbstractC5002c mo52892c() {
            return this.f14986a.mo52892c();
        }

        @Override // com.fasterxml.jackson.databind.jsontype.AbstractC5004e
        /* renamed from: a */
        public WritableTypeId mo52902a(JsonGenerator jsonGenerator, WritableTypeId writableTypeId) throws IOException {
            writableTypeId.f14432a = this.f14987b;
            return this.f14986a.mo52902a(jsonGenerator, writableTypeId);
        }

        @Override // com.fasterxml.jackson.databind.jsontype.AbstractC5004e
        /* renamed from: b */
        public WritableTypeId mo52896b(JsonGenerator jsonGenerator, WritableTypeId writableTypeId) throws IOException {
            return this.f14986a.mo52896b(jsonGenerator, writableTypeId);
        }

        @Override // com.fasterxml.jackson.databind.jsontype.AbstractC5004e
        @Deprecated
        /* renamed from: a */
        public void mo52900a(Object obj, JsonGenerator jsonGenerator) throws IOException {
            this.f14986a.mo52900a(this.f14987b, jsonGenerator);
        }

        @Override // com.fasterxml.jackson.databind.jsontype.AbstractC5004e
        @Deprecated
        /* renamed from: b */
        public void mo52895b(Object obj, JsonGenerator jsonGenerator) throws IOException {
            this.f14986a.mo52895b(this.f14987b, jsonGenerator);
        }

        @Override // com.fasterxml.jackson.databind.jsontype.AbstractC5004e
        @Deprecated
        /* renamed from: c */
        public void mo52891c(Object obj, JsonGenerator jsonGenerator) throws IOException {
            this.f14986a.mo52891c(this.f14987b, jsonGenerator);
        }

        @Override // com.fasterxml.jackson.databind.jsontype.AbstractC5004e
        @Deprecated
        /* renamed from: d */
        public void mo52888d(Object obj, JsonGenerator jsonGenerator) throws IOException {
            this.f14986a.mo52888d(this.f14987b, jsonGenerator);
        }

        @Override // com.fasterxml.jackson.databind.jsontype.AbstractC5004e
        @Deprecated
        /* renamed from: e */
        public void mo52886e(Object obj, JsonGenerator jsonGenerator) throws IOException {
            this.f14986a.mo52886e(this.f14987b, jsonGenerator);
        }

        @Override // com.fasterxml.jackson.databind.jsontype.AbstractC5004e
        @Deprecated
        /* renamed from: f */
        public void mo52884f(Object obj, JsonGenerator jsonGenerator) throws IOException {
            this.f14986a.mo52884f(this.f14987b, jsonGenerator);
        }

        @Override // com.fasterxml.jackson.databind.jsontype.AbstractC5004e
        @Deprecated
        /* renamed from: a */
        public void mo52899a(Object obj, JsonGenerator jsonGenerator, Class<?> cls) throws IOException {
            this.f14986a.mo52899a(this.f14987b, jsonGenerator, cls);
        }

        @Override // com.fasterxml.jackson.databind.jsontype.AbstractC5004e
        @Deprecated
        /* renamed from: b */
        public void mo52894b(Object obj, JsonGenerator jsonGenerator, Class<?> cls) throws IOException {
            this.f14986a.mo52894b(this.f14987b, jsonGenerator, cls);
        }

        @Override // com.fasterxml.jackson.databind.jsontype.AbstractC5004e
        @Deprecated
        /* renamed from: c */
        public void mo52890c(Object obj, JsonGenerator jsonGenerator, Class<?> cls) throws IOException {
            this.f14986a.mo52890c(this.f14987b, jsonGenerator, cls);
        }

        @Override // com.fasterxml.jackson.databind.jsontype.AbstractC5004e
        @Deprecated
        /* renamed from: a */
        public void mo52898a(Object obj, JsonGenerator jsonGenerator, String str) throws IOException {
            this.f14986a.mo52898a(this.f14987b, jsonGenerator, str);
        }

        @Override // com.fasterxml.jackson.databind.jsontype.AbstractC5004e
        @Deprecated
        /* renamed from: b */
        public void mo52893b(Object obj, JsonGenerator jsonGenerator, String str) throws IOException {
            this.f14986a.mo52893b(this.f14987b, jsonGenerator, str);
        }

        @Override // com.fasterxml.jackson.databind.jsontype.AbstractC5004e
        @Deprecated
        /* renamed from: c */
        public void mo52889c(Object obj, JsonGenerator jsonGenerator, String str) throws IOException {
            this.f14986a.mo52889c(this.f14987b, jsonGenerator, str);
        }

        @Override // com.fasterxml.jackson.databind.jsontype.AbstractC5004e
        @Deprecated
        /* renamed from: d */
        public void mo52887d(Object obj, JsonGenerator jsonGenerator, String str) throws IOException {
            this.f14986a.mo52887d(this.f14987b, jsonGenerator, str);
        }

        @Override // com.fasterxml.jackson.databind.jsontype.AbstractC5004e
        @Deprecated
        /* renamed from: e */
        public void mo52885e(Object obj, JsonGenerator jsonGenerator, String str) throws IOException {
            this.f14986a.mo52885e(this.f14987b, jsonGenerator, str);
        }

        @Override // com.fasterxml.jackson.databind.jsontype.AbstractC5004e
        @Deprecated
        /* renamed from: f */
        public void mo52883f(Object obj, JsonGenerator jsonGenerator, String str) throws IOException {
            this.f14986a.mo52883f(this.f14987b, jsonGenerator, str);
        }
    }
}
