package com.tencent.liteav.beauty.p369b;

import android.opengl.GLES20;
import com.tencent.liteav.basic.p363e.C12431g;
import com.tencent.liteav.beauty.NativeLoad;

/* renamed from: com.tencent.liteav.beauty.b.i */
/* loaded from: classes5.dex */
public class C12515i extends C12431g {

    /* renamed from: A */
    private int[] f43048A;

    /* renamed from: B */
    private float f43049B = 4.0f;

    /* renamed from: r */
    int f43050r;

    /* renamed from: s */
    int f43051s;

    /* renamed from: t */
    boolean f43052t;

    /* renamed from: u */
    private C12510d f43053u;

    /* renamed from: v */
    private C12431g f43054v;

    /* renamed from: w */
    private C12518c f43055w;

    /* renamed from: x */
    private C12516a f43056x;

    /* renamed from: y */
    private C12517b f43057y;

    /* renamed from: z */
    private int[] f43058z;

    /* renamed from: com.tencent.liteav.beauty.b.i$c */
    /* loaded from: classes5.dex */
    private static class C12518c extends C12495ac {

        /* renamed from: r */
        int f43059r;

        /* renamed from: s */
        int f43060s;

        /* renamed from: t */
        float f43061t = 1.5f;

        public C12518c() {
            super(null, null);
        }

        @Override // com.tencent.liteav.basic.p363e.C12431g
        /* renamed from: c */
        public boolean mo29655c() {
            NativeLoad.getInstance();
            this.f42600a = NativeLoad.nativeLoadGLProgram(2);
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
            if (!super.mo28323a()) {
                return false;
            }
            this.f43059r = GLES20.glGetUniformLocation(this.f42600a, "texelWidthOffset");
            this.f43060s = GLES20.glGetUniformLocation(this.f42600a, "texelHeightOffset");
            return true;
        }

        /* renamed from: a */
        void m29695a(float f) {
            this.f43061t = f;
            m30037a(this.f43059r, this.f43061t / this.f42604e);
            m30037a(this.f43060s, this.f43061t / this.f42605f);
        }

        @Override // com.tencent.liteav.basic.p363e.C12431g
        /* renamed from: a */
        public void mo28335a(int i, int i2) {
            super.mo28335a(i, i2);
            m29695a(this.f43061t);
        }
    }

    /* renamed from: com.tencent.liteav.beauty.b.i$a */
    /* loaded from: classes5.dex */
    private static class C12516a extends C12495ac {
        public C12516a(String str) {
            super(str);
        }

        @Override // com.tencent.liteav.beauty.p369b.C12495ac, com.tencent.liteav.basic.p363e.C12431g
        /* renamed from: a */
        public boolean mo28323a() {
            return super.mo28323a();
        }
    }

    /* renamed from: com.tencent.liteav.beauty.b.i$b */
    /* loaded from: classes5.dex */
    private static class C12517b extends C12494ab {
        public C12517b(String str) {
            super(str);
        }

        @Override // com.tencent.liteav.beauty.p369b.C12494ab, com.tencent.liteav.basic.p363e.C12431g
        /* renamed from: a */
        public boolean mo28323a() {
            return super.mo28323a();
        }
    }

    @Override // com.tencent.liteav.basic.p363e.C12431g
    /* renamed from: a */
    public boolean mo28323a() {
        boolean a = super.mo28323a();
        if (a) {
            this.f43053u = new C12510d();
            if (a) {
                a = this.f43053u.mo29655c();
            }
            this.f43055w = new C12518c();
            if (a) {
                a = this.f43055w.mo29655c();
            }
            this.f43056x = new C12516a("precision highp float;  \nuniform sampler2D inputImageTexture;  \nuniform sampler2D inputImageTexture2;  \nvarying vec2 textureCoordinate;  \nvarying vec2 textureCoordinate2;  \nvoid main()  \n{  \n\tgl_FragColor = texture2D(inputImageTexture2, textureCoordinate2) - texture2D(inputImageTexture, textureCoordinate) * texture2D(inputImageTexture2, textureCoordinate2);  \n}  \n");
            if (a) {
                a = this.f43056x.mo29655c();
            }
            this.f43057y = new C12517b("precision highp float;   \nuniform sampler2D inputImageTexture;   \nuniform sampler2D inputImageTexture2;  \nuniform sampler2D inputImageTexture3;   \nvarying vec2 textureCoordinate;   \nvarying vec2 textureCoordinate2;  \nvarying vec2 textureCoordinate3;    \nvoid main()   \n{   \n\tgl_FragColor = texture2D(inputImageTexture, textureCoordinate) * texture2D(inputImageTexture3, textureCoordinate3) + texture2D(inputImageTexture2, textureCoordinate2);   \n}   \n");
            if (a) {
                a = this.f43057y.mo29655c();
            }
            this.f43054v = new C12431g();
            this.f43054v.mo28355a(true);
            if (a) {
                a = this.f43054v.mo29655c();
            }
            if (a) {
                return true;
            }
        }
        mo28353e();
        return false;
    }

