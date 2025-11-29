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

/* compiled from: VideoScaleFilter.java */
/* loaded from: classes3.dex */
public class l {
    private boolean m;
    private int r;
    private int u;
    private int v;
    private int w;
    private int x;

    /* renamed from: a  reason: collision with root package name */
    private int f1112a = 0;

    /* renamed from: b  reason: collision with root package name */
    private int f1113b = 0;
    private int c = 0;
    private int d = 0;
    private int e = 2;
    private int f = 0;
    private boolean g = false;
    private float[] h = new float[16];
    private float[] i = new float[16];
    private float j = 1.0f;
    private float k = 1.0f;
    private boolean l = false;
    private final float[] n = {-1.0f, -1.0f, 0.0f, 0.0f, 0.0f, 1.0f, -1.0f, 0.0f, 1.0f, 0.0f, -1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 1.0f, 1.0f};
    private float[] p = new float[16];
    private float[] q = new float[16];
    private int s = -12345;
    private int t = -12345;
    private FloatBuffer o = ByteBuffer.allocateDirect(this.n.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();

    public void a(int i, int i2) {
        if (i != this.f1112a || i2 != this.f1113b) {
            TXCLog.d("VideoScaleFilter", "Output resolution change: " + this.f1112a + Marker.ANY_MARKER + this.f1113b + " -> " + i + Marker.ANY_MARKER + i2);
            this.f1112a = i;
            this.f1113b = i2;
            if (i > i2) {
                Matrix.orthoM(this.h, 0, -1.0f, 1.0f, -1.0f, 1.0f, -1.0f, 1.0f);
                this.j = 1.0f;
                this.k = 1.0f;
            } else {
                Matrix.orthoM(this.h, 0, -1.0f, 1.0f, -1.0f, 1.0f, -1.0f, 1.0f);
                this.j = 1.0f;
                this.k = 1.0f;
            }
            this.l = true;
        }
    }

    public void b(int i, int i2) {
        if (i != this.c || i2 != this.d) {
            TXCLog.d("VideoScaleFilter", "Input resolution change: " + this.c + Marker.ANY_MARKER + this.d + " -> " + i + Marker.ANY_MARKER + i2);
            this.c = i;
            this.d = i2;
        }
    }

    public void a(int i) {
        this.e = i;
    }

    public void b(int i) {
        this.f = i;
    }

    private void a(float[] fArr) {
        if (this.f1113b != 0 && this.f1112a != 0) {
            int i = this.c;
            int i2 = this.d;
            int i3 = this.f;
            if (i3 == 270 || i3 == 90) {
                i = this.d;
                i2 = this.c;
            }
            float f = i;
            float f2 = (this.f1112a * 1.0f) / f;
            int i4 = this.f1113b;
            float f3 = i2;
            f2 = (i4 * 1.0f) / f3;
            if (this.e != 1 ? f2 * f3 > i4 : f2 * f3 <= i4) {
            }
            Matrix.setIdentityM(this.i, 0);
            if (this.g) {
                if (this.f % 180 == 0) {
                    Matrix.scaleM(this.i, 0, -1.0f, 1.0f, 1.0f);
                } else {
                    Matrix.scaleM(this.i, 0, 1.0f, -1.0f, 1.0f);
                }
            }
            Matrix.scaleM(this.i, 0, ((f * f2) / this.f1112a) * 1.0f, ((f3 * f2) / this.f1113b) * 1.0f, 1.0f);
            Matrix.rotateM(this.i, 0, this.f, 0.0f, 0.0f, -1.0f);
            Matrix.multiplyMM(fArr, 0, this.h, 0, this.i, 0);
        }
    }

    public l(Boolean bool) {
        this.m = true;
        this.m = bool.booleanValue();
        this.o.put(this.n).position(0);
        Matrix.setIdentityM(this.q, 0);
    }

    public void c(int i) {
        GLES20.glViewport(0, 0, this.f1112a, this.f1113b);
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
        GLES20.glClear(16640);
        GLES20.glUseProgram(this.r);
        a("glUseProgram");
        if (this.m) {
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(36197, i);
        } else {
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, i);
        }
        this.o.position(0);
        GLES20.glVertexAttribPointer(this.w, 3, 5126, false, 20, (Buffer) this.o);
        a("glVertexAttribPointer maPosition");
        GLES20.glEnableVertexAttribArray(this.w);
        a("glEnableVertexAttribArray maPositionHandle");
        this.o.position(3);
        GLES20.glVertexAttribPointer(this.x, 2, 5126, false, 20, (Buffer) this.o);
        a("glVertexAttribPointer maTextureHandle");
        GLES20.glEnableVertexAttribArray(this.x);
        a("glEnableVertexAttribArray maTextureHandle");
        Matrix.setIdentityM(this.p, 0);
        a(this.p);
        GLES20.glUniformMatrix4fv(this.u, 1, false, this.p, 0);
        GLES20.glUniformMatrix4fv(this.v, 1, false, this.q, 0);
        a("glDrawArrays");
        GLES20.glDrawArrays(5, 0, 4);
        a("glDrawArrays");
        if (this.m) {
            GLES20.glBindTexture(36197, 0);
        } else {
            GLES20.glBindTexture(3553, 0);
        }
    }

