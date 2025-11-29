package com.fasterxml.jackson.databind.introspect;

import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.cfg.MapperConfig;
import com.fasterxml.jackson.databind.introspect.AbstractC4950k;
import com.fasterxml.jackson.databind.introspect.AnnotationCollector;
import com.fasterxml.jackson.databind.type.TypeBindings;
import com.fasterxml.jackson.databind.type.TypeFactory;
import com.fasterxml.jackson.databind.util.AbstractC5091a;
import com.fasterxml.jackson.databind.util.C5105g;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.util.Collections;
import java.util.List;

/* renamed from: com.fasterxml.jackson.databind.introspect.b */
/* loaded from: classes3.dex */
public final class C4938b extends AbstractC4937a implements AbstractC4970q {

    /* renamed from: n */
    private static final C4939a f14723n = new C4939a(null, Collections.emptyList(), Collections.emptyList());

    /* renamed from: a */
    protected final JavaType f14724a;

    /* renamed from: b */
    protected final Class<?> f14725b;

    /* renamed from: c */
    protected final TypeBindings f14726c;

    /* renamed from: d */
    protected final List<JavaType> f14727d;

    /* renamed from: e */
    protected final AnnotationIntrospector f14728e;

    /* renamed from: f */
    protected final TypeFactory f14729f;

    /* renamed from: g */
    protected final AbstractC4950k.AbstractC4951a f14730g;

    /* renamed from: h */
    protected final Class<?> f14731h;

    /* renamed from: i */
    protected final AbstractC5091a f14732i;

    /* renamed from: j */
    protected C4939a f14733j;

    /* renamed from: k */
    protected C4946g f14734k;

    /* renamed from: l */
    protected List<AnnotatedField> f14735l;

