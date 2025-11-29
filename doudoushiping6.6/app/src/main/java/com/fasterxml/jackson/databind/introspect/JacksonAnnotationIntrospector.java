package com.fasterxml.jackson.databind.introspect;

import com.fasterxml.jackson.annotation.AbstractC4737aa;
import com.fasterxml.jackson.annotation.AbstractC4741c;
import com.fasterxml.jackson.annotation.AbstractC4742d;
import com.fasterxml.jackson.annotation.AbstractC4743e;
import com.fasterxml.jackson.annotation.AbstractC4744f;
import com.fasterxml.jackson.annotation.AbstractC4745g;
import com.fasterxml.jackson.annotation.AbstractC4746h;
import com.fasterxml.jackson.annotation.AbstractC4747i;
import com.fasterxml.jackson.annotation.AbstractC4748j;
import com.fasterxml.jackson.annotation.AbstractC4749k;
import com.fasterxml.jackson.annotation.AbstractC4750l;
import com.fasterxml.jackson.annotation.AbstractC4751m;
import com.fasterxml.jackson.annotation.AbstractC4752n;
import com.fasterxml.jackson.annotation.AbstractC4753o;
import com.fasterxml.jackson.annotation.AbstractC4754p;
import com.fasterxml.jackson.annotation.AbstractC4755q;
import com.fasterxml.jackson.annotation.AbstractC4756r;
import com.fasterxml.jackson.annotation.AbstractC4757s;
import com.fasterxml.jackson.annotation.AbstractC4758t;
import com.fasterxml.jackson.annotation.AbstractC4759u;
import com.fasterxml.jackson.annotation.AbstractC4760v;
import com.fasterxml.jackson.annotation.AbstractC4762w;
import com.fasterxml.jackson.annotation.AbstractC4763x;
import com.fasterxml.jackson.annotation.AbstractC4764y;
import com.fasterxml.jackson.annotation.AbstractC4765z;
import com.fasterxml.jackson.annotation.JacksonInject;
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSetter;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import com.fasterxml.jackson.core.Version;
import com.fasterxml.jackson.databind.AbstractC4869d;
import com.fasterxml.jackson.databind.AbstractC4926g;
import com.fasterxml.jackson.databind.AbstractC4928h;
import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.PropertyMetadata;
import com.fasterxml.jackson.databind.PropertyName;
import com.fasterxml.jackson.databind.annotation.AbstractC4851b;
import com.fasterxml.jackson.databind.annotation.AbstractC4854c;
import com.fasterxml.jackson.databind.annotation.AbstractC4855d;
import com.fasterxml.jackson.databind.annotation.AbstractC4856e;
import com.fasterxml.jackson.databind.annotation.AbstractC4858f;
import com.fasterxml.jackson.databind.annotation.AbstractC4859g;
import com.fasterxml.jackson.databind.annotation.AbstractC4860h;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.cfg.AbstractC4867c;
import com.fasterxml.jackson.databind.cfg.C4868d;
import com.fasterxml.jackson.databind.cfg.MapperConfig;
import com.fasterxml.jackson.databind.ext.AbstractC4922a;
import com.fasterxml.jackson.databind.jsontype.AbstractC5002c;
import com.fasterxml.jackson.databind.jsontype.AbstractC5003d;
import com.fasterxml.jackson.databind.jsontype.NamedType;
import com.fasterxml.jackson.databind.jsontype.impl.C5013h;
import com.fasterxml.jackson.databind.ser.BeanPropertyWriter;
import com.fasterxml.jackson.databind.ser.VirtualBeanPropertyWriter;
import com.fasterxml.jackson.databind.ser.impl.AttributePropertyWriter;
import com.fasterxml.jackson.databind.ser.std.RawSerializer;
import com.fasterxml.jackson.databind.type.MapLikeType;
import com.fasterxml.jackson.databind.type.TypeFactory;
import com.fasterxml.jackson.databind.util.AbstractC5109i;
import com.fasterxml.jackson.databind.util.C5105g;
import com.fasterxml.jackson.databind.util.C5120r;
import com.fasterxml.jackson.databind.util.LRUMap;
import com.fasterxml.jackson.databind.util.NameTransformer;
import java.io.Closeable;
import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes3.dex */
public class JacksonAnnotationIntrospector extends AnnotationIntrospector implements Serializable {

    /* renamed from: a */
    private static final Class<? extends Annotation>[] f14718a = {JsonSerialize.class, AbstractC4737aa.class, JsonFormat.class, JsonTypeInfo.class, AbstractC4758t.class, AbstractC4764y.class, AbstractC4745g.class, AbstractC4754p.class};

    /* renamed from: b */
    private static final Class<? extends Annotation>[] f14719b = {AbstractC4854c.class, AbstractC4737aa.class, JsonFormat.class, JsonTypeInfo.class, AbstractC4764y.class, AbstractC4745g.class, AbstractC4754p.class, AbstractC4755q.class};

