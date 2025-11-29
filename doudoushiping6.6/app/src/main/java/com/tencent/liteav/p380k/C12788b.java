package com.tencent.liteav.p380k;

import android.opengl.GLES20;
import android.util.Log;
import com.tencent.liteav.basic.p363e.C12431g;
import com.tencent.liteav.basic.p363e.C12441i;
import com.tencent.liteav.beauty.C12541c;
import com.tencent.liteav.beauty.p369b.C12512f;
import com.tencent.liteav.beauty.p369b.C12524n;
import com.tencent.liteav.beauty.p369b.C12525o;
import com.tencent.liteav.p380k.C12802n;

/* renamed from: com.tencent.liteav.k.b */
/* loaded from: classes4.dex */
public class C12788b {

    /* renamed from: j */
    private static String f44450j = "Diffuse";

    /* renamed from: a */
    private C12541c f44451a = null;

    /* renamed from: b */
    private C12525o f44452b = null;

    /* renamed from: c */
    private C12801m f44453c = null;

    /* renamed from: d */
    private C12801m f44454d = null;

    /* renamed from: e */
    private C12524n f44455e = null;

    /* renamed from: f */
    private C12431g f44456f = null;

    /* renamed from: g */
    private C12512f f44457g = null;

    /* renamed from: h */
    private int f44458h = 0;

    /* renamed from: i */
    private int f44459i = 0;

    /* renamed from: k */
    private int f44460k = 1;

    /* renamed from: l */
    private C12802n.C12806c f44461l = null;

    /* renamed from: m */
    private C12802n.C12806c.EnumC12807a f44462m = C12802n.C12806c.EnumC12807a.MODE_NONE;

    /* renamed from: n */
    private C12802n.C12806c.EnumC12807a f44463n = C12802n.C12806c.EnumC12807a.MODE_NONE;

    /* renamed from: o */
    private int[] f44464o = null;

    /* renamed from: p */
    private C12441i.C12442a f44465p = null;

    /* renamed from: q */
    private C12441i.C12442a f44466q = null;

    /* renamed from: r */
    private float f44467r = 0.0f;

    /* renamed from: a */
    public boolean m28370a(int i, int i2) {
        this.f44458h = i;
        this.f44459i = i2;
        C12441i.C12442a aVar = this.f44465p;
        if (!(aVar != null && i == aVar.f42661c && i2 == this.f44465p.f42662d)) {
            this.f44465p = C12441i.m30004a(this.f44465p);
            this.f44465p = C12441i.m30003a(this.f44465p, i, i2);
        }
        C12441i.C12442a aVar2 = this.f44466q;
        if (!(aVar2 != null && i == aVar2.f42661c && i2 == this.f44466q.f42662d)) {
            this.f44466q = C12441i.m30004a(this.f44466q);
            this.f44466q = C12441i.m30003a(this.f44466q, i, i2);
        }
        return m28365c(i, i2);
    }

    /* renamed from: c */
    private boolean m28365c(int i, int i2) {
        if (this.f44451a == null) {
            this.f44451a = new C12541c();
            if (!this.f44451a.m29640a(i, i2)) {
                Log.e(f44450j, "mDissolveBlendFilter init Failed!");
                return false;
            }
        }
        C12541c cVar = this.f44451a;
        if (cVar != null) {
            cVar.m29638b(this.f44460k);
            this.f44451a.m29637b(i, i2);
        }
        if (this.f44452b == null) {
            this.f44452b = new C12525o();
            if (!this.f44452b.m29679a(i, i2)) {
                Log.e(f44450j, "mGridShapeFilter init Failed!");
                return false;
            }
        }
        C12525o oVar = this.f44452b;
        if (oVar != null) {
            oVar.m29676b(i, i2);
        }
        if (this.f44453c == null) {
            this.f44453c = new C12801m();
            this.f44453c.mo28355a(true);
            if (!this.f44453c.mo29655c()) {
                Log.e(f44450j, "mScaleFilter init Failed!");
                return false;
            }
        }
        C12801m mVar = this.f44453c;
        if (mVar != null) {
            mVar.mo28335a(i, i2);
        }
        if (this.f44454d == null) {
            this.f44454d = new C12801m();
            this.f44454d.mo28355a(true);
            if (!this.f44454d.mo29655c()) {
                Log.e(f44450j, "mScaleFilter2 init Failed!");
                return false;
            }
        }
        C12801m mVar2 = this.f44454d;
        if (mVar2 != null) {
            mVar2.mo28335a(i, i2);
        }
        if (this.f44455e == null) {
            this.f44455e = new C12524n();
            this.f44455e.mo28355a(true);
            if (!this.f44455e.mo29655c()) {
                Log.e(f44450j, "mGridShapeFilter init Failed!");
                return false;
            }
        }
        C12524n nVar = this.f44455e;
        if (nVar != null) {
            nVar.mo28335a(i, i2);
        }
        if (this.f44456f == null) {
            this.f44456f = new C12431g();
            if (!this.f44456f.mo29655c()) {
                Log.e(f44450j, "mDrawFilter init Failed!");
                return false;
            }
        }
        C12431g gVar = this.f44456f;
        if (gVar != null) {
            gVar.mo28335a(i, i2);
        }
        if (this.f44457g == null) {
            this.f44457g = new C12512f();
            if (!this.f44457g.mo29655c()) {
                Log.e(f44450j, "mColorBrushFilter init Failed!");
                return false;
            }
        }
        C12512f fVar = this.f44457g;
        if (fVar != null) {
            fVar.mo28335a(i, i2);
        }
        return true;
    }

