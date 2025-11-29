package com.tencent.liteav.l;

import android.opengl.GLES20;
import android.util.Log;
import com.tencent.liteav.basic.e.a;
import com.tencent.liteav.basic.e.g;
import com.tencent.liteav.basic.e.i;
import com.tencent.liteav.basic.e.k;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.beauty.b.ag;
import com.tencent.liteav.beauty.b.u;
import com.tencent.liteav.beauty.d;
import com.tencent.liteav.beauty.e;

/* compiled from: TXCCombineVideoFilter.java */
/* loaded from: classes3.dex */
public class b {
    private ag f = null;

    /* renamed from: a  reason: collision with root package name */
    g f1277a = null;

    /* renamed from: b  reason: collision with root package name */
    g f1278b = null;
    private u g = null;
    private final int h = 2;
    private final int i = 3;
    private int j = 0;
    private int k = 0;
    private int l = 0;
    private int m = 0;
    private a n = null;
    private float[] o = {0.0f, 0.0f, 0.0f, 0.0f};
    protected i.a[] c = null;
    protected i.a d = null;
    protected int[] e = null;
    private e p = null;
    private String q = "CombineVideoFilter";

    public void a(int i, int i2) {
        if (i > 0 && i2 > 0 && !(i == this.j && i2 == this.k)) {
            i.a(this.c);
            this.c = null;
        }
        this.j = i;
        this.k = i2;
    }

    public void b(int i, int i2) {
        if (i > 0 && i2 > 0 && !(i == this.l && i2 == this.m)) {
            b();
        }
        this.l = i;
        this.m = i2;
    }

    public void a(a aVar) {
        this.n = aVar;
    }

    public int a(com.tencent.liteav.basic.h.a[] aVarArr, int i) {
        int i2;
        a aVar;
        if (aVarArr == null || this.j <= 0 || this.k <= 0) {
            Log.e(this.q, "frames or canvaceSize if null!");
            return -1;
        }
        a(aVarArr);
        if (this.f != null) {
            int i3 = 0;
            i2 = 0;
            while (i3 < aVarArr.length) {
                GLES20.glBindFramebuffer(36160, this.c[i3].f841a[0]);
                GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                GLES20.glClear(16640);
                d.C0077d[] dVarArr = {new d.C0077d()};
                dVarArr[0].e = aVarArr[i3].f856a;
                dVarArr[0].f = aVarArr[i3].g.c;
                dVarArr[0].g = aVarArr[i3].g.d;
                d.C0077d dVar = dVarArr[0];
                int i4 = this.j;
                dVar.f936b = (aVarArr[i3].g.f800a * 1.0f) / i4;
                dVarArr[0].c = (aVarArr[i3].g.f801b * 1.0f) / this.k;
                dVarArr[0].d = (aVarArr[i3].g.c * 1.0f) / i4;
                if (aVarArr[i3].e != null) {
                    this.f.a(aVarArr[i3].e.c);
                    this.f.c(aVarArr[i3].e.d);
                }
                this.f.a(dVarArr);
                GLES20.glViewport(0, 0, this.j, this.k);
                if (i3 == 0) {
                    this.f.b(this.d.f842b[0]);
                } else {
                    this.f.b(this.c[i3 - 1].f842b[0]);
                }
                GLES20.glBindFramebuffer(36160, 0);
                i3++;
                i2 = i3;
            }
        } else {
            i2 = 0;
        }
        int i5 = this.c[i2].f842b[0];
        int i6 = this.j;
        int i7 = this.k;
        if (!(this.f1278b == null || (aVar = this.n) == null)) {
            GLES20.glViewport(0, 0, aVar.c, aVar.d);
            i5 = this.f1278b.a(i5);
        }
        if (this.f1277a != null) {
            GLES20.glViewport(0, 0, this.l, this.m);
            i5 = this.f1277a.a(i5);
            i6 = this.l;
            i7 = this.m;
        }
        int i8 = i6;
        int i9 = i7;
        e eVar = this.p;
        if (eVar != null) {
            eVar.didProcessFrame(i5, i8, i9, i);
        }
        return i5;
    }

