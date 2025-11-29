package com.fasterxml.jackson.databind;

import com.fasterxml.jackson.annotation.JacksonInject;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSetter;
import com.fasterxml.jackson.core.AbstractC4826l;
import com.fasterxml.jackson.core.Version;
import com.fasterxml.jackson.databind.annotation.AbstractC4856e;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.cfg.MapperConfig;
import com.fasterxml.jackson.databind.introspect.AbstractC4937a;
import com.fasterxml.jackson.databind.introspect.AnnotatedMember;
import com.fasterxml.jackson.databind.introspect.AnnotatedMethod;
import com.fasterxml.jackson.databind.introspect.AnnotationIntrospectorPair;
import com.fasterxml.jackson.databind.introspect.C4938b;
import com.fasterxml.jackson.databind.introspect.C4954n;
import com.fasterxml.jackson.databind.introspect.NopAnnotationIntrospector;
import com.fasterxml.jackson.databind.introspect.VisibilityChecker;
import com.fasterxml.jackson.databind.jsontype.AbstractC5003d;
import com.fasterxml.jackson.databind.jsontype.NamedType;
import com.fasterxml.jackson.databind.ser.BeanPropertyWriter;
import com.fasterxml.jackson.databind.util.NameTransformer;
import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* loaded from: classes3.dex */
public abstract class AnnotationIntrospector implements AbstractC4826l, Serializable {
    public void findAndAddVirtualProperties(MapperConfig<?> mapperConfig, C4938b bVar, List<BeanPropertyWriter> list) {
    }

    public VisibilityChecker<?> findAutoDetectVisibility(C4938b bVar, VisibilityChecker<?> visibilityChecker) {
        return visibilityChecker;
    }

    public String findClassDescription(C4938b bVar) {
        return null;
    }

    public Object findContentDeserializer(AbstractC4937a aVar) {
        return null;
    }

    public Object findContentSerializer(AbstractC4937a aVar) {
        return null;
    }

    @Deprecated
    public JsonCreator.Mode findCreatorBinding(AbstractC4937a aVar) {
        return null;
    }

    public Enum<?> findDefaultEnumValue(Class<Enum<?>> cls) {
        return null;
    }

    public Object findDeserializationContentConverter(AnnotatedMember annotatedMember) {
        return null;
    }

    @Deprecated
    public Class<?> findDeserializationContentType(AbstractC4937a aVar, JavaType javaType) {
        return null;
    }

    public Object findDeserializationConverter(AbstractC4937a aVar) {
        return null;
    }

    @Deprecated
    public Class<?> findDeserializationKeyType(AbstractC4937a aVar, JavaType javaType) {
        return null;
    }

    @Deprecated
    public Class<?> findDeserializationType(AbstractC4937a aVar, JavaType javaType) {
        return null;
    }

    public Object findDeserializer(AbstractC4937a aVar) {
        return null;
    }

    public String[] findEnumValues(Class<?> cls, Enum<?>[] enumArr, String[] strArr) {
        return strArr;
    }

    public Object findFilterId(AbstractC4937a aVar) {
        return null;
    }

    @Deprecated
    public Boolean findIgnoreUnknownProperties(C4938b bVar) {
        return null;
    }

    public String findImplicitPropertyName(AnnotatedMember annotatedMember) {
        return null;
    }

    @Deprecated
    public Object findInjectableValueId(AnnotatedMember annotatedMember) {
        return null;
    }

    public Object findKeyDeserializer(AbstractC4937a aVar) {
        return null;
    }

    public Object findKeySerializer(AbstractC4937a aVar) {
        return null;
    }

    public Boolean findMergeInfo(AbstractC4937a aVar) {
        return null;
    }

    public PropertyName findNameForDeserialization(AbstractC4937a aVar) {
        return null;
    }

    public PropertyName findNameForSerialization(AbstractC4937a aVar) {
        return null;
    }

    public Object findNamingStrategy(C4938b bVar) {
        return null;
    }

    public Object findNullSerializer(AbstractC4937a aVar) {
        return null;
    }

    public C4954n findObjectIdInfo(AbstractC4937a aVar) {
        return null;
    }

    public C4954n findObjectReferenceInfo(AbstractC4937a aVar, C4954n nVar) {
        return nVar;
    }

    public Class<?> findPOJOBuilder(C4938b bVar) {
        return null;
    }

    public AbstractC4856e.C4857a findPOJOBuilderConfig(C4938b bVar) {
        return null;
    }

