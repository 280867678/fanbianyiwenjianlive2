package com.fasterxml.jackson.databind.jsontype.impl;

import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.SerializationConfig;
import com.fasterxml.jackson.databind.annotation.C4861i;
import com.fasterxml.jackson.databind.cfg.MapperConfig;
import com.fasterxml.jackson.databind.jsontype.AbstractC5000b;
import com.fasterxml.jackson.databind.jsontype.AbstractC5002c;
import com.fasterxml.jackson.databind.jsontype.AbstractC5003d;
import com.fasterxml.jackson.databind.jsontype.AbstractC5004e;
import com.fasterxml.jackson.databind.jsontype.NamedType;
import java.util.Collection;

/* renamed from: com.fasterxml.jackson.databind.jsontype.impl.h */
/* loaded from: classes3.dex */
public class C5013h implements AbstractC5003d<C5013h> {
    protected AbstractC5002c _customIdResolver;
    protected Class<?> _defaultImpl;
    protected JsonTypeInfo.EnumC4734Id _idType;
    protected JsonTypeInfo.EnumC4733As _includeAs;
    protected boolean _typeIdVisible = false;
    protected String _typeProperty;

    public C5013h() {
    }

    protected C5013h(JsonTypeInfo.EnumC4734Id id, JsonTypeInfo.EnumC4733As as, String str) {
        this._idType = id;
        this._includeAs = as;
        this._typeProperty = str;
    }

    public static C5013h noTypeInfoBuilder() {
        return new C5013h().init(JsonTypeInfo.EnumC4734Id.NONE, (AbstractC5002c) null);
    }

    @Override // com.fasterxml.jackson.databind.jsontype.AbstractC5003d
    public C5013h init(JsonTypeInfo.EnumC4734Id id, AbstractC5002c cVar) {
        if (id != null) {
            this._idType = id;
            this._customIdResolver = cVar;
            this._typeProperty = id.getDefaultPropertyName();
            return this;
        }
        throw new IllegalArgumentException("idType cannot be null");
    }

    @Override // com.fasterxml.jackson.databind.jsontype.AbstractC5003d
    public AbstractC5004e buildTypeSerializer(SerializationConfig serializationConfig, JavaType javaType, Collection<NamedType> collection) {
        if (this._idType == JsonTypeInfo.EnumC4734Id.NONE || javaType.isPrimitive()) {
            return null;
        }
        AbstractC5002c idResolver = idResolver(serializationConfig, javaType, collection, true, false);
        int i = C50141.f14846a[this._includeAs.ordinal()];
        if (i == 1) {
            return new C5006a(idResolver, null);
        }
        if (i == 2) {
            return new C5009d(idResolver, null, this._typeProperty);
        }
        if (i == 3) {
            return new C5010e(idResolver, null);
        }
        if (i == 4) {
            return new C5008c(idResolver, null, this._typeProperty);
        }
        if (i == 5) {
            return new C5007b(idResolver, null, this._typeProperty);
        }
        throw new IllegalStateException("Do not know how to construct standard type serializer for inclusion type: " + this._includeAs);
    }

    @Override // com.fasterxml.jackson.databind.jsontype.AbstractC5003d
    public AbstractC5000b buildTypeDeserializer(DeserializationConfig deserializationConfig, JavaType javaType, Collection<NamedType> collection) {
        if (this._idType == JsonTypeInfo.EnumC4734Id.NONE || javaType.isPrimitive()) {
            return null;
        }
        AbstractC5002c idResolver = idResolver(deserializationConfig, javaType, collection, false, true);
        JavaType defineDefaultImpl = defineDefaultImpl(deserializationConfig, javaType);
        int i = C50141.f14846a[this._includeAs.ordinal()];
        if (i == 1) {
            return new AsArrayTypeDeserializer(javaType, idResolver, this._typeProperty, this._typeIdVisible, defineDefaultImpl);
        }
        if (i != 2) {
            if (i == 3) {
                return new AsWrapperTypeDeserializer(javaType, idResolver, this._typeProperty, this._typeIdVisible, defineDefaultImpl);
            }
            if (i == 4) {
                return new AsExternalTypeDeserializer(javaType, idResolver, this._typeProperty, this._typeIdVisible, defineDefaultImpl);
            }
            if (i != 5) {
                throw new IllegalStateException("Do not know how to construct standard type serializer for inclusion type: " + this._includeAs);
            }
        }
        return new AsPropertyTypeDeserializer(javaType, idResolver, this._typeProperty, this._typeIdVisible, defineDefaultImpl, this._includeAs);
    }

