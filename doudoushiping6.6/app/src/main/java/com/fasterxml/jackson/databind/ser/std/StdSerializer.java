package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.AbstractC4920e;
import com.fasterxml.jackson.databind.AbstractC4926g;
import com.fasterxml.jackson.databind.AbstractC5020l;
import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.databind.introspect.AnnotatedMember;
import com.fasterxml.jackson.databind.jsonFormatVisitors.AbstractC4977b;
import com.fasterxml.jackson.databind.jsonFormatVisitors.AbstractC4981d;
import com.fasterxml.jackson.databind.jsonFormatVisitors.AbstractC4983f;
import com.fasterxml.jackson.databind.jsonFormatVisitors.AbstractC4985g;
import com.fasterxml.jackson.databind.jsonFormatVisitors.AbstractC4991j;
import com.fasterxml.jackson.databind.jsonFormatVisitors.AbstractC4995l;
import com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatTypes;
import com.fasterxml.jackson.databind.jsonFormatVisitors.JsonValueFormat;
import com.fasterxml.jackson.databind.node.C5040q;
import com.fasterxml.jackson.databind.node.JsonNodeFactory;
import com.fasterxml.jackson.databind.p169a.AbstractC4849c;
import com.fasterxml.jackson.databind.ser.AbstractC5053f;
import com.fasterxml.jackson.databind.ser.AbstractC5056h;
import com.fasterxml.jackson.databind.util.AbstractC5109i;
import com.fasterxml.jackson.databind.util.C5105g;
import java.io.IOException;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.IdentityHashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public abstract class StdSerializer<T> extends AbstractC4926g<T> implements AbstractC4849c, AbstractC4981d, Serializable {

    /* renamed from: a */
    private static final Object f15002a = new Object();
    private static final long serialVersionUID = 1;
    protected final Class<T> _handledType;

    /* JADX INFO: Access modifiers changed from: protected */
    public static final boolean _neitherNull(Object obj, Object obj2) {
        return (obj == null || obj2 == null) ? false : true;
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4926g
    public abstract void serialize(T t, JsonGenerator jsonGenerator, AbstractC5020l lVar) throws IOException;

    /* JADX INFO: Access modifiers changed from: protected */
    public StdSerializer(Class<T> cls) {
        this._handledType = cls;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public StdSerializer(JavaType javaType) {
        this._handledType = (Class<T>) javaType.getRawClass();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Multi-variable type inference failed */
    public StdSerializer(Class<?> cls, boolean z) {
        this._handledType = cls;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public StdSerializer(StdSerializer<?> stdSerializer) {
        this._handledType = (Class<T>) stdSerializer._handledType;
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4926g
    public Class<T> handledType() {
        return this._handledType;
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4926g, com.fasterxml.jackson.databind.jsonFormatVisitors.AbstractC4981d
    public void acceptJsonFormatVisitor(AbstractC4983f fVar, JavaType javaType) throws JsonMappingException {
        fVar.mo53267h(javaType);
    }

    public AbstractC4920e getSchema(AbstractC5020l lVar, Type type) throws JsonMappingException {
        return createSchemaNode("string");
    }

    public AbstractC4920e getSchema(AbstractC5020l lVar, Type type, boolean z) throws JsonMappingException {
        C5040q qVar = (C5040q) getSchema(lVar, type);
        if (!z) {
            qVar.m53083a("required", !z);
        }
        return qVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public C5040q createSchemaNode(String str) {
        C5040q objectNode = JsonNodeFactory.instance.objectNode();
        objectNode.m53087a("type", str);
        return objectNode;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public C5040q createSchemaNode(String str, boolean z) {
        C5040q createSchemaNode = createSchemaNode(str);
        if (!z) {
            createSchemaNode.m53083a("required", !z);
        }
        return createSchemaNode;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void visitStringFormat(AbstractC4983f fVar, JavaType javaType) throws JsonMappingException {
        fVar.mo53272c(javaType);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void visitStringFormat(AbstractC4983f fVar, JavaType javaType, JsonValueFormat jsonValueFormat) throws JsonMappingException {
        AbstractC4995l c = fVar.mo53272c(javaType);
        if (c != null) {
            c.mo53255a(jsonValueFormat);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void visitIntFormat(AbstractC4983f fVar, JavaType javaType, JsonParser.NumberType numberType) throws JsonMappingException {
        AbstractC4985g e = fVar.mo53270e(javaType);
        if (_neitherNull(e, numberType)) {
            e.mo53265a(numberType);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void visitIntFormat(AbstractC4983f fVar, JavaType javaType, JsonParser.NumberType numberType, JsonValueFormat jsonValueFormat) throws JsonMappingException {
        AbstractC4985g e = fVar.mo53270e(javaType);
        if (e != null) {
            if (numberType != null) {
                e.mo53265a(numberType);
            }
            if (jsonValueFormat != null) {
                e.mo53255a(jsonValueFormat);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void visitFloatFormat(AbstractC4983f fVar, JavaType javaType, JsonParser.NumberType numberType) throws JsonMappingException {
        AbstractC4991j d = fVar.mo53271d(javaType);
        if (d != null) {
            d.mo53262a(numberType);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void visitArrayFormat(AbstractC4983f fVar, JavaType javaType, AbstractC4926g<?> gVar, JavaType javaType2) throws JsonMappingException {
        AbstractC4977b b = fVar.mo53273b(javaType);
        if (_neitherNull(b, gVar)) {
            b.mo53274a(gVar, javaType2);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void visitArrayFormat(AbstractC4983f fVar, JavaType javaType, JsonFormatTypes jsonFormatTypes) throws JsonMappingException {
        AbstractC4977b b = fVar.mo53273b(javaType);
        if (b != null) {
            b.mo53275a(jsonFormatTypes);
        }
    }

    public void wrapAndThrow(AbstractC5020l lVar, Throwable th, Object obj, String str) throws IOException {
        while ((th instanceof InvocationTargetException) && th.getCause() != null) {
            th = th.getCause();
        }
        C5105g.m52791a(th);
        boolean z = lVar == null || lVar.isEnabled(SerializationFeature.WRAP_EXCEPTIONS);
        if (th instanceof IOException) {
            if (!z || !(th instanceof JsonMappingException)) {
                throw ((IOException) th);
            }
        } else if (!z) {
            C5105g.m52778b(th);
        }
        throw JsonMappingException.wrapWithPath(th, obj, str);
    }

    public void wrapAndThrow(AbstractC5020l lVar, Throwable th, Object obj, int i) throws IOException {
        while ((th instanceof InvocationTargetException) && th.getCause() != null) {
            th = th.getCause();
        }
        C5105g.m52791a(th);
        boolean z = lVar == null || lVar.isEnabled(SerializationFeature.WRAP_EXCEPTIONS);
        if (th instanceof IOException) {
            if (!z || !(th instanceof JsonMappingException)) {
                throw ((IOException) th);
            }
        } else if (!z) {
            C5105g.m52778b(th);
        }
        throw JsonMappingException.wrapWithPath(th, obj, i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractC4926g<?> findContextualConvertingSerializer(AbstractC5020l lVar, BeanProperty beanProperty, AbstractC4926g<?> gVar) throws JsonMappingException {
        Map map = (Map) lVar.getAttribute(f15002a);
        if (map == null) {
            map = new IdentityHashMap();
            lVar.setAttribute(f15002a, (Object) map);
        } else if (map.get(beanProperty) != null) {
            return gVar;
        }
        map.put(beanProperty, Boolean.TRUE);
        try {
            AbstractC4926g<?> findConvertingContentSerializer = findConvertingContentSerializer(lVar, beanProperty, gVar);
            return findConvertingContentSerializer != null ? lVar.handleSecondaryContextualization(findConvertingContentSerializer, beanProperty) : gVar;
        } finally {
            map.remove(beanProperty);
        }
    }

    @Deprecated
    protected AbstractC4926g<?> findConvertingContentSerializer(AbstractC5020l lVar, BeanProperty beanProperty, AbstractC4926g<?> gVar) throws JsonMappingException {
        AnnotatedMember member;
        Object findSerializationContentConverter;
        AnnotationIntrospector annotationIntrospector = lVar.getAnnotationIntrospector();
        if (!_neitherNull(annotationIntrospector, beanProperty) || (member = beanProperty.getMember()) == null || (findSerializationContentConverter = annotationIntrospector.findSerializationContentConverter(member)) == null) {
            return gVar;
        }
        AbstractC5109i<Object, Object> converterInstance = lVar.converterInstance(beanProperty.getMember(), findSerializationContentConverter);
        JavaType b = converterInstance.mo52660b(lVar.getTypeFactory());
        if (gVar == null && !b.isJavaLangObject()) {
            gVar = lVar.findValueSerializer(b);
        }
        return new StdDelegatingSerializer(converterInstance, b, gVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractC5056h findPropertyFilter(AbstractC5020l lVar, Object obj, Object obj2) throws JsonMappingException {
        AbstractC5053f filterProvider = lVar.getFilterProvider();
        if (filterProvider == null) {
            Class<T> handledType = handledType();
            lVar.reportBadDefinition((Class<?>) handledType, "Cannot resolve PropertyFilter with id '" + obj + "'; no FilterProvider configured");
        }
        return filterProvider.findPropertyFilter(obj, obj2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public JsonFormat.Value findFormatOverrides(AbstractC5020l lVar, BeanProperty beanProperty, Class<?> cls) {
        if (beanProperty != null) {
            return beanProperty.findPropertyFormat(lVar.getConfig(), cls);
        }
        return lVar.getDefaultPropertyFormat(cls);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Boolean findFormatFeature(AbstractC5020l lVar, BeanProperty beanProperty, Class<?> cls, JsonFormat.Feature feature) {
        JsonFormat.Value findFormatOverrides = findFormatOverrides(lVar, beanProperty, cls);
        if (findFormatOverrides != null) {
            return findFormatOverrides.getFeature(feature);
        }
        return null;
    }

    protected JsonInclude.Value findIncludeOverrides(AbstractC5020l lVar, BeanProperty beanProperty, Class<?> cls) {
        if (beanProperty != null) {
            return beanProperty.findPropertyInclusion(lVar.getConfig(), cls);
        }
        return lVar.getDefaultPropertyInclusion(cls);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractC4926g<?> findAnnotatedContentSerializer(AbstractC5020l lVar, BeanProperty beanProperty) throws JsonMappingException {
        Object findContentSerializer;
        if (beanProperty == null) {
            return null;
        }
        AnnotatedMember member = beanProperty.getMember();
        AnnotationIntrospector annotationIntrospector = lVar.getAnnotationIntrospector();
        if (member == null || (findContentSerializer = annotationIntrospector.findContentSerializer(member)) == null) {
            return null;
        }
        return lVar.serializerInstance(member, findContentSerializer);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean isDefaultSerializer(AbstractC4926g<?> gVar) {
        return C5105g.m52767e(gVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static final boolean _nonEmpty(Collection<?> collection) {
        return collection != null && !collection.isEmpty();
    }
}
