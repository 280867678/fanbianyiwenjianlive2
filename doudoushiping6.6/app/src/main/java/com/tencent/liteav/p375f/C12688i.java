package com.tencent.liteav.p375f;

import android.opengl.GLES20;
import android.opengl.Matrix;
import com.tencent.liteav.basic.log.TXCLog;
import com.tomatolive.library.utils.ConstantUtils;
import com.xiaomi.mipush.sdk.C16737c;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/* renamed from: com.tencent.liteav.f.i */
/* loaded from: classes5.dex */
public class C12688i {

    /* renamed from: h */
    private boolean f43941h;

    /* renamed from: n */
    private int f43947n;

    /* renamed from: q */
    private int f43950q;

    /* renamed from: r */
    private int f43951r;

    /* renamed from: s */
    private int f43952s;

    /* renamed from: t */
    private int f43953t;

    /* renamed from: a */
    private int f43934a = 0;

    /* renamed from: b */
    private int f43935b = 0;

    /* renamed from: c */
    private int f43936c = 0;

    /* renamed from: d */
    private int f43937d = 0;

    /* renamed from: e */
    private float[] f43938e = new float[16];

    /* renamed from: f */
    private float[] f43939f = new float[16];

    /* renamed from: g */
    private boolean f43940g = false;

    /* renamed from: i */
    private boolean f43942i = true;

    /* renamed from: j */
    private final float[] f43943j = {-1.0f, -1.0f, 0.0f, 0.0f, 0.0f, 1.0f, -1.0f, 0.0f, 1.0f, 0.0f, -1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 1.0f, 1.0f};

    /* renamed from: l */
    private float[] f43945l = new float[16];

    /* renamed from: m */
    private float[] f43946m = new float[16];

    /* renamed from: o */
    private int f43948o = -12345;

    /* renamed from: p */
    private int f43949p = -12345;

    /* renamed from: k */
    private FloatBuffer f43944k = ByteBuffer.allocateDirect(this.f43943j.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();

    /* renamed from: a */
    public void m28834a(int i, int i2) {
        if (i != this.f43934a || i2 != this.f43935b) {
            TXCLog.m29917d("TXScaleFilter", "Output resolution change: " + this.f43934a + "*" + this.f43935b + " -> " + i + "*" + i2);
            this.f43934a = i;
            this.f43935b = i2;
            if (i > i2) {
                Matrix.orthoM(this.f43938e, 0, -1.0f, 1.0f, -1.0f, 1.0f, -1.0f, 1.0f);
            } else {
                Matrix.orthoM(this.f43938e, 0, -1.0f, 1.0f, -1.0f, 1.0f, -1.0f, 1.0f);
            }
            this.f43940g = true;
        }
    }

    /* renamed from: b */
    public void m28827b(int i, int i2) {
        if (i != this.f43936c || i2 != this.f43937d) {
            TXCLog.m29917d("TXScaleFilter", "Input resolution change: " + this.f43936c + "*" + this.f43937d + " -> " + i + "*" + i2);
            this.f43936c = i;
            this.f43937d = i2;
        }
    }

    /* renamed from: a */
    private void m28830a(float[] fArr) {
        int i;
        int i2 = this.f43935b;
        if (i2 != 0 && (i = this.f43934a) != 0) {
            float f = this.f43936c;
            float f2 = (i * 1.0f) / f;
            float f3 = this.f43937d;
            f2 = (i2 * 1.0f) / f3;
            if (f2 * f3 <= i2) {
            }
            Matrix.setIdentityM(this.f43939f, 0);
            if (this.f43942i) {
                Matrix.scaleM(this.f43939f, 0, ((f * f2) / this.f43934a) * 1.0f, ((f3 * f2) / this.f43935b) * 1.0f, 1.0f);
            } else {
                Matrix.scaleM(this.f43939f, 0, ((f * f2) / this.f43934a) * 1.0f, ((f3 * f2) / this.f43935b) * 1.0f, 1.0f);
            }
            Matrix.multiplyMM(fArr, 0, this.f43938e, 0, this.f43939f, 0);
        }
    }

    public C12688i(Boolean bool) {
        this.f43941h = true;
        this.f43941h = bool.booleanValue();
        this.f43944k.put(this.f43943j).position(0);
        Matrix.setIdentityM(this.f43946m, 0);
    }

    /* renamed from: a */
    public void m28835a(int i) {
        GLES20.glViewport(0, 0, this.f43934a, this.f43935b);
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
        GLES20.glClear(16640);
        GLES20.glUseProgram(this.f43947n);
        m28832a("glUseProgram");
        if (this.f43941h) {
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(36197, i);
        } else {
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, i);
        }
        this.f43944k.position(0);
        GLES20.glVertexAttribPointer(this.f43952s, 3, 5126, false, 20, (Buffer) this.f43944k);
        m28832a("glVertexAttribPointer maPosition");
        GLES20.glEnableVertexAttribArray(this.f43952s);
        m28832a("glEnableVertexAttribArray maPositionHandle");
        this.f43944k.position(3);
        GLES20.glVertexAttribPointer(this.f43953t, 2, 5126, false, 20, (Buffer) this.f43944k);
        m28832a("glVertexAttribPointer maTextureHandle");
        GLES20.glEnableVertexAttribArray(this.f43953t);
        m28832a("glEnableVertexAttribArray maTextureHandle");
        Matrix.setIdentityM(this.f43945l, 0);
        m28830a(this.f43945l);
        GLES20.glUniformMatrix4fv(this.f43950q, 1, false, this.f43945l, 0);
        GLES20.glUniformMatrix4fv(this.f43951r, 1, false, this.f43946m, 0);
        m28832a("glDrawArrays");
        GLES20.glDrawArrays(5, 0, 4);
        m28832a("glDrawArrays");
        if (this.f43941h) {
            GLES20.glBindTexture(36197, 0);
        } else {
            GLES20.glBindTexture(3553, 0);
        }
    }

