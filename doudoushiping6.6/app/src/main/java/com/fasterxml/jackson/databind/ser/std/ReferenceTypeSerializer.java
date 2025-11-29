package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.AbstractC4926g;
import com.fasterxml.jackson.databind.AbstractC5020l;
import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.RuntimeJsonMappingException;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.jsonFormatVisitors.AbstractC4983f;
import com.fasterxml.jackson.databind.jsontype.AbstractC5004e;
import com.fasterxml.jackson.databind.ser.AbstractC5052e;
import com.fasterxml.jackson.databind.ser.impl.AbstractC5062b;
import com.fasterxml.jackson.databind.type.ReferenceType;
import com.fasterxml.jackson.databind.util.C5092b;
import com.fasterxml.jackson.databind.util.C5102d;
import com.fasterxml.jackson.databind.util.NameTransformer;
import java.io.IOException;

/* loaded from: classes3.dex */
public abstract class ReferenceTypeSerializer<T> extends StdSerializer<T> implements AbstractC5052e {
    public static final Object MARKER_FOR_EMPTY = JsonInclude.Include.NON_EMPTY;
    private static final long serialVersionUID = 1;
    protected transient AbstractC5062b _dynamicSerializers;
    protected final BeanProperty _property;
    protected final JavaType _referredType;
    protected final boolean _suppressNulls;
    protected final Object _suppressableValue;
    protected final NameTransformer _unwrapper;
    protected final AbstractC4926g<Object> _valueSerializer;
    protected final AbstractC5004e _valueTypeSerializer;

    protected abstract Object _getReferenced(T t);

    protected abstract Object _getReferencedIfPresent(T t);

    protected abstract boolean _isValuePresent(T t);

    public abstract ReferenceTypeSerializer<T> withContentInclusion(Object obj, boolean z);

    protected abstract ReferenceTypeSerializer<T> withResolved(BeanProperty beanProperty, AbstractC5004e eVar, AbstractC4926g<?> gVar, NameTransformer nameTransformer);

