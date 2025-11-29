package com.tencent.liteav.beauty.b.b;

import android.opengl.GLES20;
import com.tencent.liteav.basic.e.g;
import com.tencent.liteav.beauty.NativeLoad;

/* compiled from: TXCGChannelBeautyFilter.java */
/* loaded from: classes3.dex */
public class b extends g {
    private int r = -1;
    private int s = -1;
    private float[] t = new float[4];
    private String u = "Beauty3Filter";

    public b() {
        super("attribute vec4 position;\nattribute vec4 inputTextureCoordinate;\n \nvarying vec2 textureCoordinate;\n \nvoid main()\n{\n    gl_Position = position;\n    textureCoordinate = inputTextureCoordinate.xy;\n}", "varying lowp vec2 textureCoordinate;\n \nuniform sampler2D inputImageTexture;\n \nvoid main()\n{\n     gl_FragColor = texture2D(inputImageTexture, textureCoordinate);\n}");
    }

    @Override // com.tencent.liteav.basic.e.g
    public boolean c() {
        NativeLoad.getInstance();
        this.f823a = NativeLoad.nativeLoadGLProgram(14);
        if (this.f823a == 0 || !a()) {
            this.g = false;
        } else {
            this.g = true;
        }
        d();
        return this.g;
    }

    @Override // com.tencent.liteav.basic.e.g
    public boolean a() {
        boolean a2 = super.a();
        this.r = GLES20.glGetUniformLocation(q(), "singleStepOffset");
        this.s = GLES20.glGetUniformLocation(q(), "beautyParams");
        a(5.0f);
        return a2;
    }

    public void c(int i, int i2) {
        a(this.r, new float[]{2.0f / i, 2.0f / i2});
    }

    @Override // com.tencent.liteav.basic.e.g
    public void a(int i, int i2) {
        super.a(i, i2);
        c(i, i2);
    }

    public void a(float f) {
        float[] fArr = this.t;
        fArr[0] = f;
        b(fArr);
    }

    public void b(float f) {
        float[] fArr = this.t;
        fArr[1] = f;
        b(fArr);
    }

    public void c(float f) {
        float[] fArr = this.t;
        fArr[2] = f;
        b(fArr);
    }

    private void b(float[] fArr) {
        c(this.s, fArr);
    }
}
