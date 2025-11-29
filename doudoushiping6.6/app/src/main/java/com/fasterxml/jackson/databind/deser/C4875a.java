package com.fasterxml.jackson.databind.deser;

import com.fasterxml.jackson.databind.AbstractC4862b;
import com.fasterxml.jackson.databind.AbstractC4869d;
import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.PropertyMetadata;
import com.fasterxml.jackson.databind.PropertyName;
import com.fasterxml.jackson.databind.annotation.AbstractC4856e;
import com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap;
import com.fasterxml.jackson.databind.deser.impl.ObjectIdReader;
import com.fasterxml.jackson.databind.deser.impl.ObjectIdValueProperty;
import com.fasterxml.jackson.databind.deser.impl.ValueInjector;
import com.fasterxml.jackson.databind.introspect.AnnotatedMember;
import com.fasterxml.jackson.databind.introspect.AnnotatedMethod;
import com.fasterxml.jackson.databind.util.AbstractC5091a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.fasterxml.jackson.databind.deser.a */
/* loaded from: classes3.dex */
public class C4875a {

    /* renamed from: a */
    protected final DeserializationConfig f14544a;

    /* renamed from: b */
    protected final DeserializationContext f14545b;

    /* renamed from: c */
    protected final AbstractC4862b f14546c;

    /* renamed from: d */
    protected final Map<String, SettableBeanProperty> f14547d = new LinkedHashMap();

    /* renamed from: e */
    protected List<ValueInjector> f14548e;

    /* renamed from: f */
    protected HashMap<String, SettableBeanProperty> f14549f;

    /* renamed from: g */
    protected HashSet<String> f14550g;

    /* renamed from: h */
    protected AbstractC4908m f14551h;

    /* renamed from: i */
    protected ObjectIdReader f14552i;

    /* renamed from: j */
    protected SettableAnyProperty f14553j;

    /* renamed from: k */
    protected boolean f14554k;

    /* renamed from: l */
    protected AnnotatedMethod f14555l;

    /* renamed from: m */
    protected AbstractC4856e.C4857a f14556m;

    public C4875a(AbstractC4862b bVar, DeserializationContext deserializationContext) {
        this.f14546c = bVar;
        this.f14545b = deserializationContext;
        this.f14544a = deserializationContext.getConfig();
    }

    protected C4875a(C4875a aVar) {
        this.f14546c = aVar.f14546c;
        this.f14545b = aVar.f14545b;
        this.f14544a = aVar.f14544a;
        this.f14547d.putAll(aVar.f14547d);
        this.f14548e = m53765a((List) aVar.f14548e);
        this.f14549f = m53766a(aVar.f14549f);
        this.f14550g = aVar.f14550g;
        this.f14551h = aVar.f14551h;
        this.f14552i = aVar.f14552i;
        this.f14553j = aVar.f14553j;
        this.f14554k = aVar.f14554k;
        this.f14555l = aVar.f14555l;
        this.f14556m = aVar.f14556m;
    }

    /* renamed from: a */
    private static HashMap<String, SettableBeanProperty> m53766a(HashMap<String, SettableBeanProperty> hashMap) {
        if (hashMap == null) {
            return null;
        }
        return new HashMap<>(hashMap);
    }

    /* renamed from: a */
    private static <T> List<T> m53765a(List<T> list) {
        if (list == null) {
            return null;
        }
        return new ArrayList(list);
    }

    /* renamed from: a */
    public void m53773a(SettableBeanProperty settableBeanProperty, boolean z) {
        this.f14547d.put(settableBeanProperty.getName(), settableBeanProperty);
    }

    /* renamed from: a */
    public void m53774a(SettableBeanProperty settableBeanProperty) {
        SettableBeanProperty put = this.f14547d.put(settableBeanProperty.getName(), settableBeanProperty);
        if (put != null && put != settableBeanProperty) {
            throw new IllegalArgumentException("Duplicate property '" + settableBeanProperty.getName() + "' for " + this.f14546c.m53818a());
        }
    }

    /* renamed from: a */
    public void m53768a(String str, SettableBeanProperty settableBeanProperty) {
        if (this.f14549f == null) {
            this.f14549f = new HashMap<>(4);
        }
        settableBeanProperty.fixAccess(this.f14544a);
        this.f14549f.put(str, settableBeanProperty);
    }