    protected JavaType defineDefaultImpl(DeserializationConfig deserializationConfig, JavaType javaType) {
        Class<?> cls = this._defaultImpl;
        if (cls == null) {
            if (deserializationConfig.isEnabled(MapperFeature.USE_BASE_TYPE_AS_DEFAULT_IMPL) && !javaType.isAbstract()) {
                return javaType;
            }
        } else if (cls == Void.class || cls == C4861i.class) {
            return deserializationConfig.getTypeFactory().constructType(this._defaultImpl);
        } else {
            if (javaType.hasRawClass(cls)) {
                return javaType;
            }
            if (javaType.isTypeOrSuperTypeOf(this._defaultImpl)) {
                return deserializationConfig.getTypeFactory().constructSpecializedType(javaType, this._defaultImpl);
            }
        }
        return null;
    }

    @Override // com.fasterxml.jackson.databind.jsontype.AbstractC5003d
    public C5013h inclusion(JsonTypeInfo.EnumC4733As as) {
        if (as != null) {
            this._includeAs = as;
            return this;
        }
        throw new IllegalArgumentException("includeAs cannot be null");
    }

    @Override // com.fasterxml.jackson.databind.jsontype.AbstractC5003d
    public C5013h typeProperty(String str) {
        if (str == null || str.length() == 0) {
            str = this._idType.getDefaultPropertyName();
        }
        this._typeProperty = str;
        return this;
    }

    @Override // com.fasterxml.jackson.databind.jsontype.AbstractC5003d
    /* renamed from: defaultImpl  reason: avoid collision after fix types in other method */
    public C5013h defaultImpl2(Class<?> cls) {
        this._defaultImpl = cls;
        return this;
    }

    @Override // com.fasterxml.jackson.databind.jsontype.AbstractC5003d
    public C5013h typeIdVisibility(boolean z) {
        this._typeIdVisible = z;
        return this;
    }

    @Override // com.fasterxml.jackson.databind.jsontype.AbstractC5003d
    public Class<?> getDefaultImpl() {
        return this._defaultImpl;
    }

    public String getTypeProperty() {
        return this._typeProperty;
    }

    public boolean isTypeIdVisible() {
        return this._typeIdVisible;
    }

    protected AbstractC5002c idResolver(MapperConfig<?> mapperConfig, JavaType javaType, Collection<NamedType> collection, boolean z, boolean z2) {
        AbstractC5002c cVar = this._customIdResolver;
        if (cVar != null) {
            return cVar;
        }
        if (this._idType != null) {
            int i = C50141.f14847b[this._idType.ordinal()];
            if (i == 1) {
                return new C5011f(javaType, mapperConfig.getTypeFactory());
            }
            if (i == 2) {
                return new C5012g(javaType, mapperConfig.getTypeFactory());
            }
            if (i == 3) {
                return C5017k.m53228a(mapperConfig, javaType, collection, z, z2);
            }
            if (i == 4) {
                return null;
            }
            throw new IllegalStateException("Do not know how to construct standard type id resolver for idType: " + this._idType);
        }
        throw new IllegalStateException("Cannot build, 'init()' not yet called");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.fasterxml.jackson.databind.jsontype.impl.h$1 */
    /* loaded from: classes4.dex */
    public static /* synthetic */ class C50141 {

        /* renamed from: a */
        static final /* synthetic */ int[] f14846a;

        /* renamed from: b */
        static final /* synthetic */ int[] f14847b = new int[JsonTypeInfo.EnumC4734Id.values().length];

        static {
            try {
                f14847b[JsonTypeInfo.EnumC4734Id.CLASS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14847b[JsonTypeInfo.EnumC4734Id.MINIMAL_CLASS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14847b[JsonTypeInfo.EnumC4734Id.NAME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f14847b[JsonTypeInfo.EnumC4734Id.NONE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f14847b[JsonTypeInfo.EnumC4734Id.CUSTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f14846a = new int[JsonTypeInfo.EnumC4733As.values().length];
            try {
                f14846a[JsonTypeInfo.EnumC4733As.WRAPPER_ARRAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f14846a[JsonTypeInfo.EnumC4733As.PROPERTY.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f14846a[JsonTypeInfo.EnumC4733As.WRAPPER_OBJECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f14846a[JsonTypeInfo.EnumC4733As.EXTERNAL_PROPERTY.ordinal()] = 4;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f14846a[JsonTypeInfo.EnumC4733As.EXISTING_PROPERTY.ordinal()] = 5;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }
}
