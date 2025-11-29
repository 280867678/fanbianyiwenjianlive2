package com.fasterxml.jackson.databind.introspect;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.PropertyMetadata;
import com.fasterxml.jackson.databind.PropertyName;
import com.fasterxml.jackson.databind.util.AbstractC5115n;
import com.fasterxml.jackson.databind.util.C5105g;
import java.util.Iterator;

/* renamed from: com.fasterxml.jackson.databind.introspect.j */
/* loaded from: classes3.dex */
public abstract class AbstractC4949j implements AbstractC5115n {

    /* renamed from: a */
    protected static final JsonInclude.Value f14770a = JsonInclude.Value.empty();

    /* renamed from: B */
    public boolean mo53369B() {
        return false;
    }

    /* renamed from: C */
    public C4954n mo53368C() {
        return null;
    }

    /* renamed from: D */
    public abstract JsonInclude.Value mo52690D();

    /* renamed from: a */
    public abstract PropertyName mo52689a();

    /* renamed from: a */
    public abstract AbstractC4949j mo52686a(PropertyName propertyName);

    /* renamed from: a */
    public abstract AbstractC4949j mo52681a(String str);

    /* renamed from: b */
    public abstract String mo52680b();

    /* renamed from: c */
    public abstract PropertyName mo52678c();

    /* renamed from: d */
    public abstract boolean mo52677d();

    /* renamed from: f */
    public abstract JavaType mo52675f();

    /* renamed from: g */
    public abstract Class<?> mo52674g();

    @Override // com.fasterxml.jackson.databind.util.AbstractC5115n
    public abstract String getName();

    /* renamed from: h */
    public abstract PropertyMetadata mo52673h();

    /* renamed from: l */
    public abstract boolean mo52672l();

    /* renamed from: m */
    public abstract boolean mo52671m();

    /* renamed from: n */
    public abstract boolean mo52670n();

    /* renamed from: o */
    public abstract boolean mo52669o();

    /* renamed from: p */
    public abstract AnnotatedMethod mo52668p();

    /* renamed from: q */
    public abstract AnnotatedMethod mo52667q();

    /* renamed from: r */
    public abstract AnnotatedField mo52666r();

    /* renamed from: s */
    public abstract AnnotatedParameter mo52665s();

    /* renamed from: x */
    public abstract AnnotatedMember mo52663x();

    /* renamed from: y */
    public Class<?>[] mo53325y() {
        return null;
    }

    /* renamed from: z */
    public AnnotationIntrospector.ReferenceProperty mo53324z() {
        return null;
    }

    /* renamed from: b */
    public boolean mo52679b(PropertyName propertyName) {
        return mo52689a().equals(propertyName);
    }

    /* renamed from: e */
    public boolean mo52676e() {
        return mo52677d();
    }

    /* renamed from: i */
    public boolean m53427i() {
        return mo52673h().isRequired();
    }

    /* renamed from: j */
    public boolean mo53327j() {
        return m53425v() != null;
    }

    /* renamed from: k */
    public boolean mo53326k() {
        return m53426u() != null;
    }

    /* renamed from: t */
    public Iterator<AnnotatedParameter> mo52664t() {
        return C5105g.m52812a();
    }

    /* renamed from: u */
    public AnnotatedMember m53426u() {
        AnnotatedMethod p = mo52668p();
        return p == null ? mo52666r() : p;
    }

    /* renamed from: v */
    public AnnotatedMember m53425v() {
        AnnotatedParameter s = mo52665s();
        if (s != null) {
            return s;
        }
        AnnotatedMethod q = mo52667q();
        return q == null ? mo52666r() : q;
    }

    /* renamed from: w */
    public AnnotatedMember m53424w() {
        AnnotatedMethod q = mo52667q();
        return q == null ? mo52666r() : q;
    }

    /* renamed from: A */
    public String m53428A() {
        AnnotationIntrospector.ReferenceProperty z = mo53324z();
        if (z == null) {
            return null;
        }
        return z.m53879b();
    }
}
