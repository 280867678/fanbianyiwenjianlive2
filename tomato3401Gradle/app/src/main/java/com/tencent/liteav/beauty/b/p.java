package com.tencent.liteav.beauty.b;

import android.opengl.GLES20;
import com.tencent.liteav.basic.e.g;
import com.tencent.liteav.basic.e.i;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.beauty.NativeLoad;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;

/* compiled from: TXCGPUI4202RGBAFilter.java */
/* loaded from: classes3.dex */
public class p extends g {
    private static String z = "YUV420pToRGBFilter";
    private int t;
    private ByteBuffer r = null;
    private byte[] s = null;
    private int[] u = null;
    private int[] v = null;
    private int w = 0;
    private int x = 0;
    private int[] y = null;

    public p(int i) {
        super("attribute vec4 position;\nattribute vec4 inputTextureCoordinate;\n \nvarying vec2 textureCoordinate;\n \nvoid main()\n{\n    gl_Position = position;\n    textureCoordinate = inputTextureCoordinate.xy;\n}", "varying lowp vec2 textureCoordinate;\n \nuniform sampler2D inputImageTexture;\n \nvoid main()\n{\n     gl_FragColor = texture2D(inputImageTexture, textureCoordinate);\n}");
        this.t = 1;
        this.t = i;
        String str = z;
        TXCLog.i(str, "yuv Type " + i);
    }

    @Override // com.tencent.liteav.basic.e.g
    public boolean c() {
        int i = this.t;
        int i2 = 7;
        if (i != 1) {
            if (i == 3) {
                i2 = 9;
            } else if (i == 2) {
                return super.c();
            } else {
                String str = z;
                TXCLog.e(str, "don't support yuv format " + this.t);
            }
        }
        NativeLoad.getInstance();
        this.f823a = NativeLoad.nativeLoadGLProgram(i2);
        if (this.f823a == 0 || !a()) {
            this.g = false;
        } else {
            this.g = true;
        }
        d();
        return this.g;
    }

    @Override // com.tencent.liteav.basic.e.g
    public void a(int i, int i2) {
        if (this.f != i2 || this.e != i) {
            int i3 = this.t;
            if (1 == i3) {
                this.u = new int[1];
                int[] iArr = this.u;
                iArr[0] = i.a(i, (i2 * 3) / 2, 6409, 6409, iArr);
                GLES20.glActiveTexture(33984);
                GLES20.glBindTexture(3553, this.u[0]);
                GLES20.glBindTexture(3553, 0);
                GLES20.glUniform1i(this.c, 0);
            } else if (3 == i3) {
                GLES20.glActiveTexture(33984);
                GLES20.glActiveTexture(33985);
                this.w = GLES20.glGetUniformLocation(q(), "yTexture");
                this.x = GLES20.glGetUniformLocation(q(), "uvTexture");
                if (this.u == null) {
                    this.u = new int[1];
                    int[] iArr2 = this.u;
                    iArr2[0] = i.a(i, i2, 6409, 6409, iArr2);
                }
                if (this.v == null) {
                    this.v = new int[1];
                    int[] iArr3 = this.v;
                    iArr3[0] = i.a(i / 2, i2 / 2, 6410, 6410, iArr3);
                }
                GLES20.glUniform1i(this.w, 0);
                GLES20.glUniform1i(this.x, 1);
            } else if (2 == i3 && this.y == null) {
                this.y = new int[1];
                int[] iArr4 = this.y;
                iArr4[0] = i.a(i, i2, 6408, 6408, iArr4);
            }
            super.a(i, i2);
        }
    }

    public void a(byte[] bArr) {
        this.s = bArr;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tencent.liteav.basic.e.g
    public void i() {
        super.i();
        int i = this.t;
        if (1 == i) {
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, this.u[0]);
            GLES20.glUniform1i(this.c, 0);
            NativeLoad.getInstance();
            NativeLoad.nativeglTexImage2D(3553, 0, 6409, this.e, (this.f * 3) / 2, 0, 6409, 5121, this.s, 0);
        } else if (3 == i) {
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, this.u[0]);
            GLES20.glUniform1i(this.w, 0);
            NativeLoad.getInstance();
            NativeLoad.nativeglTexImage2D(3553, 0, 6409, this.e, this.f, 0, 6409, 5121, this.s, 0);
            GLES20.glActiveTexture(33985);
            GLES20.glBindTexture(3553, this.v[0]);
            GLES20.glUniform1i(this.x, 1);
            NativeLoad.getInstance();
            int i2 = this.e;
            int i3 = this.f;
            NativeLoad.nativeglTexImage2D(3553, 0, 6410, i2 / 2, i3 / 2, 0, 6410, 5121, this.s, i2 * i3);
        } else if (2 == i) {
            s();
        }
    }

    public int r() {
        if (2 != this.t) {
            return super.a(-1);
        }
        int s = s();
        GLES20.glBindTexture(3553, 0);
        return s;
    }

    private int s() {
        GLES20.glBindTexture(3553, this.y[0]);
        if (this.s != null) {
            NativeLoad.getInstance();
            NativeLoad.nativeglTexImage2D(3553, 0, 6408, this.e, this.f, 0, 6408, 5121, this.s, 0);
        }
        return this.y[0];
    }

    @Override // com.tencent.liteav.basic.e.g
    public void a(int i, FloatBuffer floatBuffer, FloatBuffer floatBuffer2) {
        super.a(-1, floatBuffer, floatBuffer2);
    }

    @Override // com.tencent.liteav.basic.e.g
    public void b() {
        super.b();
        int[] iArr = this.u;
        if (iArr != null && iArr[0] > 0) {
            GLES20.glDeleteTextures(1, iArr, 0);
            this.u = null;
        }
        int[] iArr2 = this.v;
        if (iArr2 != null && iArr2[0] > 0) {
            GLES20.glDeleteTextures(1, iArr2, 0);
            this.v = null;
        }
        int[] iArr3 = this.y;
        if (iArr3 != null && iArr3[0] > 0) {
            GLES20.glDeleteTextures(1, iArr3, 0);
            this.y = null;
        }
    }
}
