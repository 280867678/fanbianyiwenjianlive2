package com.tencent.liteav.k;

import android.opengl.GLES20;
import android.util.Log;
import com.tencent.liteav.basic.e.g;
import com.tencent.liteav.basic.e.i;
import com.tencent.liteav.beauty.b.f;
import com.tencent.liteav.beauty.b.o;
import com.tencent.liteav.beauty.c;
import com.tencent.liteav.k.n;

/* compiled from: TXCGPUDiffuseFilter.java */
/* loaded from: classes3.dex */
public class b {
    private static String j = "Diffuse";
    private n.c.a m;
    private n.c.a n;

    /* renamed from: a  reason: collision with root package name */
    private c f1233a = null;

    /* renamed from: b  reason: collision with root package name */
    private o f1234b = null;
    private m c = null;
    private m d = null;
    private com.tencent.liteav.beauty.b.n e = null;
    private g f = null;
    private f g = null;
    private int h = 0;
    private int i = 0;
    private int k = 1;
    private n.c l = null;
    private int[] o = null;
    private i.a p = null;
    private i.a q = null;
    private float r = 0.0f;

    public b() {
        n.c.a aVar = n.c.a.MODE_NONE;
        this.m = aVar;
        this.n = aVar;
    }

    public boolean a(int i, int i2) {
        this.h = i;
        this.i = i2;
        i.a aVar = this.p;
        if (!(aVar != null && i == aVar.c && i2 == aVar.d)) {
            this.p = i.a(this.p);
            this.p = i.a(this.p, i, i2);
        }
        i.a aVar2 = this.q;
        if (!(aVar2 != null && i == aVar2.c && i2 == aVar2.d)) {
            this.q = i.a(this.q);
            this.q = i.a(this.q, i, i2);
        }
        return c(i, i2);
    }

    private boolean c(int i, int i2) {
        if (this.f1233a == null) {
            this.f1233a = new c();
            if (!this.f1233a.a(i, i2)) {
                Log.e(j, "mDissolveBlendFilter init Failed!");
                return false;
            }
        }
        c cVar = this.f1233a;
        if (cVar != null) {
            cVar.b(this.k);
            this.f1233a.b(i, i2);
        }
        if (this.f1234b == null) {
            this.f1234b = new o();
            if (!this.f1234b.a(i, i2)) {
                Log.e(j, "mGridShapeFilter init Failed!");
                return false;
            }
        }
        o oVar = this.f1234b;
        if (oVar != null) {
            oVar.b(i, i2);
        }
        if (this.c == null) {
            this.c = new m();
            this.c.a(true);
            if (!this.c.c()) {
                Log.e(j, "mScaleFilter init Failed!");
                return false;
            }
        }
        m mVar = this.c;
        if (mVar != null) {
            mVar.a(i, i2);
        }
        if (this.d == null) {
            this.d = new m();
            this.d.a(true);
            if (!this.d.c()) {
                Log.e(j, "mScaleFilter2 init Failed!");
                return false;
            }
        }
        m mVar2 = this.d;
        if (mVar2 != null) {
            mVar2.a(i, i2);
        }
        if (this.e == null) {
            this.e = new com.tencent.liteav.beauty.b.n();
            this.e.a(true);
            if (!this.e.c()) {
                Log.e(j, "mGridShapeFilter init Failed!");
                return false;
            }
        }
        com.tencent.liteav.beauty.b.n nVar = this.e;
        if (nVar != null) {
            nVar.a(i, i2);
        }
        if (this.f == null) {
            this.f = new g();
            if (!this.f.c()) {
                Log.e(j, "mDrawFilter init Failed!");
                return false;
            }
        }
        g gVar = this.f;
        if (gVar != null) {
            gVar.a(i, i2);
        }
        if (this.g == null) {
            this.g = new f();
            if (!this.g.c()) {
                Log.e(j, "mColorBrushFilter init Failed!");
                return false;
            }
        }
        f fVar = this.g;
        if (fVar != null) {
            fVar.a(i, i2);
        }
        return true;
    }

    public void b(int i, int i2) {
        if (i != this.h || i2 != this.i) {
            a(i, i2);
        }
    }

    private void b() {
        c cVar = this.f1233a;
        if (cVar != null) {
            cVar.b();
            this.f1233a = null;
        }
        o oVar = this.f1234b;
        if (oVar != null) {
            oVar.a();
            this.f1234b = null;
        }
        m mVar = this.c;
        if (mVar != null) {
            mVar.e();
            this.c = null;
        }
        com.tencent.liteav.beauty.b.n nVar = this.e;
        if (nVar != null) {
            nVar.e();
            this.e = null;
        }
        g gVar = this.f;
        if (gVar != null) {
            gVar.e();
            this.f = null;
        }
        f fVar = this.g;
        if (fVar != null) {
            fVar.e();
            this.g = null;
        }
    }

    private void c() {
        i.a aVar = this.q;
        if (aVar != null) {
            i.a(aVar);
            this.q = null;
        }
        i.a aVar2 = this.p;
        if (aVar2 != null) {
            i.a(aVar2);
            this.p = null;
        }
        int[] iArr = this.o;
        if (iArr != null) {
            GLES20.glDeleteTextures(1, iArr, 0);
            this.o = null;
        }
    }

    public void a(n.c cVar) {
        this.l = cVar;
        n.c cVar2 = this.l;
        if (cVar2 != null) {
            o oVar = this.f1234b;
            if (oVar != null) {
                oVar.a(cVar2);
            }
            m mVar = this.c;
            if (mVar != null) {
                mVar.a(this.l.j);
            }
            if (n.c.a.MODE_ZOOM_IN == cVar.g) {
                this.r = cVar.j;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0057, code lost:
        if (com.tencent.liteav.k.n.c.a.f1252b == r7.m) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0066, code lost:
        if (com.tencent.liteav.k.n.c.a.c == r7.m) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0069, code lost:
        r8 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x006a, code lost:
        r7.m = r7.l.g;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int a(int i) {
        i.a aVar;
        int i2;
        if (this.l == null) {
            return i;
        }
        if (this.o == null) {
            this.o = new int[1];
            int[] iArr = this.o;
            iArr[0] = i.a(this.h, this.i, 6408, 6408, iArr);
        }
        o oVar = this.f1234b;
        int a2 = oVar != null ? oVar.a(i) : i;
        m mVar = this.c;
        int a3 = mVar != null ? mVar.a(i) : i;
        c cVar = this.f1233a;
        if (cVar != null) {
            if (n.c.a.MODE_ZOOM_OUT == this.l.g) {
                this.d.a(this.r);
                i2 = this.d.a(i);
                int a4 = this.f1233a.a(i2);
                if (a4 > 0) {
                    i = a4;
                }
            } else {
                i2 = cVar.a(i);
                if (i2 <= 0) {
                    i2 = i;
                }
            }
        }
        i.a aVar2 = this.q;
        if (aVar2 != null) {
            GLES20.glBindFramebuffer(36160, aVar2.f841a[0]);
            if (true == this.l.k) {
                this.g.d(this.o[0], a2);
            } else {
                this.g.d(this.q.f842b[0], a2);
            }
            GLES20.glBindFramebuffer(36160, 0);
        }
        GLES20.glBindFramebuffer(36160, this.p.f841a[0]);
        com.tencent.liteav.beauty.b.n nVar = this.e;
        if (!(nVar == null || (aVar = this.q) == null)) {
            nVar.b(aVar.f842b[0], i, a3);
        }
        GLES20.glBindFramebuffer(36160, 0);
        return this.p.f842b[0];
    }

    public void a() {
        b();
        c();
    }
}
