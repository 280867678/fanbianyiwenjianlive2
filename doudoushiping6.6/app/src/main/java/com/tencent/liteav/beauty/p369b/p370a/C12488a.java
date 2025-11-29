package com.tencent.liteav.beauty.p369b.p370a;

import android.opengl.GLES20;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.beauty.p369b.C12505b;
import com.tencent.liteav.beauty.p369b.C12520k;
import com.tencent.liteav.beauty.p369b.C12539y;

/* renamed from: com.tencent.liteav.beauty.b.a.a */
/* loaded from: classes5.dex */
public class C12488a extends C12505b {

    /* renamed from: r */
    private C12490c f42909r = null;

    /* renamed from: s */
    private C12491d f42910s = null;

    /* renamed from: t */
    private C12492e f42911t = null;

    /* renamed from: u */
    private C12520k f42912u = null;

    /* renamed from: v */
    private C12539y f42913v = null;

    /* renamed from: w */
    private C12489b f42914w = null;

    /* renamed from: x */
    private String f42915x = "TXCBeauty2Filter";

    /* renamed from: y */
    private int f42916y = 0;

    /* renamed from: z */
    private int f42917z = 0;

    /* renamed from: A */
    private int f42900A = 0;

    /* renamed from: B */
    private float f42901B = 1.0f;

    /* renamed from: C */
    private final float f42902C = 0.7f;

    /* renamed from: D */
    private float f42903D = 0.8f;

    /* renamed from: E */
    private float f42904E = 2.0f;

    /* renamed from: F */
    private int f42905F = 0;

    /* renamed from: G */
    private int f42906G = 0;

    /* renamed from: H */
    private int f42907H = 0;

    /* renamed from: I */
    private int f42908I = 0;

    @Override // com.tencent.liteav.beauty.p369b.C12505b
    /* renamed from: c */
    public boolean mo29711c(int i, int i2) {
        return m29760d(i, i2);
    }

    @Override // com.tencent.liteav.basic.p363e.C12431g
    /* renamed from: a */
    public void mo28335a(int i, int i2) {
        if (this.f42604e != i || this.f42605f != i2) {
            this.f42604e = i;
            this.f42605f = i2;
            m29760d(i, i2);
        }
    }

    @Override // com.tencent.liteav.beauty.p369b.C12505b
    /* renamed from: c */
    public void mo29712c(int i) {
        C12492e eVar = this.f42911t;
        if (eVar != null) {
            eVar.m29753a(i / 10.0f);
        }
        this.f42916y = i;
        m29759g(i);
    }

    @Override // com.tencent.liteav.beauty.p369b.C12505b
    /* renamed from: d */
    public void mo29710d(int i) {
        C12489b bVar = this.f42914w;
        if (bVar != null) {
            bVar.m29757a(i / 10.0f);
        }
        this.f42917z = i;
    }

    @Override // com.tencent.liteav.beauty.p369b.C12505b
    /* renamed from: e */
    public void mo29709e(int i) {
        C12489b bVar = this.f42914w;
        if (bVar != null) {
            bVar.m29756b(i / 10.0f);
        }
        this.f42900A = i;
    }

    /* renamed from: g */
    private void m29759g(int i) {
        this.f42901B = 1.0f - (i / 50.0f);
        C12520k kVar = this.f42912u;
        if (kVar != null) {
            kVar.m29690a(this.f42901B);
        }
    }

    @Override // com.tencent.liteav.beauty.p369b.C12505b
    /* renamed from: f */
    public void mo29708f(int i) {
        this.f42903D = (i / 12.0f) + 0.7f;
        String str = this.f42915x;
        TXCLog.m29915i(str, "set mSharpenLevel " + i);
        C12539y yVar = this.f42913v;
        if (yVar != null) {
            yVar.m29644a(this.f42903D);
        }
    }

