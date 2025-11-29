package com.tencent.liteav.f;

import android.opengl.GLES20;
import android.opengl.Matrix;
import com.tencent.liteav.basic.log.TXCLog;
import com.tomatolive.library.utils.ConstantUtils;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import org.slf4j.Marker;

/* compiled from: TXScaleFilter.java */
/* loaded from: classes3.dex */
public class i {
    private boolean h;
    private int n;
    private int q;
    private int r;
    private int s;
    private int t;

    /* renamed from: a  reason: collision with root package name */
    private int f1106a = 0;

    /* renamed from: b  reason: collision with root package name */
    private int f1107b = 0;
    private int c = 0;
    private int d = 0;
    private float[] e = new float[16];
    private float[] f = new float[16];
    private boolean g = false;
    private boolean i = true;
    private final float[] j = {-1.0f, -1.0f, 0.0f, 0.0f, 0.0f, 1.0f, -1.0f, 0.0f, 1.0f, 0.0f, -1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 1.0f, 1.0f};
    private float[] l = new float[16];
    private float[] m = new float[16];
    private int o = -12345;
    private int p = -12345;
    private FloatBuffer k = ByteBuffer.allocateDirect(this.j.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();

    public void a(int i, int i2) {
        if (i != this.f1106a || i2 != this.f1107b) {
            TXCLog.d("TXScaleFilter", "Output resolution change: " + this.f1106a + Marker.ANY_MARKER + this.f1107b + " -> " + i + Marker.ANY_MARKER + i2);
            this.f1106a = i;
            this.f1107b = i2;
            if (i > i2) {
                Matrix.orthoM(this.e, 0, -1.0f, 1.0f, -1.0f, 1.0f, -1.0f, 1.0f);
            } else {
                Matrix.orthoM(this.e, 0, -1.0f, 1.0f, -1.0f, 1.0f, -1.0f, 1.0f);
            }
            this.g = true;
        }
    }

    public void b(int i, int i2) {
        if (i != this.c || i2 != this.d) {
            TXCLog.d("TXScaleFilter", "Input resolution change: " + this.c + Marker.ANY_MARKER + this.d + " -> " + i + Marker.ANY_MARKER + i2);
            this.c = i;
            this.d = i2;
        }
    }

    private void a(float[] fArr) {
        int i;
        int i2 = this.f1107b;
        if (i2 != 0 && (i = this.f1106a) != 0) {
            float f = this.c;
            float f2 = (i * 1.0f) / f;
            float f3 = this.d;
            f2 = (i2 * 1.0f) / f3;
            if (f2 * f3 <= i2) {
            }
            Matrix.setIdentityM(this.f, 0);
            if (this.i) {
                Matrix.scaleM(this.f, 0, ((f * f2) / this.f1106a) * 1.0f, ((f3 * f2) / this.f1107b) * 1.0f, 1.0f);
            } else {
                Matrix.scaleM(this.f, 0, ((f * f2) / this.f1106a) * 1.0f, ((f3 * f2) / this.f1107b) * 1.0f, 1.0f);
            }
            Matrix.multiplyMM(fArr, 0, this.e, 0, this.f, 0);
        }
    }

    public i(Boolean bool) {
        this.h = true;
        this.h = bool.booleanValue();
        this.k.put(this.j).position(0);
        Matrix.setIdentityM(this.m, 0);
    }

    public void a(int i) {
        GLES20.glViewport(0, 0, this.f1106a, this.f1107b);
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
        GLES20.glClear(16640);
        GLES20.glUseProgram(this.n);
        a("glUseProgram");
        if (this.h) {
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(36197, i);
        } else {
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, i);
        }
        this.k.position(0);
        GLES20.glVertexAttribPointer(this.s, 3, 5126, false, 20, (Buffer) this.k);
        a("glVertexAttribPointer maPosition");
        GLES20.glEnableVertexAttribArray(this.s);
        a("glEnableVertexAttribArray maPositionHandle");
        this.k.position(3);
        GLES20.glVertexAttribPointer(this.t, 2, 5126, false, 20, (Buffer) this.k);
        a("glVertexAttribPointer maTextureHandle");
        GLES20.glEnableVertexAttribArray(this.t);
        a("glEnableVertexAttribArray maTextureHandle");
        Matrix.setIdentityM(this.l, 0);
        a(this.l);
        GLES20.glUniformMatrix4fv(this.q, 1, false, this.l, 0);
        GLES20.glUniformMatrix4fv(this.r, 1, false, this.m, 0);
        a("glDrawArrays");
        GLES20.glDrawArrays(5, 0, 4);
        a("glDrawArrays");
        if (this.h) {
            GLES20.glBindTexture(36197, 0);
        } else {
            GLES20.glBindTexture(3553, 0);
        }
    }

    public int b(int i) {
        c();
        int i2 = this.p;
        if (i2 == -12345) {
            TXCLog.d("TXScaleFilter", "invalid frame buffer id");
            return i;
        }
        GLES20.glBindFramebuffer(36160, i2);
        a(i);
        GLES20.glBindFramebuffer(36160, 0);
        return this.o;
    }