    @Override // com.tencent.liteav.basic.p363e.C12431g
    /* renamed from: a */
    public void mo28335a(int i, int i2) {
        if (!(this.f42605f == i2 && this.f42604e == i)) {
            super.mo28335a(i, i2);
            if (!this.f43052t) {
                if (i < i2) {
                    if (i < 540) {
                        this.f43049B = 1.0f;
                    } else {
                        this.f43049B = 4.0f;
                    }
                } else if (i2 < 540) {
                    this.f43049B = 1.0f;
                } else {
                    this.f43049B = 4.0f;
                }
            }
            float f = this.f43049B;
            this.f43050r = (int) (i / f);
            this.f43051s = (int) (i2 / f);
            this.f43054v.mo28335a(this.f43050r, this.f43051s);
            this.f43055w.mo28335a(this.f43050r, this.f43051s);
            this.f43056x.mo28335a(this.f43050r, this.f43051s);
            this.f43057y.mo28335a(i, i2);
            this.f43053u.mo28335a(this.f43050r, this.f43051s);
            int[] iArr = this.f43058z;
            if (iArr != null) {
                GLES20.glDeleteFramebuffers(iArr.length, iArr, 0);
                GLES20.glDeleteTextures(this.f43058z.length, this.f43048A, 0);
                this.f43058z = null;
                this.f43048A = null;
            }
            this.f43058z = new int[8];
            int[] iArr2 = this.f43058z;
            this.f43048A = new int[iArr2.length];
            GLES20.glGenFramebuffers(iArr2.length, iArr2, 0);
            GLES20.glGenTextures(this.f43058z.length, this.f43048A, 0);
            for (int i3 = 0; i3 < this.f43058z.length; i3++) {
                GLES20.glBindTexture(3553, this.f43048A[i3]);
                if (i3 >= 5) {
                    GLES20.glTexImage2D(3553, 0, 6408, i, i2, 0, 6408, 5121, null);
                } else {
                    GLES20.glTexImage2D(3553, 0, 6408, this.f43050r, this.f43051s, 0, 6408, 5121, null);
                }
                GLES20.glTexParameterf(3553, 10240, 9729.0f);
                GLES20.glTexParameterf(3553, 10241, 9729.0f);
                GLES20.glTexParameterf(3553, 10242, 33071.0f);
                GLES20.glTexParameterf(3553, 10243, 33071.0f);
                GLES20.glBindFramebuffer(36160, this.f43058z[i3]);
                GLES20.glFramebufferTexture2D(36160, 36064, 3553, this.f43048A[i3], 0);
                GLES20.glBindTexture(3553, 0);
                GLES20.glBindFramebuffer(36160, 0);
            }
        }
    }

    @Override // com.tencent.liteav.basic.p363e.C12431g
    /* renamed from: a */
    public int mo29296a(int i) {
        int i2;
        if (this.f43049B != 1.0f) {
            GLES20.glViewport(0, 0, this.f43050r, this.f43051s);
            i2 = this.f43054v.mo29296a(i);
        } else {
            i2 = i;
        }
        int a = this.f43053u.mo28357a(i2, this.f43058z[4], this.f43048A[4]);
        int a2 = this.f43055w.m29745a(i2, a, this.f43058z[0], this.f43048A[0]);
        int a3 = this.f43056x.m29745a(a2, a, this.f43058z[1], this.f43048A[1]);
        int a4 = this.f43053u.mo28357a(a2, this.f43058z[2], this.f43048A[2]);
        int a5 = this.f43053u.mo28357a(a3, this.f43058z[3], this.f43048A[3]);
        if (this.f43049B != 1.0f) {
            GLES20.glViewport(0, 0, this.f42604e, this.f42605f);
            a4 = this.f43054v.mo28357a(a4, this.f43058z[5], this.f43048A[5]);
            a5 = this.f43054v.mo28357a(a5, this.f43058z[6], this.f43048A[6]);
        }
        return this.f43057y.m29748a(a4, a5, i, this.f43058z[7], this.f43048A[7]);
    }

    @Override // com.tencent.liteav.basic.p363e.C12431g
    /* renamed from: b */
    public void mo29295b() {
        if (this.f42606g) {
            super.mo29295b();
            this.f43053u.mo28353e();
            this.f43055w.mo28353e();
            this.f43056x.mo28353e();
            this.f43057y.mo28353e();
            this.f43054v.mo28353e();
            int[] iArr = this.f43058z;
            if (iArr != null) {
                GLES20.glDeleteFramebuffers(iArr.length, iArr, 0);
                GLES20.glDeleteTextures(this.f43058z.length, this.f43048A, 0);
                this.f43058z = null;
            }
            this.f43048A = null;
        }
    }
}
