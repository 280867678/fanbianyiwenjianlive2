package com.fasterxml.jackson.databind.introspect;

import com.fasterxml.jackson.annotation.JacksonInject;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.PropertyName;
import com.fasterxml.jackson.databind.PropertyNamingStrategy;
import com.fasterxml.jackson.databind.cfg.AbstractC4867c;
import com.fasterxml.jackson.databind.cfg.MapperConfig;
import com.fasterxml.jackson.databind.util.C5102d;
import com.fasterxml.jackson.databind.util.C5105g;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/* renamed from: com.fasterxml.jackson.databind.introspect.o */
/* loaded from: classes3.dex */
public class C4955o {

    /* renamed from: a */
    protected final MapperConfig<?> f14783a;

    /* renamed from: b */
    protected final boolean f14784b;

    /* renamed from: c */
    protected final boolean f14785c;

    /* renamed from: d */
    protected final JavaType f14786d;

    /* renamed from: e */
    protected final C4938b f14787e;

    /* renamed from: f */
    protected final VisibilityChecker<?> f14788f;

    /* renamed from: g */
    protected final AnnotationIntrospector f14789g;

    /* renamed from: h */
    protected final boolean f14790h;

    /* renamed from: i */
    protected final String f14791i;

    /* renamed from: j */
    protected boolean f14792j;

    /* renamed from: k */
    protected LinkedHashMap<String, C4956p> f14793k;

    /* renamed from: l */
    protected LinkedList<C4956p> f14794l;

    /* renamed from: m */
    protected LinkedList<AnnotatedMember> f14795m;

    /* renamed from: n */
    protected LinkedList<AnnotatedMethod> f14796n;

    /* renamed from: o */
    protected LinkedList<AnnotatedMember> f14797o;

    /* renamed from: p */
    protected LinkedList<AnnotatedMember> f14798p;

    /* renamed from: q */
    protected HashSet<String> f14799q;

    /* renamed from: r */
    protected LinkedHashMap<Object, AnnotatedMember> f14800r;

    /* JADX INFO: Access modifiers changed from: protected */
    public C4955o(MapperConfig<?> mapperConfig, boolean z, JavaType javaType, C4938b bVar, String str) {
        this.f14783a = mapperConfig;
        this.f14785c = mapperConfig.isEnabled(MapperFeature.USE_STD_BEAN_NAMING);
        this.f14784b = z;
        this.f14786d = javaType;
        this.f14787e = bVar;
        this.f14791i = str == null ? "set" : str;
        if (mapperConfig.isAnnotationProcessingEnabled()) {
            this.f14790h = true;
            this.f14789g = this.f14783a.getAnnotationIntrospector();
        } else {
            this.f14790h = false;
            this.f14789g = AnnotationIntrospector.nopInstance();
        }
        this.f14788f = this.f14783a.getDefaultVisibilityChecker(javaType.getRawClass(), bVar);
    }

    /* renamed from: a */
    public MapperConfig<?> m53406a() {
        return this.f14783a;
    }

    /* renamed from: b */
    public JavaType m53395b() {
        return this.f14786d;
    }

    /* renamed from: c */
    public C4938b m53391c() {
        return this.f14787e;
    }

    /* renamed from: d */
    public AnnotationIntrospector m53389d() {
        return this.f14789g;
    }

    /* renamed from: e */
    public List<AbstractC4949j> m53387e() {
        return new ArrayList(m53372o().values());
    }

    /* renamed from: f */
    public Map<Object, AnnotatedMember> m53385f() {
        if (!this.f14792j) {
            m53371p();
        }
        return this.f14800r;
    }

    @Deprecated
    /* renamed from: g */
    public AnnotatedMethod m53383g() {
        AnnotatedMember h = m53381h();
        if (h instanceof AnnotatedMethod) {
            return (AnnotatedMethod) h;
        }
        return null;
    }

    /* renamed from: h */
    public AnnotatedMember m53381h() {
        if (!this.f14792j) {
            m53371p();
        }
        LinkedList<AnnotatedMember> linkedList = this.f14798p;
        if (linkedList == null) {
            return null;
        }
        if (linkedList.size() > 1) {
            m53402a("Multiple 'as-value' properties defined (%s vs %s)", this.f14798p.get(0), this.f14798p.get(1));
        }
        return this.f14798p.get(0);
    }

