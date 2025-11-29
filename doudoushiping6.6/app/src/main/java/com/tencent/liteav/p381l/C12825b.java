package com.tencent.liteav.p381l;

import android.opengl.GLES20;
import android.util.Log;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.basic.p363e.C12416a;
import com.tencent.liteav.basic.p363e.C12431g;
import com.tencent.liteav.basic.p363e.C12441i;
import com.tencent.liteav.basic.p363e.C12445k;
import com.tencent.liteav.basic.p366h.C12457a;
import com.tencent.liteav.beauty.AbstractC12548e;
import com.tencent.liteav.beauty.C12542d;
import com.tencent.liteav.beauty.p369b.C12500ag;
import com.tencent.liteav.beauty.p369b.C12534u;

/* renamed from: com.tencent.liteav.l.b */
/* loaded from: classes4.dex */
public class C12825b {

    /* renamed from: f */
    private C12500ag f44648f = null;

    /* renamed from: a */
    C12431g f44643a = null;

    /* renamed from: b */
    C12431g f44644b = null;

    /* renamed from: g */
    private C12534u f44649g = null;

    /* renamed from: h */
    private final int f44650h = 2;

    /* renamed from: i */
    private final int f44651i = 3;

    /* renamed from: j */
    private int f44652j = 0;

    /* renamed from: k */
    private int f44653k = 0;

    /* renamed from: l */
    private int f44654l = 0;

    /* renamed from: m */
    private int f44655m = 0;

    /* renamed from: n */
    private C12416a f44656n = null;

    /* renamed from: o */
    private float[] f44657o = {0.0f, 0.0f, 0.0f, 0.0f};

    /* renamed from: c */
    protected C12441i.C12442a[] f44645c = null;

    /* renamed from: d */
    protected C12441i.C12442a f44646d = null;

    /* renamed from: e */
    protected int[] f44647e = null;

    /* renamed from: p */
    private AbstractC12548e f44658p = null;

    /* renamed from: q */
    private String f44659q = "CombineVideoFilter";

    /* renamed from: a */
    public void m28275a(int i, int i2) {
        if (i > 0 && i2 > 0 && !(i == this.f44652j && i2 == this.f44653k)) {
            C12441i.m29998a(this.f44645c);
            this.f44645c = null;
        }
        this.f44652j = i;
        this.f44653k = i2;
    }

    /* renamed from: b */
    public void m28269b(int i, int i2) {
        if (i > 0 && i2 > 0 && !(i == this.f44654l && i2 == this.f44655m)) {
            m28270b();
        }
        this.f44654l = i;
        this.f44655m = i2;
    }

    /* renamed from: a */
    public void m28273a(C12416a aVar) {
        this.f44656n = aVar;
    }

    /* renamed from: a */
    public int m28271a(C12457a[] aVarArr, int i) {
        int i2;
        C12416a aVar;
        if (aVarArr == null || this.f44652j <= 0 || this.f44653k <= 0) {
            Log.e(this.f44659q, "frames or canvaceSize if null!");
            return -1;
        }
        m28272a(aVarArr);
        if (this.f44648f != null) {
            int i3 = 0;
            i2 = 0;
            while (i3 < aVarArr.length) {
                GLES20.glBindFramebuffer(36160, this.f44645c[i3].f42659a[0]);
                GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                GLES20.glClear(16640);
                C12542d.C12547d[] dVarArr = {new C12542d.C12547d()};
                dVarArr[0].f43248e = aVarArr[i3].f42713a;
                dVarArr[0].f43249f = aVarArr[i3].f42719g.f42523c;
                dVarArr[0].f43250g = aVarArr[i3].f42719g.f42524d;
                dVarArr[0].f43245b = (aVarArr[i3].f42719g.f42521a * 1.0f) / this.f44652j;
                dVarArr[0].f43246c = (aVarArr[i3].f42719g.f42522b * 1.0f) / this.f44653k;
                dVarArr[0].f43247d = (aVarArr[i3].f42719g.f42523c * 1.0f) / this.f44652j;
                if (aVarArr[i3].f42717e != null) {
                    this.f44648f.m29735a(aVarArr[i3].f42717e.f42722c);
                    this.f44648f.m29734c(aVarArr[i3].f42717e.f42723d);
                }
                this.f44648f.m28324a(dVarArr);
                GLES20.glViewport(0, 0, this.f44652j, this.f44653k);
                if (i3 == 0) {
                    this.f44648f.m30027b(this.f44646d.f42660b[0]);
                } else {
                    this.f44648f.m30027b(this.f44645c[i3 - 1].f42660b[0]);
                }
                GLES20.glBindFramebuffer(36160, 0);
                i3++;
                i2 = i3;
            }
        } else {
            i2 = 0;
        }
        int i4 = this.f44645c[i2].f42660b[0];
        int i5 = this.f44652j;
        int i6 = this.f44653k;
        if (!(this.f44644b == null || (aVar = this.f44656n) == null)) {
            GLES20.glViewport(0, 0, aVar.f42523c, this.f44656n.f42524d);
            i4 = this.f44644b.mo29296a(i4);
        }
        if (this.f44643a != null) {
            GLES20.glViewport(0, 0, this.f44654l, this.f44655m);
            i4 = this.f44643a.mo29296a(i4);
            i5 = this.f44654l;
            i6 = this.f44655m;
        }
        int i7 = i5;
        int i8 = i6;
        AbstractC12548e eVar = this.f44658p;
        if (eVar != null) {
            eVar.didProcessFrame(i4, i7, i8, i);
        }
        return i4;
    }

