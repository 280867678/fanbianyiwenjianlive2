package com.tencent.liteav.p380k;

import android.opengl.GLES20;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.basic.p363e.C12431g;

/* renamed from: com.tencent.liteav.k.m */
/* loaded from: classes4.dex */
public class C12801m extends C12431g {

    /* renamed from: r */
    private static String f44533r = " precision mediump float;\n varying mediump vec2 textureCoordinate;\n uniform sampler2D inputImageTexture;\n uniform float scale;\n \n void main(void) {\n       float x = 0.5 + (textureCoordinate.x - 0.5) / scale; \n       float y = 0.5 + (textureCoordinate.y - 0.5) / scale; \n       if (x < 0.0 || x > 1.0 || y < 0.0 || y > 1.0) { \n           gl_FragColor = vec4(0.0, 0.0, 0.0, 0.0); \n       } else { \n           gl_FragColor = texture2D(inputImageTexture, vec2(x, y)); \n       } \n }\n";

    /* renamed from: s */
    private static String f44534s = "GuidRefilne";

    /* renamed from: t */
    private int f44535t = -1;

    public C12801m() {
        super("attribute vec4 position;\nattribute vec4 inputTextureCoordinate;\n \nvarying vec2 textureCoordinate;\n \nvoid main()\n{\n    gl_Position = position;\n    textureCoordinate = inputTextureCoordinate.xy;\n}", f44533r);
    }

    @Override // com.tencent.liteav.basic.p363e.C12431g
    /* renamed from: a */
    public boolean mo28323a() {
        if (!super.mo28323a()) {
            TXCLog.m29916e(f44534s, "onInit failed");
            return false;
        }
        this.f44535t = GLES20.glGetUniformLocation(this.f42600a, "scale");
        m28322a(1.0f);
        return true;
    }

    /* renamed from: a */
    public void m28322a(float f) {
        m30037a(this.f44535t, f);
    }
}
