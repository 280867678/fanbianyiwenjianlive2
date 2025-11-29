package com.p042a.p043a.p047d;

import com.p042a.p043a.p045b.C2222b;
import com.p042a.p043a.p046c.C2245e;
import com.p042a.p043a.p046c.C2249f;
import java.util.Arrays;

/* renamed from: com.a.a.d.bh */
/* loaded from: classes2.dex */
public class C2293bh extends C2245e.AbstractC2248c {

    /* renamed from: d */
    private final C2249f.AbstractC2252c f4281d;

    /* renamed from: e */
    private int f4282e = 0;

    /* renamed from: f */
    private long[] f4283f;

    public C2293bh(C2249f.AbstractC2252c cVar) {
        this.f4281d = cVar;
    }

    @Override // com.p042a.p043a.p046c.C2245e.AbstractC2248c
    /* renamed from: b */
    protected void mo68130b() {
        if (!this.f4191c) {
            this.f4283f = C2222b.m68251a(this.f4281d);
            Arrays.sort(this.f4283f);
        }
        this.f4190b = this.f4282e < this.f4283f.length;
        if (this.f4190b) {
            long[] jArr = this.f4283f;
            int i = this.f4282e;
            this.f4282e = i + 1;
            this.f4189a = jArr[i];
        }
    }
}
