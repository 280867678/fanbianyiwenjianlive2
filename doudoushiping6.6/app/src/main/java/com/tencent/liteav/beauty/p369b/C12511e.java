package com.tencent.liteav.beauty.p369b;

import android.graphics.PointF;
import android.opengl.GLES20;
import com.google.android.exoplayer2.text.p214f.C6639b;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.basic.p363e.C12431g;

/* renamed from: com.tencent.liteav.beauty.b.e */
/* loaded from: classes5.dex */
public class C12511e extends C12431g {

    /* renamed from: z */
    private static String f43028z = "BulgeDistortion";

    /* renamed from: r */
    private float f43029r;

    /* renamed from: s */
    private int f43030s;

    /* renamed from: t */
    private float f43031t;

    /* renamed from: u */
    private int f43032u;

    /* renamed from: v */
    private PointF f43033v;

    /* renamed from: w */
    private int f43034w;

    /* renamed from: x */
    private float f43035x;

    /* renamed from: y */
    private int f43036y;

    public C12511e() {
        this(0.5f, 0.3f, new PointF(0.5f, 0.5f));
    }

    public C12511e(float f, float f2, PointF pointF) {
        super("attribute vec4 position;\nattribute vec4 inputTextureCoordinate;\n \nvarying vec2 textureCoordinate;\n \nvoid main()\n{\n    gl_Position = position;\n    textureCoordinate = inputTextureCoordinate.xy;\n}", "varying highp vec2 textureCoordinate;\n\nuniform sampler2D inputImageTexture;\n\nuniform highp float aspectRatio;\nuniform highp vec2 center;\nuniform highp float radius;\nuniform highp float scale;\n\nvoid main()\n{\nhighp vec2 textureCoordinateToUse = vec2(textureCoordinate.x, (textureCoordinate.y * aspectRatio + 0.5 - 0.5 * aspectRatio));\nhighp float dist = distance(center, textureCoordinateToUse);\ntextureCoordinateToUse = textureCoordinate;\n\nif (dist < radius)\n{\ntextureCoordinateToUse -= center;\nhighp float percent = 1.0 - ((radius - dist) / radius) * scale;\npercent = percent * percent;\n\ntextureCoordinateToUse = textureCoordinateToUse * percent;\ntextureCoordinateToUse += center;\n}\n\ngl_FragColor = texture2D(inputImageTexture, textureCoordinateToUse );    \n}\n");
        this.f43031t = f;
        this.f43029r = f2;
        this.f43033v = pointF;
    }

    @Override // com.tencent.liteav.basic.p363e.C12431g
    /* renamed from: a */
    public boolean mo28323a() {
        if (!super.mo28323a()) {
            TXCLog.m29916e(f43028z, "TXCGPUBulgeDistortionFilter init Failed!");
            return false;
        }
        this.f43030s = GLES20.glGetUniformLocation(m30013q(), "scale");
        this.f43032u = GLES20.glGetUniformLocation(m30013q(), "radius");
        this.f43034w = GLES20.glGetUniformLocation(m30013q(), C6639b.f21501J);
        this.f43036y = GLES20.glGetUniformLocation(m30013q(), "aspectRatio");
        return true;
    }

    @Override // com.tencent.liteav.basic.p363e.C12431g
    /* renamed from: d */
    public void mo29645d() {
        super.mo29645d();
        m29703a(this.f43031t);
        m29701b(this.f43029r);
        m29702a(this.f43033v);
    }

    @Override // com.tencent.liteav.basic.p363e.C12431g
    /* renamed from: a */
    public void mo28335a(int i, int i2) {
        this.f43035x = i2 / i;
        m29700c(this.f43035x);
        super.mo28335a(i, i2);
    }

    /* renamed from: c */
    private void m29700c(float f) {
        this.f43035x = f;
        m30037a(this.f43036y, f);
    }

    /* renamed from: a */
    public void m29703a(float f) {
        this.f43031t = f;
        m30037a(this.f43032u, f);
    }

    /* renamed from: b */
    public void m29701b(float f) {
        this.f43029r = f;
        m30037a(this.f43030s, f);
    }

    /* renamed from: a */
    public void m29702a(PointF pointF) {
        this.f43033v = pointF;
        m30034a(this.f43034w, pointF);
    }
}
