package com.fasterxml.jackson.databind.introspect;

import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.introspect.AbstractC4950k;
import com.fasterxml.jackson.databind.introspect.AbstractC4970q;
import com.fasterxml.jackson.databind.type.TypeFactory;
import com.fasterxml.jackson.databind.util.C5105g;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.fasterxml.jackson.databind.introspect.e */
/* loaded from: classes3.dex */
public class C4942e extends C4952l {

    /* renamed from: d */
    private final TypeFactory f14750d;

    /* renamed from: e */
    private final AbstractC4950k.AbstractC4951a f14751e;

    C4942e(AnnotationIntrospector annotationIntrospector, TypeFactory typeFactory, AbstractC4950k.AbstractC4951a aVar) {
        super(annotationIntrospector);
        this.f14750d = typeFactory;
        this.f14751e = annotationIntrospector == null ? null : aVar;
    }

    /* renamed from: a */
    public static List<AnnotatedField> m53491a(AnnotationIntrospector annotationIntrospector, AbstractC4970q qVar, AbstractC4950k.AbstractC4951a aVar, TypeFactory typeFactory, JavaType javaType) {
        return new C4942e(annotationIntrospector, typeFactory, aVar).m53490a(qVar, javaType);
    }

    /* renamed from: a */
    List<AnnotatedField> m53490a(AbstractC4970q qVar, JavaType javaType) {
        Map<String, C4943a> a = m53489a(qVar, javaType, (Map<String, C4943a>) null);
        if (a == null) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList(a.size());
        for (C4943a aVar : a.values()) {
            arrayList.add(aVar.m53486a());
        }
        return arrayList;
    }

    /* renamed from: a */
    private Map<String, C4943a> m53489a(AbstractC4970q qVar, JavaType javaType, Map<String, C4943a> map) {
        Field[] q;
        Class<?> findMixInClassFor;
        JavaType superClass = javaType.getSuperClass();
        if (superClass == null) {
            return map;
        }
        Class<?> rawClass = javaType.getRawClass();
        Map<String, C4943a> a = m53489a(new AbstractC4970q.C4971a(this.f14750d, superClass.getBindings()), superClass, map);
        for (Field field : C5105g.m52751q(rawClass)) {
            if (m53487a(field)) {
                if (a == null) {
                    a = new LinkedHashMap<>();
                }
                C4943a aVar = new C4943a(qVar, field);
                if (this.f14773c != null) {
                    aVar.f14754c = m53420a(aVar.f14754c, field.getDeclaredAnnotations());
                }
                a.put(field.getName(), aVar);
            }
        }
        AbstractC4950k.AbstractC4951a aVar2 = this.f14751e;
        if (!(aVar2 == null || (findMixInClassFor = aVar2.findMixInClassFor(rawClass)) == null)) {
            m53488a(findMixInClassFor, rawClass, a);
        }
        return a;
    }

    /* renamed from: a */
    private void m53488a(Class<?> cls, Class<?> cls2, Map<String, C4943a> map) {
        Field[] q;
        C4943a aVar;
        for (Class<?> cls3 : C5105g.m52782b(cls, cls2, true)) {
            for (Field field : C5105g.m52751q(cls3)) {
                if (m53487a(field) && (aVar = map.get(field.getName())) != null) {
                    aVar.f14754c = m53420a(aVar.f14754c, field.getDeclaredAnnotations());
                }
            }
        }
    }

    /* renamed from: a */
    private boolean m53487a(Field field) {
        return !field.isSynthetic() && !Modifier.isStatic(field.getModifiers());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.fasterxml.jackson.databind.introspect.e$a */
    /* loaded from: classes4.dex */
    public static final class C4943a {

        /* renamed from: a */
        public final AbstractC4970q f14752a;

        /* renamed from: b */
        public final Field f14753b;

        /* renamed from: c */
        public AnnotationCollector f14754c = AnnotationCollector.m53546b();

        public C4943a(AbstractC4970q qVar, Field field) {
            this.f14752a = qVar;
            this.f14753b = field;
        }

        /* renamed from: a */
        public AnnotatedField m53486a() {
            return new AnnotatedField(this.f14752a, this.f14753b, this.f14754c.mo53541d());
        }
    }
}
