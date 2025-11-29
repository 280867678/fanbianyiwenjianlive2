package com.fasterxml.jackson.databind.introspect;

import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.introspect.C4938b;
import com.fasterxml.jackson.databind.util.C5105g;
import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.fasterxml.jackson.databind.introspect.d */
/* loaded from: classes3.dex */
public final class C4941d extends C4952l {

    /* renamed from: d */
    private final AbstractC4970q f14748d;

    /* renamed from: e */
    private AnnotatedConstructor f14749e;

    C4941d(AnnotationIntrospector annotationIntrospector, AbstractC4970q qVar) {
        super(annotationIntrospector);
        this.f14748d = qVar;
    }

    /* renamed from: a */
    public static C4938b.C4939a m53502a(AnnotationIntrospector annotationIntrospector, AbstractC4970q qVar, JavaType javaType, Class<?> cls) {
        return new C4941d(annotationIntrospector, qVar).m53501a(javaType, cls);
    }

    /* renamed from: a */
    C4938b.C4939a m53501a(JavaType javaType, Class<?> cls) {
        List<AnnotatedConstructor> b = m53495b(javaType, cls);
        List<AnnotatedMethod> c = m53493c(javaType, cls);
        if (this.f14773c != null) {
            if (this.f14749e != null && this.f14773c.hasIgnoreMarker(this.f14749e)) {
                this.f14749e = null;
            }
            int size = b.size();
            while (true) {
                size--;
                if (size < 0) {
                    break;
                } else if (this.f14773c.hasIgnoreMarker(b.get(size))) {
                    b.remove(size);
                }
            }
            int size2 = c.size();
            while (true) {
                size2--;
                if (size2 < 0) {
                    break;
                } else if (this.f14773c.hasIgnoreMarker(c.get(size2))) {
                    c.remove(size2);
                }
            }
        }
        return new C4938b.C4939a(this.f14749e, b, c);
    }

    /* renamed from: b */
    private List<AnnotatedConstructor> m53495b(JavaType javaType, Class<?> cls) {
        ArrayList arrayList;
        C5105g.C5106a aVar;
        int i;
        List<AnnotatedConstructor> list;
        C5105g.C5106a[] u;
        C5105g.C5106a[] u2;
        if (!javaType.isEnumType()) {
            aVar = null;
            arrayList = null;
            for (C5105g.C5106a aVar2 : C5105g.m52747u(javaType.getRawClass())) {
                if (m53498a(aVar2.m52741a())) {
                    if (aVar2.m52740b() == 0) {
                        aVar = aVar2;
                    } else {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(aVar2);
                    }
                }
            }
        } else {
            aVar = null;
            arrayList = null;
        }
        if (arrayList == null) {
            List<AnnotatedConstructor> emptyList = Collections.emptyList();
            if (aVar == null) {
                return emptyList;
            }
            list = emptyList;
            i = 0;
        } else {
            i = arrayList.size();
            list = new ArrayList<>(i);
            for (int i2 = 0; i2 < i; i2++) {
                list.add(null);
            }
        }
        if (cls != null) {
            C4953m[] mVarArr = null;
            C5105g.C5106a aVar3 = aVar;
            for (C5105g.C5106a aVar4 : C5105g.m52747u(cls)) {
                if (aVar4.m52740b() == 0) {
                    if (aVar3 != null) {
                        this.f14749e = m53500a(aVar3, aVar4);
                        aVar3 = null;
                    }
                } else if (arrayList != null) {
                    if (mVarArr == null) {
                        mVarArr = new C4953m[i];
                        for (int i3 = 0; i3 < i; i3++) {
                            mVarArr[i3] = new C4953m(((C5105g.C5106a) arrayList.get(i3)).m52741a());
                        }
                    }
                    C4953m mVar = new C4953m(aVar4.m52741a());
                    int i4 = 0;
                    while (true) {
                        if (i4 >= i) {
                            break;
                        } else if (mVar.equals(mVarArr[i4])) {
                            list.set(i4, m53494b((C5105g.C5106a) arrayList.get(i4), aVar4));
                            break;
                        } else {
                            i4++;
                        }
                    }
                }
            }
            aVar = aVar3;
        }
        if (aVar != null) {
            this.f14749e = m53500a(aVar, (C5105g.C5106a) null);
        }
        for (int i5 = 0; i5 < i; i5++) {
            if (list.get(i5) == null) {
                list.set(i5, m53494b((C5105g.C5106a) arrayList.get(i5), (C5105g.C5106a) null));
            }
        }
        return list;
    }