    /* renamed from: a */
    public void m28276a() {
        C12441i.m29998a(this.f44645c);
        this.f44645c = null;
        m28266d();
        C12441i.C12442a aVar = this.f44646d;
        if (aVar != null) {
            C12441i.m30004a(aVar);
            this.f44646d = null;
        }
    }

    /* renamed from: a */
    private void m28274a(int i, int i2, int i3) {
        if (i > 0 && i2 > 0) {
            C12441i.C12442a[] aVarArr = this.f44645c;
            if (aVarArr == null || i3 != aVarArr.length) {
                C12441i.m29998a(this.f44645c);
                this.f44645c = null;
                this.f44645c = C12441i.m29997a(this.f44645c, i3, i, i2);
                if (this.f44647e == null) {
                    this.f44647e = new int[1];
                    int[] iArr = this.f44647e;
                    iArr[0] = C12441i.m30007a(i, i2, 6408, 6408, iArr);
                }
                C12441i.C12442a aVar = this.f44646d;
                if (aVar != null) {
                    C12441i.m30004a(aVar);
                    this.f44646d = null;
                }
                C12441i.C12442a aVar2 = this.f44646d;
                if (aVar2 == null) {
                    this.f44646d = C12441i.m30003a(aVar2, i, i2);
                }
                if (this.f44649g != null) {
                    GLES20.glBindFramebuffer(36160, this.f44646d.f42659a[0]);
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(16640);
                    this.f44649g.m29656b(this.f44657o);
                    this.f44649g.m30027b(-1);
                    GLES20.glBindFramebuffer(36160, 0);
                }
            }
        }
    }

    /* renamed from: c */
    private void m28267c(int i, int i2) {
        if (this.f44643a == null) {
            this.f44643a = new C12431g();
            this.f44643a.mo28355a(true);
            if (!this.f44643a.mo29655c()) {
                TXCLog.m29916e(this.f44659q, "mOutputFilter.init failed!");
                return;
            }
        }
        C12431g gVar = this.f44643a;
        if (gVar != null) {
            gVar.mo28335a(i, i2);
        }
    }

    /* renamed from: d */
    private void m28265d(int i, int i2) {
        if (this.f44648f == null) {
            this.f44648f = new C12500ag();
            this.f44648f.mo28355a(true);
            if (!this.f44648f.mo29655c()) {
                TXCLog.m29916e(this.f44659q, "TXCGPUWatermarkTextureFilter.init failed!");
                return;
            }
        }
        C12500ag agVar = this.f44648f;
        if (agVar != null) {
            agVar.mo28335a(i, i2);
        }
    }

    /* renamed from: e */
    private boolean m28264e(int i, int i2) {
        if (this.f44644b == null) {
            this.f44644b = new C12431g();
            this.f44644b.mo28355a(true);
            if (!this.f44644b.mo29655c()) {
                TXCLog.m29916e(this.f44659q, "mCropFilter.init failed!");
                return false;
            }
        }
        C12431g gVar = this.f44644b;
        if (gVar != null) {
            gVar.mo28335a(i, i2);
        }
        return true;
    }

    /* renamed from: b */
    private void m28270b() {
        C12431g gVar = this.f44643a;
        if (gVar != null) {
            gVar.mo28353e();
            this.f44643a = null;
        }
    }

    /* renamed from: c */
    private void m28268c() {
        C12431g gVar = this.f44644b;
        if (gVar != null) {
            gVar.mo28353e();
            this.f44644b = null;
        }
    }

    /* renamed from: a */
    private void m28272a(C12457a[] aVarArr) {
        int i;
        m28265d(this.f44652j, this.f44653k);
        if (this.f44649g == null) {
            this.f44649g = new C12534u();
            if (!this.f44649g.mo29655c()) {
                TXCLog.m29916e(this.f44659q, "mCropFilter.init failed!");
                return;
            }
        }
        C12534u uVar = this.f44649g;
        if (uVar != null) {
            uVar.mo28335a(this.f44652j, this.f44653k);
        }
        m28274a(this.f44652j, this.f44653k, aVarArr.length);
        C12416a aVar = this.f44656n;
        if (aVar != null) {
            m28264e(aVar.f42523c, this.f44656n.f42524d);
            C12431g gVar = this.f44644b;
            if (gVar != null) {
                this.f44644b.m30028a(C12445k.f42672e, gVar.m30035a(this.f44652j, this.f44653k, null, this.f44656n, 0));
            }
        } else {
            m28268c();
        }
        int i2 = this.f44654l;
        if (i2 > 0 && (i = this.f44655m) > 0) {
            m28267c(i2, i);
        }
    }

    /* renamed from: d */
    private void m28266d() {
        C12500ag agVar = this.f44648f;
        if (agVar != null) {
            agVar.mo28353e();
            this.f44648f = null;
        }
        m28270b();
        C12431g gVar = this.f44644b;
        if (gVar != null) {
            gVar.mo28353e();
            this.f44644b = null;
        }
    }
}