    public void a() {
        if (this.h) {
            this.n = a("uniform mat4 uMVPMatrix;\nuniform mat4 uSTMatrix;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvoid main() {\n  gl_Position = uMVPMatrix * aPosition;\n  vTextureCoord = (uSTMatrix * aTextureCoord).xy;\n}\n", "#extension GL_OES_EGL_image_external : require\nprecision mediump float;\nvarying vec2 vTextureCoord;\nuniform samplerExternalOES sTexture;\nvoid main() {\n  gl_FragColor = texture2D(sTexture, vTextureCoord);\n}\n");
        } else {
            this.n = a("uniform mat4 uMVPMatrix;\nuniform mat4 uSTMatrix;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvoid main() {\n  gl_Position = uMVPMatrix * aPosition;\n  vTextureCoord = (uSTMatrix * aTextureCoord).xy;\n}\n", "varying highp vec2 vTextureCoord;\n \nuniform sampler2D sTexture;\n \nvoid main()\n{\n     gl_FragColor = texture2D(sTexture, vTextureCoord);\n}");
        }
        int i = this.n;
        if (i != 0) {
            this.s = GLES20.glGetAttribLocation(i, "aPosition");
            a("glGetAttribLocation aPosition");
            if (this.s != -1) {
                this.t = GLES20.glGetAttribLocation(this.n, "aTextureCoord");
                a("glGetAttribLocation aTextureCoord");
                if (this.t != -1) {
                    this.q = GLES20.glGetUniformLocation(this.n, "uMVPMatrix");
                    a("glGetUniformLocation uMVPMatrix");
                    if (this.q != -1) {
                        this.r = GLES20.glGetUniformLocation(this.n, "uSTMatrix");
                        a("glGetUniformLocation uSTMatrix");
                        if (this.r == -1) {
                            throw new RuntimeException("Could not get attrib location for uSTMatrix");
                        }
                        return;
                    }
                    throw new RuntimeException("Could not get attrib location for uMVPMatrix");
                }
                throw new RuntimeException("Could not get attrib location for aTextureCoord");
            }
            throw new RuntimeException("Could not get attrib location for aPosition");
        }
        throw new RuntimeException("failed creating program");
    }

    private void c() {
        if (this.g) {
            TXCLog.d("TXScaleFilter", "reloadFrameBuffer. size = " + this.f1106a + Marker.ANY_MARKER + this.f1107b);
            d();
            int[] iArr = new int[1];
            int[] iArr2 = new int[1];
            GLES20.glGenTextures(1, iArr, 0);
            GLES20.glGenFramebuffers(1, iArr2, 0);
            this.o = iArr[0];
            this.p = iArr2[0];
            TXCLog.d("TXScaleFilter", "frameBuffer id = " + this.p + ", texture id = " + this.o);
            GLES20.glBindTexture(3553, this.o);
            a("glBindTexture mFrameBufferTextureID");
            GLES20.glTexImage2D(3553, 0, 6408, this.f1106a, this.f1107b, 0, 6408, 5121, null);
            GLES20.glTexParameterf(3553, 10241, 9729.0f);
            GLES20.glTexParameterf(3553, 10240, 9729.0f);
            GLES20.glTexParameteri(3553, 10242, 33071);
            GLES20.glTexParameteri(3553, 10243, 33071);
            a("glTexParameter");
            GLES20.glBindFramebuffer(36160, this.p);
            GLES20.glFramebufferTexture2D(36160, 36064, 3553, this.o, 0);
            GLES20.glBindTexture(3553, 0);
            GLES20.glBindFramebuffer(36160, 0);
            this.g = false;
        }
    }

    public void b() {
        GLES20.glDeleteProgram(this.n);
        d();
    }

    private void d() {
        int i = this.p;
        if (i != -12345) {
            GLES20.glDeleteFramebuffers(1, new int[]{i}, 0);
            this.p = -12345;
        }
        int i2 = this.o;
        if (i2 != -12345) {
            GLES20.glDeleteTextures(1, new int[]{i2}, 0);
            this.o = -12345;
        }
    }

    private int a(int i, String str) {
        int glCreateShader = GLES20.glCreateShader(i);
        a("glCreateShader type=" + i);
        GLES20.glShaderSource(glCreateShader, str);
        GLES20.glCompileShader(glCreateShader);
        int[] iArr = new int[1];
        GLES20.glGetShaderiv(glCreateShader, 35713, iArr, 0);
        if (iArr[0] != 0) {
            return glCreateShader;
        }
        TXCLog.e("TXScaleFilter", "Could not compile shader " + i + ":");
        StringBuilder sb = new StringBuilder();
        sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        sb.append(GLES20.glGetShaderInfoLog(glCreateShader));
        TXCLog.e("TXScaleFilter", sb.toString());
        GLES20.glDeleteShader(glCreateShader);
        return 0;
    }

    private int a(String str, String str2) {
        int a2;
        int a3 = a(35633, str);
        if (a3 == 0 || (a2 = a(35632, str2)) == 0) {
            return 0;
        }
        int glCreateProgram = GLES20.glCreateProgram();
        a("glCreateProgram");
        if (glCreateProgram == 0) {
            TXCLog.e("TXScaleFilter", "Could not create program");
        }
        GLES20.glAttachShader(glCreateProgram, a3);
        a("glAttachShader");
        GLES20.glAttachShader(glCreateProgram, a2);
        a("glAttachShader");
        GLES20.glLinkProgram(glCreateProgram);
        int[] iArr = new int[1];
        GLES20.glGetProgramiv(glCreateProgram, 35714, iArr, 0);
        if (iArr[0] == 1) {
            return glCreateProgram;
        }
        TXCLog.e("TXScaleFilter", "Could not link program: ");
        TXCLog.e("TXScaleFilter", GLES20.glGetProgramInfoLog(glCreateProgram));
        GLES20.glDeleteProgram(glCreateProgram);
        return 0;
    }

    private void a(String str) {
        int glGetError = GLES20.glGetError();
        if (glGetError != 0) {
            TXCLog.e("TXScaleFilter", str + ": glError " + glGetError);
            throw new RuntimeException(str + ": glError " + glGetError);
        }
    }
}
