package com.fasterxml.jackson.databind.jsontype.impl;

import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.AbstractC4869d;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.deser.std.NullifyingDeserializer;
import com.fasterxml.jackson.databind.jsontype.AbstractC5000b;
import com.fasterxml.jackson.databind.jsontype.AbstractC5002c;
import com.fasterxml.jackson.databind.util.C5105g;
import java.io.IOException;
import java.io.Serializable;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes4.dex */
public abstract class TypeDeserializerBase extends AbstractC5000b implements Serializable {
    private static final long serialVersionUID = 1;
    protected final JavaType _baseType;
    protected final JavaType _defaultImpl;
    protected AbstractC4869d<Object> _defaultImplDeserializer;
    protected final Map<String, AbstractC4869d<Object>> _deserializers;
    protected final AbstractC5002c _idResolver;
    protected final BeanProperty _property;
    protected final boolean _typeIdVisible;
    protected final String _typePropertyName;

    @Override // com.fasterxml.jackson.databind.jsontype.AbstractC5000b
    public abstract AbstractC5000b forProperty(BeanProperty beanProperty);

    @Override // com.fasterxml.jackson.databind.jsontype.AbstractC5000b
    public abstract JsonTypeInfo.EnumC4733As getTypeInclusion();

    /* JADX INFO: Access modifiers changed from: protected */
    public TypeDeserializerBase(JavaType javaType, AbstractC5002c cVar, String str, boolean z, JavaType javaType2) {
        this._baseType = javaType;
        this._idResolver = cVar;
        this._typePropertyName = C5105g.m52792a(str);
        this._typeIdVisible = z;
        this._deserializers = new ConcurrentHashMap(16, 0.75f, 2);
        this._defaultImpl = javaType2;
        this._property = null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public TypeDeserializerBase(TypeDeserializerBase typeDeserializerBase, BeanProperty beanProperty) {
        this._baseType = typeDeserializerBase._baseType;
        this._idResolver = typeDeserializerBase._idResolver;
        this._typePropertyName = typeDeserializerBase._typePropertyName;
        this._typeIdVisible = typeDeserializerBase._typeIdVisible;
        this._deserializers = typeDeserializerBase._deserializers;
        this._defaultImpl = typeDeserializerBase._defaultImpl;
        this._defaultImplDeserializer = typeDeserializerBase._defaultImplDeserializer;
        this._property = beanProperty;
    }

    public String baseTypeName() {
        return this._baseType.getRawClass().getName();
    }

    @Override // com.fasterxml.jackson.databind.jsontype.AbstractC5000b
    public final String getPropertyName() {
        return this._typePropertyName;
    }

    @Override // com.fasterxml.jackson.databind.jsontype.AbstractC5000b
    public AbstractC5002c getTypeIdResolver() {
        return this._idResolver;
    }

    @Override // com.fasterxml.jackson.databind.jsontype.AbstractC5000b
    public Class<?> getDefaultImpl() {
        return C5105g.m52808a(this._defaultImpl);
    }

    public JavaType baseType() {
        return this._baseType;
    }

    public String toString() {
        return '[' + getClass().getName() + "; base-type:" + this._baseType + "; id-resolver: " + this._idResolver + ']';
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final AbstractC4869d<Object> _findDeserializer(DeserializationContext deserializationContext, String str) throws IOException {
        AbstractC4869d<Object> dVar;
        AbstractC4869d<Object> dVar2 = this._deserializers.get(str);
        if (dVar2 == null) {
            JavaType a = this._idResolver.mo53229a(deserializationContext, str);
            if (a == null) {
                dVar2 = _findDefaultImplDeserializer(deserializationContext);
                if (dVar2 == null) {
                    JavaType _handleUnknownTypeId = _handleUnknownTypeId(deserializationContext, str);
                    if (_handleUnknownTypeId == null) {
                        return null;
                    }
                    dVar = deserializationContext.findContextualValueDeserializer(_handleUnknownTypeId, this._property);
                }
                this._deserializers.put(str, dVar2);
            } else {
                JavaType javaType = this._baseType;
                if (javaType != null && javaType.getClass() == a.getClass() && !a.hasGenericTypes()) {
                    a = deserializationContext.getTypeFactory().constructSpecializedType(this._baseType, a.getRawClass());
                }
                dVar = deserializationContext.findContextualValueDeserializer(a, this._property);
            }
            dVar2 = dVar;
            this._deserializers.put(str, dVar2);
        }
        return dVar2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final AbstractC4869d<Object> _findDefaultImplDeserializer(DeserializationContext deserializationContext) throws IOException {
        AbstractC4869d<Object> dVar;
        JavaType javaType = this._defaultImpl;
        if (javaType == null) {
            if (!deserializationContext.isEnabled(DeserializationFeature.FAIL_ON_INVALID_SUBTYPE)) {
                return NullifyingDeserializer.instance;
            }
            return null;
        } else if (C5105g.m52765f(javaType.getRawClass())) {
            return NullifyingDeserializer.instance;
        } else {
            synchronized (this._defaultImpl) {
                if (this._defaultImplDeserializer == null) {
                    this._defaultImplDeserializer = deserializationContext.findContextualValueDeserializer(this._defaultImpl, this._property);
                }
                dVar = this._defaultImplDeserializer;
            }
            return dVar;
        }
    }

    @Deprecated
    protected Object _deserializeWithNativeTypeId(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        return _deserializeWithNativeTypeId(jsonParser, deserializationContext, jsonParser.mo52561ag());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Object _deserializeWithNativeTypeId(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj) throws IOException {
        AbstractC4869d<Object> dVar;
        if (obj == null) {
            dVar = _findDefaultImplDeserializer(deserializationContext);
            if (dVar == null) {
                return deserializationContext.reportInputMismatch(baseType(), "No (native) type id found when one was expected for polymorphic type handling", new Object[0]);
            }
        } else {
            dVar = _findDeserializer(deserializationContext, obj instanceof String ? (String) obj : String.valueOf(obj));
        }
        return dVar.deserialize(jsonParser, deserializationContext);
    }

    protected JavaType _handleUnknownTypeId(DeserializationContext deserializationContext, String str) throws IOException {
        String str2;
        String b = this._idResolver.mo53223b();
        if (b == null) {
            str2 = "type ids are not statically known";
        } else {
            str2 = "known type ids = " + b;
        }
        BeanProperty beanProperty = this._property;
        if (beanProperty != null) {
            str2 = String.format("%s (for POJO property '%s')", str2, beanProperty.getName());
        }
        return deserializationContext.handleUnknownTypeId(this._baseType, str, this._idResolver, str2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public JavaType _handleMissingTypeId(DeserializationContext deserializationContext, String str) throws IOException {
        return deserializationContext.handleMissingTypeId(this._baseType, this._idResolver, str);
    }
}