    /* renamed from: b */
    public void m28367b(int i, int i2) {
        if (i != this.f44458h || i2 != this.f44459i) {
            m28370a(i, i2);
        }
    }

    /* renamed from: b */
    private void m28368b() {
        C12541c cVar = this.f44451a;
        if (cVar != null) {
            cVar.m29639b();
            this.f44451a = null;
        }
        C12525o oVar = this.f44452b;
        if (oVar != null) {
            oVar.m29681a();
            this.f44452b = null;
        }
        C12801m mVar = this.f44453c;
        if (mVar != null) {
            mVar.mo28353e();
            this.f44453c = null;
        }
        C12524n nVar = this.f44455e;
        if (nVar != null) {
            nVar.mo28353e();
            this.f44455e = null;
        }
        C12431g gVar = this.f44456f;
        if (gVar != null) {
            gVar.mo28353e();
            this.f44456f = null;
        }
        C12512f fVar = this.f44457g;
        if (fVar != null) {
            fVar.mo28353e();
            this.f44457g = null;
        }
    }

    /* renamed from: c */
    private void m28366c() {
        C12441i.C12442a aVar = this.f44466q;
        if (aVar != null) {
            C12441i.m30004a(aVar);
            this.f44466q = null;
        }
        C12441i.C12442a aVar2 = this.f44465p;
        if (aVar2 != null) {
            C12441i.m30004a(aVar2);
            this.f44465p = null;
        }
        int[] iArr = this.f44464o;
        if (iArr != null) {
            GLES20.glDeleteTextures(1, iArr, 0);
            this.f44464o = null;
        }
    }