    /* renamed from: b */
    public int m28828b(int i) {
        m28826c();
        int i2 = this.f43949p;
        if (i2 == -12345) {
            TXCLog.m29917d("TXScaleFilter", "invalid frame buffer id");
            return i;
        }
        GLES20.glBindFramebuffer(36160, i2);
        m28835a(i);
        GLES20.glBindFramebuffer(36160, 0);
        return this.f43948o;
    }

    /* renamed from: a */
    public void m28836a() {
        if (this.f43941h) {
            this.f43947n = m28831a("uniform mat4 uMVPMatrix;\nuniform mat4 uSTMatrix;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvoid main() {\n  gl_Position = uMVPMatrix * aPosition;\n  vTextureCoord = (uSTMatrix * aTextureCoord).xy;\n}\n", "#extension GL_OES_EGL_image_external : require\nprecision mediump float;\nvarying vec2 vTextureCoord;\nuniform samplerExternalOES sTexture;\nvoid main() {\n  gl_FragColor = texture2D(sTexture, vTextureCoord);\n}\n");
        } else {
            this.f43947n = m28831a("uniform mat4 uMVPMatrix;\nuniform mat4 uSTMatrix;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvoid main() {\n  gl_Position = uMVPMatrix * aPosition;\n  vTextureCoord = (uSTMatrix * aTextureCoord).xy;\n}\n", "varying highp vec2 vTextureCoord;\n \nuniform sampler2D sTexture;\n \nvoid main()\n{\n     gl_FragColor = texture2D(sTexture, vTextureCoord);\n}");
        }
        int i = this.f43947n;
        if (i != 0) {
            this.f43952s = GLES20.glGetAttribLocation(i, "aPosition");
            m28832a("glGetAttribLocation aPosition");
            if (this.f43952s != -1) {
                this.f43953t = GLES20.glGetAttribLocation(this.f43947n, "aTextureCoord");
                m28832a("glGetAttribLocation aTextureCoord");
                if (this.f43953t != -1) {
                    this.f43950q = GLES20.glGetUniformLocation(this.f43947n, "uMVPMatrix");
                    m28832a("glGetUniformLocation uMVPMatrix");
                    if (this.f43950q != -1) {
                        this.f43951r = GLES20.glGetUniformLocation(this.f43947n, "uSTMatrix");
                        m28832a("glGetUniformLocation uSTMatrix");
                        if (this.f43951r == -1) {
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

    /* renamed from: c */
    private void m28826c() {
        if (this.f43940g) {
            TXCLog.m29917d("TXScaleFilter", "reloadFrameBuffer. size = " + this.f43934a + "*" + this.f43935b);
            m28825d();
            int[] iArr = new int[1];
            int[] iArr2 = new int[1];
            GLES20.glGenTextures(1, iArr, 0);
            GLES20.glGenFramebuffers(1, iArr2, 0);
            this.f43948o = iArr[0];
            this.f43949p = iArr2[0];
            TXCLog.m29917d("TXScaleFilter", "frameBuffer id = " + this.f43949p + ", texture id = " + this.f43948o);
            GLES20.glBindTexture(3553, this.f43948o);
            m28832a("glBindTexture mFrameBufferTextureID");
            GLES20.glTexImage2D(3553, 0, 6408, this.f43934a, this.f43935b, 0, 6408, 5121, null);
            GLES20.glTexParameterf(3553, 10241, 9729.0f);
            GLES20.glTexParameterf(3553, 10240, 9729.0f);
            GLES20.glTexParameteri(3553, 10242, 33071);
            GLES20.glTexParameteri(3553, 10243, 33071);
            m28832a("glTexParameter");
            GLES20.glBindFramebuffer(36160, this.f43949p);
            GLES20.glFramebufferTexture2D(36160, 36064, 3553, this.f43948o, 0);
            GLES20.glBindTexture(3553, 0);
            GLES20.glBindFramebuffer(36160, 0);
            this.f43940g = false;
        }
    }

    /* renamed from: b */
    public void m28829b() {
        GLES20.glDeleteProgram(this.f43947n);
        m28825d();
    }

    /* renamed from: d */
    private void m28825d() {
        int i = this.f43949p;
        if (i != -12345) {
            GLES20.glDeleteFramebuffers(1, new int[]{i}, 0);
            this.f43949p = -12345;
        }
        int i2 = this.f43948o;
        if (i2 != -12345) {
            GLES20.glDeleteTextures(1, new int[]{i2}, 0);
            this.f43948o = -12345;
        }
    }

    /* renamed from: a */
    private int m28833a(int i, String str) {
        int glCreateShader = GLES20.glCreateShader(i);
        m28832a("glCreateShader type=" + i);
        GLES20.glShaderSource(glCreateShader, str);
        GLES20.glCompileShader(glCreateShader);
        int[] iArr = new int[1];
        GLES20.glGetShaderiv(glCreateShader, 35713, iArr, 0);
        if (iArr[0] != 0) {
            return glCreateShader;
        }
        TXCLog.m29916e("TXScaleFilter", "Could not compile shader " + i + C16737c.f52579I);
        StringBuilder sb = new StringBuilder();
        sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        sb.append(GLES20.glGetShaderInfoLog(glCreateShader));
        TXCLog.m29916e("TXScaleFilter", sb.toString());
        GLES20.glDeleteShader(glCreateShader);
        return 0;
    }

    /* renamed from: a */
    private int m28831a(String str, String str2) {
        int a;
        int a2 = m28833a(35633, str);
        if (a2 == 0 || (a = m28833a(35632, str2)) == 0) {
            return 0;
        }
        int glCreateProgram = GLES20.glCreateProgram();
        m28832a("glCreateProgram");
        if (glCreateProgram == 0) {
            TXCLog.m29916e("TXScaleFilter", "Could not create program");
        }
        GLES20.glAttachShader(glCreateProgram, a2);
        m28832a("glAttachShader");
        GLES20.glAttachShader(glCreateProgram, a);
        m28832a("glAttachShader");
        GLES20.glLinkProgram(glCreateProgram);
        int[] iArr = new int[1];
        GLES20.glGetProgramiv(glCreateProgram, 35714, iArr, 0);
        if (iArr[0] == 1) {
            return glCreateProgram;
        }
        TXCLog.m29916e("TXScaleFilter", "Could not link program: ");
        TXCLog.m29916e("TXScaleFilter", GLES20.glGetProgramInfoLog(glCreateProgram));
        GLES20.glDeleteProgram(glCreateProgram);
        return 0;
    }

    /* renamed from: a */
    private void m28832a(String str) {
        int glGetError = GLES20.glGetError();
        if (glGetError != 0) {
            TXCLog.m29916e("TXScaleFilter", str + ": glError " + glGetError);
            throw new RuntimeException(str + ": glError " + glGetError);
        }
    }
}