    public ReferenceTypeSerializer(ReferenceType referenceType, boolean z, AbstractC5004e eVar, AbstractC4926g<Object> gVar) {
        super(referenceType);
        this._referredType = referenceType.getReferencedType();
        this._property = null;
        this._valueTypeSerializer = eVar;
        this._valueSerializer = gVar;
        this._unwrapper = null;
        this._suppressableValue = null;
        this._suppressNulls = false;
        this._dynamicSerializers = AbstractC5062b.m52941b();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public ReferenceTypeSerializer(ReferenceTypeSerializer<?> referenceTypeSerializer, BeanProperty beanProperty, AbstractC5004e eVar, AbstractC4926g<?> gVar, NameTransformer nameTransformer, Object obj, boolean z) {
        super(referenceTypeSerializer);
        this._referredType = referenceTypeSerializer._referredType;
        this._dynamicSerializers = AbstractC5062b.m52941b();
        this._property = beanProperty;
        this._valueTypeSerializer = eVar;
        this._valueSerializer = gVar;
        this._unwrapper = nameTransformer;
        this._suppressableValue = obj;
        this._suppressNulls = z;
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4926g
    public AbstractC4926g<T> unwrappingSerializer(NameTransformer nameTransformer) {
        AbstractC4926g<?> gVar = this._valueSerializer;
        if (gVar != null) {
            gVar = gVar.unwrappingSerializer(nameTransformer);
        }
        NameTransformer nameTransformer2 = this._unwrapper;
        if (nameTransformer2 != null) {
            nameTransformer = NameTransformer.chainedTransformer(nameTransformer, nameTransformer2);
        }
        return (this._valueSerializer == gVar && this._unwrapper == nameTransformer) ? this : withResolved(this._property, this._valueTypeSerializer, gVar, nameTransformer);
    }

    @Override // com.fasterxml.jackson.databind.ser.AbstractC5052e
    public AbstractC4926g<?> createContextual(AbstractC5020l lVar, BeanProperty beanProperty) throws JsonMappingException {
        JsonInclude.Value findPropertyInclusion;
        JsonInclude.Include contentInclusion;
        AbstractC5004e eVar = this._valueTypeSerializer;
        if (eVar != null) {
            eVar = eVar.mo52901a(beanProperty);
        }
        AbstractC4926g<?> findAnnotatedContentSerializer = findAnnotatedContentSerializer(lVar, beanProperty);
        if (findAnnotatedContentSerializer == null) {
            findAnnotatedContentSerializer = this._valueSerializer;
            if (findAnnotatedContentSerializer != null) {
                findAnnotatedContentSerializer = lVar.handlePrimaryContextualization(findAnnotatedContentSerializer, beanProperty);
            } else if (_useStatic(lVar, beanProperty, this._referredType)) {
                findAnnotatedContentSerializer = m52880a(lVar, this._referredType, beanProperty);
            }
        }
        ReferenceTypeSerializer<T> withResolved = (this._property == beanProperty && this._valueTypeSerializer == eVar && this._valueSerializer == findAnnotatedContentSerializer) ? this : withResolved(beanProperty, eVar, findAnnotatedContentSerializer, this._unwrapper);
        if (beanProperty == null || (findPropertyInclusion = beanProperty.findPropertyInclusion(lVar.getConfig(), handledType())) == null || (contentInclusion = findPropertyInclusion.getContentInclusion()) == JsonInclude.Include.USE_DEFAULTS) {
            return withResolved;
        }
        int i = C50821.f14992a[contentInclusion.ordinal()];
        Object obj = null;
        boolean z = true;
        if (i == 1) {
            obj = C5102d.m52823a(this._referredType);
            if (obj != null && obj.getClass().isArray()) {
                obj = C5092b.m52839a(obj);
            }
        } else if (i != 2) {
            if (i == 3) {
                obj = MARKER_FOR_EMPTY;
            } else if (i == 4) {
                obj = lVar.includeFilterInstance(null, findPropertyInclusion.getContentFilter());
                if (obj != null) {
                    z = lVar.includeFilterSuppressNulls(obj);
                }
            } else if (i != 5) {
                z = false;
            }
        } else if (this._referredType.isReferenceType()) {
            obj = MARKER_FOR_EMPTY;
        }
        return (this._suppressableValue == obj && this._suppressNulls == z) ? withResolved : withResolved.withContentInclusion(obj, z);
    }

    /* renamed from: com.fasterxml.jackson.databind.ser.std.ReferenceTypeSerializer$1 */
    /* loaded from: classes4.dex */
    static /* synthetic */ class C50821 {

        /* renamed from: a */
        static final /* synthetic */ int[] f14992a = new int[JsonInclude.Include.values().length];

        static {
            try {
                f14992a[JsonInclude.Include.NON_DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14992a[JsonInclude.Include.NON_ABSENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14992a[JsonInclude.Include.NON_EMPTY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f14992a[JsonInclude.Include.CUSTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f14992a[JsonInclude.Include.NON_NULL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f14992a[JsonInclude.Include.ALWAYS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    protected boolean _useStatic(AbstractC5020l lVar, BeanProperty beanProperty, JavaType javaType) {
        if (javaType.isJavaLangObject()) {
            return false;
        }
        if (javaType.isFinal() || javaType.useStaticType()) {
            return true;
        }
        AnnotationIntrospector annotationIntrospector = lVar.getAnnotationIntrospector();
        if (!(annotationIntrospector == null || beanProperty == null || beanProperty.getMember() == null)) {
            JsonSerialize.Typing findSerializationTyping = annotationIntrospector.findSerializationTyping(beanProperty.getMember());
            if (findSerializationTyping == JsonSerialize.Typing.STATIC) {
                return true;
            }
            if (findSerializationTyping == JsonSerialize.Typing.DYNAMIC) {
                return false;
            }
        }
        return lVar.isEnabled(MapperFeature.USE_STATIC_TYPING);
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4926g
    public boolean isEmpty(AbstractC5020l lVar, T t) {
        if (!_isValuePresent(t)) {
            return true;
        }
        Object _getReferenced = _getReferenced(t);
        if (_getReferenced == null) {
            return this._suppressNulls;
        }
        if (this._suppressableValue == null) {
            return false;
        }
        AbstractC4926g<Object> gVar = this._valueSerializer;
        if (gVar == null) {
            try {
                gVar = m52879a(lVar, _getReferenced.getClass());
            } catch (JsonMappingException e) {
                throw new RuntimeJsonMappingException(e);
            }
        }
        Object obj = this._suppressableValue;
        if (obj == MARKER_FOR_EMPTY) {
            return gVar.isEmpty(lVar, _getReferenced);
        }
        return obj.equals(_getReferenced);
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4926g
    public boolean isUnwrappingSerializer() {
        return this._unwrapper != null;
    }

    public JavaType getReferredType() {
        return this._referredType;
    }

    @Override // com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.AbstractC4926g
    public void serialize(T t, JsonGenerator jsonGenerator, AbstractC5020l lVar) throws IOException {
        Object _getReferencedIfPresent = _getReferencedIfPresent(t);
        if (_getReferencedIfPresent != null) {
            AbstractC4926g<Object> gVar = this._valueSerializer;
            if (gVar == null) {
                gVar = m52879a(lVar, _getReferencedIfPresent.getClass());
            }
            AbstractC5004e eVar = this._valueTypeSerializer;
            if (eVar != null) {
                gVar.serializeWithType(_getReferencedIfPresent, jsonGenerator, lVar, eVar);
            } else {
                gVar.serialize(_getReferencedIfPresent, jsonGenerator, lVar);
            }
        } else if (this._unwrapper == null) {
            lVar.defaultSerializeNull(jsonGenerator);
        }
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4926g
    public void serializeWithType(T t, JsonGenerator jsonGenerator, AbstractC5020l lVar, AbstractC5004e eVar) throws IOException {
        Object _getReferencedIfPresent = _getReferencedIfPresent(t);
        if (_getReferencedIfPresent != null) {
            AbstractC4926g<Object> gVar = this._valueSerializer;
            if (gVar == null) {
                gVar = m52879a(lVar, _getReferencedIfPresent.getClass());
            }
            gVar.serializeWithType(_getReferencedIfPresent, jsonGenerator, lVar, eVar);
        } else if (this._unwrapper == null) {
            lVar.defaultSerializeNull(jsonGenerator);
        }
    }

    @Override // com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.AbstractC4926g, com.fasterxml.jackson.databind.jsonFormatVisitors.AbstractC4981d
    public void acceptJsonFormatVisitor(AbstractC4983f fVar, JavaType javaType) throws JsonMappingException {
        AbstractC4926g<Object> gVar = this._valueSerializer;
        if (gVar == null) {
            gVar = m52880a(fVar.mo53261a(), this._referredType, this._property);
            NameTransformer nameTransformer = this._unwrapper;
            if (nameTransformer != null) {
                gVar = gVar.unwrappingSerializer(nameTransformer);
            }
        }
        gVar.acceptJsonFormatVisitor(fVar, this._referredType);
    }

    /* renamed from: a */
    private final AbstractC4926g<Object> m52879a(AbstractC5020l lVar, Class<?> cls) throws JsonMappingException {
        AbstractC4926g<Object> gVar;
        AbstractC4926g<Object> a = this._dynamicSerializers.mo52936a(cls);
        if (a != null) {
            return a;
        }
        if (this._referredType.hasGenericTypes()) {
            gVar = lVar.findValueSerializer(lVar.constructSpecializedType(this._referredType, cls), this._property);
        } else {
            gVar = lVar.findValueSerializer(cls, this._property);
        }
        NameTransformer nameTransformer = this._unwrapper;
        if (nameTransformer != null) {
            gVar = gVar.unwrappingSerializer(nameTransformer);
        }
        AbstractC4926g<Object> gVar2 = gVar;
        this._dynamicSerializers = this._dynamicSerializers.mo52935b(cls, gVar2);
        return gVar2;
    }

    /* renamed from: a */
    private final AbstractC4926g<Object> m52880a(AbstractC5020l lVar, JavaType javaType, BeanProperty beanProperty) throws JsonMappingException {
        return lVar.findValueSerializer(javaType, beanProperty);
    }
}
