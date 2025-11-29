package com.tencent.liteav.beauty.p369b;

import android.graphics.Bitmap;
import android.opengl.GLES20;
import com.tencent.liteav.basic.p363e.C12431g;
import com.tencent.liteav.basic.p363e.C12441i;
import java.nio.FloatBuffer;

/* renamed from: com.tencent.liteav.beauty.b.r */
/* loaded from: classes5.dex */
public class C12529r extends C12431g {

    /* renamed from: A */
    private int f43105A;

    /* renamed from: B */
    private float[] f43106B;

    /* renamed from: C */
    private int f43107C;

    /* renamed from: D */
    private float[] f43108D;

    /* renamed from: r */
    private float f43109r;

    /* renamed from: s */
    private Bitmap f43110s;

    /* renamed from: t */
    private int f43111t;

    /* renamed from: u */
    private int f43112u;

    /* renamed from: v */
    private float f43113v;

    /* renamed from: w */
    private Bitmap f43114w;

    /* renamed from: x */
    private int f43115x;

    /* renamed from: y */
    private int f43116y;

    /* renamed from: z */
    private float f43117z;

    public C12529r(float f, Bitmap bitmap, float f2, Bitmap bitmap2, float f3) {
        this("attribute vec4 position;\nattribute vec4 inputTextureCoordinate;\n \nvarying vec2 textureCoordinate;\n \nvoid main()\n{\n    gl_Position = position;\n    textureCoordinate = inputTextureCoordinate.xy;\n}", "varying highp vec2 textureCoordinate;\n \n uniform sampler2D inputImageTexture;\n uniform sampler2D inputImageTexture2; // lookup texture 1\n uniform sampler2D inputImageTexture3; // lookup texture 2\n \n \n uniform lowp vec3 v3_params;\n uniform lowp vec2 v2_texs;\n \n \n void main()\n {\n     lowp vec4 textureColor = texture2D(inputImageTexture, textureCoordinate);\n     \n     mediump float blueColor = textureColor.b * 63.0;\n     \n     mediump vec2 quad1;\n     quad1.y = floor(floor(blueColor) / 8.0);\n     quad1.x = floor(blueColor) - (quad1.y * 8.0);\n     \n     mediump vec2 quad2;\n     quad2.y = floor(ceil(blueColor) / 8.0);\n     quad2.x = ceil(blueColor) - (quad2.y * 8.0);\n     \n     highp vec2 texPos1;\n     texPos1.x = (quad1.x * 0.125) + 0.5/512.0 + ((0.125 - 1.0/512.0) * textureColor.r);\n     texPos1.y = (quad1.y * 0.125) + 0.5/512.0 + ((0.125 - 1.0/512.0) * textureColor.g);\n     \n     highp vec2 texPos2;\n     texPos2.x = (quad2.x * 0.125) + 0.5/512.0 + ((0.125 - 1.0/512.0) * textureColor.r);\n     texPos2.y = (quad2.y * 0.125) + 0.5/512.0 + ((0.125 - 1.0/512.0) * textureColor.g);\n     \n     lowp vec4 newColor1;\n     lowp vec4 newColor2;\n     if(textureCoordinate.x <= v3_params.x) { \n       if(v2_texs.x == 1.0) { \n         newColor1 = texture2D(inputImageTexture2, texPos1);\n         newColor2 = texture2D(inputImageTexture2, texPos2);\n         lowp vec4 newColor = mix(newColor1, newColor2, fract(blueColor));\n         gl_FragColor = mix(textureColor, vec4(newColor.rgb, textureColor.w), v3_params.y);\n       } else { \n         gl_FragColor = textureColor;\n       } \n     } else {\n       if(v2_texs.y == 1.0) { \n         newColor1 = texture2D(inputImageTexture3, texPos1);\n         newColor2 = texture2D(inputImageTexture3, texPos2);\n         lowp vec4 newColor = mix(newColor1, newColor2, fract(blueColor));\n         gl_FragColor = mix(textureColor, vec4(newColor.rgb, textureColor.w), v3_params.z);\n       } else { \n         gl_FragColor = textureColor;\n       } \n     }\n }");
        this.f43106B = new float[3];
        this.f43108D = new float[2];
        this.f43109r = f;
        this.f43110s = bitmap;
        this.f43114w = bitmap2;
        this.f43113v = f2;
        this.f43117z = f3;
    }

    public C12529r(String str, String str2) {
        super(str, str2);
        this.f43112u = -1;
        this.f43116y = -1;
    }

