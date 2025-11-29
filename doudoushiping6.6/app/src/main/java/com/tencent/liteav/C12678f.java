package com.tencent.liteav;

import android.opengl.GLES20;
import com.tencent.liteav.basic.p363e.C12431g;
import com.tencent.liteav.p380k.C12802n;

/* renamed from: com.tencent.liteav.f */
/* loaded from: classes5.dex */
public class C12678f extends C12431g {

    /* renamed from: r */
    private int f43799r = -1;

    public C12678f() {
        super("attribute vec4 position;\nattribute vec4 inputTextureCoordinate;\n \nvarying vec2 textureCoordinate;\n \nvoid main()\n{\n    gl_Position = position;\n    textureCoordinate = inputTextureCoordinate.xy;\n}", "varying highp vec2 textureCoordinate; \nuniform sampler2D inputImageTexture; \nuniform lowp float mode; \n \nvoid main() \n{ \n    highp vec2 position = textureCoordinate; \n     \n    if (mode <= 0.5) \n    { \n        if (position.x > 0.5) \n        { \n            position.x = 1.0 - position.x; \n        } \n    } \n    else \n    { \n        if (position.x > 0.5) \n        { \n            position.x = position.x - 0.5; \n        } \n        else \n        { \n            position.x = 0.5 - position.x; \n        } \n    } \n     \n    gl_FragColor = texture2D(inputImageTexture, position); \n} \n");
    }

    @Override // com.tencent.liteav.basic.p363e.C12431g
    /* renamed from: a */
    public boolean mo28323a() {
        boolean a = super.mo28323a();
        this.f43799r = GLES20.glGetUniformLocation(this.f42600a, "mode");
        return a;
    }

    /* renamed from: a */
    public void m28938a(C12802n.C12814j jVar) {
        m30037a(this.f43799r, jVar.f44604a);
    }
}