    @Override // com.tencent.liteav.basic.p363e.C12431g
    /* renamed from: a */
    public int mo29296a(int i) {
        if (1.0f != this.f42904E) {
            GLES20.glViewport(0, 0, this.f42907H, this.f42908I);
        }
        int c = this.f42911t.m29743c(this.f42910s.mo29296a(i), i);
        if (1.0f != this.f42904E) {
            GLES20.glViewport(0, 0, this.f42905F, this.f42906G);
        }
        if (this.f42903D > 0.7f) {
            c = this.f42913v.mo29296a(c);
        }
        return this.f42914w.m29743c(c, i);
    }

    /* renamed from: d */
    private boolean m29760d(int i, int i2) {
        this.f42905F = i;
        this.f42906G = i2;
        this.f42907H = i;
        this.f42908I = i2;
        float f = this.f42904E;
        if (1.0f != f) {
            this.f42907H = (int) (this.f42907H / f);
            this.f42908I = (int) (this.f42908I / f);
        }
        String str = this.f42915x;
        TXCLog.m29915i(str, "mResampleRatio " + this.f42904E + " mResampleWidth " + this.f42907H + " mResampleHeight " + this.f42908I);
        if (this.f42914w == null) {
            this.f42914w = new C12489b();
            this.f42914w.mo28355a(true);
            if (!this.f42914w.mo29655c()) {
                TXCLog.m29916e(this.f42915x, "mBeautyBlendFilter init failed!!, break init");
                return false;
            }
        }
        this.f42914w.mo28335a(i, i2);
        if (this.f42910s == null) {
            this.f42910s = new C12491d();
            this.f42910s.mo28355a(true);
            if (!this.f42910s.mo29655c()) {
                TXCLog.m29916e(this.f42915x, "m_horizontalFilter init failed!!, break init");
                return false;
            }
        }
        this.f42910s.mo28335a(this.f42907H, this.f42908I);
        if (this.f42911t == null) {
            this.f42911t = new C12492e();
            this.f42911t.mo28355a(true);
            this.f42911t.m30024b(1.0f != this.f42904E);
            if (!this.f42911t.mo29655c()) {
                TXCLog.m29916e(this.f42915x, "m_verticalFilter init failed!!, break init");
                return false;
            }
        }
        this.f42911t.mo28335a(this.f42907H, this.f42908I);
        if (this.f42912u == null) {
            this.f42912u = new C12520k(1.0f);
            this.f42912u.mo28355a(true);
            if (!this.f42912u.mo29655c()) {
                TXCLog.m29916e(this.f42915x, "m_gammaFilter init failed!!, break init");
                return false;
            }
        }
        this.f42912u.mo28335a(this.f42907H, this.f42908I);
        if (this.f42913v == null) {
            this.f42913v = new C12539y();
            this.f42913v.mo28355a(true);
            if (!this.f42913v.mo29655c()) {
                TXCLog.m29916e(this.f42915x, "mSharpenFilter init failed!!, break init");
                return false;
            }
        }
        this.f42913v.mo28335a(i, i2);
        return true;
    }

    /* renamed from: r */
    void m29758r() {
        C12489b bVar = this.f42914w;
        if (bVar != null) {
            bVar.mo28353e();
            this.f42914w = null;
        }
        C12491d dVar = this.f42910s;
        if (dVar != null) {
            dVar.mo28353e();
            this.f42910s = null;
        }
        C12492e eVar = this.f42911t;
        if (eVar != null) {
            eVar.mo28353e();
            this.f42911t = null;
        }
        C12520k kVar = this.f42912u;
        if (kVar != null) {
            kVar.mo28353e();
            this.f42912u = null;
        }
        C12539y yVar = this.f42913v;
        if (yVar != null) {
            yVar.mo28353e();
            this.f42913v = null;
        }
    }

    @Override // com.tencent.liteav.basic.p363e.C12431g
    /* renamed from: b */
    public void mo29295b() {
        super.mo29295b();
        m29758r();
    }
}
