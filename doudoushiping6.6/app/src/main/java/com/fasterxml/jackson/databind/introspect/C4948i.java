package com.fasterxml.jackson.databind.introspect;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.databind.AbstractC4862b;
import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.PropertyName;
import com.fasterxml.jackson.databind.annotation.AbstractC4856e;
import com.fasterxml.jackson.databind.cfg.AbstractC4867c;
import com.fasterxml.jackson.databind.cfg.MapperConfig;
import com.fasterxml.jackson.databind.type.TypeBindings;
import com.fasterxml.jackson.databind.util.AbstractC5091a;
import com.fasterxml.jackson.databind.util.AbstractC5109i;
import com.fasterxml.jackson.databind.util.C5105g;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: com.fasterxml.jackson.databind.introspect.i */
/* loaded from: classes3.dex */
public class C4948i extends AbstractC4862b {

    /* renamed from: j */
    private static final Class<?>[] f14761j = new Class[0];

    /* renamed from: b */
    protected final C4955o f14762b;

    /* renamed from: c */
    protected final MapperConfig<?> f14763c;

    /* renamed from: d */
    protected final AnnotationIntrospector f14764d;

    /* renamed from: e */
    protected final C4938b f14765e;

    /* renamed from: f */
    protected Class<?>[] f14766f;

    /* renamed from: g */
    protected boolean f14767g;

    /* renamed from: h */
    protected List<AbstractC4949j> f14768h;

    /* renamed from: i */
    protected C4954n f14769i;

    protected C4948i(C4955o oVar, JavaType javaType, C4938b bVar) {
        super(javaType);
        this.f14762b = oVar;
        this.f14763c = oVar.m53406a();
        MapperConfig<?> mapperConfig = this.f14763c;
        if (mapperConfig == null) {
            this.f14764d = null;
        } else {
            this.f14764d = mapperConfig.getAnnotationIntrospector();
        }
        this.f14765e = bVar;
    }

    protected C4948i(MapperConfig<?> mapperConfig, JavaType javaType, C4938b bVar, List<AbstractC4949j> list) {
        super(javaType);
        this.f14762b = null;
        this.f14763c = mapperConfig;
        MapperConfig<?> mapperConfig2 = this.f14763c;
        if (mapperConfig2 == null) {
            this.f14764d = null;
        } else {
            this.f14764d = mapperConfig2.getAnnotationIntrospector();
        }
        this.f14765e = bVar;
        this.f14768h = list;
    }

    protected C4948i(C4955o oVar) {
        this(oVar, oVar.m53395b(), oVar.m53391c());
        this.f14769i = oVar.m53374m();
    }

    /* renamed from: a */
    public static C4948i m53460a(C4955o oVar) {
        return new C4948i(oVar);
    }

    /* renamed from: b */
    public static C4948i m53451b(C4955o oVar) {
        return new C4948i(oVar);
    }

    /* renamed from: a */
    public static C4948i m53464a(MapperConfig<?> mapperConfig, JavaType javaType, C4938b bVar) {
        return new C4948i(mapperConfig, javaType, bVar, Collections.emptyList());
    }

    /* renamed from: C */
    protected List<AbstractC4949j> m53468C() {
        if (this.f14768h == null) {
            this.f14768h = this.f14762b.m53387e();
        }
        return this.f14768h;
    }

