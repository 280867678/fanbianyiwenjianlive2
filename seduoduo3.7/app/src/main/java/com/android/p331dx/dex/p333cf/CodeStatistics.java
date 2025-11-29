package com.android.p331dx.dex.p333cf;

import com.android.p331dx.dex.code.DalvCode;
import com.android.p331dx.rop.code.RopMethod;

/* renamed from: com.android.dx.dex.cf.CodeStatistics */
/* loaded from: classes.dex */
public final class CodeStatistics {

    /* renamed from: a */
    public int f9601a = 0;

    /* renamed from: b */
    public int f9602b = 0;

    /* renamed from: c */
    public int f9603c = 0;

    /* renamed from: d */
    public int f9604d = 0;

    /* renamed from: e */
    public int f9605e = 0;

    /* renamed from: f */
    public int f9606f = 0;

    /* renamed from: g */
    public int f9607g = 0;

    /* renamed from: a */
    public void m34580a(int i) {
        this.f9607g += i;
    }

    /* renamed from: a */
    public void m34579a(DalvCode dalvCode, DalvCode dalvCode2) {
        this.f9605e += dalvCode2.m34545e().m34519r() - dalvCode.m34545e().m34519r();
        this.f9604d += dalvCode2.m34545e().m34517t() - dalvCode.m34545e().m34517t();
        this.f9606f += dalvCode2.m34545e().m34519r();
    }

    /* renamed from: a */
    public void m34578a(RopMethod ropMethod, RopMethod ropMethod2) {
        int u = ropMethod.m33909b().m34036u();
        int x = ropMethod.m33909b().m34033x();
        int u2 = ropMethod2.m33909b().m34036u();
        this.f9602b += u2 - u;
        this.f9601a += ropMethod2.m33909b().m34033x() - x;
        this.f9603c += u2;
    }
}