    public C12529r() {
        this.f43112u = -1;
        this.f43116y = -1;
    }

    @Override // com.tencent.liteav.basic.p363e.C12431g
    /* renamed from: a */
    public boolean mo28323a() {
        this.f43111t = GLES20.glGetUniformLocation(m30013q(), "inputImageTexture2");
        this.f43115x = GLES20.glGetUniformLocation(m30013q(), "inputImageTexture3");
        this.f43105A = GLES20.glGetUniformLocation(m30013q(), "v3_params");
        this.f43107C = GLES20.glGetUniformLocation(m30013q(), "v2_texs");
        return super.mo28323a();
    }

    @Override // com.tencent.liteav.basic.p363e.C12431g
    /* renamed from: d */
    public void mo29645d() {
        super.mo29645d();
        m29669a(this.f43109r, this.f43110s, this.f43113v, this.f43114w, this.f43117z);
    }

    /* renamed from: a */
    public void m29669a(float f, final Bitmap bitmap, float f2, final Bitmap bitmap2, float f3) {
        m29670a(f, f2, f3);
        m30030a(new Runnable() { // from class: com.tencent.liteav.beauty.b.r.1
            @Override // java.lang.Runnable
            public void run() {
                C12529r.this.f43110s = bitmap;
                C12529r.this.f43114w = bitmap2;
                Bitmap bitmap3 = bitmap;
                if (bitmap3 != null) {
                    C12529r rVar = C12529r.this;
                    rVar.f43112u = C12441i.m30005a(bitmap3, rVar.f43112u, false);
                    C12529r.this.f43108D[0] = 1.0f;
                } else {
                    if (C12529r.this.f43112u != -1) {
                        GLES20.glDeleteTextures(1, new int[]{C12529r.this.f43112u}, 0);
                    }
                    C12529r.this.f43112u = -1;
                    C12529r.this.f43108D[0] = 0.0f;
                }
                Bitmap bitmap4 = bitmap2;
                if (bitmap4 != null) {
                    C12529r rVar2 = C12529r.this;
                    rVar2.f43116y = C12441i.m30005a(bitmap4, rVar2.f43116y, false);
                    C12529r.this.f43108D[1] = 1.0f;
                    return;
                }
                if (C12529r.this.f43116y != -1) {
                    GLES20.glDeleteTextures(1, new int[]{C12529r.this.f43116y}, 0);
                }
                C12529r.this.f43116y = -1;
                C12529r.this.f43108D[1] = 0.0f;
            }
        });
    }

    /* renamed from: a */
    public void m29671a(float f) {
        m29670a(this.f43109r, f, 0.0f);
    }

    /* renamed from: a */
    public void m29670a(float f, float f2, float f3) {
        this.f43109r = f;
        this.f43113v = f2;
        this.f43117z = f3;
        float[] fArr = this.f43106B;
        fArr[0] = this.f43109r;
        fArr[1] = this.f43113v;
        fArr[2] = this.f43117z;
    }

    @Override // com.tencent.liteav.basic.p363e.C12431g
    /* renamed from: b */
    public void mo29295b() {
        super.mo29295b();
        GLES20.glDeleteTextures(2, new int[]{this.f43112u, this.f43116y}, 0);
        this.f43112u = -1;
        this.f43116y = -1;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tencent.liteav.basic.p363e.C12431g
    /* renamed from: i */
    public void mo29659i() {
        if (this.f43112u != -1) {
            GLES20.glActiveTexture(33987);
            GLES20.glBindTexture(3553, this.f43112u);
            GLES20.glUniform1i(this.f43111t, 3);
        }
        if (this.f43116y != -1) {
            GLES20.glActiveTexture(33988);
            GLES20.glBindTexture(3553, this.f43116y);
            GLES20.glUniform1i(this.f43115x, 4);
        }
        GLES20.glUniform2fv(this.f43107C, 1, FloatBuffer.wrap(this.f43108D));
        GLES20.glUniform3fv(this.f43105A, 1, FloatBuffer.wrap(this.f43106B));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tencent.liteav.basic.p363e.C12431g
    /* renamed from: j */
    public void mo29658j() {
        if (this.f43112u != -1) {
            GLES20.glActiveTexture(33987);
            GLES20.glBindTexture(3553, 0);
            GLES20.glActiveTexture(33984);
        }
        if (this.f43116y != -1) {
            GLES20.glActiveTexture(33988);
            GLES20.glBindTexture(3553, 0);
            GLES20.glActiveTexture(33984);
        }
    }
}