    @Deprecated
    public String[] findPropertiesToIgnore(AbstractC4937a aVar) {
        return null;
    }

    @Deprecated
    public String[] findPropertiesToIgnore(AbstractC4937a aVar, boolean z) {
        return null;
    }

    public JsonProperty.Access findPropertyAccess(AbstractC4937a aVar) {
        return null;
    }

    public List<PropertyName> findPropertyAliases(AbstractC4937a aVar) {
        return null;
    }

    public AbstractC5003d<?> findPropertyContentTypeResolver(MapperConfig<?> mapperConfig, AnnotatedMember annotatedMember, JavaType javaType) {
        return null;
    }

    public String findPropertyDefaultValue(AbstractC4937a aVar) {
        return null;
    }

    public String findPropertyDescription(AbstractC4937a aVar) {
        return null;
    }

    public Integer findPropertyIndex(AbstractC4937a aVar) {
        return null;
    }

    public AbstractC5003d<?> findPropertyTypeResolver(MapperConfig<?> mapperConfig, AnnotatedMember annotatedMember, JavaType javaType) {
        return null;
    }

    public ReferenceProperty findReferenceType(AnnotatedMember annotatedMember) {
        return null;
    }

    public PropertyName findRootName(C4938b bVar) {
        return null;
    }

    public Object findSerializationContentConverter(AnnotatedMember annotatedMember) {
        return null;
    }

    @Deprecated
    public Class<?> findSerializationContentType(AbstractC4937a aVar, JavaType javaType) {
        return null;
    }

    public Object findSerializationConverter(AbstractC4937a aVar) {
        return null;
    }

    @Deprecated
    public JsonInclude.Include findSerializationInclusion(AbstractC4937a aVar, JsonInclude.Include include) {
        return include;
    }

    @Deprecated
    public JsonInclude.Include findSerializationInclusionForContent(AbstractC4937a aVar, JsonInclude.Include include) {
        return include;
    }

    @Deprecated
    public Class<?> findSerializationKeyType(AbstractC4937a aVar, JavaType javaType) {
        return null;
    }

    public String[] findSerializationPropertyOrder(C4938b bVar) {
        return null;
    }

    public Boolean findSerializationSortAlphabetically(AbstractC4937a aVar) {
        return null;
    }

    @Deprecated
    public Class<?> findSerializationType(AbstractC4937a aVar) {
        return null;
    }

    public JsonSerialize.Typing findSerializationTyping(AbstractC4937a aVar) {
        return null;
    }

    public Object findSerializer(AbstractC4937a aVar) {
        return null;
    }

    public List<NamedType> findSubtypes(AbstractC4937a aVar) {
        return null;
    }

    public String findTypeName(C4938b bVar) {
        return null;
    }

    public AbstractC5003d<?> findTypeResolver(MapperConfig<?> mapperConfig, C4938b bVar, JavaType javaType) {
        return null;
    }

    public NameTransformer findUnwrappingNameTransformer(AnnotatedMember annotatedMember) {
        return null;
    }

    public Object findValueInstantiator(C4938b bVar) {
        return null;
    }

    public Class<?>[] findViews(AbstractC4937a aVar) {
        return null;
    }

    public PropertyName findWrapperName(AbstractC4937a aVar) {
        return null;
    }

    @Deprecated
    public boolean hasAnyGetterAnnotation(AnnotatedMethod annotatedMethod) {
        return false;
    }

    public Boolean hasAnySetter(AbstractC4937a aVar) {
        return null;
    }

    @Deprecated
    public boolean hasAnySetterAnnotation(AnnotatedMethod annotatedMethod) {
        return false;
    }

    @Deprecated
    public boolean hasAsValueAnnotation(AnnotatedMethod annotatedMethod) {
        return false;
    }

    @Deprecated
    public boolean hasCreatorAnnotation(AbstractC4937a aVar) {
        return false;
    }

    public boolean hasIgnoreMarker(AnnotatedMember annotatedMember) {
        return false;
    }

    public Boolean hasRequiredMarker(AnnotatedMember annotatedMember) {
        return null;
    }

    public boolean isAnnotationBundle(Annotation annotation) {
        return false;
    }

    public Boolean isIgnorableType(C4938b bVar) {
        return null;
    }

    public Boolean isTypeId(AnnotatedMember annotatedMember) {
        return null;
    }

    public JavaType refineDeserializationType(MapperConfig<?> mapperConfig, AbstractC4937a aVar, JavaType javaType) throws JsonMappingException {
        return javaType;
    }

