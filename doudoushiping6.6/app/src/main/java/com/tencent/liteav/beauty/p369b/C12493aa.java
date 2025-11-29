package com.tencent.liteav.beauty.p369b;

import android.graphics.PointF;
import android.opengl.GLES20;
import com.google.android.exoplayer2.text.p214f.C6639b;
import com.tencent.liteav.basic.p363e.C12431g;

/* renamed from: com.tencent.liteav.beauty.b.aa */
/* loaded from: classes5.dex */
public class C12493aa extends C12431g {

    /* renamed from: r */
    private float f42933r;

    /* renamed from: s */
    private int f42934s;

    /* renamed from: t */
    private float f42935t;

    /* renamed from: u */
    private int f42936u;

    /* renamed from: v */
    private PointF f42937v;

    /* renamed from: w */
    private int f42938w;

    @Override // com.tencent.liteav.basic.p363e.C12431g
    /* renamed from: a */
    public boolean mo28323a() {
        boolean a = super.mo28323a();
        this.f42934s = GLES20.glGetUniformLocation(m30013q(), "angle");
        this.f42936u = GLES20.glGetUniformLocation(m30013q(), "radius");
        this.f42938w = GLES20.glGetUniformLocation(m30013q(), C6639b.f21501J);
        return a;
    }

    @Override // com.tencent.liteav.basic.p363e.C12431g
    /* renamed from: d */
    public void mo29645d() {
        super.mo29645d();
        m29751a(this.f42935t);
        m29749b(this.f42933r);
        m29750a(this.f42937v);
    }

    /* renamed from: a */
    public void m29751a(float f) {
        this.f42935t = f;
        m30037a(this.f42936u, f);
    }

    /* renamed from: b */
    public void m29749b(float f) {
        this.f42933r = f;
        m30037a(this.f42934s, f);
    }

    /* renamed from: a */
    public void m29750a(PointF pointF) {
        this.f42937v = pointF;
        m30034a(this.f42938w, pointF);
    }
}