    /* renamed from: i */
    public AnnotatedMember m53379i() {
        if (!this.f14792j) {
            m53371p();
        }
        LinkedList<AnnotatedMember> linkedList = this.f14795m;
        if (linkedList == null) {
            return null;
        }
        if (linkedList.size() > 1) {
            m53402a("Multiple 'any-getters' defined (%s vs %s)", this.f14795m.get(0), this.f14795m.get(1));
        }
        return this.f14795m.getFirst();
    }

    /* renamed from: j */
    public AnnotatedMember m53377j() {
        if (!this.f14792j) {
            m53371p();
        }
        LinkedList<AnnotatedMember> linkedList = this.f14797o;
        if (linkedList == null) {
            return null;
        }
        if (linkedList.size() > 1) {
            m53402a("Multiple 'any-setter' fields defined (%s vs %s)", this.f14797o.get(0), this.f14797o.get(1));
        }
        return this.f14797o.getFirst();
    }

    /* renamed from: k */
    public AnnotatedMethod m53376k() {
        if (!this.f14792j) {
            m53371p();
        }
        LinkedList<AnnotatedMethod> linkedList = this.f14796n;
        if (linkedList == null) {
            return null;
        }
        if (linkedList.size() > 1) {
            m53402a("Multiple 'any-setter' methods defined (%s vs %s)", this.f14796n.get(0), this.f14796n.get(1));
        }
        return this.f14796n.getFirst();
    }

    /* renamed from: l */
    public Set<String> m53375l() {
        return this.f14799q;
    }

    /* renamed from: m */
    public C4954n m53374m() {
        C4954n findObjectIdInfo = this.f14789g.findObjectIdInfo(this.f14787e);
        return findObjectIdInfo != null ? this.f14789g.findObjectReferenceInfo(this.f14787e, findObjectIdInfo) : findObjectIdInfo;
    }

    /* renamed from: n */
    public Class<?> m53373n() {
        return this.f14789g.findPOJOBuilder(this.f14787e);
    }

    /* renamed from: o */
    protected Map<String, C4956p> m53372o() {
        if (!this.f14792j) {
            m53371p();
        }
        return this.f14793k;
    }

    /* renamed from: p */
    protected void m53371p() {
        LinkedHashMap<String, C4956p> linkedHashMap = new LinkedHashMap<>();
        m53401a(linkedHashMap);
        m53390c(linkedHashMap);
        if (!this.f14787e.m53519l()) {
            m53393b(linkedHashMap);
        }
        m53388d(linkedHashMap);
        m53386e(linkedHashMap);
        m53384f(linkedHashMap);
        m53382g(linkedHashMap);
        for (C4956p pVar : linkedHashMap.values()) {
            pVar.m53335b(this.f14784b);
        }
        PropertyNamingStrategy q = m53370q();
        if (q != null) {
            m53399a(linkedHashMap, q);
        }
        for (C4956p pVar2 : linkedHashMap.values()) {
            pVar2.m53360L();
        }
        if (this.f14783a.isEnabled(MapperFeature.USE_WRAPPER_NAME_AS_PROPERTY_NAME)) {
            m53380h(linkedHashMap);
        }
        m53378i(linkedHashMap);
        this.f14793k = linkedHashMap;
        this.f14792j = true;
    }