    public int d(int i) {
        c();
        int i2 = this.t;
        if (i2 == -12345) {
            TXCLog.d("VideoScaleFilter", "invalid frame buffer id");
            return i;
        }
        GLES20.glBindFramebuffer(36160, i2);
        c(i);
        GLES20.glBindFramebuffer(36160, 0);
        return this.s;
    }

    public void a() {
        if (this.m) {
            this.r = a("uniform mat4 uMVPMatrix;\nuniform mat4 uSTMatrix;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvoid main() {\n  gl_Position = uMVPMatrix * aPosition;\n  vTextureCoord = (uSTMatrix * aTextureCoord).xy;\n}\n", "#extension GL_OES_EGL_image_external : require\nprecision mediump float;\nvarying vec2 vTextureCoord;\nuniform samplerExternalOES sTexture;\nvoid main() {\n  gl_FragColor = texture2D(sTexture, vTextureCoord);\n}\n");
        } else {
            this.r = a("uniform mat4 uMVPMatrix;\nuniform mat4 uSTMatrix;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvoid main() {\n  gl_Position = uMVPMatrix * aPosition;\n  vTextureCoord = (uSTMatrix * aTextureCoord).xy;\n}\n", "varying highp vec2 vTextureCoord;\n \nuniform sampler2D sTexture;\n \nvoid main()\n{\n     gl_FragColor = texture2D(sTexture, vTextureCoord);\n}");
        }
        int i = this.r;
        if (i != 0) {
            this.w = GLES20.glGetAttribLocation(i, "aPosition");
            a("glGetAttribLocation aPosition");
            if (this.w != -1) {
                this.x = GLES20.glGetAttribLocation(this.r, "aTextureCoord");
                a("glGetAttribLocation aTextureCoord");
                if (this.x != -1) {
                    this.u = GLES20.glGetUniformLocation(this.r, "uMVPMatrix");
                    a("glGetUniformLocation uMVPMatrix");
                    if (this.u != -1) {
                        this.v = GLES20.glGetUniformLocation(this.r, "uSTMatrix");
                        a("glGetUniformLocation uSTMatrix");
                        if (this.v == -1) {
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
        if (this.l) {
            TXCLog.d("VideoScaleFilter", "reloadFrameBuffer. size = " + this.f1112a + Marker.ANY_MARKER + this.f1113b);
            d();
            int[] iArr = new int[1];
            int[] iArr2 = new int[1];
            GLES20.glGenTextures(1, iArr, 0);
            GLES20.glGenFramebuffers(1, iArr2, 0);
            this.s = iArr[0];
            this.t = iArr2[0];
            TXCLog.d("VideoScaleFilter", "frameBuffer id = " + this.t + ", texture id = " + this.s);
            GLES20.glBindTexture(3553, this.s);
            a("glBindTexture mFrameBufferTextureID");
            GLES20.glTexImage2D(3553, 0, 6408, this.f1112a, this.f1113b, 0, 6408, 5121, null);
            GLES20.glTexParameterf(3553, 10241, 9729.0f);
            GLES20.glTexParameterf(3553, 10240, 9729.0f);
            GLES20.glTexParameteri(3553, 10242, 33071);
            GLES20.glTexParameteri(3553, 10243, 33071);
            a("glTexParameter");
            GLES20.glBindFramebuffer(36160, this.t);
            GLES20.glFramebufferTexture2D(36160, 36064, 3553, this.s, 0);
            GLES20.glBindTexture(3553, 0);
            GLES20.glBindFramebuffer(36160, 0);
            this.l = false;
        }
    }

    public void b() {
        GLES20.glDeleteProgram(this.r);
        d();
    }

    private void d() {
        int i = this.t;
        if (i != -12345) {
            GLES20.glDeleteFramebuffers(1, new int[]{i}, 0);
            this.t = -12345;
        }
        int i2 = this.s;
        if (i2 != -12345) {
            GLES20.glDeleteTextures(1, new int[]{i2}, 0);
            this.s = -12345;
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
        TXCLog.e("VideoScaleFilter", "Could not compile shader " + i + ":");
        StringBuilder sb = new StringBuilder();
        sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        sb.append(GLES20.glGetShaderInfoLog(glCreateShader));
        TXCLog.e("VideoScaleFilter", sb.toString());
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
            TXCLog.e("VideoScaleFilter", "Could not create program");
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
        TXCLog.e("VideoScaleFilter", "Could not link program: ");
        TXCLog.e("VideoScaleFilter", GLES20.glGetProgramInfoLog(glCreateProgram));
        GLES20.glDeleteProgram(glCreateProgram);
        return 0;
    }

    private void a(String str) {
        int glGetError = GLES20.glGetError();
        if (glGetError != 0) {
            TXCLog.e("VideoScaleFilter", str + ": glError " + glGetError);
            throw new RuntimeException(str + ": glError " + glGetError);
        }
    }
}