    /* renamed from: a */
    public void m28369a(C12802n.C12806c cVar) {
        this.f44461l = cVar;
        C12802n.C12806c cVar2 = this.f44461l;
        if (cVar2 != null) {
            C12525o oVar = this.f44452b;
            if (oVar != null) {
                oVar.m29678a(cVar2);
            }
            C12801m mVar = this.f44453c;
            if (mVar != null) {
                mVar.m28322a(this.f44461l.f44578j);
            }
            if (C12802n.C12806c.EnumC12807a.MODE_ZOOM_IN == cVar.f44575g) {
                this.f44467r = cVar.f44578j;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0057, code lost:
        if (com.tencent.liteav.p380k.C12802n.C12806c.EnumC12807a.f44581b == r7.f44462m) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0068, code lost:
        if (com.tencent.liteav.p380k.C12802n.C12806c.EnumC12807a.f44582c == r7.f44462m) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x006b, code lost:
        r8 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x006c, code lost:
        r7.f44462m = r7.f44461l.f44575g;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int m28371a(int r8) {
        /*
            r7 = this;
            com.tencent.liteav.k.n$c r0 = r7.f44461l
            if (r0 != 0) goto L5
            return r8
        L5:
            int[] r0 = r7.f44464o
            r1 = 1
            r2 = 0
            if (r0 != 0) goto L1d
            int[] r0 = new int[r1]
            r7.f44464o = r0
            int[] r0 = r7.f44464o
            int r3 = r7.f44458h
            int r4 = r7.f44459i
            r5 = 6408(0x1908, float:8.98E-42)
            int r3 = com.tencent.liteav.basic.p363e.C12441i.m30007a(r3, r4, r5, r5, r0)
            r0[r2] = r3
        L1d:
            com.tencent.liteav.beauty.b.o r0 = r7.f44452b
            if (r0 == 0) goto L26
            int r0 = r0.m29680a(r8)
            goto L27
        L26:
            r0 = r8
        L27:
            com.tencent.liteav.k.m r3 = r7.f44453c
            if (r3 == 0) goto L30
            int r3 = r3.mo29296a(r8)
            goto L31
        L30:
            r3 = r8
        L31:
            com.tencent.liteav.beauty.c r4 = r7.f44451a
            if (r4 == 0) goto L72
            com.tencent.liteav.k.n$c$a r4 = com.tencent.liteav.p380k.C12802n.C12806c.EnumC12807a.MODE_ZOOM_OUT
            com.tencent.liteav.k.n$c r5 = r7.f44461l
            com.tencent.liteav.k.n$c$a r5 = r5.f44575g
            if (r4 != r5) goto L5a
            com.tencent.liteav.k.m r4 = r7.f44454d
            float r5 = r7.f44467r
            r4.m28322a(r5)
            com.tencent.liteav.k.m r4 = r7.f44454d
            int r4 = r4.mo29296a(r8)
            com.tencent.liteav.beauty.c r5 = r7.f44451a
            int r5 = r5.m29641a(r4)
            if (r5 <= 0) goto L53
            r8 = r5
        L53:
            com.tencent.liteav.k.n$c$a r5 = com.tencent.liteav.p380k.C12802n.C12806c.EnumC12807a.MODE_ZOOM_IN
            com.tencent.liteav.k.n$c$a r6 = r7.f44462m
            if (r5 != r6) goto L6c
            goto L6b
        L5a:
            com.tencent.liteav.beauty.c r4 = r7.f44451a
            int r4 = r4.m29641a(r8)
            if (r4 <= 0) goto L63
            goto L64
        L63:
            r4 = r8
        L64:
            com.tencent.liteav.k.n$c$a r5 = com.tencent.liteav.p380k.C12802n.C12806c.EnumC12807a.MODE_ZOOM_OUT
            com.tencent.liteav.k.n$c$a r6 = r7.f44462m
            if (r5 != r6) goto L6b
            goto L6c
        L6b:
            r8 = r4
        L6c:
            com.tencent.liteav.k.n$c r4 = r7.f44461l
            com.tencent.liteav.k.n$c$a r4 = r4.f44575g
            r7.f44462m = r4
        L72:
            com.tencent.liteav.basic.e.i$a r4 = r7.f44466q
            r5 = 36160(0x8d40, float:5.0671E-41)
            if (r4 == 0) goto L9e
            int[] r4 = r4.f42659a
            r4 = r4[r2]
            android.opengl.GLES20.glBindFramebuffer(r5, r4)
            com.tencent.liteav.k.n$c r4 = r7.f44461l
            boolean r4 = r4.f44579k
            if (r1 != r4) goto L90
            com.tencent.liteav.beauty.b.f r1 = r7.f44457g
            int[] r4 = r7.f44464o
            r4 = r4[r2]
            r1.m29742d(r4, r0)
            goto L9b
        L90:
            com.tencent.liteav.beauty.b.f r1 = r7.f44457g
            com.tencent.liteav.basic.e.i$a r4 = r7.f44466q
            int[] r4 = r4.f42660b
            r4 = r4[r2]
            r1.m29742d(r4, r0)
        L9b:
            android.opengl.GLES20.glBindFramebuffer(r5, r2)
        L9e:
            com.tencent.liteav.basic.e.i$a r0 = r7.f44465p
            int[] r0 = r0.f42659a
            r0 = r0[r2]
            android.opengl.GLES20.glBindFramebuffer(r5, r0)
            com.tencent.liteav.beauty.b.n r0 = r7.f44455e
            if (r0 == 0) goto Lb6
            com.tencent.liteav.basic.e.i$a r1 = r7.f44466q
            if (r1 == 0) goto Lb6
            int[] r1 = r1.f42660b
            r1 = r1[r2]
            r0.m29746b(r1, r8, r3)
        Lb6:
            android.opengl.GLES20.glBindFramebuffer(r5, r2)
            com.tencent.liteav.basic.e.i$a r8 = r7.f44465p
            int[] r8 = r8.f42660b
            r8 = r8[r2]
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.liteav.p380k.C12788b.m28371a(int):int");
    }

    /* renamed from: a */
    public void m28372a() {
        m28368b();
        m28366c();
    }
}
