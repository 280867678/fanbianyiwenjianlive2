package com.tencent.liteav.beauty.p369b;

import android.opengl.GLES20;
import com.tencent.liteav.basic.log.TXCLog;

/* renamed from: com.tencent.liteav.beauty.b.h */
/* loaded from: classes5.dex */
public class C12514h extends C12495ac {

    /* renamed from: r */
    private static String f43045r = "precision mediump float; \nvarying vec2 textureCoordinate;\nvarying vec2 textureCoordinate2;\n\nuniform sampler2D inputImageTexture;\nuniform sampler2D inputImageTexture2;\nuniform float mixturePercent;\n\nvoid main()\n{\n   vec4 textureColor = texture2D(inputImageTexture, textureCoordinate);\n   vec4 textureColor2 = texture2D(inputImageTexture2, textureCoordinate2);\n   \n   gl_FragColor = mix(textureColor, textureColor2, mixturePercent);\n}\n";

    /* renamed from: s */
    private static String f43046s = "DissolveBlend";

    /* renamed from: t */
    private int f43047t = -1;

    public C12514h() {
        super(f43045r);
    }

    @Override // com.tencent.liteav.beauty.p369b.C12495ac, com.tencent.liteav.basic.p363e.C12431g
    /* renamed from: a */
    public boolean mo28323a() {
        if (!super.mo28323a()) {
            TXCLog.m29916e(f43046s, "onInit failed");
            return false;
        }
        this.f43047t = GLES20.glGetUniformLocation(this.f42600a, "mixturePercent");
        m29696a(0.5f);
        return true;
    }

    /* renamed from: a */
    public void m29696a(float f) {
        m30037a(this.f43047t, f);
    }
}
