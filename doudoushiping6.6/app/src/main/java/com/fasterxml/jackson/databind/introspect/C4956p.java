package com.fasterxml.jackson.databind.introspect;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.PropertyMetadata;
import com.fasterxml.jackson.databind.PropertyName;
import com.fasterxml.jackson.databind.cfg.MapperConfig;
import com.fasterxml.jackson.databind.type.TypeFactory;
import com.fasterxml.jackson.databind.util.C5105g;
import com.umeng.commonsdk.proguard.C16041ao;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* renamed from: com.fasterxml.jackson.databind.introspect.p */
/* loaded from: classes3.dex */
public class C4956p extends AbstractC4949j implements Comparable<C4956p> {

    /* renamed from: m */
    private static final AnnotationIntrospector.ReferenceProperty f14801m = AnnotationIntrospector.ReferenceProperty.m53880a("");

    /* renamed from: b */
    protected final boolean f14802b;

    /* renamed from: c */
    protected final MapperConfig<?> f14803c;

    /* renamed from: d */
    protected final AnnotationIntrospector f14804d;

    /* renamed from: e */
    protected final PropertyName f14805e;

    /* renamed from: f */
    protected final PropertyName f14806f;

    /* renamed from: g */
    protected C4967a<AnnotatedField> f14807g;

    /* renamed from: h */
    protected C4967a<AnnotatedParameter> f14808h;

    /* renamed from: i */
    protected C4967a<AnnotatedMethod> f14809i;

    /* renamed from: j */
    protected C4967a<AnnotatedMethod> f14810j;

    /* renamed from: k */
    protected transient PropertyMetadata f14811k;

    /* renamed from: l */
    protected transient AnnotationIntrospector.ReferenceProperty f14812l;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.fasterxml.jackson.databind.introspect.p$c */
    /* loaded from: classes4.dex */
    public interface AbstractC4969c<T> {
        /* renamed from: b */
        T mo53306b(AnnotatedMember annotatedMember);
    }

    public C4956p(MapperConfig<?> mapperConfig, AnnotationIntrospector annotationIntrospector, boolean z, PropertyName propertyName) {
        this(mapperConfig, annotationIntrospector, z, propertyName, propertyName);
    }

    protected C4956p(MapperConfig<?> mapperConfig, AnnotationIntrospector annotationIntrospector, boolean z, PropertyName propertyName, PropertyName propertyName2) {
        this.f14803c = mapperConfig;
        this.f14804d = annotationIntrospector;
        this.f14806f = propertyName;
        this.f14805e = propertyName2;
        this.f14802b = z;
    }

    protected C4956p(C4956p pVar, PropertyName propertyName) {
        this.f14803c = pVar.f14803c;
        this.f14804d = pVar.f14804d;
        this.f14806f = pVar.f14806f;
        this.f14805e = propertyName;
        this.f14807g = pVar.f14807g;
        this.f14808h = pVar.f14808h;
        this.f14809i = pVar.f14809i;
        this.f14810j = pVar.f14810j;
        this.f14802b = pVar.f14802b;
    }

    /* renamed from: c */
    public C4956p mo52686a(PropertyName propertyName) {
        return new C4956p(this, propertyName);
    }

    /* renamed from: b */
    public C4956p mo52681a(String str) {
        PropertyName withSimpleName = this.f14805e.withSimpleName(str);
        return withSimpleName == this.f14805e ? this : new C4956p(this, withSimpleName);
    }

    /* renamed from: a */
    public int compareTo(C4956p pVar) {
        if (this.f14808h != null) {
            if (pVar.f14808h == null) {
                return -1;
            }
        } else if (pVar.f14808h != null) {
            return 1;
        }
        return getName().compareTo(pVar.getName());
    }

    @Override // com.fasterxml.jackson.databind.introspect.AbstractC4949j, com.fasterxml.jackson.databind.util.AbstractC5115n
    public String getName() {
        PropertyName propertyName = this.f14805e;
        if (propertyName == null) {
            return null;
        }
        return propertyName.getSimpleName();
    }

    @Override // com.fasterxml.jackson.databind.introspect.AbstractC4949j
    /* renamed from: a */
    public PropertyName mo52689a() {
        return this.f14805e;
    }

    @Override // com.fasterxml.jackson.databind.introspect.AbstractC4949j
    /* renamed from: b */
    public boolean mo52679b(PropertyName propertyName) {
        return this.f14805e.equals(propertyName);
    }

    @Override // com.fasterxml.jackson.databind.introspect.AbstractC4949j
    /* renamed from: b */
    public String mo52680b() {
        return this.f14806f.getSimpleName();
    }

    @Override // com.fasterxml.jackson.databind.introspect.AbstractC4949j
    /* renamed from: c */
    public PropertyName mo52678c() {
        AnnotationIntrospector annotationIntrospector;
        AnnotatedMember x = mo52663x();
        if (x == null || (annotationIntrospector = this.f14804d) == null) {
            return null;
        }
        return annotationIntrospector.findWrapperName(x);
    }

    @Override // com.fasterxml.jackson.databind.introspect.AbstractC4949j
    /* renamed from: d */
    public boolean mo52677d() {
        return m53331e(this.f14807g) || m53331e(this.f14809i) || m53331e(this.f14810j) || m53330f(this.f14808h);
    }

    @Override // com.fasterxml.jackson.databind.introspect.AbstractC4949j
    /* renamed from: e */
    public boolean mo52676e() {
        return m53330f(this.f14807g) || m53330f(this.f14809i) || m53330f(this.f14810j) || m53330f(this.f14808h);
    }

