package com.tencent.liteav.beauty.p369b;

import android.graphics.Bitmap;
import android.opengl.GLES20;
import com.tencent.liteav.basic.p363e.C12431g;
import com.tencent.liteav.basic.p363e.C12441i;

/* renamed from: com.tencent.liteav.beauty.b.s */
/* loaded from: classes5.dex */
public class C12531s extends C12431g {

    /* renamed from: r */
    protected String f43121r;

    /* renamed from: s */
    protected Bitmap f43122s;

    /* renamed from: t */
    public int f43123t;

    /* renamed from: u */
    public int f43124u;

    /* renamed from: v */
    protected int f43125v;

    /* renamed from: w */
    protected float f43126w;

    public C12531s(Bitmap bitmap) {
        this("attribute vec4 position;\nattribute vec4 inputTextureCoordinate;\n \nvarying vec2 textureCoordinate;\n \nvoid main()\n{\n    gl_Position = position;\n    textureCoordinate = inputTextureCoordinate.xy;\n}", "varying highp vec2 textureCoordinate;\n \n uniform sampler2D inputImageTexture;\n uniform sampler2D inputImageTexture2; // lookup texture\n \n \n uniform lowp float intensity;\n \n void main()\n {\n     lowp vec4 textureColor = texture2D(inputImageTexture, textureCoordinate);\n     \n     mediump float blueColor = textureColor.b * 63.0;\n     \n     mediump vec2 quad1;\n     quad1.y = floor(floor(blueColor) / 8.0);\n     quad1.x = floor(blueColor) - (quad1.y * 8.0);\n     \n     mediump vec2 quad2;\n     quad2.y = floor(ceil(blueColor) / 8.0);\n     quad2.x = ceil(blueColor) - (quad2.y * 8.0);\n     \n     highp vec2 texPos1;\n     texPos1.x = (quad1.x * 0.125) + 0.5/512.0 + ((0.125 - 1.0/512.0) * textureColor.r);\n     texPos1.y = (quad1.y * 0.125) + 0.5/512.0 + ((0.125 - 1.0/512.0) * textureColor.g);\n     \n     highp vec2 texPos2;\n     texPos2.x = (quad2.x * 0.125) + 0.5/512.0 + ((0.125 - 1.0/512.0) * textureColor.r);\n     texPos2.y = (quad2.y * 0.125) + 0.5/512.0 + ((0.125 - 1.0/512.0) * textureColor.g);\n     \n     lowp vec4 newColor1 = texture2D(inputImageTexture2, texPos1);\n     lowp vec4 newColor2 = texture2D(inputImageTexture2, texPos2);\n     \n     lowp vec4 newColor = mix(newColor1, newColor2, fract(blueColor));\n     gl_FragColor = mix(textureColor, vec4(newColor.rgb, textureColor.w), intensity);\n }");
        this.f43122s = bitmap;
    }

    public C12531s(String str, String str2) {
        super(str, str2);
        this.f43121r = null;
        this.f43122s = null;
        this.f43124u = -1;
        this.f43125v = -1;
    }

    public C12531s() {
        this.f43121r = null;
        this.f43122s = null;
        this.f43124u = -1;
        this.f43125v = -1;
    }

    @Override // com.tencent.liteav.basic.p363e.C12431g
    /* renamed from: a */
    public boolean mo28323a() {
        this.f43123t = GLES20.glGetUniformLocation(m30013q(), "inputImageTexture2");
        this.f43125v = GLES20.glGetUniformLocation(m30013q(), "intensity");
        this.f43126w = 0.5f;
        return super.mo28323a();
    }

    @Override // com.tencent.liteav.basic.p363e.C12431g
    /* renamed from: d */
    public void mo29645d() {
        super.mo29645d();
        m29660a(this.f43122s);
        m29661a(this.f43126w);
    }

    /* renamed from: a */
    public void m29660a(final Bitmap bitmap) {
        m30030a(new Runnable() { // from class: com.tencent.liteav.beauty.b.s.1
            @Override // java.lang.Runnable
            public void run() {
                Bitmap bitmap2 = bitmap;
                if (bitmap2 != null) {
                    C12531s sVar = C12531s.this;
                    sVar.f43124u = C12441i.m30005a(bitmap2, sVar.f43124u, false);
                }
            }
        });
    }

    /* renamed from: a */
    public void m29661a(float f) {
        this.f43126w = f;
        m30037a(this.f43125v, this.f43126w);
    }

    @Override // com.tencent.liteav.basic.p363e.C12431g
    /* renamed from: b */
    public void mo29295b() {
        super.mo29295b();
        GLES20.glDeleteTextures(1, new int[]{this.f43124u}, 0);
        this.f43124u = -1;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tencent.liteav.basic.p363e.C12431g
    /* renamed from: j */
    public void mo29658j() {
        if (this.f43124u != -1) {
            GLES20.glActiveTexture(33987);
            GLES20.glBindTexture(3553, 0);
            GLES20.glActiveTexture(33984);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tencent.liteav.basic.p363e.C12431g
    /* renamed from: i */
    public void mo29659i() {
        if (this.f43124u != -1) {
            GLES20.glActiveTexture(33987);
            GLES20.glBindTexture(3553, this.f43124u);
            GLES20.glUniform1i(this.f43123t, 3);
        }
    }
}
