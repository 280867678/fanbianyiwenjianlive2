package org.aspectj.p539a.p540a.p542b;

import java.lang.annotation.Annotation;
import org.aspectj.lang.reflect.AbstractC20330aa;
import org.aspectj.lang.reflect.AbstractC20334c;
import org.aspectj.lang.reflect.AbstractC20356y;
import org.aspectj.lang.reflect.DeclareAnnotation;

/* renamed from: org.aspectj.a.a.b.c */
/* loaded from: classes.dex */
public class C20246c implements DeclareAnnotation {

    /* renamed from: a */
    private Annotation f62510a;

    /* renamed from: b */
    private String f62511b;

    /* renamed from: c */
    private AbstractC20334c<?> f62512c;

    /* renamed from: d */
    private DeclareAnnotation.Kind f62513d;

    /* renamed from: e */
    private AbstractC20330aa f62514e;

    /* renamed from: f */
    private AbstractC20356y f62515f;

    public C20246c(AbstractC20334c<?> cVar, String str, String str2, Annotation annotation, String str3) {
        this.f62512c = cVar;
        if (str.equals("at_type")) {
            this.f62513d = DeclareAnnotation.Kind.Type;
        } else if (str.equals("at_field")) {
            this.f62513d = DeclareAnnotation.Kind.Field;
        } else if (str.equals("at_method")) {
            this.f62513d = DeclareAnnotation.Kind.Method;
        } else if (str.equals("at_constructor")) {
            this.f62513d = DeclareAnnotation.Kind.Constructor;
        } else {
            throw new IllegalStateException("Unknown declare annotation kind: " + str);
        }
        if (this.f62513d == DeclareAnnotation.Kind.Type) {
            this.f62514e = new C20265s(str2);
        } else {
            this.f62515f = new C20261p(str2);
        }
        this.f62510a = annotation;
        this.f62511b = str3;
    }

    @Override // org.aspectj.lang.reflect.DeclareAnnotation
    /* renamed from: a */
    public AbstractC20334c<?> mo7030a() {
        return this.f62512c;
    }

    @Override // org.aspectj.lang.reflect.DeclareAnnotation
    /* renamed from: b */
    public DeclareAnnotation.Kind mo7029b() {
        return this.f62513d;
    }

    @Override // org.aspectj.lang.reflect.DeclareAnnotation
    /* renamed from: c */
    public AbstractC20356y mo7028c() {
        return this.f62515f;
    }

    @Override // org.aspectj.lang.reflect.DeclareAnnotation
    /* renamed from: d */
    public AbstractC20330aa mo7027d() {
        return this.f62514e;
    }

    @Override // org.aspectj.lang.reflect.DeclareAnnotation
    /* renamed from: e */
    public Annotation mo7026e() {
        return this.f62510a;
    }

    @Override // org.aspectj.lang.reflect.DeclareAnnotation
    /* renamed from: f */
    public String mo7025f() {
        return this.f62511b;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("declare @");
        int i = C202471.f62516a[mo7029b().ordinal()];
        if (i == 1) {
            stringBuffer.append("type : ");
            stringBuffer.append(mo7027d().mo7017a());
        } else if (i == 2) {
            stringBuffer.append("method : ");
            stringBuffer.append(mo7028c().mo6899a());
        } else if (i == 3) {
            stringBuffer.append("field : ");
            stringBuffer.append(mo7028c().mo6899a());
        } else if (i == 4) {
            stringBuffer.append("constructor : ");
            stringBuffer.append(mo7028c().mo6899a());
        }
        stringBuffer.append(" : ");
        stringBuffer.append(mo7025f());
        return stringBuffer.toString();
    }

    /* renamed from: org.aspectj.a.a.b.c$1 */
    /* loaded from: classes.dex */
    static /* synthetic */ class C202471 {

        /* renamed from: a */
        static final /* synthetic */ int[] f62516a = new int[DeclareAnnotation.Kind.values().length];

        static {
            try {
                f62516a[DeclareAnnotation.Kind.Type.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f62516a[DeclareAnnotation.Kind.Method.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f62516a[DeclareAnnotation.Kind.Field.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f62516a[DeclareAnnotation.Kind.Constructor.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }
}
