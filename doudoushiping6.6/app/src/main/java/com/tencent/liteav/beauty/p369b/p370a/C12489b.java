package com.tencent.liteav.beauty.p369b.p370a;

import android.opengl.GLES20;
import android.util.Log;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.beauty.NativeLoad;
import com.tencent.liteav.beauty.p369b.C12495ac;

/* renamed from: com.tencent.liteav.beauty.b.a.b */
/* loaded from: classes5.dex */
public class C12489b extends C12495ac {

    /* renamed from: r */
    private int f42918r = -1;

    /* renamed from: s */
    private int f42919s = -1;

    /* renamed from: t */
    private int f42920t = -1;

    /* renamed from: x */
    private final String f42921x = "BeautyBlend";

    public C12489b() {
        super("varying lowp vec2 textureCoordinate;\n \nuniform sampler2D inputImageTexture;\n \nvoid main()\n{\n     gl_FragColor = texture2D(inputImageTexture, textureCoordinate);\n}");
    }

    @Override // com.tencent.liteav.basic.p363e.C12431g
    /* renamed from: c */
    public boolean mo29655c() {
        NativeLoad.getInstance();
        this.f42600a = NativeLoad.nativeLoadGLProgram(12);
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
        m29755r();
        return true;
    }

    /* renamed from: a */
    public void m29757a(float f) {
        TXCLog.m29915i("BeautyBlend", "setBrightLevel " + f);
        m30037a(this.f42919s, f);
    }

    /* renamed from: b */
    public void m29756b(float f) {
        Log.i("BeautyBlend", "setRuddyLevel level " + f);
        m30037a(this.f42920t, f / 2.0f);
    }

    /* renamed from: r */
    private void m29755r() {
        this.f42919s = GLES20.glGetUniformLocation(m30013q(), "whiteDegree");
        this.f42918r = GLES20.glGetUniformLocation(m30013q(), "contrast");
        this.f42920t = GLES20.glGetUniformLocation(m30013q(), "ruddyDegree");
    }
}
