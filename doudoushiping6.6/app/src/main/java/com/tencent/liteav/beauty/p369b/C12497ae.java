package com.tencent.liteav.beauty.p369b;

import android.opengl.GLES20;
import com.tencent.liteav.basic.p363e.C12431g;

/* renamed from: com.tencent.liteav.beauty.b.ae */
/* loaded from: classes5.dex */
public class C12497ae extends C12496ad {

    /* renamed from: u */
    protected float f42951u = 4.0f;

    public C12497ae(String str, String str2, String str3, String str4) {
        super(str, str2, str3, str4);
    }

    @Override // com.tencent.liteav.beauty.p369b.C12519j, com.tencent.liteav.basic.p363e.C12431g
    /* renamed from: a */
    public boolean mo28323a() {
        return super.mo28323a() && GLES20.glGetError() == 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: v */
    public void m29741v() {
        float u = mo29687u();
        C12431g gVar = this.f43062r.get(0);
        int glGetUniformLocation = GLES20.glGetUniformLocation(gVar.m30013q(), "texelWidthOffset");
        int glGetUniformLocation2 = GLES20.glGetUniformLocation(gVar.m30013q(), "texelHeightOffset");
        gVar.m30037a(glGetUniformLocation, u / this.f42604e);
        gVar.m30037a(glGetUniformLocation2, 0.0f);
        float t = mo29688t();
        C12431g gVar2 = this.f43062r.get(1);
        int glGetUniformLocation3 = GLES20.glGetUniformLocation(gVar2.m30013q(), "texelWidthOffset");
        int glGetUniformLocation4 = GLES20.glGetUniformLocation(gVar2.m30013q(), "texelHeightOffset");
        gVar2.m30037a(glGetUniformLocation3, 0.0f);
        gVar2.m30037a(glGetUniformLocation4, t / this.f42605f);
    }

    @Override // com.tencent.liteav.beauty.p369b.C12519j, com.tencent.liteav.basic.p363e.C12431g
    /* renamed from: a */
    public void mo28335a(int i, int i2) {
        super.mo28335a(i, i2);
        m29741v();
    }

    /* renamed from: t */
    public float mo29688t() {
        return this.f42951u;
    }

    /* renamed from: u */
    public float mo29687u() {
        return this.f42951u;
    }
}