    public JavaType refineSerializationType(MapperConfig<?> mapperConfig, AbstractC4937a aVar, JavaType javaType) throws JsonMappingException {
        return javaType;
    }

    public AnnotatedMethod resolveSetterConflict(MapperConfig<?> mapperConfig, AnnotatedMethod annotatedMethod, AnnotatedMethod annotatedMethod2) {
        return null;
    }

    @Override // com.fasterxml.jackson.core.AbstractC4826l
    public abstract Version version();

    /* loaded from: classes3.dex */
    public static class ReferenceProperty {

        /* renamed from: a */
        private final Type f14495a;

        /* renamed from: b */
        private final String f14496b;

        /* loaded from: classes4.dex */
        public enum Type {
            MANAGED_REFERENCE,
            BACK_REFERENCE
        }

        public ReferenceProperty(Type type, String str) {
            this.f14495a = type;
            this.f14496b = str;
        }

        /* renamed from: a */
        public static ReferenceProperty m53880a(String str) {
            return new ReferenceProperty(Type.MANAGED_REFERENCE, str);
        }

        /* renamed from: b */
        public static ReferenceProperty m53878b(String str) {
            return new ReferenceProperty(Type.BACK_REFERENCE, str);
        }

        /* renamed from: a */
        public Type m53881a() {
            return this.f14495a;
        }

        /* renamed from: b */
        public String m53879b() {
            return this.f14496b;
        }

        /* renamed from: c */
        public boolean m53877c() {
            return this.f14495a == Type.MANAGED_REFERENCE;
        }

        /* renamed from: d */
        public boolean m53876d() {
            return this.f14495a == Type.BACK_REFERENCE;
        }
    }

    public static AnnotationIntrospector nopInstance() {
        return NopAnnotationIntrospector.instance;
    }

    public static AnnotationIntrospector pair(AnnotationIntrospector annotationIntrospector, AnnotationIntrospector annotationIntrospector2) {
        return new AnnotationIntrospectorPair(annotationIntrospector, annotationIntrospector2);
    }

    public Collection<AnnotationIntrospector> allIntrospectors() {
        return Collections.singletonList(this);
    }

    public Collection<AnnotationIntrospector> allIntrospectors(Collection<AnnotationIntrospector> collection) {
        collection.add(this);
        return collection;
    }

    public JsonIgnoreProperties.Value findPropertyIgnorals(AbstractC4937a aVar) {
        return JsonIgnoreProperties.Value.empty();
    }

    public JacksonInject.Value findInjectableValue(AnnotatedMember annotatedMember) {
        Object findInjectableValueId = findInjectableValueId(annotatedMember);
        if (findInjectableValueId != null) {
            return JacksonInject.Value.forId(findInjectableValueId);
        }
        return null;
    }

    public JsonFormat.Value findFormat(AbstractC4937a aVar) {
        return JsonFormat.Value.empty();
    }

    public JsonInclude.Value findPropertyInclusion(AbstractC4937a aVar) {
        return JsonInclude.Value.empty();
    }

    public Boolean hasAsValue(AbstractC4937a aVar) {
        return (!(aVar instanceof AnnotatedMethod) || !hasAsValueAnnotation((AnnotatedMethod) aVar)) ? null : true;
    }

    public Boolean hasAnyGetter(AbstractC4937a aVar) {
        return (!(aVar instanceof AnnotatedMethod) || !hasAnyGetterAnnotation((AnnotatedMethod) aVar)) ? null : true;
    }

    @Deprecated
    public String findEnumValue(Enum<?> r1) {
        return r1.name();
    }

    public JsonSetter.Value findSetterInfo(AbstractC4937a aVar) {
        return JsonSetter.Value.empty();
    }

    public JsonCreator.Mode findCreatorAnnotation(MapperConfig<?> mapperConfig, AbstractC4937a aVar) {
        if (!hasCreatorAnnotation(aVar)) {
            return null;
        }
        JsonCreator.Mode findCreatorBinding = findCreatorBinding(aVar);
        return findCreatorBinding == null ? JsonCreator.Mode.DEFAULT : findCreatorBinding;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public <A extends Annotation> A _findAnnotation(AbstractC4937a aVar, Class<A> cls) {
        return (A) aVar.getAnnotation(cls);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean _hasAnnotation(AbstractC4937a aVar, Class<? extends Annotation> cls) {
        return aVar.hasAnnotation(cls);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean _hasOneOf(AbstractC4937a aVar, Class<? extends Annotation>[] clsArr) {
        return aVar.hasOneOf(clsArr);
    }
}
