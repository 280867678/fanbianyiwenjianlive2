package com.fasterxml.jackson.databind;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.databind.annotation.AbstractC4856e;
import com.fasterxml.jackson.databind.introspect.AbstractC4949j;
import com.fasterxml.jackson.databind.introspect.AnnotatedConstructor;
import com.fasterxml.jackson.databind.introspect.AnnotatedField;
import com.fasterxml.jackson.databind.introspect.AnnotatedMember;
import com.fasterxml.jackson.databind.introspect.AnnotatedMethod;
import com.fasterxml.jackson.databind.introspect.C4938b;
import com.fasterxml.jackson.databind.introspect.C4954n;
import com.fasterxml.jackson.databind.type.TypeBindings;
import com.fasterxml.jackson.databind.util.AbstractC5091a;
import com.fasterxml.jackson.databind.util.AbstractC5109i;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: com.fasterxml.jackson.databind.b */
/* loaded from: classes3.dex */
public abstract class AbstractC4862b {

    /* renamed from: a */
    protected final JavaType f14522a;

    /* renamed from: A */
    public abstract AbstractC4856e.C4857a mo53470A();

    /* renamed from: B */
    public abstract Class<?>[] mo53469B();

    /* renamed from: a */
    public abstract JsonFormat.Value mo53467a(JsonFormat.Value value);

    /* renamed from: a */
    public abstract JsonInclude.Value mo53466a(JsonInclude.Value value);

    @Deprecated
    /* renamed from: a */
    public abstract JavaType mo53456a(Type type);

    /* renamed from: a */
    public abstract AnnotatedMethod mo53457a(String str, Class<?>[] clsArr);

    /* renamed from: a */
    public abstract Object mo53454a(boolean z);

    /* renamed from: a */
    public abstract Constructor<?> mo53453a(Class<?>... clsArr);

    /* renamed from: b */
    public abstract Method mo53450b(Class<?>... clsArr);

    /* renamed from: d */
    public abstract C4938b mo53449d();

    /* renamed from: e */
    public abstract C4954n mo53448e();

    /* renamed from: f */
    public abstract boolean mo53447f();

    @Deprecated
    /* renamed from: g */
    public abstract TypeBindings mo53446g();

    /* renamed from: h */
    public abstract AbstractC5091a mo53445h();

    /* renamed from: i */
    public abstract List<AbstractC4949j> mo53444i();

    /* renamed from: j */
    public abstract Set<String> mo53443j();

    /* renamed from: k */
    public abstract List<AbstractC4949j> mo53442k();

    @Deprecated
    /* renamed from: l */
    public abstract Map<String, AnnotatedMember> mo53441l();

    /* renamed from: m */
    public abstract List<AnnotatedConstructor> mo53440m();

    /* renamed from: n */
    public abstract List<AnnotatedMethod> mo53439n();

    /* renamed from: o */
    public abstract AnnotatedConstructor mo53438o();

    /* renamed from: p */
    public abstract AnnotatedMember mo53437p();

    /* renamed from: q */
    public abstract AnnotatedMember mo53436q();

    /* renamed from: r */
    public abstract AnnotatedMember mo53435r();

    @Deprecated
    /* renamed from: s */
    public abstract AnnotatedMethod mo53434s();

    /* renamed from: v */
    public abstract AbstractC5109i<Object, Object> mo53433v();

    /* renamed from: w */
    public abstract AbstractC5109i<Object, Object> mo53432w();

    /* renamed from: x */
    public String mo53431x() {
        return null;
    }

    /* renamed from: y */
    public abstract Map<Object, AnnotatedMember> mo53430y();

    /* renamed from: z */
    public abstract Class<?> mo53429z();

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractC4862b(JavaType javaType) {
        this.f14522a = javaType;
    }

    /* renamed from: a */
    public JavaType m53818a() {
        return this.f14522a;
    }

    /* renamed from: b */
    public Class<?> m53817b() {
        return this.f14522a.getRawClass();
    }

    /* renamed from: c */
    public boolean m53816c() {
        return mo53449d().m53519l();
    }

    @Deprecated
    /* renamed from: t */
    public AnnotatedMethod m53815t() {
        AnnotatedMember r = mo53435r();
        if (r instanceof AnnotatedMethod) {
            return (AnnotatedMethod) r;
        }
        return null;
    }

    @Deprecated
    /* renamed from: u */
    public AnnotatedMember m53814u() {
        AnnotatedMember r = mo53435r();
        if (r instanceof AnnotatedField) {
            return r;
        }
        return null;
    }
}
