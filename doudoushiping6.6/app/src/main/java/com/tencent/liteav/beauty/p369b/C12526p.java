package com.tencent.liteav.beauty.p369b;

import android.opengl.GLES20;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.basic.p363e.C12431g;
import com.tencent.liteav.basic.p363e.C12441i;
import com.tencent.liteav.beauty.NativeLoad;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;

/* renamed from: com.tencent.liteav.beauty.b.p */
/* loaded from: classes5.dex */
public class C12526p extends C12431g {

    /* renamed from: z */
    private static String f43093z = "YUV420pToRGBFilter";

    /* renamed from: t */
    private int f43096t;

    /* renamed from: r */
    private ByteBuffer f43094r = null;

    /* renamed from: s */
    private byte[] f43095s = null;

    /* renamed from: u */
    private int[] f43097u = null;

    /* renamed from: v */
    private int[] f43098v = null;

    /* renamed from: w */
    private int f43099w = 0;

    /* renamed from: x */
    private int f43100x = 0;

    /* renamed from: y */
    private int[] f43101y = null;

    public C12526p(int i) {
        super("attribute vec4 position;\nattribute vec4 inputTextureCoordinate;\n \nvarying vec2 textureCoordinate;\n \nvoid main()\n{\n    gl_Position = position;\n    textureCoordinate = inputTextureCoordinate.xy;\n}", "varying lowp vec2 textureCoordinate;\n \nuniform sampler2D inputImageTexture;\n \nvoid main()\n{\n     gl_FragColor = texture2D(inputImageTexture, textureCoordinate);\n}");
        this.f43096t = 1;
        this.f43096t = i;
        String str = f43093z;
        TXCLog.m29915i(str, "yuv Type " + i);
    }

    @Override // com.tencent.liteav.basic.p363e.C12431g
    /* renamed from: c */
    public boolean mo29655c() {
        int i = this.f43096t;
        int i2 = 7;
        if (i != 1) {
            if (i == 3) {
                i2 = 9;
            } else if (i == 2) {
                return super.mo29655c();
            } else {
                String str = f43093z;
                TXCLog.m29916e(str, "don't support yuv format " + this.f43096t);
            }
        }
        NativeLoad.getInstance();
        this.f42600a = NativeLoad.nativeLoadGLProgram(i2);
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
    public void mo28335a(int i, int i2) {
        if (this.f42605f != i2 || this.f42604e != i) {
            int i3 = this.f43096t;
            if (1 == i3) {
                this.f43097u = new int[1];
                int[] iArr = this.f43097u;
                iArr[0] = C12441i.m30007a(i, (i2 * 3) / 2, 6409, 6409, iArr);
                GLES20.glActiveTexture(33984);
                GLES20.glBindTexture(3553, this.f43097u[0]);
                GLES20.glBindTexture(3553, 0);
                GLES20.glUniform1i(this.f42602c, 0);
            } else if (3 == i3) {
                GLES20.glActiveTexture(33984);
                GLES20.glActiveTexture(33985);
                this.f43099w = GLES20.glGetUniformLocation(m30013q(), "yTexture");
                this.f43100x = GLES20.glGetUniformLocation(m30013q(), "uvTexture");
                if (this.f43097u == null) {
                    this.f43097u = new int[1];
                    int[] iArr2 = this.f43097u;
                    iArr2[0] = C12441i.m30007a(i, i2, 6409, 6409, iArr2);
                }
                if (this.f43098v == null) {
                    this.f43098v = new int[1];
                    int[] iArr3 = this.f43098v;
                    iArr3[0] = C12441i.m30007a(i / 2, i2 / 2, 6410, 6410, iArr3);
                }
                GLES20.glUniform1i(this.f43099w, 0);
                GLES20.glUniform1i(this.f43100x, 1);
            } else if (2 == i3 && this.f43101y == null) {
                this.f43101y = new int[1];
                int[] iArr4 = this.f43101y;
                iArr4[0] = C12441i.m30007a(i, i2, 6408, 6408, iArr4);
            }
            super.mo28335a(i, i2);
        }
    }

    /* renamed from: a */
    public void m29674a(byte[] bArr) {
        this.f43095s = bArr;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tencent.liteav.basic.p363e.C12431g
    /* renamed from: i */
    public void mo29659i() {
        super.mo29659i();
        int i = this.f43096t;
        if (1 == i) {
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, this.f43097u[0]);
            GLES20.glUniform1i(this.f42602c, 0);
            NativeLoad.getInstance();
            NativeLoad.nativeglTexImage2D(3553, 0, 6409, this.f42604e, (this.f42605f * 3) / 2, 0, 6409, 5121, this.f43095s, 0);
        } else if (3 == i) {
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, this.f43097u[0]);
            GLES20.glUniform1i(this.f43099w, 0);
            NativeLoad.getInstance();
            NativeLoad.nativeglTexImage2D(3553, 0, 6409, this.f42604e, this.f42605f, 0, 6409, 5121, this.f43095s, 0);
            GLES20.glActiveTexture(33985);
            GLES20.glBindTexture(3553, this.f43098v[0]);
            GLES20.glUniform1i(this.f43100x, 1);
            NativeLoad.getInstance();
            NativeLoad.nativeglTexImage2D(3553, 0, 6410, this.f42604e / 2, this.f42605f / 2, 0, 6410, 5121, this.f43095s, this.f42604e * this.f42605f);
        } else if (2 == i) {
            m29672s();
        }
    }

    /* renamed from: r */
    public int m29673r() {
        if (2 != this.f43096t) {
            return super.mo29296a(-1);
        }
        int s = m29672s();
        GLES20.glBindTexture(3553, 0);
        return s;
    }

    /* renamed from: s */
    private int m29672s() {
        GLES20.glBindTexture(3553, this.f43101y[0]);
        if (this.f43095s != null) {
            NativeLoad.getInstance();
            NativeLoad.nativeglTexImage2D(3553, 0, 6408, this.f42604e, this.f42605f, 0, 6408, 5121, this.f43095s, 0);
        }
        return this.f43101y[0];
    }

    @Override // com.tencent.liteav.basic.p363e.C12431g
    /* renamed from: a */
    public void mo28326a(int i, FloatBuffer floatBuffer, FloatBuffer floatBuffer2) {
        super.mo28326a(-1, floatBuffer, floatBuffer2);
    }

    @Override // com.tencent.liteav.basic.p363e.C12431g
    /* renamed from: b */
    public void mo29295b() {
        super.mo29295b();
        int[] iArr = this.f43097u;
        if (iArr != null && iArr[0] > 0) {
            GLES20.glDeleteTextures(1, iArr, 0);
            this.f43097u = null;
        }
        int[] iArr2 = this.f43098v;
        if (iArr2 != null && iArr2[0] > 0) {
            GLES20.glDeleteTextures(1, iArr2, 0);
            this.f43098v = null;
        }
        int[] iArr3 = this.f43101y;
        if (iArr3 != null && iArr3[0] > 0) {
            GLES20.glDeleteTextures(1, iArr3, 0);
            this.f43101y = null;
        }
    }
}
