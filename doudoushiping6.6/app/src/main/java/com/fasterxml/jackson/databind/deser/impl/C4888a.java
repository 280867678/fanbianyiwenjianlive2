package com.fasterxml.jackson.databind.deser.impl;

import com.fasterxml.jackson.annotation.JacksonInject;
import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.PropertyName;
import com.fasterxml.jackson.databind.introspect.AbstractC4949j;
import com.fasterxml.jackson.databind.introspect.AnnotatedParameter;
import com.fasterxml.jackson.databind.introspect.AnnotatedWithParams;

/* renamed from: com.fasterxml.jackson.databind.deser.impl.a */
/* loaded from: classes3.dex */
public final class C4888a {

    /* renamed from: a */
    protected final AnnotationIntrospector f14597a;

    /* renamed from: b */
    protected final AnnotatedWithParams f14598b;

    /* renamed from: c */
    protected final int f14599c;

    /* renamed from: d */
    protected final C4889a[] f14600d;

    protected C4888a(AnnotationIntrospector annotationIntrospector, AnnotatedWithParams annotatedWithParams, C4889a[] aVarArr, int i) {
        this.f14597a = annotationIntrospector;
        this.f14598b = annotatedWithParams;
        this.f14600d = aVarArr;
        this.f14599c = i;
    }

    /* renamed from: a */
    public static C4888a m53675a(AnnotationIntrospector annotationIntrospector, AnnotatedWithParams annotatedWithParams, AbstractC4949j[] jVarArr) {
        int parameterCount = annotatedWithParams.getParameterCount();
        C4889a[] aVarArr = new C4889a[parameterCount];
        for (int i = 0; i < parameterCount; i++) {
            AnnotatedParameter parameter = annotatedWithParams.getParameter(i);
            aVarArr[i] = new C4889a(parameter, jVarArr == null ? null : jVarArr[i], annotationIntrospector.findInjectableValue(parameter));
        }
        return new C4888a(annotationIntrospector, annotatedWithParams, aVarArr, parameterCount);
    }

    /* renamed from: a */
    public AnnotatedWithParams m53677a() {
        return this.f14598b;
    }

    /* renamed from: b */
    public int m53674b() {
        return this.f14599c;
    }

    /* renamed from: a */
    public JacksonInject.Value m53676a(int i) {
        return this.f14600d[i].f14603c;
    }

    /* renamed from: b */
    public AnnotatedParameter m53673b(int i) {
        return this.f14600d[i].f14601a;
    }

    /* renamed from: c */
    public AbstractC4949j m53671c(int i) {
        return this.f14600d[i].f14602b;
    }

    /* renamed from: d */
    public PropertyName m53670d(int i) {
        AbstractC4949j jVar = this.f14600d[i].f14602b;
        if (jVar != null) {
            return jVar.mo52689a();
        }
        return null;
    }

    /* renamed from: e */
    public PropertyName m53669e(int i) {
        AbstractC4949j jVar = this.f14600d[i].f14602b;
        if (jVar == null || !jVar.mo52676e()) {
            return null;
        }
        return jVar.mo52689a();
    }

    /* renamed from: f */
    public PropertyName m53668f(int i) {
        String findImplicitPropertyName = this.f14597a.findImplicitPropertyName(this.f14600d[i].f14601a);
        if (findImplicitPropertyName == null || findImplicitPropertyName.isEmpty()) {
            return null;
        }
        return PropertyName.construct(findImplicitPropertyName);
    }

    /* renamed from: c */
    public int m53672c() {
        int i = -1;
        for (int i2 = 0; i2 < this.f14599c; i2++) {
            if (this.f14600d[i2].f14603c == null) {
                if (i >= 0) {
                    return -1;
                }
                i = i2;
            }
        }
        return i;
    }

    public String toString() {
        return this.f14598b.toString();
    }

    /* renamed from: com.fasterxml.jackson.databind.deser.impl.a$a */
    /* loaded from: classes4.dex */
    public static final class C4889a {

        /* renamed from: a */
        public final AnnotatedParameter f14601a;

        /* renamed from: b */
        public final AbstractC4949j f14602b;

        /* renamed from: c */
        public final JacksonInject.Value f14603c;

        public C4889a(AnnotatedParameter annotatedParameter, AbstractC4949j jVar, JacksonInject.Value value) {
            this.f14601a = annotatedParameter;
            this.f14602b = jVar;
            this.f14603c = value;
        }

        /* renamed from: a */
        public PropertyName m53667a() {
            AbstractC4949j jVar = this.f14602b;
            if (jVar == null) {
                return null;
            }
            return jVar.mo52689a();
        }

        /* renamed from: b */
        public boolean m53666b() {
            AbstractC4949j jVar = this.f14602b;
            if (jVar == null) {
                return false;
            }
            return jVar.mo52689a().hasSimpleName();
        }
    }
}