    /* renamed from: m */
    protected transient Boolean f14736m;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C4938b(JavaType javaType, Class<?> cls, List<JavaType> list, Class<?> cls2, AbstractC5091a aVar, TypeBindings typeBindings, AnnotationIntrospector annotationIntrospector, AbstractC4950k.AbstractC4951a aVar2, TypeFactory typeFactory) {
        this.f14724a = javaType;
        this.f14725b = cls;
        this.f14727d = list;
        this.f14731h = cls2;
        this.f14732i = aVar;
        this.f14726c = typeBindings;
        this.f14728e = annotationIntrospector;
        this.f14730g = aVar2;
        this.f14729f = typeFactory;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C4938b(Class<?> cls) {
        this.f14724a = null;
        this.f14725b = cls;
        this.f14727d = Collections.emptyList();
        this.f14731h = null;
        this.f14732i = AnnotationCollector.m53548a();
        this.f14726c = TypeBindings.emptyBindings();
        this.f14728e = null;
        this.f14730g = null;
        this.f14729f = null;
    }

    @Deprecated
    /* renamed from: a */
    public static C4938b m53534a(JavaType javaType, MapperConfig<?> mapperConfig) {
        return m53533a(javaType, mapperConfig, mapperConfig);
    }

    @Deprecated
    /* renamed from: a */
    public static C4938b m53533a(JavaType javaType, MapperConfig<?> mapperConfig, AbstractC4950k.AbstractC4951a aVar) {
        return C4940c.m53514a(mapperConfig, javaType, aVar);
    }

    @Deprecated
    /* renamed from: a */
    public static C4938b m53532a(Class<?> cls, MapperConfig<?> mapperConfig) {
        return m53531a(cls, mapperConfig, mapperConfig);
    }

    @Deprecated
    /* renamed from: a */
    public static C4938b m53531a(Class<?> cls, MapperConfig<?> mapperConfig, AbstractC4950k.AbstractC4951a aVar) {
        return C4940c.m53512a(mapperConfig, cls, aVar);
    }

    @Override // com.fasterxml.jackson.databind.introspect.AbstractC4970q
    /* renamed from: a */
    public JavaType mo53305a(Type type) {
        return this.f14729f.constructType(type, this.f14726c);
    }

    /* renamed from: a */
    public Class<?> getAnnotated() {
        return this.f14725b;
    }

    @Override // com.fasterxml.jackson.databind.introspect.AbstractC4937a
    public int getModifiers() {
        return this.f14725b.getModifiers();
    }

    @Override // com.fasterxml.jackson.databind.introspect.AbstractC4937a
    public String getName() {
        return this.f14725b.getName();
    }

    @Override // com.fasterxml.jackson.databind.introspect.AbstractC4937a
    public <A extends Annotation> A getAnnotation(Class<A> cls) {
        return (A) this.f14732i.get(cls);
    }

    @Override // com.fasterxml.jackson.databind.introspect.AbstractC4937a
    public boolean hasAnnotation(Class<?> cls) {
        return this.f14732i.has(cls);
    }

    @Override // com.fasterxml.jackson.databind.introspect.AbstractC4937a
    public boolean hasOneOf(Class<? extends Annotation>[] clsArr) {
        return this.f14732i.hasOneOf(clsArr);
    }

    @Override // com.fasterxml.jackson.databind.introspect.AbstractC4937a
    public Class<?> getRawType() {
        return this.f14725b;
    }

    @Override // com.fasterxml.jackson.databind.introspect.AbstractC4937a
    @Deprecated
    public Iterable<Annotation> annotations() {
        AbstractC5091a aVar = this.f14732i;
        if (aVar instanceof C4947h) {
            return ((C4947h) aVar).m53476a();
        }
        if (!(aVar instanceof AnnotationCollector.OneAnnotation) && !(aVar instanceof AnnotationCollector.TwoAnnotations)) {
            return Collections.emptyList();
        }
        throw new UnsupportedOperationException("please use getAnnotations/ hasAnnotation to check for Annotations");
    }

    @Override // com.fasterxml.jackson.databind.introspect.AbstractC4937a
    public JavaType getType() {
        return this.f14724a;
    }

    /* renamed from: b */
    public AbstractC5091a m53529b() {
        return this.f14732i;
    }

    /* renamed from: c */
    public boolean m53528c() {
        return this.f14732i.size() > 0;
    }

    /* renamed from: d */
    public AnnotatedConstructor m53527d() {
        return m53516o().f14737a;
    }

    /* renamed from: e */
    public List<AnnotatedConstructor> m53526e() {
        return m53516o().f14738b;
    }

    /* renamed from: f */
    public List<AnnotatedMethod> m53525f() {
        return m53516o().f14739c;
    }

    @Deprecated
    /* renamed from: g */
    public List<AnnotatedMethod> m53524g() {
        return m53525f();
    }

    /* renamed from: h */
    public Iterable<AnnotatedMethod> m53523h() {
        return m53517n();
    }

    /* renamed from: i */
    public int m53522i() {
        return m53517n().m53479a();
    }

    /* renamed from: a */
    public AnnotatedMethod m53530a(String str, Class<?>[] clsArr) {
        return m53517n().m53478a(str, clsArr);
    }

    /* renamed from: j */
    public int m53521j() {
        return m53518m().size();
    }

    /* renamed from: k */
    public Iterable<AnnotatedField> m53520k() {
        return m53518m();
    }

    /* renamed from: l */
    public boolean m53519l() {
        Boolean bool = this.f14736m;
        if (bool == null) {
            bool = Boolean.valueOf(C5105g.m52763g(this.f14725b));
            this.f14736m = bool;
        }
        return bool.booleanValue();
    }

    /* renamed from: m */
    private final List<AnnotatedField> m53518m() {
        List<AnnotatedField> list = this.f14735l;
        if (list == null) {
            JavaType javaType = this.f14724a;
            if (javaType == null) {
                list = Collections.emptyList();
            } else {
                list = C4942e.m53491a(this.f14728e, this, this.f14730g, this.f14729f, javaType);
            }
            this.f14735l = list;
        }
        return list;
    }

    /* renamed from: n */
    private final C4946g m53517n() {
        C4946g gVar = this.f14734k;
        if (gVar == null) {
            JavaType javaType = this.f14724a;
            if (javaType == null) {
                gVar = new C4946g();
            } else {
                gVar = C4944f.m53485a(this.f14728e, this, this.f14730g, this.f14729f, javaType, this.f14727d, this.f14731h);
            }
            this.f14734k = gVar;
        }
        return gVar;
    }

    /* renamed from: o */
    private final C4939a m53516o() {
        C4939a aVar = this.f14733j;
        if (aVar == null) {
            JavaType javaType = this.f14724a;
            if (javaType == null) {
                aVar = f14723n;
            } else {
                aVar = C4941d.m53502a(this.f14728e, this, javaType, this.f14731h);
            }
            this.f14733j = aVar;
        }
        return aVar;
    }

    @Override // com.fasterxml.jackson.databind.introspect.AbstractC4937a
    public String toString() {
        return "[AnnotedClass " + this.f14725b.getName() + "]";
    }

    @Override // com.fasterxml.jackson.databind.introspect.AbstractC4937a
    public int hashCode() {
        return this.f14725b.getName().hashCode();
    }

    @Override // com.fasterxml.jackson.databind.introspect.AbstractC4937a
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return C5105g.m52795a(obj, getClass()) && ((C4938b) obj).f14725b == this.f14725b;
    }

    /* renamed from: com.fasterxml.jackson.databind.introspect.b$a */
    /* loaded from: classes3.dex */
    public static final class C4939a {

        /* renamed from: a */
        public final AnnotatedConstructor f14737a;

        /* renamed from: b */
        public final List<AnnotatedConstructor> f14738b;

        /* renamed from: c */
        public final List<AnnotatedMethod> f14739c;

        public C4939a(AnnotatedConstructor annotatedConstructor, List<AnnotatedConstructor> list, List<AnnotatedMethod> list2) {
            this.f14737a = annotatedConstructor;
            this.f14738b = list;
            this.f14739c = list2;
        }
    }
}