    /* renamed from: a */
    protected void m53401a(Map<String, C4956p> map) {
        PropertyName propertyName;
        boolean z;
        PropertyName propertyName2;
        boolean z2;
        AnnotationIntrospector annotationIntrospector = this.f14789g;
        boolean z3 = !this.f14784b && !this.f14783a.isEnabled(MapperFeature.ALLOW_FINAL_FIELDS_AS_MUTATORS);
        boolean isEnabled = this.f14783a.isEnabled(MapperFeature.PROPAGATE_TRANSIENT_MARKER);
        for (AnnotatedField annotatedField : this.f14787e.m53520k()) {
            String findImplicitPropertyName = annotationIntrospector.findImplicitPropertyName(annotatedField);
            if (Boolean.TRUE.equals(annotationIntrospector.hasAsValue(annotatedField))) {
                if (this.f14798p == null) {
                    this.f14798p = new LinkedList<>();
                }
                this.f14798p.add(annotatedField);
            } else if (Boolean.TRUE.equals(annotationIntrospector.hasAnySetter(annotatedField))) {
                if (this.f14797o == null) {
                    this.f14797o = new LinkedList<>();
                }
                this.f14797o.add(annotatedField);
            } else {
                if (findImplicitPropertyName == null) {
                    findImplicitPropertyName = annotatedField.getName();
                }
                if (this.f14784b) {
                    propertyName = annotationIntrospector.findNameForSerialization(annotatedField);
                } else {
                    propertyName = annotationIntrospector.findNameForDeserialization(annotatedField);
                }
                boolean z4 = propertyName != null;
                if (!z4 || !propertyName.isEmpty()) {
                    propertyName2 = propertyName;
                    z = z4;
                } else {
                    propertyName2 = m53403a(findImplicitPropertyName);
                    z = false;
                }
                boolean z5 = propertyName2 != null;
                if (!z5) {
                    z5 = this.f14788f.isFieldVisible(annotatedField);
                }
                boolean hasIgnoreMarker = annotationIntrospector.hasIgnoreMarker(annotatedField);
                if (!annotatedField.isTransient() || z4) {
                    z2 = z5;
                } else {
                    if (isEnabled) {
                        hasIgnoreMarker = true;
                    }
                    z2 = false;
                }
                if (!z3 || propertyName2 != null || hasIgnoreMarker || !Modifier.isFinal(annotatedField.getModifiers())) {
                    m53396a(map, findImplicitPropertyName).m53354a(annotatedField, propertyName2, z, z2, hasIgnoreMarker);
                }
            }
        }
    }

