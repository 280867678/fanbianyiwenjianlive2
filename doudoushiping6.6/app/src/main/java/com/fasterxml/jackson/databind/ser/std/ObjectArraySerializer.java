package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.AbstractC4926g;
import com.fasterxml.jackson.databind.AbstractC5020l;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.databind.annotation.AbstractC4850a;
import com.fasterxml.jackson.databind.jsonFormatVisitors.AbstractC4977b;
import com.fasterxml.jackson.databind.jsonFormatVisitors.AbstractC4983f;
import com.fasterxml.jackson.databind.jsontype.AbstractC5004e;
import com.fasterxml.jackson.databind.ser.AbstractC5052e;
import com.fasterxml.jackson.databind.ser.ContainerSerializer;
import com.fasterxml.jackson.databind.ser.impl.AbstractC5062b;
import java.io.IOException;

@AbstractC4850a
/* loaded from: classes3.dex */
public class ObjectArraySerializer extends ArraySerializerBase<Object[]> implements AbstractC5052e {
    protected AbstractC5062b _dynamicSerializers;
    protected AbstractC4926g<Object> _elementSerializer;
    protected final JavaType _elementType;
    protected final boolean _staticTyping;
    protected final AbstractC5004e _valueTypeSerializer;

    public ObjectArraySerializer(JavaType javaType, boolean z, AbstractC5004e eVar, AbstractC4926g<Object> gVar) {
        super(Object[].class);
        this._elementType = javaType;
        this._staticTyping = z;
        this._valueTypeSerializer = eVar;
        this._dynamicSerializers = AbstractC5062b.m52941b();
        this._elementSerializer = gVar;
    }

    public ObjectArraySerializer(ObjectArraySerializer objectArraySerializer, AbstractC5004e eVar) {
        super(objectArraySerializer);
        this._elementType = objectArraySerializer._elementType;
        this._valueTypeSerializer = eVar;
        this._staticTyping = objectArraySerializer._staticTyping;
        this._dynamicSerializers = objectArraySerializer._dynamicSerializers;
        this._elementSerializer = objectArraySerializer._elementSerializer;
    }

    public ObjectArraySerializer(ObjectArraySerializer objectArraySerializer, BeanProperty beanProperty, AbstractC5004e eVar, AbstractC4926g<?> gVar, Boolean bool) {
        super(objectArraySerializer, beanProperty, bool);
        this._elementType = objectArraySerializer._elementType;
        this._valueTypeSerializer = eVar;
        this._staticTyping = objectArraySerializer._staticTyping;
        this._dynamicSerializers = AbstractC5062b.m52941b();
        this._elementSerializer = gVar;
    }

    @Override // com.fasterxml.jackson.databind.ser.std.ArraySerializerBase
    public AbstractC4926g<?> _withResolved(BeanProperty beanProperty, Boolean bool) {
        return new ObjectArraySerializer(this, beanProperty, this._valueTypeSerializer, this._elementSerializer, bool);
    }

    @Override // com.fasterxml.jackson.databind.ser.ContainerSerializer
    public ContainerSerializer<?> _withValueTypeSerializer(AbstractC5004e eVar) {
        return new ObjectArraySerializer(this._elementType, this._staticTyping, eVar, this._elementSerializer);
    }

