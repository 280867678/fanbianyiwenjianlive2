package com.tencent.liteav.p380k;

import android.opengl.GLES20;
import com.google.android.exoplayer2.text.p214f.C6639b;
import com.tencent.liteav.basic.p363e.C12431g;
import com.tencent.liteav.p380k.C12802n;

/* renamed from: com.tencent.liteav.k.c */
/* loaded from: classes4.dex */
public class C12789c extends C12431g {

    /* renamed from: s */
    private int f44469s = -1;

    /* renamed from: t */
    private int f44470t = -1;

    /* renamed from: u */
    private int f44471u = -1;

    /* renamed from: v */
    private int f44472v = -1;

    /* renamed from: w */
    private int f44473w = -1;

    /* renamed from: x */
    private int f44474x = -1;

    /* renamed from: y */
    private int f44475y = -1;

    /* renamed from: z */
    private int f44476z = -1;

    /* renamed from: r */
    C12802n.C12808d f44468r = null;

    public C12789c() {
        super("attribute vec4 position;\nattribute vec4 inputTextureCoordinate;\n \nvarying vec2 textureCoordinate;\n \nvoid main()\n{\n    gl_Position = position;\n    textureCoordinate = inputTextureCoordinate.xy;\n}", "precision highp float; \nvarying vec2 textureCoordinate; \nuniform sampler2D inputImageTexture; \nuniform float t; \nuniform float st; \nconst float stride = 7.0; \nconst float interval = 1.0; \nuniform float zMin; \nuniform float zMax; \nuniform vec2 center; \nuniform vec2 offsetR; \nuniform vec2 offsetG; \nuniform vec2 offsetB;\n\nfloat GetFactor(float elapse, float astride, float ainterval, float amp) \n{ \n\tfloat ff = mod(elapse, astride + ainterval) / astride; \n\tif (ff > 1.0) \n\t{ \n\t\tff = 0.0; \n\t} \n\treturn pow(ff, 3.0) * 1.125 * amp; \n} \nvec2 _uv(vec2 uv, vec2 center, float zz, float min) \n{ \n\treturn uv + (zz + min) * (center - uv); \n} \nvoid main() \n{ \n\tvec4 fout; \n\tfloat zz = GetFactor(t - st, stride, interval, zMax - zMin); \n\tfloat coeff = pow(zz, 0.75); \n\tfout.r = texture2D(inputImageTexture, _uv(textureCoordinate, center, zz, zMin) + offsetR * coeff).r; \n\tfout.g = texture2D(inputImageTexture, _uv(textureCoordinate, center, zz, zMin) + offsetG * coeff).g; \n\tfout.b = texture2D(inputImageTexture, _uv(textureCoordinate, center, zz, zMin) + offsetB * coeff).b; \n\tgl_FragColor = vec4(fout.rgb, 1.0); \n}\n");
    }

    @Override // com.tencent.liteav.basic.p363e.C12431g
    /* renamed from: a */
    public void mo28335a(int i, int i2) {
        super.mo28335a(i, i2);
    }

    @Override // com.tencent.liteav.basic.p363e.C12431g
    /* renamed from: a */
    public boolean mo28323a() {
        if (!super.mo28323a()) {
            return false;
        }
        this.f44469s = GLES20.glGetUniformLocation(this.f42600a, "zMin");
        this.f44470t = GLES20.glGetUniformLocation(this.f42600a, "zMax");
        this.f44471u = GLES20.glGetUniformLocation(this.f42600a, "t");
        this.f44472v = GLES20.glGetUniformLocation(this.f42600a, "st");
        this.f44473w = GLES20.glGetUniformLocation(this.f42600a, C6639b.f21501J);
        this.f44474x = GLES20.glGetUniformLocation(this.f42600a, "offsetR");
        this.f44475y = GLES20.glGetUniformLocation(this.f42600a, "offsetG");
        this.f44476z = GLES20.glGetUniformLocation(this.f42600a, "offsetB");
        return true;
    }

    /* renamed from: a */
    public void m28362a(C12802n.C12808d dVar) {
        this.f44468r = dVar;
        m28361a(this.f44468r.f44589f, this.f44468r.f44590g, this.f44468r.f44591h);
        m28359b(this.f44468r.f44586c);
        m28363a(this.f44468r.f44584a, this.f44468r.f44585b);
        m28364a(this.f44468r.f44588e);
        m28360b(this.f44468r.f44587d);
    }

    /* renamed from: a */
    private void m28361a(float[] fArr, float[] fArr2, float[] fArr3) {
        m30032a(this.f44474x, fArr);
        m30032a(this.f44475y, fArr2);
        m30032a(this.f44476z, fArr3);
    }

    /* renamed from: b */
    private void m28359b(float[] fArr) {
        m30032a(this.f44473w, fArr);
    }

    /* renamed from: a */
    private void m28363a(float f, float f2) {
        m30037a(this.f44469s, f);
        m30037a(this.f44470t, f2);
    }

    /* renamed from: a */
    private void m28364a(float f) {
        m30037a(this.f44471u, f);
    }

    /* renamed from: b */
    private void m28360b(float f) {
        m30037a(this.f44472v, f);
    }
}
