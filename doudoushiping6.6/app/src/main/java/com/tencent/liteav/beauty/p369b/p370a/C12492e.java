package com.tencent.liteav.beauty.p369b.p370a;

import android.opengl.GLES20;
import android.os.Build;
import android.util.Log;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.beauty.NativeLoad;
import com.tencent.liteav.beauty.p369b.C12495ac;

/* renamed from: com.tencent.liteav.beauty.b.a.e */
/* loaded from: classes5.dex */
public class C12492e extends C12495ac {

    /* renamed from: r */
    private int f42927r = -1;

    /* renamed from: s */
    private int f42928s = -1;

    /* renamed from: t */
    private int f42929t = -1;

    /* renamed from: x */
    private int f42930x = -1;

    /* renamed from: y */
    private float f42931y = 2.0f;

    /* renamed from: z */
    private float f42932z = 0.5f;

    /* renamed from: A */
    private String f42926A = "SmoothVertical";

    /* JADX INFO: Access modifiers changed from: package-private */
    public C12492e() {
        super("attribute vec4 position;\nattribute vec4 inputTextureCoordinate;\n \nvarying vec2 textureCoordinate;\n \nvoid main()\n{\n    gl_Position = position;\n    textureCoordinate = inputTextureCoordinate.xy;\n}", "varying lowp vec2 textureCoordinate;\n \nuniform sampler2D inputImageTexture;\n \nvoid main()\n{\n     gl_FragColor = texture2D(inputImageTexture, textureCoordinate);\n}");
    }

    @Override // com.tencent.liteav.basic.p363e.C12431g
    /* renamed from: c */
    public boolean mo29655c() {
        if (!Build.BRAND.equals("samsung") || !Build.MODEL.equals("GT-I9500") || !Build.VERSION.RELEASE.equals("4.3")) {
            NativeLoad.getInstance();
            this.f42600a = NativeLoad.nativeLoadGLProgram(5);
        } else {
            Log.d(this.f42926A, "SAMSUNG_S4 GT-I9500 + Android 4.3; use diffrent shader!");
            NativeLoad.getInstance();
            this.f42600a = NativeLoad.nativeLoadGLProgram(15);
        }
        if (this.f42600a == 0 || !mo28323a()) {
            this.f42606g = false;
        } else {
            this.f42606g = true;
        }
        mo29645d();
        return this.f42606g;
    }

    @Override // com.tencent.liteav.beauty.p369b.C12495ac, com.tencent.liteav.basic.p363e.C12431g
    /* renamed from: a */
    public boolean mo28323a() {
        super.mo28323a();
        m29752r();
        return true;
    }

    /* renamed from: a */
    public void m29753a(float f) {
        this.f42932z = f;
        String str = this.f42926A;
        TXCLog.m29915i(str, "setBeautyLevel " + f);
        m30037a(this.f42929t, f);
    }

    /* renamed from: r */
    public void m29752r() {
        this.f42927r = GLES20.glGetUniformLocation(m30013q(), "texelWidthOffset");
        this.f42928s = GLES20.glGetUniformLocation(m30013q(), "texelHeightOffset");
        this.f42929t = GLES20.glGetUniformLocation(m30013q(), "smoothDegree");
    }

    @Override // com.tencent.liteav.basic.p363e.C12431g
    /* renamed from: a */
    public void mo28335a(int i, int i2) {
        super.mo28335a(i, i2);
        if (i > i2) {
            if (i2 < 540) {
                this.f42931y = 2.0f;
            } else {
                this.f42931y = 4.0f;
            }
        } else if (i < 540) {
            this.f42931y = 2.0f;
        } else {
            this.f42931y = 4.0f;
        }
        String str = this.f42926A;
        TXCLog.m29915i(str, "m_textureRation " + this.f42931y);
        m30037a(this.f42927r, this.f42931y / ((float) i));
        m30037a(this.f42928s, this.f42931y / ((float) i2));
    }
}
