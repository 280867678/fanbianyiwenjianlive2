package com.amap.api.p215b.p216a;

import android.content.Context;
import android.text.TextUtils;

/* compiled from: TimeUpdateStrategy.java */
/* renamed from: com.amap.api.b.a.ci */
/* loaded from: classes.dex */
public class C2317ci extends AbstractC2318cj {

    /* renamed from: b */
    private int f11222b;

    /* renamed from: c */
    private long f11223c;

    /* renamed from: d */
    private String f11224d;

    /* renamed from: e */
    private Context f11225e;

    public C2317ci(Context context, int i, String str, AbstractC2318cj cjVar) {
        super(cjVar);
        this.f11222b = i;
        this.f11224d = str;
        this.f11225e = context;
    }

    @Override // com.amap.api.p215b.p216a.AbstractC2318cj
    /* renamed from: a */
    protected boolean mo13330a() {
        if (this.f11223c == 0) {
            this.f11223c = m13337a(this.f11224d);
        }
        return System.currentTimeMillis() - this.f11223c >= ((long) this.f11222b);
    }

    @Override // com.amap.api.p215b.p216a.AbstractC2318cj
    /* renamed from: a */
    public void mo13334a(boolean z) {
        super.mo13334a(z);
        if (z) {
            m13336a(this.f11224d, System.currentTimeMillis());
        }
    }

    /* renamed from: a */
    private void m13336a(String str, long j) {
        this.f11223c = j;
        C2223ac.m13684a(this.f11225e, str, String.valueOf(j));
    }

    /* renamed from: a */
    private long m13337a(String str) {
        String a = C2223ac.m13685a(this.f11225e, str);
        if (TextUtils.isEmpty(a)) {
            return 0L;
        }
        return Long.parseLong(a);
    }
}
