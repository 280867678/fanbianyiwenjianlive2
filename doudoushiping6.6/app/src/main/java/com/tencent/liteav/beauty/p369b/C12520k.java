package com.tencent.liteav.beauty.p369b;

import android.opengl.GLES20;
import com.tencent.liteav.basic.p363e.C12431g;

/* renamed from: com.tencent.liteav.beauty.b.k */
/* loaded from: classes5.dex */
public class C12520k extends C12431g {

    /* renamed from: r */
    private int f43070r;

    /* renamed from: s */
    private float f43071s;

    public C12520k() {
        this(1.2f);
    }

    public C12520k(float f) {
        super("attribute vec4 position;\nattribute vec4 inputTextureCoordinate;\n \nvarying vec2 textureCoordinate;\n \nvoid main()\n{\n    gl_Position = position;\n    textureCoordinate = inputTextureCoordinate.xy;\n}", "varying lowp vec2 textureCoordinate;\n \n uniform sampler2D inputImageTexture;\n uniform lowp float gamma;\n \n void main()\n {\n     lowp vec4 textureColor = texture2D(inputImageTexture, textureCoordinate);\n     \n     gl_FragColor = vec4(pow(textureColor.rgb, vec3(gamma)), textureColor.w);\n }");
        this.f43071s = f;
    }

    @Override // com.tencent.liteav.basic.p363e.C12431g
    /* renamed from: a */
    public boolean mo28323a() {
        boolean a = super.mo28323a();
        this.f43070r = GLES20.glGetUniformLocation(m30013q(), "gamma");
        return a;
    }

    @Override // com.tencent.liteav.basic.p363e.C12431g
    /* renamed from: d */
    public void mo29645d() {
        super.mo29645d();
        m29690a(this.f43071s);
    }

    /* renamed from: a */
    public void m29690a(float f) {
        this.f43071s = f;
        m30037a(this.f43070r, this.f43071s);
    }
}
