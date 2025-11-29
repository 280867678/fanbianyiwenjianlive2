package com.fasterxml.jackson.databind.introspect;

import com.fasterxml.jackson.databind.util.AbstractC5091a;
import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes3.dex */
public abstract class AnnotationCollector {

    /* renamed from: a */
    protected static final AbstractC5091a f14712a = new NoAnnotations();

    /* renamed from: b */
    protected final Object f14713b;

    /* renamed from: a */
    public abstract boolean mo53544a(Annotation annotation);

    /* renamed from: b */
    public abstract AnnotationCollector mo53543b(Annotation annotation);

    /* renamed from: c */
    public abstract AbstractC5091a mo53542c();

    /* renamed from: d */
    public abstract C4947h mo53541d();

    protected AnnotationCollector(Object obj) {
        this.f14713b = obj;
    }

    /* renamed from: a */
    public static AbstractC5091a m53548a() {
        return f14712a;
    }

    /* renamed from: b */
    public static AnnotationCollector m53546b() {
        return C4931a.f14714c;
    }

    /* renamed from: a */
    public static AnnotationCollector m53547a(Object obj) {
        return new C4931a(obj);
    }

    /* renamed from: e */
    public Object m53545e() {
        return this.f14713b;
    }

    /* renamed from: com.fasterxml.jackson.databind.introspect.AnnotationCollector$a */
    /* loaded from: classes3.dex */
    static class C4931a extends AnnotationCollector {

        /* renamed from: c */
        public static final C4931a f14714c = new C4931a(null);

        @Override // com.fasterxml.jackson.databind.introspect.AnnotationCollector
        /* renamed from: a */
        public boolean mo53544a(Annotation annotation) {
            return false;
        }

        C4931a(Object obj) {
            super(obj);
        }

        @Override // com.fasterxml.jackson.databind.introspect.AnnotationCollector
        /* renamed from: c */
        public AbstractC5091a mo53542c() {
            return f14712a;
        }

        @Override // com.fasterxml.jackson.databind.introspect.AnnotationCollector
        /* renamed from: d */
        public C4947h mo53541d() {
            return new C4947h();
        }

        @Override // com.fasterxml.jackson.databind.introspect.AnnotationCollector
        /* renamed from: b */
        public AnnotationCollector mo53543b(Annotation annotation) {
            return new C4933c(this.f14713b, annotation.annotationType(), annotation);
        }
    }

    /* renamed from: com.fasterxml.jackson.databind.introspect.AnnotationCollector$c */
    /* loaded from: classes4.dex */
    static class C4933c extends AnnotationCollector {

        /* renamed from: c */
        private Class<?> f14716c;

        /* renamed from: d */
        private Annotation f14717d;

        public C4933c(Object obj, Class<?> cls, Annotation annotation) {
            super(obj);
            this.f14716c = cls;
            this.f14717d = annotation;
        }

        @Override // com.fasterxml.jackson.databind.introspect.AnnotationCollector
        /* renamed from: c */
        public AbstractC5091a mo53542c() {
            return new OneAnnotation(this.f14716c, this.f14717d);
        }

        @Override // com.fasterxml.jackson.databind.introspect.AnnotationCollector
        /* renamed from: d */
        public C4947h mo53541d() {
            return C4947h.m53474a(this.f14716c, this.f14717d);
        }

        @Override // com.fasterxml.jackson.databind.introspect.AnnotationCollector
        /* renamed from: a */
        public boolean mo53544a(Annotation annotation) {
            return annotation.annotationType() == this.f14716c;
        }

        @Override // com.fasterxml.jackson.databind.introspect.AnnotationCollector
        /* renamed from: b */
        public AnnotationCollector mo53543b(Annotation annotation) {
            Class<? extends Annotation> annotationType = annotation.annotationType();
            if (this.f14716c != annotationType) {
                return new C4932b(this.f14713b, this.f14716c, this.f14717d, annotationType, annotation);
            }
            this.f14717d = annotation;
            return this;
        }
    }

    /* renamed from: com.fasterxml.jackson.databind.introspect.AnnotationCollector$b */
    /* loaded from: classes4.dex */
    static class C4932b extends AnnotationCollector {

        /* renamed from: c */
        protected final HashMap<Class<?>, Annotation> f14715c = new HashMap<>();

        public C4932b(Object obj, Class<?> cls, Annotation annotation, Class<?> cls2, Annotation annotation2) {
            super(obj);
            this.f14715c.put(cls, annotation);
            this.f14715c.put(cls2, annotation2);
        }

