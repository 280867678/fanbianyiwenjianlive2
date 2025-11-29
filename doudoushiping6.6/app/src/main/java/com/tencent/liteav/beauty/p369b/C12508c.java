package com.tencent.liteav.beauty.p369b;

import android.opengl.GLES20;
import android.util.Log;
import com.tencent.liteav.beauty.NativeLoad;

/* renamed from: com.tencent.liteav.beauty.b.c */
/* loaded from: classes5.dex */
public class C12508c extends C12505b {

    /* renamed from: r */
    private static final String f43012r = "c";

    /* renamed from: s */
    private C12515i f43014s;

    /* renamed from: t */
    private C12509a f43015t;

    /* renamed from: u */
    private C12540z f43016u = null;

    /* renamed from: v */
    private int f43017v = -1;

    /* renamed from: w */
    private int f43018w = -1;

    /* renamed from: x */
    private float f43019x = 0.0f;

    /* renamed from: y */
    private float f43020y = 0.0f;

    /* renamed from: z */
    private float f43021z = 0.0f;

    /* renamed from: A */
    private float f43013A = 0.0f;

    /* renamed from: a */
    private static float m29714a(float f, float f2, float f3) {
        return f2 + ((f3 - f2) * f);
    }

    @Override // com.tencent.liteav.basic.p363e.C12431g
    /* renamed from: a */
    public int mo29296a(int i) {
        if (this.f43019x > 0.0f || this.f43020y > 0.0f || this.f43021z > 0.0f) {
            i = this.f43015t.mo28357a(this.f43019x != 0.0f ? this.f43014s.mo29296a(i) : i, i, i);
        }
        return this.f43013A > 0.0f ? this.f43016u.mo29296a(i) : i;
    }

    @Override // com.tencent.liteav.basic.p363e.C12431g
    /* renamed from: a */
    public void mo28335a(int i, int i2) {
        if (this.f43017v != i || this.f43018w != i2) {
            String str = f43012r;
            Log.i(str, "onOutputSizeChanged mFrameWidth = " + i + "  mFrameHeight = " + i2);
            this.f43017v = i;
            this.f43018w = i2;
            mo29711c(this.f43017v, this.f43018w);
        }
    }

    @Override // com.tencent.liteav.beauty.p369b.C12505b
    /* renamed from: c */
    public boolean mo29711c(int i, int i2) {
        this.f43017v = i;
        this.f43018w = i2;
        String str = f43012r;
        Log.i(str, "init mFrameWidth = " + i + "  mFrameHeight = " + i2);
        if (this.f43014s == null) {
            this.f43014s = new C12515i();
            this.f43014s.mo28355a(true);
            if (!this.f43014s.mo29655c()) {
                Log.e(f43012r, "mNewFaceFilter init Failed");
                return false;
            }
        }
        this.f43014s.mo28335a(this.f43017v, this.f43018w);
        if (this.f43015t == null) {
            this.f43015t = new C12509a();
            this.f43015t.mo28355a(true);
            if (!this.f43015t.mo29655c()) {
                Log.e(f43012r, "mBeautyCoreFilter init Failed");
                return false;
            }
        }
        this.f43015t.mo28335a(this.f43017v, this.f43018w);
        if (this.f43016u == null) {
            this.f43016u = new C12540z();
            this.f43016u.mo28355a(true);
            if (!this.f43016u.mo29655c()) {
                Log.e(f43012r, "mSharpenessFilter init Failed");
                return false;
            }
        }
        this.f43016u.mo28335a(this.f43017v, this.f43018w);
        return true;
    }

    @Override // com.tencent.liteav.basic.p363e.C12431g
    /* renamed from: b */
    public void mo29295b() {
        C12509a aVar = this.f43015t;
        if (aVar != null) {
            aVar.mo28353e();
            this.f43015t = null;
        }
        C12515i iVar = this.f43014s;
        if (iVar != null) {
            iVar.mo28353e();
            this.f43014s = null;
        }
        C12540z zVar = this.f43016u;
        if (zVar != null) {
            zVar.mo28353e();
            this.f43016u = null;
        }
    }

    @Override // com.tencent.liteav.beauty.p369b.C12505b
    /* renamed from: c */
    public void mo29712c(int i) {
        float f = i;
        this.f43019x = f;
        C12509a aVar = this.f43015t;
        if (aVar != null) {
            aVar.m29707a(f);
        }
    }

