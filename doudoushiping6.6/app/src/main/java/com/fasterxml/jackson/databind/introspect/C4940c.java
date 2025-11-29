package com.fasterxml.jackson.databind.introspect;

import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.cfg.MapperConfig;
import com.fasterxml.jackson.databind.introspect.AbstractC4950k;
import com.fasterxml.jackson.databind.type.TypeBindings;
import com.fasterxml.jackson.databind.util.AbstractC5091a;
import com.fasterxml.jackson.databind.util.C5105g;
import java.lang.annotation.Annotation;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;
import java.util.Collections;
import java.util.List;

/* renamed from: com.fasterxml.jackson.databind.introspect.c */
/* loaded from: classes3.dex */
public class C4940c {

    /* renamed from: a */
    private static final AbstractC5091a f14740a = AnnotationCollector.m53548a();

    /* renamed from: b */
    private final MapperConfig<?> f14741b;

    /* renamed from: c */
    private final AnnotationIntrospector f14742c;

    /* renamed from: d */
    private final AbstractC4950k.AbstractC4951a f14743d;

    /* renamed from: e */
    private final TypeBindings f14744e;

    /* renamed from: f */
    private final JavaType f14745f;

    /* renamed from: g */
    private final Class<?> f14746g;

    /* renamed from: h */
    private final Class<?> f14747h;

    C4940c(MapperConfig<?> mapperConfig, JavaType javaType, AbstractC4950k.AbstractC4951a aVar) {
        this.f14741b = mapperConfig;
        this.f14745f = javaType;
        this.f14746g = javaType.getRawClass();
        this.f14743d = aVar;
        this.f14744e = javaType.getBindings();
        this.f14742c = mapperConfig.isAnnotationProcessingEnabled() ? mapperConfig.getAnnotationIntrospector() : null;
        this.f14747h = this.f14741b.findMixInClassFor(this.f14746g);
    }

    C4940c(MapperConfig<?> mapperConfig, Class<?> cls, AbstractC4950k.AbstractC4951a aVar) {
        this.f14741b = mapperConfig;
        AnnotationIntrospector annotationIntrospector = null;
        this.f14745f = null;
        this.f14746g = cls;
        this.f14743d = aVar;
        this.f14744e = TypeBindings.emptyBindings();
        if (mapperConfig == null) {
            this.f14742c = null;
            this.f14747h = null;
            return;
        }
        this.f14742c = mapperConfig.isAnnotationProcessingEnabled() ? mapperConfig.getAnnotationIntrospector() : annotationIntrospector;
        this.f14747h = this.f14741b.findMixInClassFor(this.f14746g);
    }

    /* renamed from: a */
    public static C4938b m53514a(MapperConfig<?> mapperConfig, JavaType javaType, AbstractC4950k.AbstractC4951a aVar) {
        if (!javaType.isArrayType() || !m53503c(mapperConfig, javaType.getRawClass())) {
            return new C4940c(mapperConfig, javaType, aVar).m53515a();
        }
        return m53504b(mapperConfig, javaType.getRawClass());
    }

    /* renamed from: a */
    public static C4938b m53513a(MapperConfig<?> mapperConfig, Class<?> cls) {
        return m53512a(mapperConfig, cls, mapperConfig);
    }

    /* renamed from: b */
    public static C4938b m53505b(MapperConfig<?> mapperConfig, JavaType javaType, AbstractC4950k.AbstractC4951a aVar) {
        if (!javaType.isArrayType() || !m53503c(mapperConfig, javaType.getRawClass())) {
            return new C4940c(mapperConfig, javaType, aVar).m53506b();
        }
        return m53504b(mapperConfig, javaType.getRawClass());
    }

    /* renamed from: a */
    public static C4938b m53512a(MapperConfig<?> mapperConfig, Class<?> cls, AbstractC4950k.AbstractC4951a aVar) {
        if (!cls.isArray() || !m53503c(mapperConfig, cls)) {
            return new C4940c(mapperConfig, cls, aVar).m53506b();
        }
        return m53504b(mapperConfig, cls);
    }

