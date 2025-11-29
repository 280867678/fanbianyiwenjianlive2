package com.tencent.liteav.beauty.p369b;

import android.opengl.GLES20;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.basic.p363e.C12431g;
import com.tencent.liteav.beauty.NativeLoad;

/* renamed from: com.tencent.liteav.beauty.b.v */
/* loaded from: classes5.dex */
public class C12535v extends C12431g {

    /* renamed from: C */
    private static float[] f43130C = {0.1826f, 0.6142f, 0.062f, -0.1006f, -0.3386f, 0.4392f, 0.4392f, -0.3989f, -0.0403f};

    /* renamed from: D */
    private static float[] f43131D = {0.256816f, 0.504154f, 0.0979137f, -0.148246f, -0.29102f, 0.439266f, 0.439271f, -0.367833f, -0.071438f};

    /* renamed from: E */
    private static float[] f43132E = {0.0625f, 0.5f, 0.5f};

    /* renamed from: B */
    private int f43134B;

    /* renamed from: r */
    private int f43135r = -1;

    /* renamed from: s */
    private int f43136s = -1;

    /* renamed from: t */
    private int f43137t = -1;

    /* renamed from: u */
    private int f43138u = -1;

    /* renamed from: v */
    private int f43139v = -1;

    /* renamed from: w */
    private int f43140w = -1;

    /* renamed from: x */
    private int f43141x = -1;

    /* renamed from: y */
    private int f43142y = -1;

    /* renamed from: z */
    private int f43143z = -1;

    /* renamed from: A */
    private String f43133A = "RGBA2I420Filter";

    public C12535v(int i) {
        super("attribute vec4 position;\nattribute vec4 inputTextureCoordinate;\n \nvarying vec2 textureCoordinate;\n \nvoid main()\n{\n    gl_Position = position;\n    textureCoordinate = inputTextureCoordinate.xy;\n}", "varying lowp vec2 textureCoordinate;\n \nuniform sampler2D inputImageTexture;\n \nvoid main()\n{\n     gl_FragColor = texture2D(inputImageTexture, textureCoordinate);\n}");
        this.f43134B = 1;
        this.f43134B = i;
    }

    @Override // com.tencent.liteav.basic.p363e.C12431g
    /* renamed from: c */
    public boolean mo29655c() {
        int i = this.f43134B;
        if (1 == i) {
            NativeLoad.getInstance();
            this.f42600a = NativeLoad.nativeLoadGLProgram(8);
            TXCLog.m29915i(this.f43133A, "RGB-->I420 init!");
        } else if (3 == i) {
            TXCLog.m29915i(this.f43133A, "RGB-->NV21 init!");
            NativeLoad.getInstance();
            this.f42600a = NativeLoad.nativeLoadGLProgram(11);
        } else if (2 == i) {
            TXCLog.m29915i(this.f43133A, "RGBA Format init!");
            return super.mo29655c();
        } else {
            String str = this.f43133A;
            TXCLog.m29915i(str, "don't support format " + this.f43134B + " use default I420");
            NativeLoad.getInstance();
            this.f42600a = NativeLoad.nativeLoadGLProgram(8);
        }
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
        this.f43135r = GLES20.glGetUniformLocation(this.f42600a, "width");
        this.f43136s = GLES20.glGetUniformLocation(this.f42600a, "height");
        return true;
    }

    @Override // com.tencent.liteav.basic.p363e.C12431g
    /* renamed from: a */
    public void mo28335a(int i, int i2) {
        if (i <= 0 || i2 <= 0) {
            TXCLog.m29916e(this.f43133A, "width or height is error!");
            return;
        }
        super.mo28335a(i, i2);
        String str = this.f43133A;
        TXCLog.m29915i(str, "RGBA2I420Filter width " + i + " height " + i2);
        m30037a(this.f43135r, (float) i);
        m30037a(this.f43136s, (float) i2);
    }

    @Override // com.tencent.liteav.basic.p363e.C12431g
    /* renamed from: d */
    public void mo29645d() {
        super.mo29645d();
    }
}
