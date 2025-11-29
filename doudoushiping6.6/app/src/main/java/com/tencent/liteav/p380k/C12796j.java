package com.tencent.liteav.p380k;

import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.beauty.C12542d;
import com.tencent.liteav.beauty.p369b.C12504aj;
import com.tencent.liteav.p380k.C12802n;

/* renamed from: com.tencent.liteav.k.j */
/* loaded from: classes4.dex */
public class C12796j {

    /* renamed from: e */
    private static String f44518e = "SpiritOut";

    /* renamed from: a */
    protected C12504aj f44519a = null;

    /* renamed from: d */
    private C12800l f44522d = null;

    /* renamed from: b */
    protected C12802n.C12816l f44520b = null;

    /* renamed from: c */
    C12542d.C12547d[] f44521c = null;

    /* renamed from: f */
    private int f44523f = -1;

    /* renamed from: g */
    private int f44524g = -1;

    /* renamed from: a */
    public boolean m28331a(int i, int i2) {
        return m28327c(i, i2);
    }

    /* renamed from: c */
    private boolean m28327c(int i, int i2) {
        if (i == this.f44523f && i2 == this.f44524g) {
            return true;
        }
        this.f44523f = i;
        this.f44524g = i2;
        if (this.f44519a == null) {
            this.f44519a = new C12504aj();
            this.f44519a.mo28355a(true);
            if (!this.f44519a.mo29655c()) {
                TXCLog.m29916e(f44518e, "mZoomInOutFilter init error!");
                return false;
            }
        }
        this.f44519a.mo28335a(i, i2);
        if (this.f44522d == null) {
            this.f44522d = new C12800l();
            this.f44522d.mo28355a(true);
            if (!this.f44522d.mo29655c()) {
                TXCLog.m29916e(f44518e, "mTextureWaterMarkFilter init error!");
                return false;
            }
        }
        this.f44522d.mo28335a(i, i2);
        return true;
    }

    /* renamed from: b */
    private void m28329b() {
        C12504aj ajVar = this.f44519a;
        if (ajVar != null) {
            ajVar.mo28353e();
            this.f44519a = null;
        }
        C12800l lVar = this.f44522d;
        if (lVar != null) {
            lVar.mo28353e();
            this.f44522d = null;
        }
    }

    /* renamed from: a */
    public void m28330a(C12802n.C12816l lVar) {
        this.f44520b = lVar;
    }

    /* renamed from: a */
    public int mo28332a(int i) {
        C12504aj ajVar;
        C12802n.C12816l lVar = this.f44520b;
        if (lVar == null || (ajVar = this.f44519a) == null) {
            return i;
        }
        ajVar.m29724a(0.96f, lVar.f44611g);
        this.f44519a.m29725a(this.f44520b.f44612h);
        int i2 = i;
        for (int i3 = 0; i3 < this.f44520b.f44610f; i3++) {
            if (i3 >= 1) {
                this.f44519a.m29724a(0.9f, this.f44520b.f44611g + i3);
            }
            int a = this.f44519a.mo29296a(i);
            C12542d.C12547d[] dVarArr = {new C12542d.C12547d()};
            dVarArr[0].f43248e = a;
            dVarArr[0].f43249f = this.f44523f;
            dVarArr[0].f43250g = this.f44524g;
            dVarArr[0].f43245b = 0.0f;
            dVarArr[0].f43246c = 0.0f;
            dVarArr[0].f43247d = 1.0f;
            C12800l lVar2 = this.f44522d;
            if (lVar2 != null) {
                lVar2.m28324a(dVarArr);
                i2 = this.f44522d.mo29296a(i2);
            }
        }
        return i2;
    }

    /* renamed from: b */
    public void m28328b(int i, int i2) {
        m28327c(i, i2);
    }

    /* renamed from: a */
    public void m28333a() {
        m28329b();
    }
}
