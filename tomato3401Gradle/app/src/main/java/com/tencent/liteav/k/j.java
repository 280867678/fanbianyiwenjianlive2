package com.tencent.liteav.k;

import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.beauty.b.aj;
import com.tencent.liteav.beauty.d;
import com.tencent.liteav.k.n;

/* compiled from: TXCGPUSpiritOutFilter.java */
/* loaded from: classes3.dex */
public class j {
    private static String e = "SpiritOut";

    /* renamed from: a  reason: collision with root package name */
    protected aj f1239a = null;
    private l d = null;

    /* renamed from: b  reason: collision with root package name */
    protected n.l f1240b = null;
    d.C0077d[] c = null;
    private int f = -1;
    private int g = -1;

    public boolean a(int i, int i2) {
        return c(i, i2);
    }

    private boolean c(int i, int i2) {
        if (i == this.f && i2 == this.g) {
            return true;
        }
        this.f = i;
        this.g = i2;
        if (this.f1239a == null) {
            this.f1239a = new aj();
            this.f1239a.a(true);
            if (!this.f1239a.c()) {
                TXCLog.e(e, "mZoomInOutFilter init error!");
                return false;
            }
        }
        this.f1239a.a(i, i2);
        if (this.d == null) {
            this.d = new l();
            this.d.a(true);
            if (!this.d.c()) {
                TXCLog.e(e, "mTextureWaterMarkFilter init error!");
                return false;
            }
        }
        this.d.a(i, i2);
        return true;
    }

    private void b() {
        aj ajVar = this.f1239a;
        if (ajVar != null) {
            ajVar.e();
            this.f1239a = null;
        }
        l lVar = this.d;
        if (lVar != null) {
            lVar.e();
            this.d = null;
        }
    }

    public void a(n.l lVar) {
        this.f1240b = lVar;
    }

    public int a(int i) {
        aj ajVar;
        n.l lVar = this.f1240b;
        if (lVar == null || (ajVar = this.f1239a) == null) {
            return i;
        }
        ajVar.a(0.96f, lVar.g);
        this.f1239a.a(this.f1240b.h);
        int i2 = i;
        int i3 = 0;
        while (true) {
            n.l lVar2 = this.f1240b;
            if (i3 >= lVar2.f) {
                return i2;
            }
            if (i3 >= 1) {
                this.f1239a.a(0.9f, lVar2.g + i3);
            }
            int a2 = this.f1239a.a(i);
            d.C0077d[] dVarArr = {new d.C0077d()};
            dVarArr[0].e = a2;
            dVarArr[0].f = this.f;
            dVarArr[0].g = this.g;
            dVarArr[0].f936b = 0.0f;
            dVarArr[0].c = 0.0f;
            dVarArr[0].d = 1.0f;
            l lVar3 = this.d;
            if (lVar3 != null) {
                lVar3.a(dVarArr);
                i2 = this.d.a(i2);
            }
            i3++;
        }
    }

    public void b(int i, int i2) {
        c(i, i2);
    }

    public void a() {
        b();
    }
}
