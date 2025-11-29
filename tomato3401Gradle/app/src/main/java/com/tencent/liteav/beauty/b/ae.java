package com.tencent.liteav.beauty.b;

import android.opengl.GLES20;
import com.tencent.liteav.basic.e.g;

/* compiled from: TXCGPUTwoPassTextureSamplingFilter.java */
/* loaded from: classes3.dex */
public class ae extends ad {
    protected float u = 4.0f;

    public ae(String str, String str2, String str3, String str4) {
        super(str, str2, str3, str4);
    }

    @Override // com.tencent.liteav.beauty.b.j, com.tencent.liteav.basic.e.g
    public boolean a() {
        return super.a() && GLES20.glGetError() == 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void v() {
        float u = u();
        g gVar = ((j) this).r.get(0);
        int glGetUniformLocation = GLES20.glGetUniformLocation(gVar.q(), "texelWidthOffset");
        int glGetUniformLocation2 = GLES20.glGetUniformLocation(gVar.q(), "texelHeightOffset");
        gVar.a(glGetUniformLocation, u / this.e);
        gVar.a(glGetUniformLocation2, 0.0f);
        float t = t();
        g gVar2 = ((j) this).r.get(1);
        int glGetUniformLocation3 = GLES20.glGetUniformLocation(gVar2.q(), "texelWidthOffset");
        int glGetUniformLocation4 = GLES20.glGetUniformLocation(gVar2.q(), "texelHeightOffset");
        gVar2.a(glGetUniformLocation3, 0.0f);
        gVar2.a(glGetUniformLocation4, t / this.f);
    }

    @Override // com.tencent.liteav.beauty.b.j, com.tencent.liteav.basic.e.g
    public void a(int i, int i2) {
        super.a(i, i2);
        v();
    }

    public float t() {
        return this.u;
    }

    public float u() {
        return this.u;
    }
}
