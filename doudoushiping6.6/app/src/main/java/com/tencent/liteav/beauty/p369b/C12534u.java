package com.tencent.liteav.beauty.p369b;

import android.opengl.GLES20;
import com.tencent.liteav.basic.p363e.C12431g;

/* renamed from: com.tencent.liteav.beauty.b.u */
/* loaded from: classes5.dex */
public class C12534u extends C12431g {

    /* renamed from: r */
    private int f43129r = -1;

    @Override // com.tencent.liteav.basic.p363e.C12431g
    /* renamed from: a */
    public boolean mo28323a() {
        boolean a = super.mo28323a();
        this.f43129r = GLES20.glGetUniformLocation(m30013q(), "purlColor");
        m30023c(this.f43129r, new float[]{0.0f, 0.0f, 0.0f, 1.0f});
        return a;
    }

    /* renamed from: b */
    public void m29656b(float[] fArr) {
        m30023c(this.f43129r, fArr);
    }
}
