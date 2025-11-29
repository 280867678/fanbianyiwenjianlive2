package com.tencent.liteav.beauty.p369b.p371b;

import android.util.Log;
import com.tencent.liteav.beauty.p369b.C12505b;
import com.tencent.liteav.beauty.p369b.C12540z;

/* renamed from: com.tencent.liteav.beauty.b.b.a */
/* loaded from: classes5.dex */
public class C12506a extends C12505b {

    /* renamed from: r */
    private C12507b f43001r = null;

    /* renamed from: s */
    private C12540z f43002s = null;

    /* renamed from: t */
    private String f43003t = "TXCBeauty3Filter";

    /* renamed from: u */
    private float f43004u = 0.0f;

    /* renamed from: v */
    private float f43005v = 0.0f;

    /* renamed from: w */
    private float f43006w = 0.0f;

    /* renamed from: x */
    private float f43007x = 0.0f;

    @Override // com.tencent.liteav.beauty.p369b.C12505b
    /* renamed from: c */
    public boolean mo29711c(int i, int i2) {
        return m29722d(i, i2);
    }

    @Override // com.tencent.liteav.basic.p363e.C12431g
    /* renamed from: a */
    public void mo28335a(int i, int i2) {
        if (this.f42604e != i || this.f42605f != i2) {
            this.f42604e = i;
            this.f42605f = i2;
            m29722d(i, i2);
        }
    }

    /* renamed from: d */
    private boolean m29722d(int i, int i2) {
        if (this.f43001r == null) {
            this.f43001r = new C12507b();
            this.f43001r.mo28355a(true);
            if (!this.f43001r.mo29655c()) {
                Log.e(this.f43003t, "m_verticalFilter init failed!!, break init");
                return false;
            }
        }
        this.f43001r.mo28335a(i, i2);
        if (this.f43002s == null) {
            this.f43002s = new C12540z();
            this.f43002s.mo28355a(true);
            if (!this.f43002s.mo29655c()) {
                Log.e(this.f43003t, "mSharpnessFilter init failed!!, break init");
                return false;
            }
        }
        this.f43002s.mo28335a(i, i2);
        return true;
    }

    @Override // com.tencent.liteav.basic.p363e.C12431g
    /* renamed from: a */
    public int mo29296a(int i) {
        if (this.f43004u > 0.0f || this.f43005v > 0.0f || this.f43006w > 0.0f) {
            i = this.f43001r.mo29296a(i);
        }
        return this.f43007x > 0.0f ? this.f43002s.mo29296a(i) : i;
    }

    @Override // com.tencent.liteav.beauty.p369b.C12505b
    /* renamed from: c */
    public void mo29712c(int i) {
        this.f43004u = i / 10.0f;
        C12507b bVar = this.f43001r;
        if (bVar != null) {
            bVar.m29720a(this.f43004u);
        }
    }

    @Override // com.tencent.liteav.beauty.p369b.C12505b
    /* renamed from: d */
    public void mo29710d(int i) {
        this.f43005v = i / 10.0f;
        C12507b bVar = this.f43001r;
        if (bVar != null) {
            bVar.m29719b(this.f43005v);
        }
    }

    @Override // com.tencent.liteav.beauty.p369b.C12505b
    /* renamed from: e */
    public void mo29709e(int i) {
        this.f43006w = i / 10.0f;
        C12507b bVar = this.f43001r;
        if (bVar != null) {
            bVar.m29717c(this.f43006w);
        }
    }

    @Override // com.tencent.liteav.beauty.p369b.C12505b
    /* renamed from: f */
    public void mo29708f(int i) {
        this.f43007x = i / 20.0f;
        C12540z zVar = this.f43002s;
        if (zVar != null) {
            zVar.m29643a(this.f43007x);
        }
    }

    /* renamed from: r */
    void m29721r() {
        C12507b bVar = this.f43001r;
        if (bVar != null) {
            bVar.mo29295b();
            this.f43001r = null;
        }
        C12540z zVar = this.f43002s;
        if (zVar != null) {
            zVar.mo29295b();
            this.f43002s = null;
        }
    }

    @Override // com.tencent.liteav.basic.p363e.C12431g
    /* renamed from: b */
    public void mo29295b() {
        super.mo29295b();
        m29721r();
    }
}
