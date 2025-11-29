package com.tencent.liteav.beauty.p369b.p370a;

import android.opengl.GLES20;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.basic.p363e.C12431g;
import com.tencent.liteav.beauty.NativeLoad;

/* renamed from: com.tencent.liteav.beauty.b.a.d */
/* loaded from: classes5.dex */
public class C12491d extends C12431g {

    /* renamed from: r */
    private int f42922r = -1;

    /* renamed from: s */
    private int f42923s = -1;

    /* renamed from: t */
    private float f42924t = 4.0f;

    /* renamed from: u */
    private String f42925u = "SmoothHorizontal";

    /* JADX INFO: Access modifiers changed from: package-private */
    public C12491d() {
        super("attribute vec4 position;\nattribute vec4 inputTextureCoordinate;\n \nvarying vec2 textureCoordinate;\n \nvoid main()\n{\n    gl_Position = position;\n    textureCoordinate = inputTextureCoordinate.xy;\n}", "varying lowp vec2 textureCoordinate;\n \nuniform sampler2D inputImageTexture;\n \nvoid main()\n{\n     gl_FragColor = texture2D(inputImageTexture, textureCoordinate);\n}");
    }

    @Override // com.tencent.liteav.basic.p363e.C12431g
    /* renamed from: c */
    public boolean mo29655c() {
        NativeLoad.getInstance();
        this.f42600a = NativeLoad.nativeLoadGLProgram(13);
        if (this.f42600a == 0 || !mo28323a()) {
            this.f42606g = false;
        } else {
            this.f42606g = true;
        }
        mo29645d();
        return this.f42606g;
    }

    @Override // com.tencent.liteav.basic.p363e.C12431g
    /* renamed from: a */
    public boolean mo28323a() {
        super.mo28323a();
        m29754r();
        return true;
    }

    /* renamed from: r */
    public void m29754r() {
        this.f42922r = GLES20.glGetUniformLocation(m30013q(), "texelWidthOffset");
        this.f42923s = GLES20.glGetUniformLocation(m30013q(), "texelHeightOffset");
    }

    @Override // com.tencent.liteav.basic.p363e.C12431g
    /* renamed from: a */
    public void mo28335a(int i, int i2) {
        super.mo28335a(i, i2);
        if (i > i2) {
            if (i2 < 540) {
                this.f42924t = 2.0f;
            } else {
                this.f42924t = 4.0f;
            }
        } else if (i < 540) {
            this.f42924t = 2.0f;
        } else {
            this.f42924t = 4.0f;
        }
        String str = this.f42925u;
        TXCLog.m29915i(str, "m_textureRation " + this.f42924t);
        m30037a(this.f42922r, this.f42924t / ((float) i));
        m30037a(this.f42923s, this.f42924t / ((float) i2));
    }
}
