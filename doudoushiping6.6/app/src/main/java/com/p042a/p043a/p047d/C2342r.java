package com.p042a.p043a.p047d;

import com.p042a.p043a.p045b.C2222b;
import com.p042a.p043a.p046c.C2245e;
import com.p042a.p043a.p046c.C2249f;
import java.util.Arrays;

/* renamed from: com.a.a.d.r */
/* loaded from: classes2.dex */
public class C2342r extends C2245e.AbstractC2246a {

    /* renamed from: d */
    private final C2249f.AbstractC2250a f4405d;

    /* renamed from: e */
    private int f4406e = 0;

    /* renamed from: f */
    private double[] f4407f;

    public C2342r(C2249f.AbstractC2250a aVar) {
        this.f4405d = aVar;
    }

    @Override // com.p042a.p043a.p046c.C2245e.AbstractC2246a
    /* renamed from: b */
    protected void mo68124b() {
        if (!this.f4185c) {
            this.f4407f = C2222b.m68253a(this.f4405d);
            Arrays.sort(this.f4407f);
        }
        this.f4184b = this.f4406e < this.f4407f.length;
        if (this.f4184b) {
            double[] dArr = this.f4407f;
            int i = this.f4406e;
            this.f4406e = i + 1;
            this.f4183a = dArr[i];
        }
    }
}
