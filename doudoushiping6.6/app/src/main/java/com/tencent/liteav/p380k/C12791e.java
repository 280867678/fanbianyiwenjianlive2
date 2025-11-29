package com.tencent.liteav.p380k;

import android.util.Log;
import com.tencent.liteav.beauty.C12541c;
import com.tencent.liteav.beauty.p369b.C12514h;
import com.tencent.liteav.p380k.C12802n;

/* renamed from: com.tencent.liteav.k.e */
/* loaded from: classes4.dex */
public class C12791e {

    /* renamed from: c */
    private static String f44482c = "GhostShadow";

    /* renamed from: b */
    private C12514h f44484b = null;

    /* renamed from: a */
    C12802n.C12810f f44483a = null;

    /* renamed from: d */
    private C12541c f44485d = null;

    /* renamed from: e */
    private int f44486e = 0;

    /* renamed from: f */
    private int f44487f = 0;

    /* renamed from: a */
    public boolean m28350a(int i, int i2) {
        this.f44486e = i;
        this.f44487f = i2;
        return m28345c(i, i2);
    }

    /* renamed from: c */
    private boolean m28345c(int i, int i2) {
        if (this.f44484b == null) {
            this.f44484b = new C12514h();
            this.f44484b.mo28355a(true);
            if (!this.f44484b.mo29655c()) {
                Log.e(f44482c, "mDissolveBlendFilter init Failed!");
                return false;
            }
        }
        C12514h hVar = this.f44484b;
        if (hVar != null) {
            hVar.mo28335a(i, i2);
        }
        if (this.f44485d == null) {
            this.f44485d = new C12541c();
            if (!this.f44485d.m29640a(i, i2)) {
                Log.e(f44482c, "mDissolveBlendFilter init Failed!");
                return false;
            }
        }
        C12541c cVar = this.f44485d;
        if (cVar != null) {
            cVar.m29637b(i, i2);
        }
        return true;
    }

    /* renamed from: b */
    private void m28347b() {
        C12514h hVar = this.f44484b;
        if (hVar != null) {
            hVar.mo28353e();
            this.f44484b = null;
        }
        C12541c cVar = this.f44485d;
        if (cVar != null) {
            cVar.m29639b();
            this.f44485d = null;
        }
    }

    /* renamed from: a */
    public void m28349a(C12802n.C12810f fVar) {
        this.f44483a = fVar;
        if (fVar == null) {
            Log.i(f44482c, "GhostShadowParam is null, reset list");
            C12541c cVar = this.f44485d;
            if (cVar != null) {
                cVar.m29642a();
            }
        }
    }

    /* renamed from: a */
    public int m28351a(int i) {
        int i2;
        if (!m28348a(this.f44483a, this.f44486e, this.f44487f)) {
            return i;
        }
        C12541c cVar = this.f44485d;
        if (cVar == null || (i2 = cVar.m29641a(i)) <= 0) {
            i2 = i;
        }
        C12514h hVar = this.f44484b;
        return hVar != null ? hVar.m29743c(i, i2) : i;
    }

    /* renamed from: a */
    private boolean m28348a(C12802n.C12810f fVar, int i, int i2) {
        if (fVar == null) {
            return false;
        }
        C12541c cVar = this.f44485d;
        if (cVar == null) {
            return true;
        }
        cVar.m29638b(fVar.f44595a);
        return true;
    }

    /* renamed from: b */
    public void m28346b(int i, int i2) {
        m28345c(i, i2);
    }

    /* renamed from: a */
    public void m28352a() {
        m28347b();
    }
}