    /* renamed from: c */
    private static final AbstractC4922a f14720c;
    private static final long serialVersionUID = 1;
    protected transient LRUMap<Class<?>, Boolean> _annotationsInside = new LRUMap<>(48, 48);
    protected boolean _cfgConstructorPropertiesImpliesCreator = true;

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    @Deprecated
    public Class<?> findDeserializationContentType(AbstractC4937a aVar, JavaType javaType) {
        return null;
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    @Deprecated
    public Class<?> findDeserializationKeyType(AbstractC4937a aVar, JavaType javaType) {
        return null;
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    @Deprecated
    public Class<?> findDeserializationType(AbstractC4937a aVar, JavaType javaType) {
        return null;
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    @Deprecated
    public Class<?> findSerializationContentType(AbstractC4937a aVar, JavaType javaType) {
        return null;
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    @Deprecated
    public Class<?> findSerializationKeyType(AbstractC4937a aVar, JavaType javaType) {
        return null;
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    @Deprecated
    public Class<?> findSerializationType(AbstractC4937a aVar) {
        return null;
    }

    static {
        AbstractC4922a aVar;
        try {
            aVar = AbstractC4922a.m53568a();
        } catch (Throwable unused) {
            aVar = null;
        }
        f14720c = aVar;
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector, com.fasterxml.jackson.core.AbstractC4826l
    public Version version() {
        return C4868d.f14528a;
    }

    protected Object readResolve() {
        if (this._annotationsInside == null) {
            this._annotationsInside = new LRUMap<>(48, 48);
        }
        return this;
    }

    public JacksonAnnotationIntrospector setConstructorPropertiesImpliesCreator(boolean z) {
        this._cfgConstructorPropertiesImpliesCreator = z;
        return this;
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    public boolean isAnnotationBundle(Annotation annotation) {
        Class<? extends Annotation> annotationType = annotation.annotationType();
        Boolean bool = this._annotationsInside.get(annotationType);
        if (bool == null) {
            bool = Boolean.valueOf(annotationType.getAnnotation(AbstractC4741c.class) != null);
            this._annotationsInside.putIfAbsent(annotationType, bool);
        }
        return bool.booleanValue();
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    @Deprecated
    public String findEnumValue(Enum<?> r3) {
        JsonProperty jsonProperty;
        String a;
        try {
            Field field = r3.getClass().getField(r3.name());
            if (!(field == null || (jsonProperty = (JsonProperty) field.getAnnotation(JsonProperty.class)) == null || (a = jsonProperty.m54883a()) == null)) {
                if (!a.isEmpty()) {
                    return a;
                }
            }
        } catch (NoSuchFieldException | SecurityException unused) {
        }
        return r3.name();
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    public String[] findEnumValues(Class<?> cls, Enum<?>[] enumArr, String[] strArr) {
        Field[] q;
        JsonProperty jsonProperty;
        HashMap hashMap = null;
        for (Field field : C5105g.m52751q(cls)) {
            if (field.isEnumConstant() && (jsonProperty = (JsonProperty) field.getAnnotation(JsonProperty.class)) != null) {
                String a = jsonProperty.m54883a();
                if (!a.isEmpty()) {
                    if (hashMap == null) {
                        hashMap = new HashMap();
                    }
                    hashMap.put(field.getName(), a);
                }
            }
        }
        if (hashMap != null) {
            int length = enumArr.length;
            for (int i = 0; i < length; i++) {
                String str = (String) hashMap.get(enumArr[i].name());
                if (str != null) {
                    strArr[i] = str;
                }
            }
        }
        return strArr;
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    public Enum<?> findDefaultEnumValue(Class<Enum<?>> cls) {
        return C5105g.m52783b(cls, AbstractC4747i.class);
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    public PropertyName findRootName(C4938b bVar) {
        AbstractC4759u uVar = (AbstractC4759u) _findAnnotation(bVar, AbstractC4759u.class);
        String str = null;
        if (uVar == null) {
            return null;
        }
        String b = uVar.m54843b();
        if (b == null || b.length() != 0) {
            str = b;
        }
        return PropertyName.construct(uVar.m54844a(), str);
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    public JsonIgnoreProperties.Value findPropertyIgnorals(AbstractC4937a aVar) {
        JsonIgnoreProperties jsonIgnoreProperties = (JsonIgnoreProperties) _findAnnotation(aVar, JsonIgnoreProperties.class);
        if (jsonIgnoreProperties == null) {
            return JsonIgnoreProperties.Value.empty();
        }
        return JsonIgnoreProperties.Value.from(jsonIgnoreProperties);
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    public Boolean isIgnorableType(C4938b bVar) {
        AbstractC4753o oVar = (AbstractC4753o) _findAnnotation(bVar, AbstractC4753o.class);
        if (oVar == null) {
            return null;
        }
        return Boolean.valueOf(oVar.m54851a());
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    public Object findFilterId(AbstractC4937a aVar) {
        AbstractC4748j jVar = (AbstractC4748j) _findAnnotation(aVar, AbstractC4748j.class);
        if (jVar == null) {
            return null;
        }
        String a = jVar.m54859a();
        if (a.length() > 0) {
            return a;
        }
        return null;
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    public Object findNamingStrategy(C4938b bVar) {
        AbstractC4855d dVar = (AbstractC4855d) _findAnnotation(bVar, AbstractC4855d.class);
        if (dVar == null) {
            return null;
        }
        return dVar.m53824a();
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    public String findClassDescription(C4938b bVar) {
        AbstractC4746h hVar = (AbstractC4746h) _findAnnotation(bVar, AbstractC4746h.class);
        if (hVar == null) {
            return null;
        }
        return hVar.m54860a();
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [com.fasterxml.jackson.databind.introspect.VisibilityChecker, com.fasterxml.jackson.databind.introspect.VisibilityChecker<?>] */
    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    public VisibilityChecker<?> findAutoDetectVisibility(C4938b bVar, VisibilityChecker<?> visibilityChecker) {
        JsonAutoDetect jsonAutoDetect = (JsonAutoDetect) _findAnnotation(bVar, JsonAutoDetect.class);
        return jsonAutoDetect == null ? visibilityChecker : visibilityChecker.with(jsonAutoDetect);
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    public String findImplicitPropertyName(AnnotatedMember annotatedMember) {
        PropertyName _findConstructorName = _findConstructorName(annotatedMember);
        if (_findConstructorName == null) {
            return null;
        }
        return _findConstructorName.getSimpleName();
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    public List<PropertyName> findPropertyAliases(AbstractC4937a aVar) {
        AbstractC4742d dVar = (AbstractC4742d) _findAnnotation(aVar, AbstractC4742d.class);
        if (dVar == null) {
            return null;
        }
        String[] a = dVar.m54864a();
        int length = a.length;
        if (length == 0) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList(length);
        for (String str : a) {
            arrayList.add(PropertyName.construct(str));
        }
        return arrayList;
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    public boolean hasIgnoreMarker(AnnotatedMember annotatedMember) {
        return _isIgnorable(annotatedMember);
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    public Boolean hasRequiredMarker(AnnotatedMember annotatedMember) {
        JsonProperty jsonProperty = (JsonProperty) _findAnnotation(annotatedMember, JsonProperty.class);
        if (jsonProperty != null) {
            return Boolean.valueOf(jsonProperty.m54882b());
        }
        return null;
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    public JsonProperty.Access findPropertyAccess(AbstractC4937a aVar) {
        JsonProperty jsonProperty = (JsonProperty) _findAnnotation(aVar, JsonProperty.class);
        if (jsonProperty != null) {
            return jsonProperty.m54879e();
        }
        return null;
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    public String findPropertyDescription(AbstractC4937a aVar) {
        AbstractC4756r rVar = (AbstractC4756r) _findAnnotation(aVar, AbstractC4756r.class);
        if (rVar == null) {
            return null;
        }
        return rVar.m54848a();
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    public Integer findPropertyIndex(AbstractC4937a aVar) {
        int c;
        JsonProperty jsonProperty = (JsonProperty) _findAnnotation(aVar, JsonProperty.class);
        if (jsonProperty == null || (c = jsonProperty.m54881c()) == -1) {
            return null;
        }
        return Integer.valueOf(c);
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    public String findPropertyDefaultValue(AbstractC4937a aVar) {
        JsonProperty jsonProperty = (JsonProperty) _findAnnotation(aVar, JsonProperty.class);
        if (jsonProperty == null) {
            return null;
        }
        String d = jsonProperty.m54880d();
        if (d.isEmpty()) {
            return null;
        }
        return d;
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    public JsonFormat.Value findFormat(AbstractC4937a aVar) {
        JsonFormat jsonFormat = (JsonFormat) _findAnnotation(aVar, JsonFormat.class);
        if (jsonFormat == null) {
            return null;
        }
        return new JsonFormat.Value(jsonFormat);
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    public AnnotationIntrospector.ReferenceProperty findReferenceType(AnnotatedMember annotatedMember) {
        AbstractC4754p pVar = (AbstractC4754p) _findAnnotation(annotatedMember, AbstractC4754p.class);
        if (pVar != null) {
            return AnnotationIntrospector.ReferenceProperty.m53880a(pVar.m54850a());
        }
        AbstractC4745g gVar = (AbstractC4745g) _findAnnotation(annotatedMember, AbstractC4745g.class);
        if (gVar != null) {
            return AnnotationIntrospector.ReferenceProperty.m53878b(gVar.m54861a());
        }
        return null;
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    public NameTransformer findUnwrappingNameTransformer(AnnotatedMember annotatedMember) {
        AbstractC4764y yVar = (AbstractC4764y) _findAnnotation(annotatedMember, AbstractC4764y.class);
        if (yVar == null || !yVar.m54838a()) {
            return null;
        }
        return NameTransformer.simpleTransformer(yVar.m54837b(), yVar.m54836c());
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    public JacksonInject.Value findInjectableValue(AnnotatedMember annotatedMember) {
        String str;
        JacksonInject jacksonInject = (JacksonInject) _findAnnotation(annotatedMember, JacksonInject.class);
        if (jacksonInject == null) {
            return null;
        }
        JacksonInject.Value from = JacksonInject.Value.from(jacksonInject);
        if (from.hasId()) {
            return from;
        }
        if (!(annotatedMember instanceof AnnotatedMethod)) {
            str = annotatedMember.getRawType().getName();
        } else {
            AnnotatedMethod annotatedMethod = (AnnotatedMethod) annotatedMember;
            if (annotatedMethod.getParameterCount() == 0) {
                str = annotatedMember.getRawType().getName();
            } else {
                str = annotatedMethod.getRawParameterType(0).getName();
            }
        }
        return from.withId(str);
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    @Deprecated
    public Object findInjectableValueId(AnnotatedMember annotatedMember) {
        JacksonInject.Value findInjectableValue = findInjectableValue(annotatedMember);
        if (findInjectableValue == null) {
            return null;
        }
        return findInjectableValue.getId();
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    public Class<?>[] findViews(AbstractC4937a aVar) {
        AbstractC4737aa aaVar = (AbstractC4737aa) _findAnnotation(aVar, AbstractC4737aa.class);
        if (aaVar == null) {
            return null;
        }
        return aaVar.m54869a();
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    public AnnotatedMethod resolveSetterConflict(MapperConfig<?> mapperConfig, AnnotatedMethod annotatedMethod, AnnotatedMethod annotatedMethod2) {
        Class<?> rawParameterType = annotatedMethod.getRawParameterType(0);
        Class<?> rawParameterType2 = annotatedMethod2.getRawParameterType(0);
        if (rawParameterType.isPrimitive()) {
            if (!rawParameterType2.isPrimitive()) {
                return annotatedMethod;
            }
        } else if (rawParameterType2.isPrimitive()) {
            return annotatedMethod2;
        }
        if (rawParameterType == String.class) {
            if (rawParameterType2 != String.class) {
                return annotatedMethod;
            }
            return null;
        } else if (rawParameterType2 == String.class) {
            return annotatedMethod2;
        } else {
            return null;
        }
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    public AbstractC5003d<?> findTypeResolver(MapperConfig<?> mapperConfig, C4938b bVar, JavaType javaType) {
        return _findTypeResolver(mapperConfig, bVar, javaType);
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    public AbstractC5003d<?> findPropertyTypeResolver(MapperConfig<?> mapperConfig, AnnotatedMember annotatedMember, JavaType javaType) {
        if (javaType.isContainerType() || javaType.isReferenceType()) {
            return null;
        }
        return _findTypeResolver(mapperConfig, annotatedMember, javaType);
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    public AbstractC5003d<?> findPropertyContentTypeResolver(MapperConfig<?> mapperConfig, AnnotatedMember annotatedMember, JavaType javaType) {
        if (javaType.getContentType() != null) {
            return _findTypeResolver(mapperConfig, annotatedMember, javaType);
        }
        throw new IllegalArgumentException("Must call method with a container or reference type (got " + javaType + ")");
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    public List<NamedType> findSubtypes(AbstractC4937a aVar) {
        AbstractC4760v vVar = (AbstractC4760v) _findAnnotation(aVar, AbstractC4760v.class);
        if (vVar == null) {
            return null;
        }
        AbstractC4760v.AbstractC4761a[] a = vVar.m54842a();
        ArrayList arrayList = new ArrayList(a.length);
        for (AbstractC4760v.AbstractC4761a aVar2 : a) {
            arrayList.add(new NamedType(aVar2.m54841a(), aVar2.m54840b()));
        }
        return arrayList;
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    public String findTypeName(C4938b bVar) {
        AbstractC4763x xVar = (AbstractC4763x) _findAnnotation(bVar, AbstractC4763x.class);
        if (xVar == null) {
            return null;
        }
        return xVar.m54839a();
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    public Boolean isTypeId(AnnotatedMember annotatedMember) {
        return Boolean.valueOf(_hasAnnotation(annotatedMember, AbstractC4762w.class));
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    public C4954n findObjectIdInfo(AbstractC4937a aVar) {
        AbstractC4750l lVar = (AbstractC4750l) _findAnnotation(aVar, AbstractC4750l.class);
        if (lVar == null || lVar.m54856b() == ObjectIdGenerators.None.class) {
            return null;
        }
        return new C4954n(PropertyName.construct(lVar.m54857a()), lVar.m54854d(), lVar.m54856b(), lVar.m54855c());
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    public C4954n findObjectReferenceInfo(AbstractC4937a aVar, C4954n nVar) {
        AbstractC4751m mVar = (AbstractC4751m) _findAnnotation(aVar, AbstractC4751m.class);
        if (mVar == null) {
            return nVar;
        }
        if (nVar == null) {
            nVar = C4954n.m53413a();
        }
        return nVar.m53412a(mVar.m54853a());
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    public Object findSerializer(AbstractC4937a aVar) {
        Class<? extends AbstractC4926g> a;
        JsonSerialize jsonSerialize = (JsonSerialize) _findAnnotation(aVar, JsonSerialize.class);
        if (jsonSerialize != null && (a = jsonSerialize.m53858a()) != AbstractC4926g.AbstractC4927a.class) {
            return a;
        }
        AbstractC4758t tVar = (AbstractC4758t) _findAnnotation(aVar, AbstractC4758t.class);
        if (tVar == null || !tVar.m54845a()) {
            return null;
        }
        return new RawSerializer(aVar.getRawType());
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    public Object findKeySerializer(AbstractC4937a aVar) {
        Class<? extends AbstractC4926g> c;
        JsonSerialize jsonSerialize = (JsonSerialize) _findAnnotation(aVar, JsonSerialize.class);
        if (jsonSerialize == null || (c = jsonSerialize.m53856c()) == AbstractC4926g.AbstractC4927a.class) {
            return null;
        }
        return c;
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    public Object findContentSerializer(AbstractC4937a aVar) {
        Class<? extends AbstractC4926g> b;
        JsonSerialize jsonSerialize = (JsonSerialize) _findAnnotation(aVar, JsonSerialize.class);
        if (jsonSerialize == null || (b = jsonSerialize.m53857b()) == AbstractC4926g.AbstractC4927a.class) {
            return null;
        }
        return b;
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    public Object findNullSerializer(AbstractC4937a aVar) {
        Class<? extends AbstractC4926g> d;
        JsonSerialize jsonSerialize = (JsonSerialize) _findAnnotation(aVar, JsonSerialize.class);
        if (jsonSerialize == null || (d = jsonSerialize.m53855d()) == AbstractC4926g.AbstractC4927a.class) {
            return null;
        }
        return d;
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    public JsonInclude.Value findPropertyInclusion(AbstractC4937a aVar) {
        JsonInclude jsonInclude = (JsonInclude) _findAnnotation(aVar, JsonInclude.class);
        JsonInclude.Value empty = jsonInclude == null ? JsonInclude.Value.empty() : JsonInclude.Value.from(jsonInclude);
        return empty.getValueInclusion() == JsonInclude.Include.USE_DEFAULTS ? m53538a(aVar, empty) : empty;
    }

    /* renamed from: a */
    private JsonInclude.Value m53538a(AbstractC4937a aVar, JsonInclude.Value value) {
        JsonSerialize jsonSerialize = (JsonSerialize) _findAnnotation(aVar, JsonSerialize.class);
        if (jsonSerialize != null) {
            int i = C49341.f14721a[jsonSerialize.m53848k().ordinal()];
            if (i == 1) {
                return value.withValueInclusion(JsonInclude.Include.ALWAYS);
            }
            if (i == 2) {
                return value.withValueInclusion(JsonInclude.Include.NON_NULL);
            }
            if (i == 3) {
                return value.withValueInclusion(JsonInclude.Include.NON_DEFAULT);
            }
            if (i == 4) {
                return value.withValueInclusion(JsonInclude.Include.NON_EMPTY);
            }
        }
        return value;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.fasterxml.jackson.databind.introspect.JacksonAnnotationIntrospector$1 */
    /* loaded from: classes3.dex */
    public static /* synthetic */ class C49341 {

        /* renamed from: a */
        static final /* synthetic */ int[] f14721a = new int[JsonSerialize.Inclusion.values().length];

        static {
            try {
                f14721a[JsonSerialize.Inclusion.ALWAYS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14721a[JsonSerialize.Inclusion.NON_NULL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14721a[JsonSerialize.Inclusion.NON_DEFAULT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f14721a[JsonSerialize.Inclusion.NON_EMPTY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f14721a[JsonSerialize.Inclusion.DEFAULT_INCLUSION.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    public JsonSerialize.Typing findSerializationTyping(AbstractC4937a aVar) {
        JsonSerialize jsonSerialize = (JsonSerialize) _findAnnotation(aVar, JsonSerialize.class);
        if (jsonSerialize == null) {
            return null;
        }
        return jsonSerialize.m53851h();
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    public Object findSerializationConverter(AbstractC4937a aVar) {
        JsonSerialize jsonSerialize = (JsonSerialize) _findAnnotation(aVar, JsonSerialize.class);
        if (jsonSerialize == null) {
            return null;
        }
        return _classIfExplicit(jsonSerialize.m53850i(), AbstractC5109i.AbstractC5110a.class);
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    public Object findSerializationContentConverter(AnnotatedMember annotatedMember) {
        JsonSerialize jsonSerialize = (JsonSerialize) _findAnnotation(annotatedMember, JsonSerialize.class);
        if (jsonSerialize == null) {
            return null;
        }
        return _classIfExplicit(jsonSerialize.m53849j(), AbstractC5109i.AbstractC5110a.class);
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    public JavaType refineSerializationType(MapperConfig<?> mapperConfig, AbstractC4937a aVar, JavaType javaType) throws JsonMappingException {
        JavaType javaType2;
        JavaType javaType3;
        TypeFactory typeFactory = mapperConfig.getTypeFactory();
        JsonSerialize jsonSerialize = (JsonSerialize) _findAnnotation(aVar, JsonSerialize.class);
        Class<?> _classIfExplicit = jsonSerialize == null ? null : _classIfExplicit(jsonSerialize.m53854e());
        if (_classIfExplicit != null) {
            if (javaType.hasRawClass(_classIfExplicit)) {
                javaType = javaType.withStaticTyping();
            } else {
                Class<?> rawClass = javaType.getRawClass();
                try {
                    if (_classIfExplicit.isAssignableFrom(rawClass)) {
                        javaType = typeFactory.constructGeneralizedType(javaType, _classIfExplicit);
                    } else if (rawClass.isAssignableFrom(_classIfExplicit)) {
                        javaType = typeFactory.constructSpecializedType(javaType, _classIfExplicit);
                    } else if (m53537a(rawClass, _classIfExplicit)) {
                        javaType = javaType.withStaticTyping();
                    } else {
                        throw new JsonMappingException((Closeable) null, String.format("Cannot refine serialization type %s into %s; types not related", javaType, _classIfExplicit.getName()));
                    }
                } catch (IllegalArgumentException e) {
                    throw new JsonMappingException((Closeable) null, String.format("Failed to widen type %s with annotation (value %s), from '%s': %s", javaType, _classIfExplicit.getName(), aVar.getName(), e.getMessage()), e);
                }
            }
        }
        if (javaType.isMapLikeType()) {
            JavaType keyType = javaType.getKeyType();
            Class<?> _classIfExplicit2 = jsonSerialize == null ? null : _classIfExplicit(jsonSerialize.m53853f());
            if (_classIfExplicit2 != null) {
                if (keyType.hasRawClass(_classIfExplicit2)) {
                    javaType3 = keyType.withStaticTyping();
                } else {
                    Class<?> rawClass2 = keyType.getRawClass();
                    try {
                        if (_classIfExplicit2.isAssignableFrom(rawClass2)) {
                            javaType3 = typeFactory.constructGeneralizedType(keyType, _classIfExplicit2);
                        } else if (rawClass2.isAssignableFrom(_classIfExplicit2)) {
                            javaType3 = typeFactory.constructSpecializedType(keyType, _classIfExplicit2);
                        } else if (m53537a(rawClass2, _classIfExplicit2)) {
                            javaType3 = keyType.withStaticTyping();
                        } else {
                            throw new JsonMappingException((Closeable) null, String.format("Cannot refine serialization key type %s into %s; types not related", keyType, _classIfExplicit2.getName()));
                        }
                    } catch (IllegalArgumentException e2) {
                        throw new JsonMappingException((Closeable) null, String.format("Failed to widen key type of %s with concrete-type annotation (value %s), from '%s': %s", javaType, _classIfExplicit2.getName(), aVar.getName(), e2.getMessage()), e2);
                    }
                }
                javaType = ((MapLikeType) javaType).withKeyType(javaType3);
            }
        }
        JavaType contentType = javaType.getContentType();
        if (contentType == null) {
            return javaType;
        }
        Class<?> _classIfExplicit3 = jsonSerialize == null ? null : _classIfExplicit(jsonSerialize.m53852g());
        if (_classIfExplicit3 == null) {
            return javaType;
        }
        if (contentType.hasRawClass(_classIfExplicit3)) {
            javaType2 = contentType.withStaticTyping();
        } else {
            Class<?> rawClass3 = contentType.getRawClass();
            try {
                if (_classIfExplicit3.isAssignableFrom(rawClass3)) {
                    javaType2 = typeFactory.constructGeneralizedType(contentType, _classIfExplicit3);
                } else if (rawClass3.isAssignableFrom(_classIfExplicit3)) {
                    javaType2 = typeFactory.constructSpecializedType(contentType, _classIfExplicit3);
                } else if (m53537a(rawClass3, _classIfExplicit3)) {
                    javaType2 = contentType.withStaticTyping();
                } else {
                    throw new JsonMappingException((Closeable) null, String.format("Cannot refine serialization content type %s into %s; types not related", contentType, _classIfExplicit3.getName()));
                }
            } catch (IllegalArgumentException e3) {
                throw new JsonMappingException((Closeable) null, String.format("Internal error: failed to refine value type of %s with concrete-type annotation (value %s), from '%s': %s", javaType, _classIfExplicit3.getName(), aVar.getName(), e3.getMessage()), e3);
            }
        }
        return javaType.withContentType(javaType2);
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    public String[] findSerializationPropertyOrder(C4938b bVar) {
        AbstractC4757s sVar = (AbstractC4757s) _findAnnotation(bVar, AbstractC4757s.class);
        if (sVar == null) {
            return null;
        }
        return sVar.m54847a();
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    public Boolean findSerializationSortAlphabetically(AbstractC4937a aVar) {
        return m53539a(aVar);
    }

    /* renamed from: a */
    private final Boolean m53539a(AbstractC4937a aVar) {
        AbstractC4757s sVar = (AbstractC4757s) _findAnnotation(aVar, AbstractC4757s.class);
        if (sVar == null || !sVar.m54846b()) {
            return null;
        }
        return Boolean.TRUE;
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    public void findAndAddVirtualProperties(MapperConfig<?> mapperConfig, C4938b bVar, List<BeanPropertyWriter> list) {
        AbstractC4851b bVar2 = (AbstractC4851b) _findAnnotation(bVar, AbstractC4851b.class);
        if (bVar2 != null) {
            boolean c = bVar2.m53845c();
            JavaType javaType = null;
            AbstractC4851b.AbstractC4852a[] a = bVar2.m53847a();
            int length = a.length;
            for (int i = 0; i < length; i++) {
                if (javaType == null) {
                    javaType = mapperConfig.constructType(Object.class);
                }
                BeanPropertyWriter _constructVirtualProperty = _constructVirtualProperty(a[i], mapperConfig, bVar, javaType);
                if (c) {
                    list.add(i, _constructVirtualProperty);
                } else {
                    list.add(_constructVirtualProperty);
                }
            }
            AbstractC4851b.AbstractC4853b[] b = bVar2.m53846b();
            int length2 = b.length;
            for (int i2 = 0; i2 < length2; i2++) {
                BeanPropertyWriter _constructVirtualProperty2 = _constructVirtualProperty(b[i2], mapperConfig, bVar);
                if (c) {
                    list.add(i2, _constructVirtualProperty2);
                } else {
                    list.add(_constructVirtualProperty2);
                }
            }
        }
    }

    protected BeanPropertyWriter _constructVirtualProperty(AbstractC4851b.AbstractC4852a aVar, MapperConfig<?> mapperConfig, C4938b bVar, JavaType javaType) {
        PropertyMetadata propertyMetadata = aVar.m53840e() ? PropertyMetadata.STD_REQUIRED : PropertyMetadata.STD_OPTIONAL;
        String a = aVar.m53844a();
        PropertyName _propertyName = _propertyName(aVar.m53843b(), aVar.m53842c());
        if (!_propertyName.hasSimpleName()) {
            _propertyName = PropertyName.construct(a);
        }
        return AttributePropertyWriter.construct(a, C5120r.m52683a(mapperConfig, new VirtualAnnotatedMember(bVar, bVar.getRawType(), a, javaType), _propertyName, propertyMetadata, aVar.m53841d()), bVar.m53529b(), javaType);
    }

    protected BeanPropertyWriter _constructVirtualProperty(AbstractC4851b.AbstractC4853b bVar, MapperConfig<?> mapperConfig, C4938b bVar2) {
        PropertyMetadata propertyMetadata = bVar.m53835e() ? PropertyMetadata.STD_REQUIRED : PropertyMetadata.STD_OPTIONAL;
        PropertyName _propertyName = _propertyName(bVar.m53838b(), bVar.m53837c());
        JavaType constructType = mapperConfig.constructType(bVar.m53834f());
        C5120r a = C5120r.m52683a(mapperConfig, new VirtualAnnotatedMember(bVar2, bVar2.getRawType(), _propertyName.getSimpleName(), constructType), _propertyName, propertyMetadata, bVar.m53836d());
        Class<? extends VirtualBeanPropertyWriter> a2 = bVar.m53839a();
        AbstractC4867c handlerInstantiator = mapperConfig.getHandlerInstantiator();
        VirtualBeanPropertyWriter a3 = handlerInstantiator == null ? null : handlerInstantiator.m53807a(mapperConfig, a2);
        if (a3 == null) {
            a3 = (VirtualBeanPropertyWriter) C5105g.m52781b(a2, mapperConfig.canOverrideAccessModifiers());
        }
        return a3.withConfig(mapperConfig, bVar2, a, constructType);
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    public PropertyName findNameForSerialization(AbstractC4937a aVar) {
        boolean z;
        AbstractC4749k kVar = (AbstractC4749k) _findAnnotation(aVar, AbstractC4749k.class);
        if (kVar != null) {
            String a = kVar.m54858a();
            if (!a.isEmpty()) {
                return PropertyName.construct(a);
            }
            z = true;
        } else {
            z = false;
        }
        JsonProperty jsonProperty = (JsonProperty) _findAnnotation(aVar, JsonProperty.class);
        if (jsonProperty != null) {
            return PropertyName.construct(jsonProperty.m54883a());
        }
        if (z || _hasOneOf(aVar, f14718a)) {
            return PropertyName.USE_DEFAULT;
        }
        return null;
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    public Boolean hasAsValue(AbstractC4937a aVar) {
        AbstractC4765z zVar = (AbstractC4765z) _findAnnotation(aVar, AbstractC4765z.class);
        if (zVar == null) {
            return null;
        }
        return Boolean.valueOf(zVar.m54835a());
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    public Boolean hasAnyGetter(AbstractC4937a aVar) {
        AbstractC4743e eVar = (AbstractC4743e) _findAnnotation(aVar, AbstractC4743e.class);
        if (eVar == null) {
            return null;
        }
        return Boolean.valueOf(eVar.m54863a());
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    @Deprecated
    public boolean hasAnyGetterAnnotation(AnnotatedMethod annotatedMethod) {
        return _hasAnnotation(annotatedMethod, AbstractC4743e.class);
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    @Deprecated
    public boolean hasAsValueAnnotation(AnnotatedMethod annotatedMethod) {
        AbstractC4765z zVar = (AbstractC4765z) _findAnnotation(annotatedMethod, AbstractC4765z.class);
        return zVar != null && zVar.m54835a();
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    public Object findDeserializer(AbstractC4937a aVar) {
        Class<? extends AbstractC4869d> a;
        AbstractC4854c cVar = (AbstractC4854c) _findAnnotation(aVar, AbstractC4854c.class);
        if (cVar == null || (a = cVar.m53833a()) == AbstractC4869d.AbstractC4870a.class) {
            return null;
        }
        return a;
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    public Object findKeyDeserializer(AbstractC4937a aVar) {
        Class<? extends AbstractC4928h> c;
        AbstractC4854c cVar = (AbstractC4854c) _findAnnotation(aVar, AbstractC4854c.class);
        if (cVar == null || (c = cVar.m53831c()) == AbstractC4928h.AbstractC4929a.class) {
            return null;
        }
        return c;
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    public Object findContentDeserializer(AbstractC4937a aVar) {
        Class<? extends AbstractC4869d> b;
        AbstractC4854c cVar = (AbstractC4854c) _findAnnotation(aVar, AbstractC4854c.class);
        if (cVar == null || (b = cVar.m53832b()) == AbstractC4869d.AbstractC4870a.class) {
            return null;
        }
        return b;
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    public Object findDeserializationConverter(AbstractC4937a aVar) {
        AbstractC4854c cVar = (AbstractC4854c) _findAnnotation(aVar, AbstractC4854c.class);
        if (cVar == null) {
            return null;
        }
        return _classIfExplicit(cVar.m53829e(), AbstractC5109i.AbstractC5110a.class);
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    public Object findDeserializationContentConverter(AnnotatedMember annotatedMember) {
        AbstractC4854c cVar = (AbstractC4854c) _findAnnotation(annotatedMember, AbstractC4854c.class);
        if (cVar == null) {
            return null;
        }
        return _classIfExplicit(cVar.m53828f(), AbstractC5109i.AbstractC5110a.class);
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    public JavaType refineDeserializationType(MapperConfig<?> mapperConfig, AbstractC4937a aVar, JavaType javaType) throws JsonMappingException {
        TypeFactory typeFactory = mapperConfig.getTypeFactory();
        AbstractC4854c cVar = (AbstractC4854c) _findAnnotation(aVar, AbstractC4854c.class);
        Class<?> _classIfExplicit = cVar == null ? null : _classIfExplicit(cVar.m53827g());
        if (_classIfExplicit != null && !javaType.hasRawClass(_classIfExplicit) && !m53540a(javaType, _classIfExplicit)) {
            try {
                javaType = typeFactory.constructSpecializedType(javaType, _classIfExplicit);
            } catch (IllegalArgumentException e) {
                throw new JsonMappingException((Closeable) null, String.format("Failed to narrow type %s with annotation (value %s), from '%s': %s", javaType, _classIfExplicit.getName(), aVar.getName(), e.getMessage()), e);
            }
        }
        if (javaType.isMapLikeType()) {
            JavaType keyType = javaType.getKeyType();
            Class<?> _classIfExplicit2 = cVar == null ? null : _classIfExplicit(cVar.m53826h());
            if (_classIfExplicit2 != null && !m53540a(keyType, _classIfExplicit2)) {
                try {
                    javaType = ((MapLikeType) javaType).withKeyType(typeFactory.constructSpecializedType(keyType, _classIfExplicit2));
                } catch (IllegalArgumentException e2) {
                    throw new JsonMappingException((Closeable) null, String.format("Failed to narrow key type of %s with concrete-type annotation (value %s), from '%s': %s", javaType, _classIfExplicit2.getName(), aVar.getName(), e2.getMessage()), e2);
                }
            }
        }
        JavaType contentType = javaType.getContentType();
        if (contentType == null) {
            return javaType;
        }
        Class<?> _classIfExplicit3 = cVar == null ? null : _classIfExplicit(cVar.m53825i());
        if (_classIfExplicit3 == null || m53540a(contentType, _classIfExplicit3)) {
            return javaType;
        }
        try {
            return javaType.withContentType(typeFactory.constructSpecializedType(contentType, _classIfExplicit3));
        } catch (IllegalArgumentException e3) {
            throw new JsonMappingException((Closeable) null, String.format("Failed to narrow value type of %s with concrete-type annotation (value %s), from '%s': %s", javaType, _classIfExplicit3.getName(), aVar.getName(), e3.getMessage()), e3);
        }
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    public Object findValueInstantiator(C4938b bVar) {
        AbstractC4860h hVar = (AbstractC4860h) _findAnnotation(bVar, AbstractC4860h.class);
        if (hVar == null) {
            return null;
        }
        return hVar.m53819a();
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    public Class<?> findPOJOBuilder(C4938b bVar) {
        AbstractC4854c cVar = (AbstractC4854c) _findAnnotation(bVar, AbstractC4854c.class);
        if (cVar == null) {
            return null;
        }
        return _classIfExplicit(cVar.m53830d());
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    public AbstractC4856e.C4857a findPOJOBuilderConfig(C4938b bVar) {
        AbstractC4856e eVar = (AbstractC4856e) _findAnnotation(bVar, AbstractC4856e.class);
        if (eVar == null) {
            return null;
        }
        return new AbstractC4856e.C4857a(eVar);
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    public PropertyName findNameForDeserialization(AbstractC4937a aVar) {
        boolean z;
        JsonSetter jsonSetter = (JsonSetter) _findAnnotation(aVar, JsonSetter.class);
        if (jsonSetter != null) {
            String a = jsonSetter.m54878a();
            if (!a.isEmpty()) {
                return PropertyName.construct(a);
            }
            z = true;
        } else {
            z = false;
        }
        JsonProperty jsonProperty = (JsonProperty) _findAnnotation(aVar, JsonProperty.class);
        if (jsonProperty != null) {
            return PropertyName.construct(jsonProperty.m54883a());
        }
        if (z || _hasOneOf(aVar, f14719b)) {
            return PropertyName.USE_DEFAULT;
        }
        return null;
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    public Boolean hasAnySetter(AbstractC4937a aVar) {
        AbstractC4744f fVar = (AbstractC4744f) _findAnnotation(aVar, AbstractC4744f.class);
        if (fVar == null) {
            return null;
        }
        return Boolean.valueOf(fVar.m54862a());
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    public JsonSetter.Value findSetterInfo(AbstractC4937a aVar) {
        return JsonSetter.Value.from((JsonSetter) _findAnnotation(aVar, JsonSetter.class));
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    public Boolean findMergeInfo(AbstractC4937a aVar) {
        AbstractC4755q qVar = (AbstractC4755q) _findAnnotation(aVar, AbstractC4755q.class);
        if (qVar == null) {
            return null;
        }
        return qVar.m54849a().asBoolean();
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    @Deprecated
    public boolean hasAnySetterAnnotation(AnnotatedMethod annotatedMethod) {
        return _hasAnnotation(annotatedMethod, AbstractC4744f.class);
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    @Deprecated
    public boolean hasCreatorAnnotation(AbstractC4937a aVar) {
        AbstractC4922a aVar2;
        Boolean b;
        JsonCreator jsonCreator = (JsonCreator) _findAnnotation(aVar, JsonCreator.class);
        if (jsonCreator != null) {
            return jsonCreator.m54911a() != JsonCreator.Mode.DISABLED;
        }
        if (!this._cfgConstructorPropertiesImpliesCreator || !(aVar instanceof AnnotatedConstructor) || (aVar2 = f14720c) == null || (b = aVar2.mo53563b(aVar)) == null) {
            return false;
        }
        return b.booleanValue();
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    @Deprecated
    public JsonCreator.Mode findCreatorBinding(AbstractC4937a aVar) {
        JsonCreator jsonCreator = (JsonCreator) _findAnnotation(aVar, JsonCreator.class);
        if (jsonCreator == null) {
            return null;
        }
        return jsonCreator.m54911a();
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    public JsonCreator.Mode findCreatorAnnotation(MapperConfig<?> mapperConfig, AbstractC4937a aVar) {
        AbstractC4922a aVar2;
        Boolean b;
        JsonCreator jsonCreator = (JsonCreator) _findAnnotation(aVar, JsonCreator.class);
        if (jsonCreator != null) {
            return jsonCreator.m54911a();
        }
        if (!this._cfgConstructorPropertiesImpliesCreator || !mapperConfig.isEnabled(MapperFeature.INFER_CREATOR_FROM_CONSTRUCTOR_PROPERTIES) || !(aVar instanceof AnnotatedConstructor) || (aVar2 = f14720c) == null || (b = aVar2.mo53563b(aVar)) == null || !b.booleanValue()) {
            return null;
        }
        return JsonCreator.Mode.PROPERTIES;
    }

    protected boolean _isIgnorable(AbstractC4937a aVar) {
        Boolean a;
        AbstractC4752n nVar = (AbstractC4752n) _findAnnotation(aVar, AbstractC4752n.class);
        if (nVar != null) {
            return nVar.m54852a();
        }
        AbstractC4922a aVar2 = f14720c;
        if (aVar2 == null || (a = aVar2.mo53566a(aVar)) == null) {
            return false;
        }
        return a.booleanValue();
    }

    protected Class<?> _classIfExplicit(Class<?> cls) {
        if (cls == null || C5105g.m52765f(cls)) {
            return null;
        }
        return cls;
    }

    protected Class<?> _classIfExplicit(Class<?> cls, Class<?> cls2) {
        Class<?> _classIfExplicit = _classIfExplicit(cls);
        if (_classIfExplicit == null || _classIfExplicit == cls2) {
            return null;
        }
        return _classIfExplicit;
    }

    protected PropertyName _propertyName(String str, String str2) {
        if (str.isEmpty()) {
            return PropertyName.USE_DEFAULT;
        }
        if (str2 == null || str2.isEmpty()) {
            return PropertyName.construct(str);
        }
        return PropertyName.construct(str, str2);
    }

    protected PropertyName _findConstructorName(AbstractC4937a aVar) {
        AbstractC4922a aVar2;
        PropertyName a;
        if (!(aVar instanceof AnnotatedParameter)) {
            return null;
        }
        AnnotatedParameter annotatedParameter = (AnnotatedParameter) aVar;
        if (annotatedParameter.getOwner() == null || (aVar2 = f14720c) == null || (a = aVar2.mo53567a(annotatedParameter)) == null) {
            return null;
        }
        return a;
    }

    /* JADX WARN: Type inference failed for: r5v2, types: [com.fasterxml.jackson.databind.jsontype.d] */
    protected AbstractC5003d<?> _findTypeResolver(MapperConfig<?> mapperConfig, AbstractC4937a aVar, JavaType javaType) {
        AbstractC5003d<?> dVar;
        JsonTypeInfo jsonTypeInfo = (JsonTypeInfo) _findAnnotation(aVar, JsonTypeInfo.class);
        AbstractC4859g gVar = (AbstractC4859g) _findAnnotation(aVar, AbstractC4859g.class);
        AbstractC5002c cVar = null;
        if (gVar != null) {
            if (jsonTypeInfo == null) {
                return null;
            }
            dVar = mapperConfig.typeResolverBuilderInstance(aVar, gVar.m53820a());
        } else if (jsonTypeInfo == null) {
            return null;
        } else {
            if (jsonTypeInfo.m54874a() == JsonTypeInfo.EnumC4734Id.NONE) {
                return _constructNoTypeResolverBuilder();
            }
            dVar = _constructStdTypeResolverBuilder();
        }
        AbstractC4858f fVar = (AbstractC4858f) _findAnnotation(aVar, AbstractC4858f.class);
        if (fVar != null) {
            cVar = mapperConfig.typeIdResolverInstance(aVar, fVar.m53821a());
        }
        if (cVar != null) {
            cVar.mo53230a(javaType);
        }
        ?? init = dVar.init(jsonTypeInfo.m54874a(), cVar);
        JsonTypeInfo.EnumC4733As b = jsonTypeInfo.m54873b();
        if (b == JsonTypeInfo.EnumC4733As.EXTERNAL_PROPERTY && (aVar instanceof C4938b)) {
            b = JsonTypeInfo.EnumC4733As.PROPERTY;
        }
        AbstractC5003d typeProperty = init.inclusion(b).typeProperty(jsonTypeInfo.m54872c());
        Class<?> d = jsonTypeInfo.m54871d();
        if (d != JsonTypeInfo.AbstractC4735a.class && !d.isAnnotation()) {
            typeProperty = typeProperty.defaultImpl(d);
        }
        return typeProperty.typeIdVisibility(jsonTypeInfo.m54870e());
    }

    protected C5013h _constructStdTypeResolverBuilder() {
        return new C5013h();
    }

    protected C5013h _constructNoTypeResolverBuilder() {
        return C5013h.noTypeInfoBuilder();
    }

    /* renamed from: a */
    private boolean m53537a(Class<?> cls, Class<?> cls2) {
        return cls.isPrimitive() ? cls == C5105g.m52756l(cls2) : cls2.isPrimitive() && cls2 == C5105g.m52756l(cls);
    }

    /* renamed from: a */
    private boolean m53540a(JavaType javaType, Class<?> cls) {
        if (javaType.isPrimitive()) {
            return javaType.hasRawClass(C5105g.m52756l(cls));
        }
        return cls.isPrimitive() && cls == C5105g.m52756l(javaType.getRawClass());
    }
}
