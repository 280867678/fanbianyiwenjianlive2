package com.p232b;

import android.content.Context;

/* compiled from: WiFiUplateStrategy.java */
/* renamed from: com.b.bq */
/* loaded from: classes.dex */
public final class C2577bq extends AbstractC2576bp {

    /* renamed from: b */
    private Context f12578b;

    /* renamed from: c */
    private boolean f12579c;

    public C2577bq(Context context) {
        this.f12579c = false;
        this.f12578b = context;
        this.f12579c = false;
    }

    @Override // com.p232b.AbstractC2576bp
    /* renamed from: a */
    protected final boolean mo12400a() {
        return C2641dh.m11803r(this.f12578b) == 1 || this.f12579c;
    }
}