    @Override // com.tencent.liteav.beauty.p369b.C12505b
    /* renamed from: d */
    public void mo29710d(int i) {
        float f = i;
        this.f43020y = f;
        C12509a aVar = this.f43015t;
        if (aVar != null) {
            aVar.m29706b(f);
        }
    }

    @Override // com.tencent.liteav.beauty.p369b.C12505b
    /* renamed from: e */
    public void mo29709e(int i) {
        float f = i;
        this.f43021z = f;
        C12509a aVar = this.f43015t;
        if (aVar != null) {
            aVar.m29705c(f);
        }
    }

    @Override // com.tencent.liteav.beauty.p369b.C12505b
    /* renamed from: f */
    public void mo29708f(int i) {
        this.f43013A = i / 15.0f;
        C12540z zVar = this.f43016u;
        if (zVar != null) {
            zVar.m29643a(this.f43013A);
        }
    }

    /* renamed from: com.tencent.liteav.beauty.b.c$a */
    /* loaded from: classes5.dex */
    public static class C12509a extends C12494ab {

        /* renamed from: x */
        private int f43022x = -1;

        /* renamed from: y */
        private int f43023y = -1;

        /* renamed from: z */
        private int f43024z = -1;

        public C12509a() {
            super("attribute vec4 position;\nattribute vec4 inputTextureCoordinate;\nattribute vec4 inputTextureCoordinate2;\nattribute vec4 inputTextureCoordinate3;\n \nvarying vec2 textureCoordinate;\nvarying vec2 textureCoordinate2;\nvarying vec2 textureCoordinate3;\n \nvoid main()\n{\n    gl_Position = position;\n    textureCoordinate = inputTextureCoordinate.xy;\n    textureCoordinate2 = inputTextureCoordinate2.xy;\n    textureCoordinate3 = inputTextureCoordinate3.xy;\n}", "varying lowp vec2 textureCoordinate;\n \nuniform sampler2D inputImageTexture;\n \nvoid main()\n{\n     gl_FragColor = texture2D(inputImageTexture, textureCoordinate);\n}");
        }

        @Override // com.tencent.liteav.basic.p363e.C12431g
        /* renamed from: c */
        public boolean mo29655c() {
            NativeLoad.getInstance();
            this.f42600a = NativeLoad.nativeLoadGLProgram(1);
            if (this.f42600a == 0 || !mo28323a()) {
                this.f42606g = false;
            } else {
                this.f42606g = true;
            }
            mo29645d();
            return this.f42606g;
        }

        @Override // com.tencent.liteav.beauty.p369b.C12494ab, com.tencent.liteav.basic.p363e.C12431g
        /* renamed from: a */
        public void mo28335a(int i, int i2) {
            if (this.f42605f != i2 || this.f42604e != i) {
                super.mo28335a(i, i2);
                this.f43022x = GLES20.glGetUniformLocation(m30013q(), "smoothDegree");
                this.f43023y = GLES20.glGetUniformLocation(m30013q(), "brightDegree");
                this.f43024z = GLES20.glGetUniformLocation(m30013q(), "ruddyDegree");
            }
        }

        @Override // com.tencent.liteav.beauty.p369b.C12494ab, com.tencent.liteav.basic.p363e.C12431g
        /* renamed from: a */
        public boolean mo28323a() {
            return super.mo28323a();
        }

        /* renamed from: a */
        public void m29707a(float f) {
            m30037a(this.f43022x, C12508c.m29713b(f));
        }

        /* renamed from: b */
        public void m29706b(float f) {
            m30037a(this.f43023y, f / 3.0f);
        }

        /* renamed from: c */
        public void m29705c(float f) {
            m30037a(this.f43024z, (f / 10.0f) / 2.0f);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static float m29713b(float f) {
        if (f <= 1.0f) {
            return 0.1f;
        }
        double d = f;
        if (d < 2.5d) {
            f = m29714a((f - 1.0f) / 1.5f, 1.0f, 4.1f);
        } else if (f < 4.0f) {
            f = m29714a((f - 2.5f) / 1.5f, 4.1f, 5.6f);
        } else if (d < 5.5d) {
            f = m29714a((f - 4.0f) / 1.5f, 5.6f, 6.8f);
        } else if (d <= 7.0d) {
            f = m29714a((f - 5.5f) / 1.5f, 6.8f, 7.0f);
        }
        return f / 10.0f;
    }
}
