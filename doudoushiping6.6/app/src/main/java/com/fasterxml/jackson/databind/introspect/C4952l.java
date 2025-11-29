package com.fasterxml.jackson.databind.introspect;

import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.util.C5105g;
import java.lang.annotation.Annotation;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;

/* renamed from: com.fasterxml.jackson.databind.introspect.l */
/* loaded from: classes3.dex */
class C4952l {

    /* renamed from: a */
    protected static final C4947h[] f14771a = new C4947h[0];

    /* renamed from: b */
    protected static final Annotation[] f14772b = new Annotation[0];

    /* renamed from: c */
    protected final AnnotationIntrospector f14773c;

    /* JADX INFO: Access modifiers changed from: protected */
    public C4952l(AnnotationIntrospector annotationIntrospector) {
        this.f14773c = annotationIntrospector;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final AnnotationCollector m53418a(Annotation[] annotationArr) {
        AnnotationCollector b = AnnotationCollector.m53546b();
        for (Annotation annotation : annotationArr) {
            b = b.mo53543b(annotation);
            if (this.f14773c.isAnnotationBundle(annotation)) {
                b = m53421a(b, annotation);
            }
        }
        return b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final AnnotationCollector m53420a(AnnotationCollector annotationCollector, Annotation[] annotationArr) {
        for (Annotation annotation : annotationArr) {
            annotationCollector = annotationCollector.mo53543b(annotation);
            if (this.f14773c.isAnnotationBundle(annotation)) {
                annotationCollector = m53421a(annotationCollector, annotation);
            }
        }
        return annotationCollector;
    }

    /* renamed from: a */
    protected final AnnotationCollector m53421a(AnnotationCollector annotationCollector, Annotation annotation) {
        Annotation[] s;
        for (Annotation annotation2 : C5105g.m52749s(annotation.annotationType())) {
            if (!m53419a(annotation2)) {
                if (!this.f14773c.isAnnotationBundle(annotation2)) {
                    annotationCollector = annotationCollector.mo53543b(annotation2);
                } else if (!annotationCollector.mo53544a(annotation2)) {
                    annotationCollector = m53421a(annotationCollector.mo53543b(annotation2), annotation2);
                }
            }
        }
        return annotationCollector;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public final AnnotationCollector m53416b(AnnotationCollector annotationCollector, Annotation[] annotationArr) {
        for (Annotation annotation : annotationArr) {
            if (!annotationCollector.mo53544a(annotation)) {
                annotationCollector = annotationCollector.mo53543b(annotation);
                if (this.f14773c.isAnnotationBundle(annotation)) {
                    annotationCollector = m53417b(annotationCollector, annotation);
                }
            }
        }
        return annotationCollector;
    }

    /* renamed from: b */
    protected final AnnotationCollector m53417b(AnnotationCollector annotationCollector, Annotation annotation) {
        Annotation[] s;
        for (Annotation annotation2 : C5105g.m52749s(annotation.annotationType())) {
            if (!m53419a(annotation2) && !annotationCollector.mo53544a(annotation2)) {
                annotationCollector = annotationCollector.mo53543b(annotation2);
                if (this.f14773c.isAnnotationBundle(annotation2)) {
                    annotationCollector = m53421a(annotationCollector, annotation2);
                }
            }
        }
        return annotationCollector;
    }

    /* renamed from: a */
    protected static final boolean m53419a(Annotation annotation) {
        return (annotation instanceof Target) || (annotation instanceof Retention);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static C4947h m53423a() {
        return new C4947h();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static C4947h[] m53422a(int i) {
        if (i == 0) {
            return f14771a;
        }
        C4947h[] hVarArr = new C4947h[i];
        for (int i2 = 0; i2 < i; i2++) {
            hVarArr[i2] = m53423a();
        }
        return hVarArr;
    }
}
