package com.amap.api.p215b.p216a;

import android.content.Context;

/* compiled from: WiFiUplateStrategy.java */
/* renamed from: com.amap.api.b.a.ck */
/* loaded from: classes.dex */
public class C2319ck extends AbstractC2318cj {

    /* renamed from: b */
    private Context f11227b;

    /* renamed from: c */
    private boolean f11228c;

    public C2319ck(Context context, boolean z) {
        this.f11228c = false;
        this.f11227b = context;
        this.f11228c = z;
    }

    @Override // com.amap.api.p215b.p216a.AbstractC2318cj
    /* renamed from: a */
    protected boolean mo13330a() {
        return C2357m.m13169r(this.f11227b) == 1 || this.f11228c;
    }
}
