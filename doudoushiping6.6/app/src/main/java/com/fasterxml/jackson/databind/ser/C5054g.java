package com.fasterxml.jackson.databind.ser;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.databind.AbstractC4862b;
import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.SerializationConfig;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.introspect.AbstractC4937a;
import com.fasterxml.jackson.databind.introspect.AnnotatedMember;
import com.fasterxml.jackson.databind.util.AbstractC5091a;
import com.fasterxml.jackson.databind.util.C5102d;

/* renamed from: com.fasterxml.jackson.databind.ser.g */
/* loaded from: classes3.dex */
public class C5054g {

    /* renamed from: g */
    private static final Object f14937g = Boolean.FALSE;

    /* renamed from: a */
    protected final SerializationConfig f14938a;

    /* renamed from: b */
    protected final AbstractC4862b f14939b;

    /* renamed from: c */
    protected final AnnotationIntrospector f14940c;

    /* renamed from: d */
    protected Object f14941d;

    /* renamed from: e */
    protected final JsonInclude.Value f14942e;

    /* renamed from: f */
    protected final boolean f14943f;

    public C5054g(SerializationConfig serializationConfig, AbstractC4862b bVar) {
        this.f14938a = serializationConfig;
        this.f14939b = bVar;
        JsonInclude.Value merge = JsonInclude.Value.merge(bVar.mo53466a(JsonInclude.Value.empty()), serializationConfig.getDefaultPropertyInclusion(bVar.m53817b(), JsonInclude.Value.empty()));
        this.f14942e = JsonInclude.Value.merge(serializationConfig.getDefaultPropertyInclusion(), merge);
        this.f14943f = merge.getValueInclusion() == JsonInclude.Include.NON_DEFAULT;
        this.f14940c = this.f14938a.getAnnotationIntrospector();
    }

    /* renamed from: a */
    public AbstractC5091a m52967a() {
        return this.f14939b.mo53445h();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Removed duplicated region for block: B:70:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:89:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.fasterxml.jackson.databind.ser.BeanPropertyWriter m52964a(com.fasterxml.jackson.databind.AbstractC5020l r16, com.fasterxml.jackson.databind.introspect.AbstractC4949j r17, com.fasterxml.jackson.databind.JavaType r18, com.fasterxml.jackson.databind.AbstractC4926g<?> r19, com.fasterxml.jackson.databind.jsontype.AbstractC5004e r20, com.fasterxml.jackson.databind.jsontype.AbstractC5004e r21, com.fasterxml.jackson.databind.introspect.AnnotatedMember r22, boolean r23) throws com.fasterxml.jackson.databind.JsonMappingException {
        /*
            Method dump skipped, instructions count: 371
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.databind.ser.C5054g.m52964a(com.fasterxml.jackson.databind.l, com.fasterxml.jackson.databind.introspect.j, com.fasterxml.jackson.databind.JavaType, com.fasterxml.jackson.databind.g, com.fasterxml.jackson.databind.jsontype.e, com.fasterxml.jackson.databind.jsontype.e, com.fasterxml.jackson.databind.introspect.AnnotatedMember, boolean):com.fasterxml.jackson.databind.ser.BeanPropertyWriter");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.fasterxml.jackson.databind.ser.g$1 */
    /* loaded from: classes4.dex */
    public static /* synthetic */ class C50551 {

        /* renamed from: a */
        static final /* synthetic */ int[] f14944a = new int[JsonInclude.Include.values().length];

        static {
            try {
                f14944a[JsonInclude.Include.NON_DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14944a[JsonInclude.Include.NON_ABSENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14944a[JsonInclude.Include.NON_EMPTY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f14944a[JsonInclude.Include.CUSTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f14944a[JsonInclude.Include.NON_NULL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f14944a[JsonInclude.Include.ALWAYS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* renamed from: a */
    protected JavaType m52965a(AbstractC4937a aVar, boolean z, JavaType javaType) throws JsonMappingException {
        JavaType refineSerializationType = this.f14940c.refineSerializationType(this.f14938a, aVar, javaType);
        if (refineSerializationType != javaType) {
            Class<?> rawClass = refineSerializationType.getRawClass();
            Class<?> rawClass2 = javaType.getRawClass();
            if (!rawClass.isAssignableFrom(rawClass2) && !rawClass2.isAssignableFrom(rawClass)) {
                throw new IllegalArgumentException("Illegal concrete-type annotation for method '" + aVar.getName() + "': class " + rawClass.getName() + " not a super-type of (declared) class " + rawClass2.getName());
            }
            javaType = refineSerializationType;
            z = true;
        }
        JsonSerialize.Typing findSerializationTyping = this.f14940c.findSerializationTyping(aVar);
        if (!(findSerializationTyping == null || findSerializationTyping == JsonSerialize.Typing.DEFAULT_TYPING)) {
            z = findSerializationTyping == JsonSerialize.Typing.STATIC;
        }
        if (z) {
            return javaType.withStaticTyping();
        }
        return null;
    }

    /* renamed from: b */
    protected Object m52961b() {
        Object obj = this.f14941d;
        if (obj == null) {
            obj = this.f14939b.mo53454a(this.f14938a.canOverrideAccessModifiers());
            if (obj == null) {
                obj = f14937g;
            }
            this.f14941d = obj;
        }
        if (obj == f14937g) {
            return null;
        }
        return this.f14941d;
    }

    @Deprecated
    /* renamed from: a */
    protected Object m52962a(String str, AnnotatedMember annotatedMember, JavaType javaType) {
        Object b = m52961b();
        if (b == null) {
            return m52966a(javaType);
        }
        try {
            return annotatedMember.getValue(b);
        } catch (Exception e) {
            return m52963a(e, str, b);
        }
    }

    @Deprecated
    /* renamed from: a */
    protected Object m52966a(JavaType javaType) {
        return C5102d.m52823a(javaType);
    }

    /* JADX WARN: Code restructure failed: missing block: B:0:?, code lost:
        r3 = r3;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected java.lang.Object m52963a(java.lang.Exception r3, java.lang.String r4, java.lang.Object r5) {
        /*
            r2 = this;
        L0:
            java.lang.Throwable r0 = r3.getCause()
            if (r0 == 0) goto Lb
            java.lang.Throwable r3 = r3.getCause()
            goto L0
        Lb:
            com.fasterxml.jackson.databind.util.C5105g.m52791a(r3)
            com.fasterxml.jackson.databind.util.C5105g.m52778b(r3)
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Failed to get property '"
            r0.append(r1)
            r0.append(r4)
            java.lang.String r4 = "' of default "
            r0.append(r4)
            java.lang.Class r4 = r5.getClass()
            java.lang.String r4 = r4.getName()
            r0.append(r4)
            java.lang.String r4 = " instance"
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            r3.<init>(r4)
            goto L3e
        L3d:
            throw r3
        L3e:
            goto L3d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.databind.ser.C5054g.m52963a(java.lang.Exception, java.lang.String, java.lang.Object):java.lang.Object");
    }
}
