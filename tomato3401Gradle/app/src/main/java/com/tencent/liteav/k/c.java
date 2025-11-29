package com.tencent.liteav.k;

import android.opengl.GLES20;
import com.tencent.liteav.basic.e.g;
import com.tencent.liteav.k.n;

/* compiled from: TXCGPUDongGanFilter.java */
/* loaded from: classes3.dex */
public class c extends g {
    private int s = -1;
    private int t = -1;
    private int u = -1;
    private int v = -1;
    private int w = -1;
    private int x = -1;
    private int y = -1;
    private int z = -1;
    n.d r = null;

    public c() {
        super("attribute vec4 position;\nattribute vec4 inputTextureCoordinate;\n \nvarying vec2 textureCoordinate;\n \nvoid main()\n{\n    gl_Position = position;\n    textureCoordinate = inputTextureCoordinate.xy;\n}", "precision highp float; \nvarying vec2 textureCoordinate; \nuniform sampler2D inputImageTexture; \nuniform float t; \nuniform float st; \nconst float stride = 7.0; \nconst float interval = 1.0; \nuniform float zMin; \nuniform float zMax; \nuniform vec2 center; \nuniform vec2 offsetR; \nuniform vec2 offsetG; \nuniform vec2 offsetB;\n\nfloat GetFactor(float elapse, float astride, float ainterval, float amp) \n{ \n\tfloat ff = mod(elapse, astride + ainterval) / astride; \n\tif (ff > 1.0) \n\t{ \n\t\tff = 0.0; \n\t} \n\treturn pow(ff, 3.0) * 1.125 * amp; \n} \nvec2 _uv(vec2 uv, vec2 center, float zz, float min) \n{ \n\treturn uv + (zz + min) * (center - uv); \n} \nvoid main() \n{ \n\tvec4 fout; \n\tfloat zz = GetFactor(t - st, stride, interval, zMax - zMin); \n\tfloat coeff = pow(zz, 0.75); \n\tfout.r = texture2D(inputImageTexture, _uv(textureCoordinate, center, zz, zMin) + offsetR * coeff).r; \n\tfout.g = texture2D(inputImageTexture, _uv(textureCoordinate, center, zz, zMin) + offsetG * coeff).g; \n\tfout.b = texture2D(inputImageTexture, _uv(textureCoordinate, center, zz, zMin) + offsetB * coeff).b; \n\tgl_FragColor = vec4(fout.rgb, 1.0); \n}\n");
    }

    @Override // com.tencent.liteav.basic.e.g
    public void a(int i, int i2) {
        super.a(i, i2);
    }

    @Override // com.tencent.liteav.basic.e.g
    public boolean a() {
        if (!super.a()) {
            return false;
        }
        this.s = GLES20.glGetUniformLocation(this.f823a, "zMin");
        this.t = GLES20.glGetUniformLocation(this.f823a, "zMax");
        this.u = GLES20.glGetUniformLocation(this.f823a, "t");
        this.v = GLES20.glGetUniformLocation(this.f823a, "st");
        this.w = GLES20.glGetUniformLocation(this.f823a, "center");
        this.x = GLES20.glGetUniformLocation(this.f823a, "offsetR");
        this.y = GLES20.glGetUniformLocation(this.f823a, "offsetG");
        this.z = GLES20.glGetUniformLocation(this.f823a, "offsetB");
        return true;
    }

    public void a(n.d dVar) {
        this.r = dVar;
        n.d dVar2 = this.r;
        a(dVar2.f, dVar2.g, dVar2.h);
        b(this.r.c);
        n.d dVar3 = this.r;
        a(dVar3.f1253a, dVar3.f1254b);
        a(this.r.e);
        b(this.r.d);
    }

    private void a(float[] fArr, float[] fArr2, float[] fArr3) {
        a(this.x, fArr);
        a(this.y, fArr2);
        a(this.z, fArr3);
    }

    private void b(float[] fArr) {
        a(this.w, fArr);
    }

    private void a(float f, float f2) {
        a(this.s, f);
        a(this.t, f2);
    }

    private void a(float f) {
        a(this.u, f);
    }

    private void b(float f) {
        a(this.v, f);
    }
}