    /* renamed from: b */
    protected void m53393b(Map<String, C4956p> map) {
        if (this.f14790h) {
            Iterator<AnnotatedConstructor> it2 = this.f14787e.m53526e().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                AnnotatedConstructor next = it2.next();
                if (this.f14794l == null) {
                    this.f14794l = new LinkedList<>();
                }
                int parameterCount = next.getParameterCount();
                for (int i = 0; i < parameterCount; i++) {
                    m53397a(map, next.getParameter(i));
                }
            }
            for (AnnotatedMethod annotatedMethod : this.f14787e.m53525f()) {
                if (this.f14794l == null) {
                    this.f14794l = new LinkedList<>();
                }
                int parameterCount2 = annotatedMethod.getParameterCount();
                for (int i2 = 0; i2 < parameterCount2; i2++) {
                    m53397a(map, annotatedMethod.getParameter(i2));
                }
            }
        }
    }

    /* renamed from: a */
    protected void m53397a(Map<String, C4956p> map, AnnotatedParameter annotatedParameter) {
        JsonCreator.Mode findCreatorAnnotation;
        String findImplicitPropertyName = this.f14789g.findImplicitPropertyName(annotatedParameter);
        if (findImplicitPropertyName == null) {
            findImplicitPropertyName = "";
        }
        PropertyName findNameForDeserialization = this.f14789g.findNameForDeserialization(annotatedParameter);
        boolean z = findNameForDeserialization != null && !findNameForDeserialization.isEmpty();
        if (!z) {
            if (!findImplicitPropertyName.isEmpty() && (findCreatorAnnotation = this.f14789g.findCreatorAnnotation(this.f14783a, annotatedParameter.getOwner())) != null && findCreatorAnnotation != JsonCreator.Mode.DISABLED) {
                findNameForDeserialization = PropertyName.construct(findImplicitPropertyName);
            } else {
                return;
            }
        }
        PropertyName propertyName = findNameForDeserialization;
        C4956p a = (!z || !findImplicitPropertyName.isEmpty()) ? m53396a(map, findImplicitPropertyName) : m53400a(map, propertyName);
        a.m53351a(annotatedParameter, propertyName, z, true, false);
        this.f14794l.add(a);
    }

    /* renamed from: c */
    protected void m53390c(Map<String, C4956p> map) {
        AnnotationIntrospector annotationIntrospector = this.f14789g;
        for (AnnotatedMethod annotatedMethod : this.f14787e.m53523h()) {
            int parameterCount = annotatedMethod.getParameterCount();
            if (parameterCount == 0) {
                m53398a(map, annotatedMethod, annotationIntrospector);
            } else if (parameterCount == 1) {
                m53392b(map, annotatedMethod, annotationIntrospector);
            } else if (parameterCount == 2 && annotationIntrospector != null && Boolean.TRUE.equals(annotationIntrospector.hasAnySetter(annotatedMethod))) {
                if (this.f14796n == null) {
                    this.f14796n = new LinkedList<>();
                }
                this.f14796n.add(annotatedMethod);
            }
        }
    }

    /* renamed from: a */
    protected void m53398a(Map<String, C4956p> map, AnnotatedMethod annotatedMethod, AnnotationIntrospector annotationIntrospector) {
        boolean z;
        boolean z2;
        PropertyName propertyName;
        String str;
        boolean z3;
        if (annotatedMethod.hasReturnType()) {
            if (Boolean.TRUE.equals(annotationIntrospector.hasAnyGetter(annotatedMethod))) {
                if (this.f14795m == null) {
                    this.f14795m = new LinkedList<>();
                }
                this.f14795m.add(annotatedMethod);
            } else if (Boolean.TRUE.equals(annotationIntrospector.hasAsValue(annotatedMethod))) {
                if (this.f14798p == null) {
                    this.f14798p = new LinkedList<>();
                }
                this.f14798p.add(annotatedMethod);
            } else {
                PropertyName findNameForSerialization = annotationIntrospector.findNameForSerialization(annotatedMethod);
                boolean z4 = findNameForSerialization != null;
                if (!z4) {
                    str = annotationIntrospector.findImplicitPropertyName(annotatedMethod);
                    if (str == null) {
                        str = C5102d.m52821a(annotatedMethod, annotatedMethod.getName(), this.f14785c);
                    }
                    if (str == null) {
                        str = C5102d.m52817b(annotatedMethod, annotatedMethod.getName(), this.f14785c);
                        if (str != null) {
                            z3 = this.f14788f.isIsGetterVisible(annotatedMethod);
                        } else {
                            return;
                        }
                    } else {
                        z3 = this.f14788f.isGetterVisible(annotatedMethod);
                    }
                    propertyName = findNameForSerialization;
                    z = z3;
                    z2 = z4;
                } else {
                    String findImplicitPropertyName = annotationIntrospector.findImplicitPropertyName(annotatedMethod);
                    if (findImplicitPropertyName == null) {
                        findImplicitPropertyName = C5102d.m52820a(annotatedMethod, this.f14785c);
                    }
                    if (findImplicitPropertyName == null) {
                        findImplicitPropertyName = annotatedMethod.getName();
                    }
                    if (findNameForSerialization.isEmpty()) {
                        findNameForSerialization = m53403a(findImplicitPropertyName);
                        z4 = false;
                    }
                    z2 = z4;
                    str = findImplicitPropertyName;
                    z = true;
                    propertyName = findNameForSerialization;
                }
                m53396a(map, str).m53352a(annotatedMethod, propertyName, z2, z, annotationIntrospector.hasIgnoreMarker(annotatedMethod));
            }
        }
    }

    /* renamed from: b */
    protected void m53392b(Map<String, C4956p> map, AnnotatedMethod annotatedMethod, AnnotationIntrospector annotationIntrospector) {
        boolean z;
        boolean z2;
        PropertyName propertyName;
        String str = null;
        PropertyName findNameForDeserialization = annotationIntrospector == null ? null : annotationIntrospector.findNameForDeserialization(annotatedMethod);
        boolean z3 = findNameForDeserialization != null;
        if (!z3) {
            if (annotationIntrospector != null) {
                str = annotationIntrospector.findImplicitPropertyName(annotatedMethod);
            }
            if (str == null) {
                str = C5102d.m52813c(annotatedMethod, this.f14791i, this.f14785c);
            }
            if (str != null) {
                z = this.f14788f.isSetterVisible(annotatedMethod);
                propertyName = findNameForDeserialization;
                z2 = z3;
            } else {
                return;
            }
        } else {
            if (annotationIntrospector != null) {
                str = annotationIntrospector.findImplicitPropertyName(annotatedMethod);
            }
            if (str == null) {
                str = C5102d.m52813c(annotatedMethod, this.f14791i, this.f14785c);
            }
            if (str == null) {
                str = annotatedMethod.getName();
            }
            if (findNameForDeserialization.isEmpty()) {
                findNameForDeserialization = m53403a(str);
                z3 = false;
            }
            propertyName = findNameForDeserialization;
            z2 = z3;
            z = true;
        }
        m53396a(map, str).m53339b(annotatedMethod, propertyName, z2, z, annotationIntrospector == null ? false : annotationIntrospector.hasIgnoreMarker(annotatedMethod));
    }

    /* renamed from: d */
    protected void m53388d(Map<String, C4956p> map) {
        AnnotationIntrospector annotationIntrospector = this.f14789g;
        for (AnnotatedMember annotatedMember : this.f14787e.m53520k()) {
            m53405a(annotationIntrospector.findInjectableValue(annotatedMember), annotatedMember);
        }
        for (AnnotatedMethod annotatedMethod : this.f14787e.m53523h()) {
            if (annotatedMethod.getParameterCount() == 1) {
                m53405a(annotationIntrospector.findInjectableValue(annotatedMethod), annotatedMethod);
            }
        }
    }

    /* renamed from: a */
    protected void m53405a(JacksonInject.Value value, AnnotatedMember annotatedMember) {
        if (value != null) {
            Object id = value.getId();
            if (this.f14800r == null) {
                this.f14800r = new LinkedHashMap<>();
            }
            AnnotatedMember put = this.f14800r.put(id, annotatedMember);
            if (put != null && put.getClass() == annotatedMember.getClass()) {
                String name = id.getClass().getName();
                throw new IllegalArgumentException("Duplicate injectable value with id '" + String.valueOf(id) + "' (of type " + name + ")");
            }
        }
    }

    /* renamed from: a */
    private PropertyName m53403a(String str) {
        return PropertyName.construct(str, null);
    }

    /* renamed from: e */
    protected void m53386e(Map<String, C4956p> map) {
        Iterator<C4956p> it2 = map.values().iterator();
        while (it2.hasNext()) {
            C4956p next = it2.next();
            if (!next.m53359M()) {
                it2.remove();
            } else if (next.m53358N()) {
                if (!next.mo52677d()) {
                    it2.remove();
                    m53394b(next.getName());
                } else {
                    next.m53362J();
                    if (!next.mo53327j()) {
                        m53394b(next.getName());
                    }
                }
            }
        }
    }

    /* renamed from: f */
    protected void m53384f(Map<String, C4956p> map) {
        boolean isEnabled = this.f14783a.isEnabled(MapperFeature.INFER_PROPERTY_MUTATORS);
        for (C4956p pVar : map.values()) {
            if (pVar.m53341a(isEnabled) == JsonProperty.Access.READ_ONLY) {
                m53394b(pVar.getName());
            }
        }
    }

    /* renamed from: b */
    private void m53394b(String str) {
        if (!this.f14784b) {
            if (this.f14799q == null) {
                this.f14799q = new HashSet<>();
            }
            this.f14799q.add(str);
        }
    }

    /* renamed from: g */
    protected void m53382g(Map<String, C4956p> map) {
        Iterator<Map.Entry<String, C4956p>> it2 = map.entrySet().iterator();
        LinkedList linkedList = null;
        while (it2.hasNext()) {
            C4956p value = it2.next().getValue();
            Set<PropertyName> O = value.m53357O();
            if (!O.isEmpty()) {
                it2.remove();
                if (linkedList == null) {
                    linkedList = new LinkedList();
                }
                if (O.size() == 1) {
                    linkedList.add(value.mo52686a(O.iterator().next()));
                } else {
                    linkedList.addAll(value.m53343a(O));
                }
            }
        }
        if (linkedList != null) {
            Iterator it3 = linkedList.iterator();
            while (it3.hasNext()) {
                C4956p pVar = (C4956p) it3.next();
                String name = pVar.getName();
                C4956p pVar2 = map.get(name);
                if (pVar2 == null) {
                    map.put(name, pVar);
                } else {
                    pVar2.m53337b(pVar);
                }
                m53404a(pVar, this.f14794l);
                HashSet<String> hashSet = this.f14799q;
                if (hashSet != null) {
                    hashSet.remove(name);
                }
            }
        }
    }

    /* renamed from: a */
    protected void m53399a(Map<String, C4956p> map, PropertyNamingStrategy propertyNamingStrategy) {
        C4956p[] pVarArr = (C4956p[]) map.values().toArray(new C4956p[map.size()]);
        map.clear();
        for (C4956p pVar : pVarArr) {
            PropertyName a = pVar.mo52689a();
            String str = null;
            if (!pVar.mo52676e() || this.f14783a.isEnabled(MapperFeature.ALLOW_EXPLICIT_PROPERTY_RENAMING)) {
                if (this.f14784b) {
                    if (pVar.mo52672l()) {
                        str = propertyNamingStrategy.nameForGetterMethod(this.f14783a, pVar.mo52668p(), a.getSimpleName());
                    } else if (pVar.mo52670n()) {
                        str = propertyNamingStrategy.nameForField(this.f14783a, pVar.mo52666r(), a.getSimpleName());
                    }
                } else if (pVar.mo52671m()) {
                    str = propertyNamingStrategy.nameForSetterMethod(this.f14783a, pVar.mo52667q(), a.getSimpleName());
                } else if (pVar.mo52669o()) {
                    str = propertyNamingStrategy.nameForConstructorParameter(this.f14783a, pVar.mo52665s(), a.getSimpleName());
                } else if (pVar.mo52670n()) {
                    str = propertyNamingStrategy.nameForField(this.f14783a, pVar.mo52666r(), a.getSimpleName());
                } else if (pVar.mo52672l()) {
                    str = propertyNamingStrategy.nameForGetterMethod(this.f14783a, pVar.mo52668p(), a.getSimpleName());
                }
            }
            if (str == null || a.hasSimpleName(str)) {
                str = a.getSimpleName();
            } else {
                pVar = pVar.mo52681a(str);
            }
            C4956p pVar2 = map.get(str);
            if (pVar2 == null) {
                map.put(str, pVar);
            } else {
                pVar2.m53337b(pVar);
            }
            m53404a(pVar, this.f14794l);
        }
    }

    /* renamed from: h */
    protected void m53380h(Map<String, C4956p> map) {
        PropertyName findWrapperName;
        Iterator<Map.Entry<String, C4956p>> it2 = map.entrySet().iterator();
        LinkedList linkedList = null;
        while (it2.hasNext()) {
            C4956p value = it2.next().getValue();
            AnnotatedMember x = value.mo52663x();
            if (x != null && (findWrapperName = this.f14789g.findWrapperName(x)) != null && findWrapperName.hasSimpleName() && !findWrapperName.equals(value.mo52689a())) {
                if (linkedList == null) {
                    linkedList = new LinkedList();
                }
                linkedList.add(value.mo52686a(findWrapperName));
                it2.remove();
            }
        }
        if (linkedList != null) {
            Iterator it3 = linkedList.iterator();
            while (it3.hasNext()) {
                C4956p pVar = (C4956p) it3.next();
                String name = pVar.getName();
                C4956p pVar2 = map.get(name);
                if (pVar2 == null) {
                    map.put(name, pVar);
                } else {
                    pVar2.m53337b(pVar);
                }
            }
        }
    }

    /* renamed from: i */
    protected void m53378i(Map<String, C4956p> map) {
        boolean z;
        Map<? extends Object, ? extends Object> map2;
        AnnotationIntrospector annotationIntrospector = this.f14789g;
        Boolean findSerializationSortAlphabetically = annotationIntrospector.findSerializationSortAlphabetically(this.f14787e);
        if (findSerializationSortAlphabetically == null) {
            z = this.f14783a.shouldSortPropertiesAlphabetically();
        } else {
            z = findSerializationSortAlphabetically.booleanValue();
        }
        String[] findSerializationPropertyOrder = annotationIntrospector.findSerializationPropertyOrder(this.f14787e);
        if (!(!z && this.f14794l == null && findSerializationPropertyOrder == null)) {
            int size = map.size();
            if (z) {
                map2 = new TreeMap<>();
            } else {
                map2 = new LinkedHashMap<>(size + size);
            }
            for (C4956p pVar : map.values()) {
                map2.put(pVar.getName(), pVar);
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(size + size);
            if (findSerializationPropertyOrder != null) {
                for (String str : findSerializationPropertyOrder) {
                    C4956p pVar2 = (C4956p) map2.get(str);
                    if (pVar2 == null) {
                        Iterator<C4956p> it2 = map.values().iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                break;
                            }
                            C4956p next = it2.next();
                            if (str.equals(next.mo52680b())) {
                                str = next.getName();
                                pVar2 = next;
                                break;
                            }
                        }
                    }
                    if (pVar2 != null) {
                        linkedHashMap.put(str, pVar2);
                    }
                }
            }
            Collection<C4956p> collection = this.f14794l;
            if (collection != null) {
                if (z) {
                    TreeMap treeMap = new TreeMap();
                    Iterator<C4956p> it3 = this.f14794l.iterator();
                    while (it3.hasNext()) {
                        C4956p next2 = it3.next();
                        treeMap.put(next2.getName(), next2);
                    }
                    collection = treeMap.values();
                }
                for (C4956p pVar3 : collection) {
                    String name = pVar3.getName();
                    if (map2.containsKey(name)) {
                        linkedHashMap.put(name, pVar3);
                    }
                }
            }
            linkedHashMap.putAll(map2);
            map.clear();
            map.putAll(linkedHashMap);
        }
    }

    /* renamed from: a */
    protected void m53402a(String str, Object... objArr) {
        if (objArr.length > 0) {
            str = String.format(str, objArr);
        }
        throw new IllegalArgumentException("Problem with definition of " + this.f14787e + ": " + str);
    }

    /* renamed from: a */
    protected C4956p m53400a(Map<String, C4956p> map, PropertyName propertyName) {
        String simpleName = propertyName.getSimpleName();
        C4956p pVar = map.get(simpleName);
        if (pVar != null) {
            return pVar;
        }
        C4956p pVar2 = new C4956p(this.f14783a, this.f14789g, this.f14784b, propertyName);
        map.put(simpleName, pVar2);
        return pVar2;
    }

    /* renamed from: a */
    protected C4956p m53396a(Map<String, C4956p> map, String str) {
        C4956p pVar = map.get(str);
        if (pVar != null) {
            return pVar;
        }
        C4956p pVar2 = new C4956p(this.f14783a, this.f14789g, this.f14784b, PropertyName.construct(str));
        map.put(str, pVar2);
        return pVar2;
    }

    /* renamed from: q */
    private PropertyNamingStrategy m53370q() {
        PropertyNamingStrategy f;
        Object findNamingStrategy = this.f14789g.findNamingStrategy(this.f14787e);
        if (findNamingStrategy == null) {
            return this.f14783a.getPropertyNamingStrategy();
        }
        if (findNamingStrategy instanceof PropertyNamingStrategy) {
            return (PropertyNamingStrategy) findNamingStrategy;
        }
        if (findNamingStrategy instanceof Class) {
            Class<?> cls = (Class) findNamingStrategy;
            if (cls == PropertyNamingStrategy.class) {
                return null;
            }
            if (PropertyNamingStrategy.class.isAssignableFrom(cls)) {
                AbstractC4867c handlerInstantiator = this.f14783a.getHandlerInstantiator();
                return (handlerInstantiator == null || (f = handlerInstantiator.m53801f(this.f14783a, this.f14787e, cls)) == null) ? (PropertyNamingStrategy) C5105g.m52781b(cls, this.f14783a.canOverrideAccessModifiers()) : f;
            }
            throw new IllegalStateException("AnnotationIntrospector returned Class " + cls.getName() + "; expected Class<PropertyNamingStrategy>");
        }
        throw new IllegalStateException("AnnotationIntrospector returned PropertyNamingStrategy definition of type " + findNamingStrategy.getClass().getName() + "; expected type PropertyNamingStrategy or Class<PropertyNamingStrategy> instead");
    }

    /* renamed from: a */
    protected void m53404a(C4956p pVar, List<C4956p> list) {
        if (list != null) {
            String b = pVar.mo52680b();
            int size = list.size();
            for (int i = 0; i < size; i++) {
                if (list.get(i).mo52680b().equals(b)) {
                    list.set(i, pVar);
                    return;
                }
            }
        }
    }
}