    @Override // com.fasterxml.jackson.databind.introspect.AbstractC4949j
    /* renamed from: h */
    public PropertyMetadata mo52673h() {
        PropertyMetadata propertyMetadata;
        if (this.f14811k == null) {
            Boolean E = m53367E();
            String F = m53366F();
            Integer G = m53365G();
            String H = m53364H();
            if (E == null && G == null && H == null) {
                if (F == null) {
                    propertyMetadata = PropertyMetadata.STD_REQUIRED_OR_OPTIONAL;
                } else {
                    propertyMetadata = PropertyMetadata.STD_REQUIRED_OR_OPTIONAL.withDescription(F);
                }
                this.f14811k = propertyMetadata;
            } else {
                this.f14811k = PropertyMetadata.construct(E, F, G, H);
            }
            if (!this.f14802b) {
                this.f14811k = m53355a(this.f14811k);
            }
        }
        return this.f14811k;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x006c  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected com.fasterxml.jackson.databind.PropertyMetadata m53355a(com.fasterxml.jackson.databind.PropertyMetadata r8) {
        /*
            r7 = this;
            com.fasterxml.jackson.databind.introspect.AnnotatedMember r0 = r7.mo52663x()
            com.fasterxml.jackson.databind.introspect.AnnotatedMember r1 = r7.m53426u()
            r2 = 0
            r3 = 0
            r4 = 1
            if (r0 == 0) goto L76
            com.fasterxml.jackson.databind.AnnotationIntrospector r5 = r7.f14804d
            if (r5 == 0) goto L39
            if (r1 == 0) goto L28
            java.lang.Boolean r5 = r5.findMergeInfo(r0)
            if (r5 == 0) goto L28
            boolean r4 = r5.booleanValue()
            if (r4 == 0) goto L27
            com.fasterxml.jackson.databind.PropertyMetadata$a r4 = com.fasterxml.jackson.databind.PropertyMetadata.C4845a.m53865c(r1)
            com.fasterxml.jackson.databind.PropertyMetadata r8 = r8.withMergeInfo(r4)
        L27:
            r4 = 0
        L28:
            com.fasterxml.jackson.databind.AnnotationIntrospector r5 = r7.f14804d
            com.fasterxml.jackson.annotation.JsonSetter$Value r0 = r5.findSetterInfo(r0)
            if (r0 == 0) goto L39
            com.fasterxml.jackson.annotation.Nulls r3 = r0.nonDefaultValueNulls()
            com.fasterxml.jackson.annotation.Nulls r0 = r0.nonDefaultContentNulls()
            goto L3a
        L39:
            r0 = r3
        L3a:
            if (r4 != 0) goto L40
            if (r3 == 0) goto L40
            if (r0 != 0) goto L77
        L40:
            java.lang.Class r5 = r7.mo52674g()
            com.fasterxml.jackson.databind.cfg.MapperConfig<?> r6 = r7.f14803c
            com.fasterxml.jackson.databind.cfg.b r5 = r6.getConfigOverride(r5)
            com.fasterxml.jackson.annotation.JsonSetter$Value r6 = r5.getSetterInfo()
            if (r6 == 0) goto L5c
            if (r3 != 0) goto L56
            com.fasterxml.jackson.annotation.Nulls r3 = r6.nonDefaultValueNulls()
        L56:
            if (r0 != 0) goto L5c
            com.fasterxml.jackson.annotation.Nulls r0 = r6.nonDefaultContentNulls()
        L5c:
            if (r4 == 0) goto L77
            if (r1 == 0) goto L77
            java.lang.Boolean r5 = r5.getMergeable()
            if (r5 == 0) goto L77
            boolean r4 = r5.booleanValue()
            if (r4 == 0) goto L74
            com.fasterxml.jackson.databind.PropertyMetadata$a r4 = com.fasterxml.jackson.databind.PropertyMetadata.C4845a.m53866b(r1)
            com.fasterxml.jackson.databind.PropertyMetadata r8 = r8.withMergeInfo(r4)
        L74:
            r4 = 0
            goto L77
        L76:
            r0 = r3
        L77:
            if (r4 != 0) goto L7d
            if (r3 == 0) goto L7d
            if (r0 != 0) goto La9
        L7d:
            com.fasterxml.jackson.databind.cfg.MapperConfig<?> r2 = r7.f14803c
            com.fasterxml.jackson.annotation.JsonSetter$Value r2 = r2.getDefaultSetterInfo()
            if (r3 != 0) goto L89
            com.fasterxml.jackson.annotation.Nulls r3 = r2.nonDefaultValueNulls()
        L89:
            if (r0 != 0) goto L8f
            com.fasterxml.jackson.annotation.Nulls r0 = r2.nonDefaultContentNulls()
        L8f:
            if (r4 == 0) goto La9
            com.fasterxml.jackson.databind.cfg.MapperConfig<?> r2 = r7.f14803c
            java.lang.Boolean r2 = r2.getDefaultMergeable()
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            boolean r2 = r4.equals(r2)
            if (r2 == 0) goto La9
            if (r1 == 0) goto La9
            com.fasterxml.jackson.databind.PropertyMetadata$a r1 = com.fasterxml.jackson.databind.PropertyMetadata.C4845a.m53867a(r1)
            com.fasterxml.jackson.databind.PropertyMetadata r8 = r8.withMergeInfo(r1)
        La9:
            if (r3 != 0) goto Lad
            if (r0 == 0) goto Lb1
        Lad:
            com.fasterxml.jackson.databind.PropertyMetadata r8 = r8.withNulls(r3, r0)
        Lb1:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.databind.introspect.C4956p.m53355a(com.fasterxml.jackson.databind.PropertyMetadata):com.fasterxml.jackson.databind.PropertyMetadata");
    }

    @Override // com.fasterxml.jackson.databind.introspect.AbstractC4949j
    /* renamed from: f */
    public JavaType mo52675f() {
        if (this.f14802b) {
            AnnotatedMethod p = mo52668p();
            if (p != null) {
                return p.getType();
            }
            AnnotatedField r = mo52666r();
            if (r == null) {
                return TypeFactory.unknownType();
            }
            return r.getType();
        }
        AnnotatedMember s = mo52665s();
        if (s == null) {
            AnnotatedMethod q = mo52667q();
            if (q != null) {
                return q.getParameterType(0);
            }
            s = mo52666r();
        }
        if (s == null && (s = mo52668p()) == null) {
            return TypeFactory.unknownType();
        }
        return s.getType();
    }

    @Override // com.fasterxml.jackson.databind.introspect.AbstractC4949j
    /* renamed from: g */
    public Class<?> mo52674g() {
        return mo52675f().getRawClass();
    }

    @Override // com.fasterxml.jackson.databind.introspect.AbstractC4949j
    /* renamed from: l */
    public boolean mo52672l() {
        return this.f14809i != null;
    }

    @Override // com.fasterxml.jackson.databind.introspect.AbstractC4949j
    /* renamed from: m */
    public boolean mo52671m() {
        return this.f14810j != null;
    }

    @Override // com.fasterxml.jackson.databind.introspect.AbstractC4949j
    /* renamed from: n */
    public boolean mo52670n() {
        return this.f14807g != null;
    }

    @Override // com.fasterxml.jackson.databind.introspect.AbstractC4949j
    /* renamed from: o */
    public boolean mo52669o() {
        return this.f14808h != null;
    }

    @Override // com.fasterxml.jackson.databind.introspect.AbstractC4949j
    /* renamed from: j */
    public boolean mo53327j() {
        return (this.f14808h == null && this.f14810j == null && this.f14807g == null) ? false : true;
    }

    @Override // com.fasterxml.jackson.databind.introspect.AbstractC4949j
    /* renamed from: k */
    public boolean mo53326k() {
        return (this.f14809i == null && this.f14807g == null) ? false : true;
    }

    @Override // com.fasterxml.jackson.databind.introspect.AbstractC4949j
    /* renamed from: p */
    public AnnotatedMethod mo52668p() {
        C4967a<AnnotatedMethod> aVar = this.f14809i;
        if (aVar == null) {
            return null;
        }
        C4967a<AnnotatedMethod> aVar2 = aVar.f14824b;
        if (aVar2 == null) {
            return aVar.f14823a;
        }
        for (C4967a<AnnotatedMethod> aVar3 = aVar2; aVar3 != null; aVar3 = aVar3.f14824b) {
            Class<?> declaringClass = aVar.f14823a.getDeclaringClass();
            Class<?> declaringClass2 = aVar3.f14823a.getDeclaringClass();
            if (declaringClass != declaringClass2) {
                if (!declaringClass.isAssignableFrom(declaringClass2)) {
                    if (declaringClass2.isAssignableFrom(declaringClass)) {
                        continue;
                    }
                }
                aVar = aVar3;
            }
            int a = m53353a(aVar3.f14823a);
            int a2 = m53353a(aVar.f14823a);
            if (a != a2) {
                if (a >= a2) {
                }
                aVar = aVar3;
            } else {
                throw new IllegalArgumentException("Conflicting getter definitions for property \"" + getName() + "\": " + aVar.f14823a.getFullName() + " vs " + aVar3.f14823a.getFullName());
            }
        }
        this.f14809i = aVar.m53314a();
        return aVar.f14823a;
    }

    @Override // com.fasterxml.jackson.databind.introspect.AbstractC4949j
    /* renamed from: q */
    public AnnotatedMethod mo52667q() {
        C4967a<AnnotatedMethod> aVar = this.f14810j;
        if (aVar == null) {
            return null;
        }
        C4967a<AnnotatedMethod> aVar2 = aVar.f14824b;
        if (aVar2 == null) {
            return aVar.f14823a;
        }
        for (C4967a<AnnotatedMethod> aVar3 = aVar2; aVar3 != null; aVar3 = aVar3.f14824b) {
            Class<?> declaringClass = aVar.f14823a.getDeclaringClass();
            Class<?> declaringClass2 = aVar3.f14823a.getDeclaringClass();
            if (declaringClass != declaringClass2) {
                if (!declaringClass.isAssignableFrom(declaringClass2)) {
                    if (declaringClass2.isAssignableFrom(declaringClass)) {
                        continue;
                    }
                }
                aVar = aVar3;
            }
            AnnotatedMethod annotatedMethod = aVar3.f14823a;
            AnnotatedMethod annotatedMethod2 = aVar.f14823a;
            int b = m53340b(annotatedMethod);
            int b2 = m53340b(annotatedMethod2);
            if (b != b2) {
                if (b >= b2) {
                }
                aVar = aVar3;
            } else {
                AnnotationIntrospector annotationIntrospector = this.f14804d;
                if (annotationIntrospector != null) {
                    AnnotatedMethod resolveSetterConflict = annotationIntrospector.resolveSetterConflict(this.f14803c, annotatedMethod2, annotatedMethod);
                    if (resolveSetterConflict != annotatedMethod2) {
                        if (resolveSetterConflict != annotatedMethod) {
                        }
                        aVar = aVar3;
                    } else {
                        continue;
                    }
                }
                throw new IllegalArgumentException(String.format("Conflicting setter definitions for property \"%s\": %s vs %s", getName(), aVar.f14823a.getFullName(), aVar3.f14823a.getFullName()));
            }
        }
        this.f14810j = aVar.m53314a();
        return aVar.f14823a;
    }

    @Override // com.fasterxml.jackson.databind.introspect.AbstractC4949j
    /* renamed from: r */
    public AnnotatedField mo52666r() {
        C4967a<AnnotatedField> aVar = this.f14807g;
        if (aVar == null) {
            return null;
        }
        AnnotatedField annotatedField = aVar.f14823a;
        for (C4967a aVar2 = this.f14807g.f14824b; aVar2 != null; aVar2 = aVar2.f14824b) {
            AnnotatedField annotatedField2 = (AnnotatedField) aVar2.f14823a;
            Class<?> declaringClass = annotatedField.getDeclaringClass();
            Class<?> declaringClass2 = annotatedField2.getDeclaringClass();
            if (declaringClass != declaringClass2) {
                if (declaringClass.isAssignableFrom(declaringClass2)) {
                    annotatedField = annotatedField2;
                } else if (declaringClass2.isAssignableFrom(declaringClass)) {
                }
            }
            throw new IllegalArgumentException("Multiple fields representing property \"" + getName() + "\": " + annotatedField.getFullName() + " vs " + annotatedField2.getFullName());
        }
        return annotatedField;
    }

    @Override // com.fasterxml.jackson.databind.introspect.AbstractC4949j
    /* renamed from: s */
    public AnnotatedParameter mo52665s() {
        C4967a aVar = this.f14808h;
        if (aVar == null) {
            return null;
        }
        while (!(((AnnotatedParameter) aVar.f14823a).getOwner() instanceof AnnotatedConstructor)) {
            aVar = aVar.f14824b;
            if (aVar == null) {
                return this.f14808h.f14823a;
            }
        }
        return (AnnotatedParameter) aVar.f14823a;
    }

    @Override // com.fasterxml.jackson.databind.introspect.AbstractC4949j
    /* renamed from: t */
    public Iterator<AnnotatedParameter> mo52664t() {
        C4967a<AnnotatedParameter> aVar = this.f14808h;
        if (aVar == null) {
            return C5105g.m52812a();
        }
        return new C4968b(aVar);
    }

    @Override // com.fasterxml.jackson.databind.introspect.AbstractC4949j
    /* renamed from: x */
    public AnnotatedMember mo52663x() {
        if (this.f14802b) {
            return m53426u();
        }
        AnnotatedMember v = m53425v();
        return v == null ? m53426u() : v;
    }

    /* renamed from: a */
    protected int m53353a(AnnotatedMethod annotatedMethod) {
        String name = annotatedMethod.getName();
        if (!name.startsWith("get") || name.length() <= 3) {
            return (!name.startsWith(C16041ao.f49850ac) || name.length() <= 2) ? 3 : 2;
        }
        return 1;
    }

    /* renamed from: b */
    protected int m53340b(AnnotatedMethod annotatedMethod) {
        String name = annotatedMethod.getName();
        return (!name.startsWith("set") || name.length() <= 3) ? 2 : 1;
    }

    @Override // com.fasterxml.jackson.databind.introspect.AbstractC4949j
    /* renamed from: y */
    public Class<?>[] mo53325y() {
        return (Class[]) m53346a(new AbstractC4969c<Class<?>[]>() { // from class: com.fasterxml.jackson.databind.introspect.p.1
            /* renamed from: a */
            public Class<?>[] mo53306b(AnnotatedMember annotatedMember) {
                return C4956p.this.f14804d.findViews(annotatedMember);
            }
        });
    }

    @Override // com.fasterxml.jackson.databind.introspect.AbstractC4949j
    /* renamed from: z */
    public AnnotationIntrospector.ReferenceProperty mo53324z() {
        AnnotationIntrospector.ReferenceProperty referenceProperty = this.f14812l;
        if (referenceProperty == null) {
            AnnotationIntrospector.ReferenceProperty referenceProperty2 = (AnnotationIntrospector.ReferenceProperty) m53346a(new AbstractC4969c<AnnotationIntrospector.ReferenceProperty>() { // from class: com.fasterxml.jackson.databind.introspect.p.3
                /* renamed from: a */
                public AnnotationIntrospector.ReferenceProperty mo53306b(AnnotatedMember annotatedMember) {
                    return C4956p.this.f14804d.findReferenceType(annotatedMember);
                }
            });
            this.f14812l = referenceProperty2 == null ? f14801m : referenceProperty2;
            return referenceProperty2;
        } else if (referenceProperty == f14801m) {
            return null;
        } else {
            return referenceProperty;
        }
    }

    @Override // com.fasterxml.jackson.databind.introspect.AbstractC4949j
    /* renamed from: B */
    public boolean mo53369B() {
        Boolean bool = (Boolean) m53346a(new AbstractC4969c<Boolean>() { // from class: com.fasterxml.jackson.databind.introspect.p.4
            /* renamed from: a */
            public Boolean mo53306b(AnnotatedMember annotatedMember) {
                return C4956p.this.f14804d.isTypeId(annotatedMember);
            }
        });
        return bool != null && bool.booleanValue();
    }

    /* renamed from: E */
    protected Boolean m53367E() {
        return (Boolean) m53346a(new AbstractC4969c<Boolean>() { // from class: com.fasterxml.jackson.databind.introspect.p.5
            /* renamed from: a */
            public Boolean mo53306b(AnnotatedMember annotatedMember) {
                return C4956p.this.f14804d.hasRequiredMarker(annotatedMember);
            }
        });
    }

    /* renamed from: F */
    protected String m53366F() {
        return (String) m53346a(new AbstractC4969c<String>() { // from class: com.fasterxml.jackson.databind.introspect.p.6
            /* renamed from: a */
            public String mo53306b(AnnotatedMember annotatedMember) {
                return C4956p.this.f14804d.findPropertyDescription(annotatedMember);
            }
        });
    }

    /* renamed from: G */
    protected Integer m53365G() {
        return (Integer) m53346a(new AbstractC4969c<Integer>() { // from class: com.fasterxml.jackson.databind.introspect.p.7
            /* renamed from: a */
            public Integer mo53306b(AnnotatedMember annotatedMember) {
                return C4956p.this.f14804d.findPropertyIndex(annotatedMember);
            }
        });
    }

    /* renamed from: H */
    protected String m53364H() {
        return (String) m53346a(new AbstractC4969c<String>() { // from class: com.fasterxml.jackson.databind.introspect.p.8
            /* renamed from: a */
            public String mo53306b(AnnotatedMember annotatedMember) {
                return C4956p.this.f14804d.findPropertyDefaultValue(annotatedMember);
            }
        });
    }

    @Override // com.fasterxml.jackson.databind.introspect.AbstractC4949j
    /* renamed from: C */
    public C4954n mo53368C() {
        return (C4954n) m53346a(new AbstractC4969c<C4954n>() { // from class: com.fasterxml.jackson.databind.introspect.p.9
            /* renamed from: a */
            public C4954n mo53306b(AnnotatedMember annotatedMember) {
                C4954n findObjectIdInfo = C4956p.this.f14804d.findObjectIdInfo(annotatedMember);
                return findObjectIdInfo != null ? C4956p.this.f14804d.findObjectReferenceInfo(annotatedMember, findObjectIdInfo) : findObjectIdInfo;
            }
        });
    }

    @Override // com.fasterxml.jackson.databind.introspect.AbstractC4949j
    /* renamed from: D */
    public JsonInclude.Value mo52690D() {
        AnnotatedMember u = m53426u();
        AnnotationIntrospector annotationIntrospector = this.f14804d;
        JsonInclude.Value findPropertyInclusion = annotationIntrospector == null ? null : annotationIntrospector.findPropertyInclusion(u);
        return findPropertyInclusion == null ? JsonInclude.Value.empty() : findPropertyInclusion;
    }

    /* renamed from: I */
    public JsonProperty.Access m53363I() {
        return (JsonProperty.Access) m53345a((AbstractC4969c<AbstractC4969c<JsonProperty.Access>>) new AbstractC4969c<JsonProperty.Access>() { // from class: com.fasterxml.jackson.databind.introspect.p.10
            /* renamed from: a */
            public JsonProperty.Access mo53306b(AnnotatedMember annotatedMember) {
                return C4956p.this.f14804d.findPropertyAccess(annotatedMember);
            }
        }, (AbstractC4969c<JsonProperty.Access>) JsonProperty.Access.AUTO);
    }

    /* renamed from: a */
    public void m53354a(AnnotatedField annotatedField, PropertyName propertyName, boolean z, boolean z2, boolean z3) {
        this.f14807g = new C4967a<>(annotatedField, this.f14807g, propertyName, z, z2, z3);
    }

    /* renamed from: a */
    public void m53351a(AnnotatedParameter annotatedParameter, PropertyName propertyName, boolean z, boolean z2, boolean z3) {
        this.f14808h = new C4967a<>(annotatedParameter, this.f14808h, propertyName, z, z2, z3);
    }

    /* renamed from: a */
    public void m53352a(AnnotatedMethod annotatedMethod, PropertyName propertyName, boolean z, boolean z2, boolean z3) {
        this.f14809i = new C4967a<>(annotatedMethod, this.f14809i, propertyName, z, z2, z3);
    }

    /* renamed from: b */
    public void m53339b(AnnotatedMethod annotatedMethod, PropertyName propertyName, boolean z, boolean z2, boolean z3) {
        this.f14810j = new C4967a<>(annotatedMethod, this.f14810j, propertyName, z, z2, z3);
    }

    /* renamed from: b */
    public void m53337b(C4956p pVar) {
        this.f14807g = m53348a(this.f14807g, pVar.f14807g);
        this.f14808h = m53348a(this.f14808h, pVar.f14808h);
        this.f14809i = m53348a(this.f14809i, pVar.f14809i);
        this.f14810j = m53348a(this.f14810j, pVar.f14810j);
    }

    /* renamed from: a */
    private static <T> C4967a<T> m53348a(C4967a<T> aVar, C4967a<T> aVar2) {
        return aVar == null ? aVar2 : aVar2 == null ? aVar : aVar.m53310b(aVar2);
    }

    /* renamed from: J */
    public void m53362J() {
        this.f14807g = m53338b(this.f14807g);
        this.f14809i = m53338b(this.f14809i);
        this.f14810j = m53338b(this.f14810j);
        this.f14808h = m53338b(this.f14808h);
    }

    /* renamed from: a */
    public JsonProperty.Access m53341a(boolean z) {
        JsonProperty.Access I = m53363I();
        if (I == null) {
            I = JsonProperty.Access.AUTO;
        }
        int i = C49592.f14815a[I.ordinal()];
        if (i == 1) {
            this.f14810j = null;
            this.f14808h = null;
            if (!this.f14802b) {
                this.f14807g = null;
            }
        } else if (i != 2) {
            if (i != 3) {
                this.f14809i = m53333c(this.f14809i);
                this.f14808h = m53333c(this.f14808h);
                if (!z || this.f14809i == null) {
                    this.f14807g = m53333c(this.f14807g);
                    this.f14810j = m53333c(this.f14810j);
                }
            } else {
                this.f14809i = null;
                if (this.f14802b) {
                    this.f14807g = null;
                }
            }
        }
        return I;
    }

    /* renamed from: com.fasterxml.jackson.databind.introspect.p$2 */
    /* loaded from: classes4.dex */
    static /* synthetic */ class C49592 {

        /* renamed from: a */
        static final /* synthetic */ int[] f14815a = new int[JsonProperty.Access.values().length];

        static {
            try {
                f14815a[JsonProperty.Access.READ_ONLY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14815a[JsonProperty.Access.READ_WRITE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14815a[JsonProperty.Access.WRITE_ONLY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f14815a[JsonProperty.Access.AUTO.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* renamed from: K */
    public void m53361K() {
        this.f14808h = null;
    }

    /* renamed from: L */
    public void m53360L() {
        this.f14807g = m53332d(this.f14807g);
        this.f14809i = m53332d(this.f14809i);
        this.f14810j = m53332d(this.f14810j);
        this.f14808h = m53332d(this.f14808h);
    }

    /* renamed from: b */
    public void m53335b(boolean z) {
        if (z) {
            C4967a<AnnotatedMethod> aVar = this.f14809i;
            if (aVar != null) {
                this.f14809i = m53349a(this.f14809i, m53356a(0, aVar, this.f14807g, this.f14808h, this.f14810j));
                return;
            }
            C4967a<AnnotatedField> aVar2 = this.f14807g;
            if (aVar2 != null) {
                this.f14807g = m53349a(this.f14807g, m53356a(0, aVar2, this.f14808h, this.f14810j));
                return;
            }
            return;
        }
        C4967a<AnnotatedParameter> aVar3 = this.f14808h;
        if (aVar3 != null) {
            this.f14808h = m53349a(this.f14808h, m53356a(0, aVar3, this.f14810j, this.f14807g, this.f14809i));
            return;
        }
        C4967a<AnnotatedMethod> aVar4 = this.f14810j;
        if (aVar4 != null) {
            this.f14810j = m53349a(this.f14810j, m53356a(0, aVar4, this.f14807g, this.f14809i));
            return;
        }
        C4967a<AnnotatedField> aVar5 = this.f14807g;
        if (aVar5 != null) {
            this.f14807g = m53349a(this.f14807g, m53356a(0, aVar5, this.f14809i));
        }
    }

    /* renamed from: a */
    private C4947h m53356a(int i, C4967a<? extends AnnotatedMember>... aVarArr) {
        C4947h a = m53350a(aVarArr[i]);
        do {
            i++;
            if (i >= aVarArr.length) {
                return a;
            }
        } while (aVarArr[i] == null);
        return C4947h.m53475a(a, m53356a(i, aVarArr));
    }

    /* renamed from: a */
    private <T extends AnnotatedMember> C4947h m53350a(C4967a<T> aVar) {
        C4947h allAnnotations = aVar.f14823a.getAllAnnotations();
        return aVar.f14824b != null ? C4947h.m53475a(allAnnotations, m53350a(aVar.f14824b)) : allAnnotations;
    }

    /* renamed from: a */
    private <T extends AnnotatedMember> C4967a<T> m53349a(C4967a<T> aVar, C4947h hVar) {
        AnnotatedMember annotatedMember = (AnnotatedMember) aVar.f14823a.withAnnotations(hVar);
        C4967a<T> aVar2 = aVar.f14824b;
        C4967a aVar3 = aVar;
        if (aVar2 != null) {
            aVar3 = (C4967a<T>) aVar.m53313a(m53349a(aVar.f14824b, hVar));
        }
        return aVar3.m53312a((C4967a) annotatedMember);
    }

    /* renamed from: b */
    private <T> C4967a<T> m53338b(C4967a<T> aVar) {
        return aVar == null ? aVar : aVar.m53311b();
    }

    /* renamed from: c */
    private <T> C4967a<T> m53333c(C4967a<T> aVar) {
        return aVar == null ? aVar : aVar.m53309c();
    }

    /* renamed from: d */
    private <T> C4967a<T> m53332d(C4967a<T> aVar) {
        return aVar == null ? aVar : aVar.m53308d();
    }

    /* renamed from: e */
    private <T> boolean m53331e(C4967a<T> aVar) {
        while (aVar != null) {
            if (aVar.f14825c != null && aVar.f14825c.hasSimpleName()) {
                return true;
            }
            aVar = aVar.f14824b;
        }
        return false;
    }

    /* renamed from: f */
    private <T> boolean m53330f(C4967a<T> aVar) {
        while (aVar != null) {
            if (aVar.f14825c != null && aVar.f14826d) {
                return true;
            }
            aVar = aVar.f14824b;
        }
        return false;
    }

    /* renamed from: M */
    public boolean m53359M() {
        return m53329g(this.f14807g) || m53329g(this.f14809i) || m53329g(this.f14810j) || m53329g(this.f14808h);
    }

    /* renamed from: g */
    private <T> boolean m53329g(C4967a<T> aVar) {
        while (aVar != null) {
            if (aVar.f14827e) {
                return true;
            }
            aVar = aVar.f14824b;
        }
        return false;
    }

    /* renamed from: N */
    public boolean m53358N() {
        return m53328h(this.f14807g) || m53328h(this.f14809i) || m53328h(this.f14810j) || m53328h(this.f14808h);
    }

    /* renamed from: h */
    private <T> boolean m53328h(C4967a<T> aVar) {
        while (aVar != null) {
            if (aVar.f14828f) {
                return true;
            }
            aVar = aVar.f14824b;
        }
        return false;
    }

    /* renamed from: O */
    public Set<PropertyName> m53357O() {
        Set<PropertyName> a = m53347a(this.f14808h, m53347a(this.f14810j, m53347a(this.f14809i, m53347a(this.f14807g, (Set<PropertyName>) null))));
        return a == null ? Collections.emptySet() : a;
    }

    /* renamed from: a */
    public Collection<C4956p> m53343a(Collection<PropertyName> collection) {
        HashMap hashMap = new HashMap();
        m53342a(collection, hashMap, this.f14807g);
        m53342a(collection, hashMap, this.f14809i);
        m53342a(collection, hashMap, this.f14810j);
        m53342a(collection, hashMap, this.f14808h);
        return hashMap.values();
    }

    /* renamed from: a */
    private void m53342a(Collection<PropertyName> collection, Map<PropertyName, C4956p> map, C4967a<?> aVar) {
        for (C4967a aVar2 = aVar; aVar2 != null; aVar2 = aVar2.f14824b) {
            PropertyName propertyName = aVar2.f14825c;
            if (aVar2.f14826d && propertyName != null) {
                C4956p pVar = map.get(propertyName);
                if (pVar == null) {
                    pVar = new C4956p(this.f14803c, this.f14804d, this.f14802b, this.f14806f, propertyName);
                    map.put(propertyName, pVar);
                }
                if (aVar == this.f14807g) {
                    pVar.f14807g = aVar2.m53313a((C4967a) pVar.f14807g);
                } else if (aVar == this.f14809i) {
                    pVar.f14809i = aVar2.m53313a((C4967a) pVar.f14809i);
                } else if (aVar == this.f14810j) {
                    pVar.f14810j = aVar2.m53313a((C4967a) pVar.f14810j);
                } else if (aVar == this.f14808h) {
                    pVar.f14808h = aVar2.m53313a((C4967a) pVar.f14808h);
                } else {
                    throw new IllegalStateException("Internal error: mismatched accessors, property: " + this);
                }
            } else if (aVar2.f14827e) {
                throw new IllegalStateException("Conflicting/ambiguous property name definitions (implicit name '" + this.f14805e + "'): found multiple explicit names: " + collection + ", but also implicit accessor: " + aVar2);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:0:?, code lost:
        r2 = r2;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.util.Set<com.fasterxml.jackson.databind.PropertyName> m53347a(com.fasterxml.jackson.databind.introspect.C4956p.C4967a<? extends com.fasterxml.jackson.databind.introspect.AnnotatedMember> r2, java.util.Set<com.fasterxml.jackson.databind.PropertyName> r3) {
        /*
            r1 = this;
        L0:
            if (r2 == 0) goto L1a
            boolean r0 = r2.f14826d
            if (r0 == 0) goto L17
            com.fasterxml.jackson.databind.PropertyName r0 = r2.f14825c
            if (r0 != 0) goto Lb
            goto L17
        Lb:
            if (r3 != 0) goto L12
            java.util.HashSet r3 = new java.util.HashSet
            r3.<init>()
        L12:
            com.fasterxml.jackson.databind.PropertyName r0 = r2.f14825c
            r3.add(r0)
        L17:
            com.fasterxml.jackson.databind.introspect.p$a<T> r2 = r2.f14824b
            goto L0
        L1a:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.databind.introspect.C4956p.m53347a(com.fasterxml.jackson.databind.introspect.p$a, java.util.Set):java.util.Set");
    }

    public String toString() {
        return "[Property '" + this.f14805e + "'; ctors: " + this.f14808h + ", field(s): " + this.f14807g + ", getter(s): " + this.f14809i + ", setter(s): " + this.f14810j + "]";
    }

    /* renamed from: a */
    protected <T> T m53346a(AbstractC4969c<T> cVar) {
        C4967a<AnnotatedField> aVar;
        C4967a<AnnotatedMethod> aVar2;
        T t = null;
        if (this.f14804d == null) {
            return null;
        }
        if (this.f14802b) {
            C4967a<AnnotatedMethod> aVar3 = this.f14809i;
            if (aVar3 != null) {
                t = cVar.mo53306b(aVar3.f14823a);
            }
        } else {
            C4967a<AnnotatedParameter> aVar4 = this.f14808h;
            if (aVar4 != null) {
                t = cVar.mo53306b(aVar4.f14823a);
            }
            if (t == null && (aVar2 = this.f14810j) != null) {
                t = cVar.mo53306b(aVar2.f14823a);
            }
        }
        return (t != null || (aVar = this.f14807g) == null) ? t : cVar.mo53306b(aVar.f14823a);
    }

    /* renamed from: a */
    protected <T> T m53345a(AbstractC4969c<T> cVar, T t) {
        T b;
        T b2;
        T b3;
        T b4;
        T b5;
        T b6;
        T b7;
        T b8;
        if (this.f14804d == null) {
            return null;
        }
        if (this.f14802b) {
            C4967a<AnnotatedMethod> aVar = this.f14809i;
            if (aVar != null && (b8 = cVar.mo53306b(aVar.f14823a)) != null && b8 != t) {
                return b8;
            }
            C4967a<AnnotatedField> aVar2 = this.f14807g;
            if (aVar2 != null && (b7 = cVar.mo53306b(aVar2.f14823a)) != null && b7 != t) {
                return b7;
            }
            C4967a<AnnotatedParameter> aVar3 = this.f14808h;
            if (aVar3 != null && (b6 = cVar.mo53306b(aVar3.f14823a)) != null && b6 != t) {
                return b6;
            }
            C4967a<AnnotatedMethod> aVar4 = this.f14810j;
            if (aVar4 == null || (b5 = cVar.mo53306b(aVar4.f14823a)) == null || b5 == t) {
                return null;
            }
            return b5;
        }
        C4967a<AnnotatedParameter> aVar5 = this.f14808h;
        if (aVar5 != null && (b4 = cVar.mo53306b(aVar5.f14823a)) != null && b4 != t) {
            return b4;
        }
        C4967a<AnnotatedMethod> aVar6 = this.f14810j;
        if (aVar6 != null && (b3 = cVar.mo53306b(aVar6.f14823a)) != null && b3 != t) {
            return b3;
        }
        C4967a<AnnotatedField> aVar7 = this.f14807g;
        if (aVar7 != null && (b2 = cVar.mo53306b(aVar7.f14823a)) != null && b2 != t) {
            return b2;
        }
        C4967a<AnnotatedMethod> aVar8 = this.f14809i;
        if (aVar8 == null || (b = cVar.mo53306b(aVar8.f14823a)) == null || b == t) {
            return null;
        }
        return b;
    }

    /* renamed from: com.fasterxml.jackson.databind.introspect.p$b */
    /* loaded from: classes4.dex */
    protected static class C4968b<T extends AnnotatedMember> implements Iterator<T> {

        /* renamed from: a */
        private C4967a<T> f14829a;

        public C4968b(C4967a<T> aVar) {
            this.f14829a = aVar;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f14829a != null;
        }

        /* renamed from: a */
        public T next() {
            C4967a<T> aVar = this.f14829a;
            if (aVar != null) {
                T t = aVar.f14823a;
                this.f14829a = this.f14829a.f14824b;
                return t;
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: com.fasterxml.jackson.databind.introspect.p$a */
    /* loaded from: classes4.dex */
    public static final class C4967a<T> {

        /* renamed from: a */
        public final T f14823a;

        /* renamed from: b */
        public final C4967a<T> f14824b;

        /* renamed from: c */
        public final PropertyName f14825c;

        /* renamed from: d */
        public final boolean f14826d;

        /* renamed from: e */
        public final boolean f14827e;

        /* renamed from: f */
        public final boolean f14828f;

        public C4967a(T t, C4967a<T> aVar, PropertyName propertyName, boolean z, boolean z2, boolean z3) {
            this.f14823a = t;
            this.f14824b = aVar;
            this.f14825c = (propertyName == null || propertyName.isEmpty()) ? null : propertyName;
            if (z) {
                if (this.f14825c == null) {
                    throw new IllegalArgumentException("Cannot pass true for 'explName' if name is null/empty");
                } else if (!propertyName.hasSimpleName()) {
                    z = false;
                }
            }
            this.f14826d = z;
            this.f14827e = z2;
            this.f14828f = z3;
        }

        /* renamed from: a */
        public C4967a<T> m53314a() {
            return this.f14824b == null ? this : new C4967a<>(this.f14823a, null, this.f14825c, this.f14826d, this.f14827e, this.f14828f);
        }

        /* renamed from: a */
        public C4967a<T> m53312a(T t) {
            return t == this.f14823a ? this : new C4967a<>(t, this.f14824b, this.f14825c, this.f14826d, this.f14827e, this.f14828f);
        }

        /* renamed from: a */
        public C4967a<T> m53313a(C4967a<T> aVar) {
            return aVar == this.f14824b ? this : new C4967a<>(this.f14823a, aVar, this.f14825c, this.f14826d, this.f14827e, this.f14828f);
        }

        /* renamed from: b */
        public C4967a<T> m53311b() {
            C4967a<T> b;
            if (this.f14828f) {
                C4967a<T> aVar = this.f14824b;
                if (aVar == null) {
                    return null;
                }
                return aVar.m53311b();
            }
            C4967a<T> aVar2 = this.f14824b;
            return (aVar2 == null || (b = aVar2.m53311b()) == this.f14824b) ? this : m53313a((C4967a) b);
        }

        /* renamed from: c */
        public C4967a<T> m53309c() {
            C4967a<T> aVar = this.f14824b;
            C4967a<T> c = aVar == null ? null : aVar.m53309c();
            return this.f14827e ? m53313a((C4967a) c) : c;
        }

        /* renamed from: b */
        protected C4967a<T> m53310b(C4967a<T> aVar) {
            C4967a<T> aVar2 = this.f14824b;
            if (aVar2 == null) {
                return m53313a((C4967a) aVar);
            }
            return m53313a((C4967a) aVar2.m53310b(aVar));
        }

        /* renamed from: d */
        public C4967a<T> m53308d() {
            C4967a<T> aVar = this.f14824b;
            if (aVar == null) {
                return this;
            }
            C4967a<T> d = aVar.m53308d();
            if (this.f14825c != null) {
                if (d.f14825c == null) {
                    return m53313a((C4967a) null);
                }
                return m53313a((C4967a) d);
            } else if (d.f14825c != null) {
                return d;
            } else {
                boolean z = this.f14827e;
                if (z == d.f14827e) {
                    return m53313a((C4967a) d);
                }
                return z ? m53313a((C4967a) null) : d;
            }
        }

        public String toString() {
            String format = String.format("%s[visible=%b,ignore=%b,explicitName=%b]", this.f14823a.toString(), Boolean.valueOf(this.f14827e), Boolean.valueOf(this.f14828f), Boolean.valueOf(this.f14826d));
            if (this.f14824b == null) {
                return format;
            }
            return format + ", " + this.f14824b.toString();
        }
    }
}