        @Override // com.fasterxml.jackson.databind.introspect.AnnotationCollector
        /* renamed from: c */
        public AbstractC5091a mo53542c() {
            if (this.f14715c.size() != 2) {
                return new C4947h(this.f14715c);
            }
            Iterator<Map.Entry<Class<?>, Annotation>> it2 = this.f14715c.entrySet().iterator();
            Map.Entry<Class<?>, Annotation> next = it2.next();
            Map.Entry<Class<?>, Annotation> next2 = it2.next();
            return new TwoAnnotations(next.getKey(), next.getValue(), next2.getKey(), next2.getValue());
        }

        @Override // com.fasterxml.jackson.databind.introspect.AnnotationCollector
        /* renamed from: d */
        public C4947h mo53541d() {
            C4947h hVar = new C4947h();
            for (Annotation annotation : this.f14715c.values()) {
                hVar.m53472b(annotation);
            }
            return hVar;
        }

        @Override // com.fasterxml.jackson.databind.introspect.AnnotationCollector
        /* renamed from: a */
        public boolean mo53544a(Annotation annotation) {
            return this.f14715c.containsKey(annotation.annotationType());
        }

        @Override // com.fasterxml.jackson.databind.introspect.AnnotationCollector
        /* renamed from: b */
        public AnnotationCollector mo53543b(Annotation annotation) {
            this.f14715c.put(annotation.annotationType(), annotation);
            return this;
        }
    }

    /* loaded from: classes3.dex */
    public static class NoAnnotations implements AbstractC5091a, Serializable {
        private static final long serialVersionUID = 1;

        @Override // com.fasterxml.jackson.databind.util.AbstractC5091a
        public <A extends Annotation> A get(Class<A> cls) {
            return null;
        }

        @Override // com.fasterxml.jackson.databind.util.AbstractC5091a
        public boolean has(Class<?> cls) {
            return false;
        }

        @Override // com.fasterxml.jackson.databind.util.AbstractC5091a
        public boolean hasOneOf(Class<? extends Annotation>[] clsArr) {
            return false;
        }

        @Override // com.fasterxml.jackson.databind.util.AbstractC5091a
        public int size() {
            return 0;
        }

        NoAnnotations() {
        }
    }

    /* loaded from: classes3.dex */
    public static class OneAnnotation implements AbstractC5091a, Serializable {
        private static final long serialVersionUID = 1;
        private final Class<?> _type;
        private final Annotation _value;

        @Override // com.fasterxml.jackson.databind.util.AbstractC5091a
        public int size() {
            return 1;
        }

        public OneAnnotation(Class<?> cls, Annotation annotation) {
            this._type = cls;
            this._value = annotation;
        }

        @Override // com.fasterxml.jackson.databind.util.AbstractC5091a
        public <A extends Annotation> A get(Class<A> cls) {
            if (this._type == cls) {
                return (A) this._value;
            }
            return null;
        }

        @Override // com.fasterxml.jackson.databind.util.AbstractC5091a
        public boolean has(Class<?> cls) {
            return this._type == cls;
        }

        @Override // com.fasterxml.jackson.databind.util.AbstractC5091a
        public boolean hasOneOf(Class<? extends Annotation>[] clsArr) {
            for (Class<? extends Annotation> cls : clsArr) {
                if (cls == this._type) {
                    return true;
                }
            }
            return false;
        }
    }

    /* loaded from: classes3.dex */
    public static class TwoAnnotations implements AbstractC5091a, Serializable {
        private static final long serialVersionUID = 1;
        private final Class<?> _type1;
        private final Class<?> _type2;
        private final Annotation _value1;
        private final Annotation _value2;

        @Override // com.fasterxml.jackson.databind.util.AbstractC5091a
        public int size() {
            return 2;
        }

        public TwoAnnotations(Class<?> cls, Annotation annotation, Class<?> cls2, Annotation annotation2) {
            this._type1 = cls;
            this._value1 = annotation;
            this._type2 = cls2;
            this._value2 = annotation2;
        }

        @Override // com.fasterxml.jackson.databind.util.AbstractC5091a
        public <A extends Annotation> A get(Class<A> cls) {
            if (this._type1 == cls) {
                return (A) this._value1;
            }
            if (this._type2 == cls) {
                return (A) this._value2;
            }
            return null;
        }

        @Override // com.fasterxml.jackson.databind.util.AbstractC5091a
        public boolean has(Class<?> cls) {
            return this._type1 == cls || this._type2 == cls;
        }

        @Override // com.fasterxml.jackson.databind.util.AbstractC5091a
        public boolean hasOneOf(Class<? extends Annotation>[] clsArr) {
            for (Class<? extends Annotation> cls : clsArr) {
                if (cls == this._type1 || cls == this._type2) {
                    return true;
                }
            }
            return false;
        }
    }
}