    /* renamed from: c */
    private static boolean m53503c(MapperConfig<?> mapperConfig, Class<?> cls) {
        return mapperConfig == null || mapperConfig.findMixInClassFor(cls) == null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static C4938b m53508a(Class<?> cls) {
        return new C4938b(cls);
    }

    /* renamed from: b */
    static C4938b m53504b(MapperConfig<?> mapperConfig, Class<?> cls) {
        return new C4938b(cls);
    }

    /* renamed from: a */
    C4938b m53515a() {
        List<JavaType> a = C5105g.m52806a(this.f14745f, (Class<?>) null, false);
        return new C4938b(this.f14745f, this.f14746g, a, this.f14747h, m53507a(a), this.f14744e, this.f14742c, this.f14743d, this.f14741b.getTypeFactory());
    }

    /* renamed from: b */
    C4938b m53506b() {
        List<JavaType> emptyList = Collections.emptyList();
        Class<?> cls = this.f14746g;
        Class<?> cls2 = this.f14747h;
        AbstractC5091a a = m53507a(emptyList);
        TypeBindings typeBindings = this.f14744e;
        AnnotationIntrospector annotationIntrospector = this.f14742c;
        MapperConfig<?> mapperConfig = this.f14741b;
        return new C4938b(null, cls, emptyList, cls2, a, typeBindings, annotationIntrospector, mapperConfig, mapperConfig.getTypeFactory());
    }

    /* renamed from: a */
    private AbstractC5091a m53507a(List<JavaType> list) {
        if (this.f14742c == null) {
            return f14740a;
        }
        AnnotationCollector b = AnnotationCollector.m53546b();
        Class<?> cls = this.f14747h;
        if (cls != null) {
            b = m53511a(b, this.f14746g, cls);
        }
        AnnotationCollector a = m53509a(b, C5105g.m52749s(this.f14746g));
        for (JavaType javaType : list) {
            if (this.f14743d != null) {
                Class<?> rawClass = javaType.getRawClass();
                a = m53511a(a, rawClass, this.f14743d.findMixInClassFor(rawClass));
            }
            a = m53509a(a, C5105g.m52749s(javaType.getRawClass()));
        }
        AbstractC4950k.AbstractC4951a aVar = this.f14743d;
        if (aVar != null) {
            a = m53511a(a, Object.class, aVar.findMixInClassFor(Object.class));
        }
        return a.mo53542c();
    }

    /* renamed from: a */
    private AnnotationCollector m53511a(AnnotationCollector annotationCollector, Class<?> cls, Class<?> cls2) {
        if (cls2 != null) {
            annotationCollector = m53509a(annotationCollector, C5105g.m52749s(cls2));
            for (Class<?> cls3 : C5105g.m52782b(cls2, cls, false)) {
                annotationCollector = m53509a(annotationCollector, C5105g.m52749s(cls3));
            }
        }
        return annotationCollector;
    }

    /* renamed from: a */
    private AnnotationCollector m53509a(AnnotationCollector annotationCollector, Annotation[] annotationArr) {
        if (annotationArr != null) {
            for (Annotation annotation : annotationArr) {
                if (!annotationCollector.mo53544a(annotation)) {
                    annotationCollector = annotationCollector.mo53543b(annotation);
                    if (this.f14742c.isAnnotationBundle(annotation)) {
                        annotationCollector = m53510a(annotationCollector, annotation);
                    }
                }
            }
        }
        return annotationCollector;
    }

    /* renamed from: a */
    private AnnotationCollector m53510a(AnnotationCollector annotationCollector, Annotation annotation) {
        Annotation[] s;
        for (Annotation annotation2 : C5105g.m52749s(annotation.annotationType())) {
            if (!(annotation2 instanceof Target) && !(annotation2 instanceof Retention) && !annotationCollector.mo53544a(annotation2)) {
                annotationCollector = annotationCollector.mo53543b(annotation2);
                if (this.f14742c.isAnnotationBundle(annotation2)) {
                    annotationCollector = m53510a(annotationCollector, annotation2);
                }
            }
        }
        return annotationCollector;
    }
}
