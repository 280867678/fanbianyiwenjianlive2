package com.fasterxml.jackson.databind.introspect;

import com.fasterxml.jackson.annotation.AbstractC4738ab;
import com.fasterxml.jackson.annotation.C4739ac;
import com.fasterxml.jackson.annotation.ObjectIdGenerator;
import com.fasterxml.jackson.databind.PropertyName;
import com.fasterxml.jackson.databind.util.C5105g;

/* renamed from: com.fasterxml.jackson.databind.introspect.n */
/* loaded from: classes3.dex */
public class C4954n {

    /* renamed from: f */
    private static final C4954n f14777f = new C4954n(PropertyName.NO_NAME, Object.class, null, false, null);

    /* renamed from: a */
    protected final PropertyName f14778a;

    /* renamed from: b */
    protected final Class<? extends ObjectIdGenerator<?>> f14779b;

    /* renamed from: c */
    protected final Class<? extends AbstractC4738ab> f14780c;

    /* renamed from: d */
    protected final Class<?> f14781d;

    /* renamed from: e */
    protected final boolean f14782e;

    public C4954n(PropertyName propertyName, Class<?> cls, Class<? extends ObjectIdGenerator<?>> cls2, Class<? extends AbstractC4738ab> cls3) {
        this(propertyName, cls, cls2, false, cls3);
    }

    protected C4954n(PropertyName propertyName, Class<?> cls, Class<? extends ObjectIdGenerator<?>> cls2, boolean z) {
        this(propertyName, cls, cls2, z, C4739ac.class);
    }

    /* JADX WARN: Incorrect type for immutable var: ssa=java.lang.Class<? extends com.fasterxml.jackson.annotation.ab>, code=java.lang.Class, for r5v0, types: [java.lang.Class<? extends com.fasterxml.jackson.annotation.ab>] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected C4954n(com.fasterxml.jackson.databind.PropertyName r1, java.lang.Class<?> r2, java.lang.Class<? extends com.fasterxml.jackson.annotation.ObjectIdGenerator<?>> r3, boolean r4, java.lang.Class r5) {
        /*
            r0 = this;
            r0.<init>()
            r0.f14778a = r1
            r0.f14781d = r2
            r0.f14779b = r3
            r0.f14782e = r4
            if (r5 != 0) goto Lf
            java.lang.Class<com.fasterxml.jackson.annotation.ac> r5 = com.fasterxml.jackson.annotation.C4739ac.class
        Lf:
            r0.f14780c = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.databind.introspect.C4954n.<init>(com.fasterxml.jackson.databind.PropertyName, java.lang.Class, java.lang.Class, boolean, java.lang.Class):void");
    }

    /* renamed from: a */
    public static C4954n m53413a() {
        return f14777f;
    }

    /* renamed from: a */
    public C4954n m53412a(boolean z) {
        return this.f14782e == z ? this : new C4954n(this.f14778a, this.f14781d, this.f14779b, z, this.f14780c);
    }

    /* renamed from: b */
    public PropertyName m53411b() {
        return this.f14778a;
    }

    /* renamed from: c */
    public Class<?> m53410c() {
        return this.f14781d;
    }

    /* renamed from: d */
    public Class<? extends ObjectIdGenerator<?>> m53409d() {
        return this.f14779b;
    }

    /* renamed from: e */
    public Class<? extends AbstractC4738ab> m53408e() {
        return this.f14780c;
    }

    /* renamed from: f */
    public boolean m53407f() {
        return this.f14782e;
    }

    public String toString() {
        return "ObjectIdInfo: propName=" + this.f14778a + ", scope=" + C5105g.m52759i(this.f14781d) + ", generatorType=" + C5105g.m52759i(this.f14779b) + ", alwaysAsId=" + this.f14782e;
    }
}