    /* renamed from: a */
    public void m53776a(PropertyName propertyName, JavaType javaType, AbstractC5091a aVar, AnnotatedMember annotatedMember, Object obj) {
        if (this.f14548e == null) {
            this.f14548e = new ArrayList();
        }
        boolean canOverrideAccessModifiers = this.f14544a.canOverrideAccessModifiers();
        boolean z = canOverrideAccessModifiers && this.f14544a.isEnabled(MapperFeature.OVERRIDE_PUBLIC_ACCESS_MODIFIERS);
        if (canOverrideAccessModifiers) {
            annotatedMember.fixAccess(z);
        }
        this.f14548e.add(new ValueInjector(propertyName, javaType, annotatedMember, obj));
    }

    /* renamed from: a */
    public void m53769a(String str) {
        if (this.f14550g == null) {
            this.f14550g = new HashSet<>();
        }
        this.f14550g.add(str);
    }

    /* renamed from: b */
    public void m53761b(SettableBeanProperty settableBeanProperty) {
        m53774a(settableBeanProperty);
    }

    /* renamed from: a */
    public void m53775a(SettableAnyProperty settableAnyProperty) {
        if (this.f14553j == null || settableAnyProperty == null) {
            this.f14553j = settableAnyProperty;
            return;
        }
        throw new IllegalStateException("_anySetter already set to non-null");
    }

    /* renamed from: a */
    public void m53764a(boolean z) {
        this.f14554k = z;
    }

    /* renamed from: a */
    public void m53771a(AbstractC4908m mVar) {
        this.f14551h = mVar;
    }

    /* renamed from: a */
    public void m53772a(ObjectIdReader objectIdReader) {
        this.f14552i = objectIdReader;
    }

    /* renamed from: a */
    public void m53770a(AnnotatedMethod annotatedMethod, AbstractC4856e.C4857a aVar) {
        this.f14555l = annotatedMethod;
        this.f14556m = aVar;
    }

    /* renamed from: a */
    public Iterator<SettableBeanProperty> m53779a() {
        return this.f14547d.values().iterator();
    }

    /* renamed from: a */
    public SettableBeanProperty m53777a(PropertyName propertyName) {
        return this.f14547d.get(propertyName.getSimpleName());
    }

    /* renamed from: b */
    public boolean m53762b(PropertyName propertyName) {
        return m53777a(propertyName) != null;
    }

    /* renamed from: c */
    public SettableBeanProperty m53757c(PropertyName propertyName) {
        return this.f14547d.remove(propertyName.getSimpleName());
    }

    /* renamed from: b */
    public SettableAnyProperty m53763b() {
        return this.f14553j;
    }

    /* renamed from: c */
    public AbstractC4908m m53758c() {
        return this.f14551h;
    }

    /* renamed from: d */
    public List<ValueInjector> m53756d() {
        return this.f14548e;
    }

    /* renamed from: e */
    public ObjectIdReader m53755e() {
        return this.f14552i;
    }

    /* renamed from: f */
    public AnnotatedMethod m53754f() {
        return this.f14555l;
    }

    /* renamed from: g */
    public AbstractC4856e.C4857a m53753g() {
        return this.f14556m;
    }

    /* renamed from: b */
    public boolean m53760b(String str) {
        HashSet<String> hashSet = this.f14550g;
        return hashSet != null && hashSet.contains(str);
    }

    /* renamed from: h */
    public AbstractC4869d<?> m53752h() {
        boolean z;
        Collection<SettableBeanProperty> values = this.f14547d.values();
        m53767a(values);
        BeanPropertyMap construct = BeanPropertyMap.construct(values, this.f14544a.isEnabled(MapperFeature.ACCEPT_CASE_INSENSITIVE_PROPERTIES), m53759b(values));
        construct.assignIndexes();
        boolean z2 = !this.f14544a.isEnabled(MapperFeature.DEFAULT_VIEW_INCLUSION);
        if (!z2) {
            for (SettableBeanProperty settableBeanProperty : values) {
                if (settableBeanProperty.hasViews()) {
                    z = true;
                    break;
                }
            }
        }
        z = z2;
        ObjectIdReader objectIdReader = this.f14552i;
        if (objectIdReader != null) {
            construct = construct.withProperty(new ObjectIdValueProperty(objectIdReader, PropertyMetadata.STD_REQUIRED));
        }
        return new BeanDeserializer(this, this.f14546c, construct, this.f14549f, this.f14550g, this.f14554k, z);
    }

