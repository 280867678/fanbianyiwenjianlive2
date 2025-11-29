package com.tencent.liteav.beauty.b;

import android.opengl.GLES20;
import com.tencent.liteav.basic.e.g;

/* compiled from: TXCGPUPurlColorFilter.java */
/* loaded from: classes3.dex */
public class u extends g {
    private int r = -1;

    @Override // com.tencent.liteav.basic.e.g
    public boolean a() {
        boolean a2 = super.a();
        this.r = GLES20.glGetUniformLocation(q(), "purlColor");
        c(this.r, new float[]{0.0f, 0.0f, 0.0f, 1.0f});
        return a2;
    }

    public void b(float[] fArr) {
        c(this.r, fArr);
    }
}
