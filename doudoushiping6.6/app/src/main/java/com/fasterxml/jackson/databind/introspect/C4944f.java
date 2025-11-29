package com.fasterxml.jackson.databind.introspect;

import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.introspect.AbstractC4950k;
import com.fasterxml.jackson.databind.introspect.AbstractC4970q;
import com.fasterxml.jackson.databind.type.TypeFactory;
import com.fasterxml.jackson.databind.util.C5105g;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.fasterxml.jackson.databind.introspect.f */
/* loaded from: classes3.dex */
public class C4944f extends C4952l {

    /* renamed from: d */
    private final AbstractC4950k.AbstractC4951a f14755d;

    C4944f(AnnotationIntrospector annotationIntrospector, AbstractC4950k.AbstractC4951a aVar) {
        super(annotationIntrospector);
        this.f14755d = annotationIntrospector == null ? null : aVar;
    }

    /* renamed from: a */
    public static C4946g m53485a(AnnotationIntrospector annotationIntrospector, AbstractC4970q qVar, AbstractC4950k.AbstractC4951a aVar, TypeFactory typeFactory, JavaType javaType, List<JavaType> list, Class<?> cls) {
        return new C4944f(annotationIntrospector, aVar).m53483a(typeFactory, qVar, javaType, list, cls);
    }

    /* renamed from: a */
    C4946g m53483a(TypeFactory typeFactory, AbstractC4970q qVar, JavaType javaType, List<JavaType> list, Class<?> cls) {
        boolean z;
        Class<?> findMixInClassFor;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        m53481b(qVar, javaType.getRawClass(), linkedHashMap, cls);
        for (JavaType javaType2 : list) {
            AbstractC4950k.AbstractC4951a aVar = this.f14755d;
            m53481b(new AbstractC4970q.C4971a(typeFactory, javaType2.getBindings()), javaType2.getRawClass(), linkedHashMap, aVar == null ? null : aVar.findMixInClassFor(javaType2.getRawClass()));
        }
        AbstractC4950k.AbstractC4951a aVar2 = this.f14755d;
        if (aVar2 == null || (findMixInClassFor = aVar2.findMixInClassFor(Object.class)) == null) {
            z = false;
        } else {
            m53484a(qVar, javaType.getRawClass(), linkedHashMap, findMixInClassFor);
            z = true;
        }
        if (z && this.f14773c != null && !linkedHashMap.isEmpty()) {
            for (Map.Entry<C4953m, C4945a> entry : linkedHashMap.entrySet()) {
                C4953m key = entry.getKey();
                if ("hashCode".equals(key.m53415a()) && key.m53414b() == 0) {
                    try {
                        Method declaredMethod = Object.class.getDeclaredMethod(key.m53415a(), new Class[0]);
                        if (declaredMethod != null) {
                            C4945a value = entry.getValue();
                            value.f14758c = m53416b(value.f14758c, declaredMethod.getDeclaredAnnotations());
                            value.f14757b = declaredMethod;
                        }
                    } catch (Exception unused) {
                    }
                }
            }
        }
        if (linkedHashMap.isEmpty()) {
            return new C4946g();
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(linkedHashMap.size());
        for (Map.Entry<C4953m, C4945a> entry2 : linkedHashMap.entrySet()) {
            AnnotatedMethod a = entry2.getValue().m53480a();
            if (a != null) {
                linkedHashMap2.put(entry2.getKey(), a);
            }
        }
        return new C4946g(linkedHashMap2);
    }

    /* renamed from: b */
    private void m53481b(AbstractC4970q qVar, Class<?> cls, Map<C4953m, C4945a> map, Class<?> cls2) {
        Method[] t;
        if (cls2 != null) {
            m53484a(qVar, cls, map, cls2);
        }
        if (cls != null) {
            for (Method method : C5105g.m52748t(cls)) {
                if (m53482a(method)) {
                    C4953m mVar = new C4953m(method);
                    C4945a aVar = map.get(mVar);
                    if (aVar == null) {
                        map.put(mVar, new C4945a(qVar, method, this.f14773c == null ? AnnotationCollector.m53546b() : m53418a(method.getDeclaredAnnotations())));
                    } else {
                        if (this.f14773c != null) {
                            aVar.f14758c = m53416b(aVar.f14758c, method.getDeclaredAnnotations());
                        }
                        Method method2 = aVar.f14757b;
                        if (method2 == null) {
                            aVar.f14757b = method;
                        } else if (Modifier.isAbstract(method2.getModifiers()) && !Modifier.isAbstract(method.getModifiers())) {
                            aVar.f14757b = method;
                            aVar.f14756a = qVar;
                        }
                    }
                }
            }
        }
    }

    /* renamed from: a */
    protected void m53484a(AbstractC4970q qVar, Class<?> cls, Map<C4953m, C4945a> map, Class<?> cls2) {
        Method[] r;
        if (this.f14773c != null) {
            for (Class<?> cls3 : C5105g.m52800a(cls2, cls, true)) {
                for (Method method : C5105g.m52750r(cls3)) {
                    if (m53482a(method)) {
                        C4953m mVar = new C4953m(method);
                        C4945a aVar = map.get(mVar);
                        Annotation[] declaredAnnotations = method.getDeclaredAnnotations();
                        if (aVar == null) {
                            map.put(mVar, new C4945a(qVar, null, m53418a(declaredAnnotations)));
                        } else {
                            aVar.f14758c = m53416b(aVar.f14758c, declaredAnnotations);
                        }
                    }
                }
            }
        }
    }

    /* renamed from: a */
    private boolean m53482a(Method method) {
        return !Modifier.isStatic(method.getModifiers()) && !method.isSynthetic() && !method.isBridge() && method.getParameterTypes().length <= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.fasterxml.jackson.databind.introspect.f$a */
    /* loaded from: classes4.dex */
    public static final class C4945a {

        /* renamed from: a */
        public AbstractC4970q f14756a;

        /* renamed from: b */
        public Method f14757b;

        /* renamed from: c */
        public AnnotationCollector f14758c;

        public C4945a(AbstractC4970q qVar, Method method, AnnotationCollector annotationCollector) {
            this.f14756a = qVar;
            this.f14757b = method;
            this.f14758c = annotationCollector;
        }

        /* renamed from: a */
        public AnnotatedMethod m53480a() {
            Method method = this.f14757b;
            if (method == null) {
                return null;
            }
            return new AnnotatedMethod(this.f14756a, method, this.f14758c.mo53541d(), null);
        }
    }
}