    public ObjectArraySerializer withResolved(BeanProperty beanProperty, AbstractC5004e eVar, AbstractC4926g<?> gVar, Boolean bool) {
        return (this._property == beanProperty && gVar == this._elementSerializer && this._valueTypeSerializer == eVar && this._unwrapSingle == bool) ? this : new ObjectArraySerializer(this, beanProperty, eVar, gVar, bool);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0033  */
    @Override // com.fasterxml.jackson.databind.ser.std.ArraySerializerBase, com.fasterxml.jackson.databind.ser.AbstractC5052e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.fasterxml.jackson.databind.AbstractC4926g<?> createContextual(com.fasterxml.jackson.databind.AbstractC5020l r6, com.fasterxml.jackson.databind.BeanProperty r7) throws com.fasterxml.jackson.databind.JsonMappingException {
        /*
            r5 = this;
            com.fasterxml.jackson.databind.jsontype.e r0 = r5._valueTypeSerializer
            if (r0 == 0) goto L8
            com.fasterxml.jackson.databind.jsontype.e r0 = r0.mo52901a(r7)
        L8:
            r1 = 0
            if (r7 == 0) goto L20
            com.fasterxml.jackson.databind.introspect.AnnotatedMember r2 = r7.getMember()
            com.fasterxml.jackson.databind.AnnotationIntrospector r3 = r6.getAnnotationIntrospector()
            if (r2 == 0) goto L20
            java.lang.Object r3 = r3.findContentSerializer(r2)
            if (r3 == 0) goto L20
            com.fasterxml.jackson.databind.g r2 = r6.serializerInstance(r2, r3)
            goto L21
        L20:
            r2 = r1
        L21:
            java.lang.Class r3 = r5.handledType()
            com.fasterxml.jackson.annotation.JsonFormat$Value r3 = r5.findFormatOverrides(r6, r7, r3)
            if (r3 == 0) goto L31
            com.fasterxml.jackson.annotation.JsonFormat$Feature r1 = com.fasterxml.jackson.annotation.JsonFormat.Feature.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED
            java.lang.Boolean r1 = r3.getFeature(r1)
        L31:
            if (r2 != 0) goto L35
            com.fasterxml.jackson.databind.g<java.lang.Object> r2 = r5._elementSerializer
        L35:
            com.fasterxml.jackson.databind.g r2 = r5.findContextualConvertingSerializer(r6, r7, r2)
            if (r2 != 0) goto L4f
            com.fasterxml.jackson.databind.JavaType r3 = r5._elementType
            if (r3 == 0) goto L4f
            boolean r4 = r5._staticTyping
            if (r4 == 0) goto L4f
            boolean r3 = r3.isJavaLangObject()
            if (r3 != 0) goto L4f
            com.fasterxml.jackson.databind.JavaType r2 = r5._elementType
            com.fasterxml.jackson.databind.g r2 = r6.findValueSerializer(r2, r7)
        L4f:
            com.fasterxml.jackson.databind.ser.std.ObjectArraySerializer r6 = r5.withResolved(r7, r0, r2, r1)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.databind.ser.std.ObjectArraySerializer.createContextual(com.fasterxml.jackson.databind.l, com.fasterxml.jackson.databind.BeanProperty):com.fasterxml.jackson.databind.g");
    }

    @Override // com.fasterxml.jackson.databind.ser.ContainerSerializer
    public JavaType getContentType() {
        return this._elementType;
    }

    @Override // com.fasterxml.jackson.databind.ser.ContainerSerializer
    public AbstractC4926g<?> getContentSerializer() {
        return this._elementSerializer;
    }

    public boolean isEmpty(AbstractC5020l lVar, Object[] objArr) {
        return objArr.length == 0;
    }

    public boolean hasSingleElement(Object[] objArr) {
        return objArr.length == 1;
    }

    public final void serialize(Object[] objArr, JsonGenerator jsonGenerator, AbstractC5020l lVar) throws IOException {
        int length = objArr.length;
        if (length != 1 || ((this._unwrapSingle != null || !lVar.isEnabled(SerializationFeature.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED)) && this._unwrapSingle != Boolean.TRUE)) {
            jsonGenerator.mo53988c(length);
            serializeContents(objArr, jsonGenerator, lVar);
            jsonGenerator.mo52594r();
            return;
        }
        serializeContents(objArr, jsonGenerator, lVar);
    }

    public void serializeContents(Object[] objArr, JsonGenerator jsonGenerator, AbstractC5020l lVar) throws IOException {
        int length = objArr.length;
        if (length != 0) {
            AbstractC4926g<Object> gVar = this._elementSerializer;
            if (gVar != null) {
                serializeContentsUsing(objArr, jsonGenerator, lVar, gVar);
            } else if (this._valueTypeSerializer != null) {
                serializeTypedContents(objArr, jsonGenerator, lVar);
            } else {
                int i = 0;
                Object obj = null;
                try {
                    AbstractC5062b bVar = this._dynamicSerializers;
                    while (i < length) {
                        obj = objArr[i];
                        if (obj == null) {
                            lVar.defaultSerializeNull(jsonGenerator);
                        } else {
                            Class<?> cls = obj.getClass();
                            AbstractC4926g<Object> a = bVar.mo52936a(cls);
                            if (a == null) {
                                if (this._elementType.hasGenericTypes()) {
                                    a = _findAndAddDynamic(bVar, lVar.constructSpecializedType(this._elementType, cls), lVar);
                                } else {
                                    a = _findAndAddDynamic(bVar, cls, lVar);
                                }
                            }
                            a.serialize(obj, jsonGenerator, lVar);
                        }
                        i++;
                    }
                } catch (Exception e) {
                    wrapAndThrow(lVar, e, obj, i);
                }
            }
        }
    }

    public void serializeContentsUsing(Object[] objArr, JsonGenerator jsonGenerator, AbstractC5020l lVar, AbstractC4926g<Object> gVar) throws IOException {
        int length = objArr.length;
        AbstractC5004e eVar = this._valueTypeSerializer;
        Object obj = null;
        for (int i = 0; i < length; i++) {
            try {
                obj = objArr[i];
                if (obj == null) {
                    lVar.defaultSerializeNull(jsonGenerator);
                } else if (eVar == null) {
                    gVar.serialize(obj, jsonGenerator, lVar);
                } else {
                    gVar.serializeWithType(obj, jsonGenerator, lVar, eVar);
                }
            } catch (Exception e) {
                wrapAndThrow(lVar, e, obj, i);
                return;
            }
        }
    }

    public void serializeTypedContents(Object[] objArr, JsonGenerator jsonGenerator, AbstractC5020l lVar) throws IOException {
        int length = objArr.length;
        AbstractC5004e eVar = this._valueTypeSerializer;
        int i = 0;
        Object obj = null;
        try {
            AbstractC5062b bVar = this._dynamicSerializers;
            while (i < length) {
                obj = objArr[i];
                if (obj == null) {
                    lVar.defaultSerializeNull(jsonGenerator);
                } else {
                    Class<?> cls = obj.getClass();
                    AbstractC4926g<Object> a = bVar.mo52936a(cls);
                    if (a == null) {
                        a = _findAndAddDynamic(bVar, cls, lVar);
                    }
                    a.serializeWithType(obj, jsonGenerator, lVar, eVar);
                }
                i++;
            }
        } catch (Exception e) {
            wrapAndThrow(lVar, e, obj, i);
        }
    }

    @Override // com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.AbstractC4926g, com.fasterxml.jackson.databind.jsonFormatVisitors.AbstractC4981d
    public void acceptJsonFormatVisitor(AbstractC4983f fVar, JavaType javaType) throws JsonMappingException {
        AbstractC4977b b = fVar.mo53273b(javaType);
        if (b != null) {
            JavaType javaType2 = this._elementType;
            AbstractC4926g<Object> gVar = this._elementSerializer;
            if (gVar == null) {
                gVar = fVar.mo53261a().findValueSerializer(javaType2, this._property);
            }
            b.mo53274a(gVar, javaType2);
        }
    }

    protected final AbstractC4926g<Object> _findAndAddDynamic(AbstractC5062b bVar, Class<?> cls, AbstractC5020l lVar) throws JsonMappingException {
        AbstractC5062b.C5066d b = bVar.m52939b(cls, lVar, this._property);
        if (bVar != b.f14965b) {
            this._dynamicSerializers = b.f14965b;
        }
        return b.f14964a;
    }

    protected final AbstractC4926g<Object> _findAndAddDynamic(AbstractC5062b bVar, JavaType javaType, AbstractC5020l lVar) throws JsonMappingException {
        AbstractC5062b.C5066d b = bVar.m52940b(javaType, lVar, this._property);
        if (bVar != b.f14965b) {
            this._dynamicSerializers = b.f14965b;
        }
        return b.f14964a;
    }
}