    /* renamed from: a */
    public boolean m53458a(String str) {
        Iterator<AbstractC4949j> it2 = m53468C().iterator();
        while (it2.hasNext()) {
            if (it2.next().getName().equals(str)) {
                it2.remove();
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public boolean m53461a(AbstractC4949j jVar) {
        if (m53465a(jVar.mo52689a())) {
            return false;
        }
        m53468C().add(jVar);
        return true;
    }

    /* renamed from: a */
    public boolean m53465a(PropertyName propertyName) {
        return m53452b(propertyName) != null;
    }

    /* renamed from: b */
    public AbstractC4949j m53452b(PropertyName propertyName) {
        for (AbstractC4949j jVar : m53468C()) {
            if (jVar.mo52679b(propertyName)) {
                return jVar;
            }
        }
        return null;
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4862b
    /* renamed from: d */
    public C4938b mo53449d() {
        return this.f14765e;
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4862b
    /* renamed from: e */
    public C4954n mo53448e() {
        return this.f14769i;
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4862b
    /* renamed from: i */
    public List<AbstractC4949j> mo53444i() {
        return m53468C();
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4862b
    @Deprecated
    /* renamed from: s */
    public AnnotatedMethod mo53434s() {
        C4955o oVar = this.f14762b;
        if (oVar == null) {
            return null;
        }
        return oVar.m53383g();
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4862b
    /* renamed from: p */
    public AnnotatedMember mo53437p() {
        C4955o oVar = this.f14762b;
        if (oVar == null) {
            return null;
        }
        return oVar.m53381h();
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4862b
    /* renamed from: j */
    public Set<String> mo53443j() {
        C4955o oVar = this.f14762b;
        Set<String> l = oVar == null ? null : oVar.m53375l();
        return l == null ? Collections.emptySet() : l;
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4862b
    /* renamed from: f */
    public boolean mo53447f() {
        return this.f14765e.m53528c();
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4862b
    /* renamed from: h */
    public AbstractC5091a mo53445h() {
        return this.f14765e.m53529b();
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4862b
    @Deprecated
    /* renamed from: g */
    public TypeBindings mo53446g() {
        return this.f14522a.getBindings();
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4862b
    @Deprecated
    /* renamed from: a */
    public JavaType mo53456a(Type type) {
        if (type == null) {
            return null;
        }
        return this.f14763c.getTypeFactory().constructType(type, this.f14522a.getBindings());
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4862b
    /* renamed from: o */
    public AnnotatedConstructor mo53438o() {
        return this.f14765e.m53527d();
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4862b
    /* renamed from: r */
    public AnnotatedMember mo53435r() throws IllegalArgumentException {
        C4955o oVar = this.f14762b;
        if (oVar == null) {
            return null;
        }
        AnnotatedMethod k = oVar.m53376k();
        if (k != null) {
            Class<?> rawParameterType = k.getRawParameterType(0);
            if (rawParameterType == String.class || rawParameterType == Object.class) {
                return k;
            }
            throw new IllegalArgumentException(String.format("Invalid 'any-setter' annotation on method '%s()': first argument not of type String or Object, but %s", k.getName(), rawParameterType.getName()));
        }
        AnnotatedMember j = this.f14762b.m53377j();
        if (j == null) {
            return null;
        }
        if (Map.class.isAssignableFrom(j.getRawType())) {
            return j;
        }
        throw new IllegalArgumentException(String.format("Invalid 'any-setter' annotation on field '%s': type is not instance of java.util.Map", j.getName()));
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4862b
    /* renamed from: y */
    public Map<Object, AnnotatedMember> mo53430y() {
        C4955o oVar = this.f14762b;
        if (oVar != null) {
            return oVar.m53385f();
        }
        return Collections.emptyMap();
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4862b
    /* renamed from: m */
    public List<AnnotatedConstructor> mo53440m() {
        return this.f14765e.m53526e();
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4862b
    /* renamed from: a */
    public Object mo53454a(boolean z) {
        AnnotatedConstructor d = this.f14765e.m53527d();
        if (d == null) {
            return null;
        }
        if (z) {
            d.fixAccess(this.f14763c.isEnabled(MapperFeature.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
        }
        try {
            return d.getAnnotated().newInstance(new Object[0]);
        } catch (Exception e) {
            e = e;
            while (e.getCause() != null) {
                e = e.getCause();
            }
            C5105g.m52791a(e);
            C5105g.m52778b(e);
            throw new IllegalArgumentException("Failed to instantiate bean of type " + this.f14765e.getAnnotated().getName() + ": (" + e.getClass().getName() + ") " + C5105g.m52760h(e), e);
        }
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4862b
    /* renamed from: a */
    public AnnotatedMethod mo53457a(String str, Class<?>[] clsArr) {
        return this.f14765e.m53530a(str, clsArr);
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4862b
    /* renamed from: a */
    public JsonFormat.Value mo53467a(JsonFormat.Value value) {
        JsonFormat.Value findFormat;
        AnnotationIntrospector annotationIntrospector = this.f14764d;
        if (!(annotationIntrospector == null || (findFormat = annotationIntrospector.findFormat(this.f14765e)) == null)) {
            value = value == null ? findFormat : value.withOverrides(findFormat);
        }
        JsonFormat.Value defaultPropertyFormat = this.f14763c.getDefaultPropertyFormat(this.f14765e.getRawType());
        return defaultPropertyFormat != null ? value == null ? defaultPropertyFormat : value.withOverrides(defaultPropertyFormat) : value;
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4862b
    /* renamed from: B */
    public Class<?>[] mo53469B() {
        if (!this.f14767g) {
            this.f14767g = true;
            AnnotationIntrospector annotationIntrospector = this.f14764d;
            Class<?>[] findViews = annotationIntrospector == null ? null : annotationIntrospector.findViews(this.f14765e);
            if (findViews == null && !this.f14763c.isEnabled(MapperFeature.DEFAULT_VIEW_INCLUSION)) {
                findViews = f14761j;
            }
            this.f14766f = findViews;
        }
        return this.f14766f;
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4862b
    /* renamed from: v */
    public AbstractC5109i<Object, Object> mo53433v() {
        AnnotationIntrospector annotationIntrospector = this.f14764d;
        if (annotationIntrospector == null) {
            return null;
        }
        return m53459a(annotationIntrospector.findSerializationConverter(this.f14765e));
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4862b
    /* renamed from: a */
    public JsonInclude.Value mo53466a(JsonInclude.Value value) {
        JsonInclude.Value findPropertyInclusion;
        AnnotationIntrospector annotationIntrospector = this.f14764d;
        return (annotationIntrospector == null || (findPropertyInclusion = annotationIntrospector.findPropertyInclusion(this.f14765e)) == null) ? value : value == null ? findPropertyInclusion : value.withOverrides(findPropertyInclusion);
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4862b
    /* renamed from: q */
    public AnnotatedMember mo53436q() throws IllegalArgumentException {
        C4955o oVar = this.f14762b;
        AnnotatedMember i = oVar == null ? null : oVar.m53379i();
        if (i == null || Map.class.isAssignableFrom(i.getRawType())) {
            return i;
        }
        throw new IllegalArgumentException("Invalid 'any-getter' annotation on method " + i.getName() + "(): return type is not instance of java.util.Map");
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4862b
    /* renamed from: k */
    public List<AbstractC4949j> mo53442k() {
        ArrayList arrayList = null;
        HashSet hashSet = null;
        for (AbstractC4949j jVar : m53468C()) {
            AnnotationIntrospector.ReferenceProperty z = jVar.mo53324z();
            if (z != null && z.m53876d()) {
                String b = z.m53879b();
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    hashSet = new HashSet();
                    hashSet.add(b);
                } else if (!hashSet.add(b)) {
                    throw new IllegalArgumentException("Multiple back-reference properties with name '" + b + "'");
                }
                arrayList.add(jVar);
            }
        }
        return arrayList;
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4862b
    @Deprecated
    /* renamed from: l */
    public Map<String, AnnotatedMember> mo53441l() {
        List<AbstractC4949j> k = mo53442k();
        if (k == null) {
            return null;
        }
        HashMap hashMap = new HashMap();
        for (AbstractC4949j jVar : k) {
            hashMap.put(jVar.getName(), jVar.m53425v());
        }
        return hashMap;
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4862b
    /* renamed from: n */
    public List<AnnotatedMethod> mo53439n() {
        List<AnnotatedMethod> f = this.f14765e.m53525f();
        if (f.isEmpty()) {
            return f;
        }
        ArrayList arrayList = null;
        for (AnnotatedMethod annotatedMethod : f) {
            if (m53463a(annotatedMethod)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(annotatedMethod);
            }
        }
        return arrayList == null ? Collections.emptyList() : arrayList;
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4862b
    /* renamed from: a */
    public Constructor<?> mo53453a(Class<?>... clsArr) {
        for (AnnotatedConstructor annotatedConstructor : this.f14765e.m53526e()) {
            if (annotatedConstructor.getParameterCount() == 1) {
                Class<?> rawParameterType = annotatedConstructor.getRawParameterType(0);
                for (Class<?> cls : clsArr) {
                    if (cls == rawParameterType) {
                        return annotatedConstructor.getAnnotated();
                    }
                }
                continue;
            }
        }
        return null;
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4862b
    /* renamed from: b */
    public Method mo53450b(Class<?>... clsArr) {
        for (AnnotatedMethod annotatedMethod : this.f14765e.m53525f()) {
            if (m53463a(annotatedMethod) && annotatedMethod.getParameterCount() == 1) {
                Class<?> rawParameterType = annotatedMethod.getRawParameterType(0);
                for (Class<?> cls : clsArr) {
                    if (rawParameterType.isAssignableFrom(cls)) {
                        return annotatedMethod.getAnnotated();
                    }
                }
                continue;
            }
        }
        return null;
    }

    /* renamed from: a */
    protected boolean m53463a(AnnotatedMethod annotatedMethod) {
        Class<?> rawParameterType;
        if (!m53817b().isAssignableFrom(annotatedMethod.getRawReturnType())) {
            return false;
        }
        JsonCreator.Mode findCreatorAnnotation = this.f14764d.findCreatorAnnotation(this.f14763c, annotatedMethod);
        if (findCreatorAnnotation != null && findCreatorAnnotation != JsonCreator.Mode.DISABLED) {
            return true;
        }
        String name = annotatedMethod.getName();
        if (!"valueOf".equals(name) || annotatedMethod.getParameterCount() != 1) {
            return "fromString".equals(name) && annotatedMethod.getParameterCount() == 1 && ((rawParameterType = annotatedMethod.getRawParameterType(0)) == String.class || CharSequence.class.isAssignableFrom(rawParameterType));
        }
        return true;
    }

    @Deprecated
    /* renamed from: a */
    protected PropertyName m53462a(AnnotatedParameter annotatedParameter) {
        String findImplicitPropertyName;
        PropertyName findNameForDeserialization = this.f14764d.findNameForDeserialization(annotatedParameter);
        return ((findNameForDeserialization == null || findNameForDeserialization.isEmpty()) && (findImplicitPropertyName = this.f14764d.findImplicitPropertyName(annotatedParameter)) != null && !findImplicitPropertyName.isEmpty()) ? PropertyName.construct(findImplicitPropertyName) : findNameForDeserialization;
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4862b
    /* renamed from: z */
    public Class<?> mo53429z() {
        AnnotationIntrospector annotationIntrospector = this.f14764d;
        if (annotationIntrospector == null) {
            return null;
        }
        return annotationIntrospector.findPOJOBuilder(this.f14765e);
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4862b
    /* renamed from: A */
    public AbstractC4856e.C4857a mo53470A() {
        AnnotationIntrospector annotationIntrospector = this.f14764d;
        if (annotationIntrospector == null) {
            return null;
        }
        return annotationIntrospector.findPOJOBuilderConfig(this.f14765e);
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4862b
    /* renamed from: w */
    public AbstractC5109i<Object, Object> mo53432w() {
        AnnotationIntrospector annotationIntrospector = this.f14764d;
        if (annotationIntrospector == null) {
            return null;
        }
        return m53459a(annotationIntrospector.findDeserializationConverter(this.f14765e));
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4862b
    /* renamed from: x */
    public String mo53431x() {
        AnnotationIntrospector annotationIntrospector = this.f14764d;
        if (annotationIntrospector == null) {
            return null;
        }
        return annotationIntrospector.findClassDescription(this.f14765e);
    }

    @Deprecated
    /* renamed from: a */
    public LinkedHashMap<String, AnnotatedField> m53455a(Collection<String> collection, boolean z) {
        LinkedHashMap<String, AnnotatedField> linkedHashMap = new LinkedHashMap<>();
        for (AbstractC4949j jVar : m53468C()) {
            AnnotatedField r = jVar.mo52666r();
            if (r != null) {
                String name = jVar.getName();
                if (collection == null || !collection.contains(name)) {
                    linkedHashMap.put(name, r);
                }
            }
        }
        return linkedHashMap;
    }

    /* renamed from: a */
    protected AbstractC5109i<Object, Object> m53459a(Object obj) {
        AbstractC5109i<?, ?> iVar = null;
        if (obj == null) {
            return null;
        }
        if (obj instanceof AbstractC5109i) {
            return (AbstractC5109i) obj;
        }
        if (obj instanceof Class) {
            Class<?> cls = (Class) obj;
            if (cls == AbstractC5109i.AbstractC5110a.class || C5105g.m52765f(cls)) {
                return null;
            }
            if (AbstractC5109i.class.isAssignableFrom(cls)) {
                AbstractC4867c handlerInstantiator = this.f14763c.getHandlerInstantiator();
                if (handlerInstantiator != null) {
                    iVar = handlerInstantiator.m53800g(this.f14763c, this.f14765e, cls);
                }
                return iVar == null ? (AbstractC5109i) C5105g.m52781b(cls, this.f14763c.canOverrideAccessModifiers()) : iVar;
            }
            throw new IllegalStateException("AnnotationIntrospector returned Class " + cls.getName() + "; expected Class<Converter>");
        }
        throw new IllegalStateException("AnnotationIntrospector returned Converter definition of type " + obj.getClass().getName() + "; expected type Converter or Class<Converter> instead");
    }
}
