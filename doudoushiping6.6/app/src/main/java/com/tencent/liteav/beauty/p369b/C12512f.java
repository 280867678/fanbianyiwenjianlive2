package com.tencent.liteav.beauty.p369b;

import android.opengl.GLES20;

/* renamed from: com.tencent.liteav.beauty.b.f */
/* loaded from: classes5.dex */
public class C12512f extends C12495ac {

    /* renamed from: r */
    private static String f43037r = "precision highp float;\nvarying mediump vec2 textureCoordinate;\nuniform sampler2D inputImageTexture;\n\nvarying mediump vec2 textureCoordinate2;\nuniform sampler2D inputImageTexture2;\n\nuniform mediump vec4 brushColor;\nuniform mediump vec4 fillColor;\n\nvoid main()\n{\n    // 第一个纹理 网络\n    vec4 texture1Color = texture2D(inputImageTexture, textureCoordinate);\n    // 第二个纹理 上一张纹理\n    vec4 texture2Color = texture2D(inputImageTexture2, textureCoordinate2);\n\n    if (brushColor.a == texture1Color.a || brushColor.a == texture2Color.a){\n        gl_FragColor = brushColor;\n    }else{\n        gl_FragColor = fillColor;\n    }\n}\n";

    /* renamed from: s */
    private int f43038s = -1;

    /* renamed from: t */
    private int f43039t = -1;

    public C12512f() {
        super(f43037r);
    }

    @Override // com.tencent.liteav.beauty.p369b.C12495ac, com.tencent.liteav.basic.p363e.C12431g
    /* renamed from: a */
    public boolean mo28323a() {
        boolean a = super.mo28323a();
        this.f43038s = GLES20.glGetUniformLocation(m30013q(), "brushColor");
        this.f43039t = GLES20.glGetUniformLocation(m30013q(), "fillColor");
        m29699b(new float[]{1.0f, 1.0f, 1.0f, 1.0f});
        m29698c(new float[]{0.0f, 0.0f, 0.0f, 0.0f});
        return a;
    }

    /* renamed from: b */
    public void m29699b(float[] fArr) {
        m30023c(this.f43038s, fArr);
    }

    /* renamed from: c */
    public void m29698c(float[] fArr) {
        m30023c(this.f43039t, fArr);
    }
}
