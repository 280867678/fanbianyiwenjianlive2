package com.p042a.p043a.p047d;

import com.p042a.p043a.p045b.C2222b;
import com.p042a.p043a.p046c.C2245e;
import com.p042a.p043a.p046c.C2249f;
import java.util.Arrays;

/* renamed from: com.a.a.d.am */
/* loaded from: classes2.dex */
public class C2271am extends C2245e.AbstractC2247b {

    /* renamed from: d */
    private final C2249f.AbstractC2251b f4227d;

    /* renamed from: e */
    private int f4228e = 0;

    /* renamed from: f */
    private int[] f4229f;

    public C2271am(C2249f.AbstractC2251b bVar) {
        this.f4227d = bVar;
    }

    @Override // com.p042a.p043a.p046c.C2245e.AbstractC2247b
    /* renamed from: b */
    protected void mo68123b() {
        if (!this.f4188c) {
            this.f4229f = C2222b.m68252a(this.f4227d);
            Arrays.sort(this.f4229f);
        }
        this.f4187b = this.f4228e < this.f4229f.length;
        if (this.f4187b) {
            int[] iArr = this.f4229f;
            int i = this.f4228e;
            this.f4228e = i + 1;
            this.f4186a = iArr[i];
        }
    }
}