    public void a() {
        i.a(this.c);
        this.c = null;
        d();
        i.a aVar = this.d;
        if (aVar != null) {
            i.a(aVar);
            this.d = null;
        }
    }

    private void a(int i, int i2, int i3) {
        if (i > 0 && i2 > 0) {
            i.a[] aVarArr = this.c;
            if (aVarArr == null || i3 != aVarArr.length) {
                i.a(this.c);
                this.c = null;
                this.c = i.a(this.c, i3, i, i2);
                if (this.e == null) {
                    this.e = new int[1];
                    int[] iArr = this.e;
                    iArr[0] = i.a(i, i2, 6408, 6408, iArr);
                }
                i.a aVar = this.d;
                if (aVar != null) {
                    i.a(aVar);
                    this.d = null;
                }
                i.a aVar2 = this.d;
                if (aVar2 == null) {
                    this.d = i.a(aVar2, i, i2);
                }
                if (this.g != null) {
                    GLES20.glBindFramebuffer(36160, this.d.f841a[0]);
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(16640);
                    this.g.b(this.o);
                    this.g.b(-1);
                    GLES20.glBindFramebuffer(36160, 0);
                }
            }
        }
    }

    private void c(int i, int i2) {
        if (this.f1277a == null) {
            this.f1277a = new g();
            this.f1277a.a(true);
            if (!this.f1277a.c()) {
                TXCLog.e(this.q, "mOutputFilter.init failed!");
                return;
            }
        }
        g gVar = this.f1277a;
        if (gVar != null) {
            gVar.a(i, i2);
        }
    }

    private void d(int i, int i2) {
        if (this.f == null) {
            this.f = new ag();
            this.f.a(true);
            if (!this.f.c()) {
                TXCLog.e(this.q, "TXCGPUWatermarkTextureFilter.init failed!");
                return;
            }
        }
        ag agVar = this.f;
        if (agVar != null) {
            agVar.a(i, i2);
        }
    }

    private boolean e(int i, int i2) {
        if (this.f1278b == null) {
            this.f1278b = new g();
            this.f1278b.a(true);
            if (!this.f1278b.c()) {
                TXCLog.e(this.q, "mCropFilter.init failed!");
                return false;
            }
        }
        g gVar = this.f1278b;
        if (gVar != null) {
            gVar.a(i, i2);
        }
        return true;
    }

    private void b() {
        g gVar = this.f1277a;
        if (gVar != null) {
            gVar.e();
            this.f1277a = null;
        }
    }

    private void c() {
        g gVar = this.f1278b;
        if (gVar != null) {
            gVar.e();
            this.f1278b = null;
        }
    }

    private void a(com.tencent.liteav.basic.h.a[] aVarArr) {
        int i;
        d(this.j, this.k);
        if (this.g == null) {
            this.g = new u();
            if (!this.g.c()) {
                TXCLog.e(this.q, "mCropFilter.init failed!");
                return;
            }
        }
        u uVar = this.g;
        if (uVar != null) {
            uVar.a(this.j, this.k);
        }
        a(this.j, this.k, aVarArr.length);
        a aVar = this.n;
        if (aVar != null) {
            e(aVar.c, aVar.d);
            g gVar = this.f1278b;
            if (gVar != null) {
                this.f1278b.a(k.e, gVar.a(this.j, this.k, null, this.n, 0));
            }
        } else {
            c();
        }
        int i2 = this.l;
        if (i2 > 0 && (i = this.m) > 0) {
            c(i2, i);
        }
    }

    private void d() {
        ag agVar = this.f;
        if (agVar != null) {
            agVar.e();
            this.f = null;
        }
        b();
        g gVar = this.f1278b;
        if (gVar != null) {
            gVar.e();
            this.f1278b = null;
        }
    }
}
