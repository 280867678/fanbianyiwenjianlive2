package com.fasterxml.jackson.databind.deser;

import com.fasterxml.jackson.core.JsonLocation;
import com.fasterxml.jackson.databind.util.C5105g;

/* renamed from: com.fasterxml.jackson.databind.deser.l */
/* loaded from: classes4.dex */
public class C4907l {

    /* renamed from: a */
    private final Object f14655a;

    /* renamed from: b */
    private final JsonLocation f14656b;

    /* renamed from: c */
    private final Class<?> f14657c;

    public C4907l(Object obj, Class<?> cls, JsonLocation jsonLocation) {
        this.f14655a = obj;
        this.f14657c = cls;
        this.f14656b = jsonLocation;
    }

    /* renamed from: a */
    public Object m53614a() {
        return this.f14655a;
    }

    /* renamed from: b */
    public Class<?> m53613b() {
        return this.f14657c;
    }

    /* renamed from: c */
    public JsonLocation m53612c() {
        return this.f14656b;
    }

    public String toString() {
        return String.format("Object id [%s] (for %s) at %s", this.f14655a, C5105g.m52759i(this.f14657c), this.f14656b);
    }
}