    /* renamed from: i */
    public AbstractDeserializer m53751i() {
        return new AbstractDeserializer(this, this.f14546c, this.f14549f, this.f14547d);
    }

    /* renamed from: a */
    public AbstractC4869d<?> m53778a(JavaType javaType, String str) throws JsonMappingException {
        boolean z;
        AnnotatedMethod annotatedMethod = this.f14555l;
        if (annotatedMethod != null) {
            Class<?> rawReturnType = annotatedMethod.getRawReturnType();
            Class<?> rawClass = javaType.getRawClass();
            if (rawReturnType != rawClass && !rawReturnType.isAssignableFrom(rawClass) && !rawClass.isAssignableFrom(rawReturnType)) {
                this.f14545b.reportBadDefinition(this.f14546c.m53818a(), String.format("Build method '%s' has wrong return type (%s), not compatible with POJO type (%s)", this.f14555l.getFullName(), rawReturnType.getName(), javaType.getRawClass().getName()));
            }
        } else if (!str.isEmpty()) {
            this.f14545b.reportBadDefinition(this.f14546c.m53818a(), String.format("Builder class %s does not have build method (name: '%s')", this.f14546c.m53817b().getName(), str));
        }
        Collection<SettableBeanProperty> values = this.f14547d.values();
        m53767a(values);
        BeanPropertyMap construct = BeanPropertyMap.construct(values, this.f14544a.isEnabled(MapperFeature.ACCEPT_CASE_INSENSITIVE_PROPERTIES), m53759b(values));
        construct.assignIndexes();
        boolean z2 = !this.f14544a.isEnabled(MapperFeature.DEFAULT_VIEW_INCLUSION);
        if (!z2) {
            for (SettableBeanProperty settableBeanProperty : values) {
                if (settableBeanProperty.hasViews()) {
                    z = true;
                    break;
                }
            }
        }
        z = z2;
        ObjectIdReader objectIdReader = this.f14552i;
        if (objectIdReader != null) {
            construct = construct.withProperty(new ObjectIdValueProperty(objectIdReader, PropertyMetadata.STD_REQUIRED));
        }
        return new BuilderBasedDeserializer(this, this.f14546c, javaType, construct, this.f14549f, this.f14550g, this.f14554k, z);
    }

    /* renamed from: a */
    protected void m53767a(Collection<SettableBeanProperty> collection) {
        for (SettableBeanProperty settableBeanProperty : collection) {
            settableBeanProperty.fixAccess(this.f14544a);
        }
        SettableAnyProperty settableAnyProperty = this.f14553j;
        if (settableAnyProperty != null) {
            settableAnyProperty.fixAccess(this.f14544a);
        }
        AnnotatedMethod annotatedMethod = this.f14555l;
        if (annotatedMethod != null) {
            annotatedMethod.fixAccess(this.f14544a.isEnabled(MapperFeature.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
        }
    }

    /* renamed from: b */
    protected Map<String, List<PropertyName>> m53759b(Collection<SettableBeanProperty> collection) {
        AnnotationIntrospector annotationIntrospector = this.f14544a.getAnnotationIntrospector();
        HashMap hashMap = null;
        if (annotationIntrospector != null) {
            for (SettableBeanProperty settableBeanProperty : collection) {
                List<PropertyName> findPropertyAliases = annotationIntrospector.findPropertyAliases(settableBeanProperty.getMember());
                if (findPropertyAliases != null && !findPropertyAliases.isEmpty()) {
                    if (hashMap == null) {
                        hashMap = new HashMap();
                    }
                    hashMap.put(settableBeanProperty.getName(), findPropertyAliases);
                }
            }
        }
        return hashMap == null ? Collections.emptyMap() : hashMap;
    }
}
