package com.tencent.liteav.beauty.p369b.p371b;

import android.opengl.GLES20;
import com.tencent.liteav.basic.p363e.C12431g;
import com.tencent.liteav.beauty.NativeLoad;

/* renamed from: com.tencent.liteav.beauty.b.b.b */
/* loaded from: classes5.dex */
public class C12507b extends C12431g {

    /* renamed from: r */
    private int f43008r = -1;

    /* renamed from: s */
    private int f43009s = -1;

    /* renamed from: t */
    private float[] f43010t = new float[4];

    /* renamed from: u */
    private String f43011u = "Beauty3Filter";

    public C12507b() {
        super("attribute vec4 position;\nattribute vec4 inputTextureCoordinate;\n \nvarying vec2 textureCoordinate;\n \nvoid main()\n{\n    gl_Position = position;\n    textureCoordinate = inputTextureCoordinate.xy;\n}", "varying lowp vec2 textureCoordinate;\n \nuniform sampler2D inputImageTexture;\n \nvoid main()\n{\n     gl_FragColor = texture2D(inputImageTexture, textureCoordinate);\n}");
    }

    @Override // com.tencent.liteav.basic.p363e.C12431g
    /* renamed from: c */
    public boolean mo29655c() {
        NativeLoad.getInstance();
        this.f42600a = NativeLoad.nativeLoadGLProgram(14);
        if (this.f42600a == 0 || !mo28323a()) {
            this.f42606g = false;
        } else {
            this.f42606g = true;
        }
        mo29645d();
        return this.f42606g;
    }

    @Override // com.tencent.liteav.basic.p363e.C12431g
    /* renamed from: a */
    public boolean mo28323a() {
        boolean a = super.mo28323a();
        this.f43008r = GLES20.glGetUniformLocation(m30013q(), "singleStepOffset");
        this.f43009s = GLES20.glGetUniformLocation(m30013q(), "beautyParams");
        m29720a(5.0f);
        return a;
    }

    /* renamed from: c */
    public void m29716c(int i, int i2) {
        m30032a(this.f43008r, new float[]{2.0f / i, 2.0f / i2});
    }

    @Override // com.tencent.liteav.basic.p363e.C12431g
    /* renamed from: a */
    public void mo28335a(int i, int i2) {
        super.mo28335a(i, i2);
        m29716c(i, i2);
    }

    /* renamed from: a */
    public void m29720a(float f) {
        float[] fArr = this.f43010t;
        fArr[0] = f;
        m29718b(fArr);
    }

    /* renamed from: b */
    public void m29719b(float f) {
        float[] fArr = this.f43010t;
        fArr[1] = f;
        m29718b(fArr);
    }

    /* renamed from: c */
    public void m29717c(float f) {
        float[] fArr = this.f43010t;
        fArr[2] = f;
        m29718b(fArr);
    }

    /* renamed from: b */
    private void m29718b(float[] fArr) {
        m30023c(this.f43009s, fArr);
    }
}