    /* renamed from: c */
    private List<AnnotatedMethod> m53493c(JavaType javaType, Class<?> cls) {
        Method[] t;
        Method[] r;
        ArrayList arrayList = null;
        for (Method method : C5105g.m52748t(javaType.getRawClass())) {
            if (Modifier.isStatic(method.getModifiers())) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(method);
            }
        }
        if (arrayList == null) {
            return Collections.emptyList();
        }
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            arrayList2.add(null);
        }
        if (cls != null) {
            C4953m[] mVarArr = null;
            for (Method method2 : C5105g.m52750r(cls)) {
                if (Modifier.isStatic(method2.getModifiers())) {
                    if (mVarArr == null) {
                        mVarArr = new C4953m[size];
                        for (int i2 = 0; i2 < size; i2++) {
                            mVarArr[i2] = new C4953m((Method) arrayList.get(i2));
                        }
                    }
                    C4953m mVar = new C4953m(method2);
                    int i3 = 0;
                    while (true) {
                        if (i3 >= size) {
                            break;
                        } else if (mVar.equals(mVarArr[i3])) {
                            arrayList2.set(i3, m53497a((Method) arrayList.get(i3), method2));
                            break;
                        } else {
                            i3++;
                        }
                    }
                }
            }
        }
        for (int i4 = 0; i4 < size; i4++) {
            if (((AnnotatedMethod) arrayList2.get(i4)) == null) {
                arrayList2.set(i4, m53497a((Method) arrayList.get(i4), (Method) null));
            }
        }
        return arrayList2;
    }

    /* renamed from: a */
    protected AnnotatedConstructor m53500a(C5105g.C5106a aVar, C5105g.C5106a aVar2) {
        if (this.f14773c == null) {
            return new AnnotatedConstructor(this.f14748d, aVar.m52741a(), m53423a(), f14771a);
        }
        return new AnnotatedConstructor(this.f14748d, aVar.m52741a(), m53492c(aVar, aVar2), m53496a(aVar.m52741a().getParameterAnnotations(), aVar2 == null ? null : aVar2.m52741a().getParameterAnnotations()));
    }

    /* renamed from: b */
    protected AnnotatedConstructor m53494b(C5105g.C5106a aVar, C5105g.C5106a aVar2) {
        Annotation[][] annotationArr;
        Annotation[][] annotationArr2;
        int b = aVar.m52740b();
        if (this.f14773c == null) {
            return new AnnotatedConstructor(this.f14748d, aVar.m52741a(), m53423a(), m53422a(b));
        }
        if (b == 0) {
            return new AnnotatedConstructor(this.f14748d, aVar.m52741a(), m53492c(aVar, aVar2), f14771a);
        }
        Annotation[][] e = aVar.m52737e();
        C4947h[] hVarArr = null;
        if (b != e.length) {
            Class<?> c = aVar.m52739c();
            if (c.isEnum() && b == e.length + 2) {
                annotationArr2 = new Annotation[e.length + 2];
                System.arraycopy(e, 0, annotationArr2, 2, e.length);
                hVarArr = m53496a(annotationArr2, (Annotation[][]) null);
            } else if (!c.isMemberClass() || b != e.length + 1) {
                annotationArr2 = e;
            } else {
                annotationArr2 = new Annotation[e.length + 1];
                System.arraycopy(e, 0, annotationArr2, 1, e.length);
                annotationArr2[0] = f14772b;
                hVarArr = m53496a(annotationArr2, (Annotation[][]) null);
            }
            if (hVarArr == null) {
                throw new IllegalStateException(String.format("Internal error: constructor for %s has mismatch: %d parameters; %d sets of annotations", aVar.m52739c().getName(), Integer.valueOf(b), Integer.valueOf(annotationArr2.length)));
            }
        } else {
            if (aVar2 == null) {
                annotationArr = null;
            } else {
                annotationArr = aVar2.m52737e();
            }
            hVarArr = m53496a(e, annotationArr);
        }
        return new AnnotatedConstructor(this.f14748d, aVar.m52741a(), m53492c(aVar, aVar2), hVarArr);
    }

    /* renamed from: a */
    protected AnnotatedMethod m53497a(Method method, Method method2) {
        int length = method.getParameterTypes().length;
        if (this.f14773c == null) {
            return new AnnotatedMethod(this.f14748d, method, m53423a(), m53422a(length));
        }
        if (length == 0) {
            return new AnnotatedMethod(this.f14748d, method, m53499a((AnnotatedElement) method, (AnnotatedElement) method2), f14771a);
        }
        return new AnnotatedMethod(this.f14748d, method, m53499a((AnnotatedElement) method, (AnnotatedElement) method2), m53496a(method.getParameterAnnotations(), method2 == null ? null : method2.getParameterAnnotations()));
    }

    /* renamed from: a */
    private C4947h[] m53496a(Annotation[][] annotationArr, Annotation[][] annotationArr2) {
        int length = annotationArr.length;
        C4947h[] hVarArr = new C4947h[length];
        for (int i = 0; i < length; i++) {
            AnnotationCollector a = m53420a(AnnotationCollector.m53546b(), annotationArr[i]);
            if (annotationArr2 != null) {
                a = m53420a(a, annotationArr2[i]);
            }
            hVarArr[i] = a.mo53541d();
        }
        return hVarArr;
    }

    /* renamed from: c */
    private C4947h m53492c(C5105g.C5106a aVar, C5105g.C5106a aVar2) {
        AnnotationCollector a = m53418a(aVar.m52741a().getDeclaredAnnotations());
        if (aVar2 != null) {
            a = m53420a(a, aVar2.m52741a().getDeclaredAnnotations());
        }
        return a.mo53541d();
    }

    /* renamed from: a */
    private final C4947h m53499a(AnnotatedElement annotatedElement, AnnotatedElement annotatedElement2) {
        AnnotationCollector a = m53418a(annotatedElement.getDeclaredAnnotations());
        if (annotatedElement2 != null) {
            a = m53420a(a, annotatedElement2.getDeclaredAnnotations());
        }
        return a.mo53541d();
    }

    /* renamed from: a */
    private static boolean m53498a(Constructor<?> constructor) {
        return !constructor.isSynthetic();
    }
}
