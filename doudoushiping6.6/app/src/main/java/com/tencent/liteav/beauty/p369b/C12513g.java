package com.tencent.liteav.beauty.p369b;

import android.opengl.GLES20;

/* renamed from: com.tencent.liteav.beauty.b.g */
/* loaded from: classes5.dex */
public class C12513g extends C12494ab {

    /* renamed from: A */
    private int f43040A;

    /* renamed from: B */
    private float[] f43041B;

    /* renamed from: x */
    private int f43042x;

    /* renamed from: y */
    private int f43043y;

    /* renamed from: z */
    private int f43044z;

    @Override // com.tencent.liteav.basic.p363e.C12431g
    /* renamed from: d */
    public void mo29645d() {
        super.mo29645d();
        this.f43042x = GLES20.glGetUniformLocation(m30013q(), "screenMode");
        this.f43043y = GLES20.glGetUniformLocation(m30013q(), "screenReplaceColor");
        this.f43044z = GLES20.glGetUniformLocation(m30013q(), "screenMirrorX");
        this.f43040A = GLES20.glGetUniformLocation(m30013q(), "screenMirrorY");
        m29697b(this.f43041B);
    }

    /* renamed from: b */
    public void m29697b(float[] fArr) {
        double d = fArr[0];
        Double.isNaN(d);
        double d2 = fArr[1];
        Double.isNaN(d2);
        double d3 = fArr[2];
        Double.isNaN(d3);
        double d4 = fArr[0] - r0[0];
        Double.isNaN(d4);
        double d5 = fArr[2] - r0[0];
        Double.isNaN(d5);
        float[] fArr2 = {(float) ((d * 0.2989d) + (d2 * 0.5866d) + (d3 * 0.1145d)), (float) (d4 * 0.7132d), (float) (d5 * 0.5647d)};
        m30025b(this.f43043y, fArr2);
    }
}
