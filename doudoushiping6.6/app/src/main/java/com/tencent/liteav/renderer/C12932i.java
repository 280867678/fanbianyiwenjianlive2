package com.tencent.liteav.renderer;

import android.opengl.GLES20;
import android.opengl.Matrix;
import com.tencent.liteav.basic.log.TXCLog;
import com.tomatolive.library.utils.ConstantUtils;
import com.xiaomi.mipush.sdk.C16737c;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/* renamed from: com.tencent.liteav.renderer.i */
/* loaded from: classes5.dex */
public class C12932i {

    /* renamed from: a */
    public static int f45164a = 1;

    /* renamed from: b */
    public static int f45165b = 2;

    /* renamed from: o */
    private boolean f45178o;

    /* renamed from: t */
    private int f45183t;

    /* renamed from: w */
    private int f45186w;

    /* renamed from: x */
    private int f45187x;

    /* renamed from: y */
    private int f45188y;

    /* renamed from: z */
    private int f45189z;

    /* renamed from: c */
    private int f45166c = 0;

    /* renamed from: d */
    private int f45167d = 0;

    /* renamed from: e */
    private int f45168e = 0;

    /* renamed from: f */
    private int f45169f = 0;

    /* renamed from: g */
    private int f45170g = f45165b;

    /* renamed from: h */
    private int f45171h = 0;

    /* renamed from: i */
    private boolean f45172i = false;

    /* renamed from: j */
    private float[] f45173j = new float[16];

    /* renamed from: k */
    private float[] f45174k = new float[16];

    /* renamed from: l */
    private float f45175l = 1.0f;

    /* renamed from: m */
    private float f45176m = 1.0f;

    /* renamed from: n */
    private boolean f45177n = false;

    /* renamed from: p */
    private final float[] f45179p = {-1.0f, -1.0f, 0.0f, 0.0f, 0.0f, 1.0f, -1.0f, 0.0f, 1.0f, 0.0f, -1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 1.0f, 1.0f};

    /* renamed from: r */
    private float[] f45181r = new float[16];

    /* renamed from: s */
    private float[] f45182s = new float[16];

    /* renamed from: u */
    private int f45184u = -12345;

    /* renamed from: v */
    private int f45185v = -12345;

    /* renamed from: q */
    private FloatBuffer f45180q = ByteBuffer.allocateDirect(this.f45179p.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();

    /* renamed from: a */
    public void m27858a(int i, int i2) {
        if (i != this.f45166c || i2 != this.f45167d) {
            TXCLog.m29917d("TXTweenFilter", "Output resolution change: " + this.f45166c + "*" + this.f45167d + " -> " + i + "*" + i2);
            this.f45166c = i;
            this.f45167d = i2;
            if (i > i2) {
                Matrix.orthoM(this.f45173j, 0, -1.0f, 1.0f, -1.0f, 1.0f, -1.0f, 1.0f);
                this.f45175l = 1.0f;
                this.f45176m = 1.0f;
            } else {
                Matrix.orthoM(this.f45173j, 0, -1.0f, 1.0f, -1.0f, 1.0f, -1.0f, 1.0f);
                this.f45175l = 1.0f;
                this.f45176m = 1.0f;
            }
            this.f45177n = true;
        }
    }

    /* renamed from: b */
    public void m27851b(int i, int i2) {
        if (i != this.f45168e || i2 != this.f45169f) {
            TXCLog.m29917d("TXTweenFilter", "Input resolution change: " + this.f45168e + "*" + this.f45169f + " -> " + i + "*" + i2);
            this.f45168e = i;
            this.f45169f = i2;
        }
    }

    /* renamed from: a */
    public boolean m27860a() {
        return this.f45178o;
    }

    /* renamed from: a */
    public void m27859a(int i) {
        this.f45170g = i;
    }

    /* renamed from: b */
    public void m27852b(int i) {
        this.f45171h = i;
    }

    /* renamed from: b */
    private void m27850b(float[] fArr) {
        if (this.f45167d != 0 && this.f45166c != 0) {
            int i = this.f45168e;
            int i2 = this.f45169f;
            int i3 = this.f45171h;
            if (i3 == 270 || i3 == 90) {
                i = this.f45169f;
                i2 = this.f45168e;
            }
            float f = i;
            float f2 = (this.f45166c * 1.0f) / f;
            int i4 = this.f45167d;
            float f3 = i2;
            f2 = (i4 * 1.0f) / f3;
            if (this.f45170g != f45164a ? f2 * f3 > i4 : f2 * f3 <= i4) {
            }
            Matrix.setIdentityM(this.f45174k, 0);
            if (this.f45172i) {
                if (this.f45171h % 180 == 0) {
                    Matrix.scaleM(this.f45174k, 0, -1.0f, 1.0f, 1.0f);
                } else {
                    Matrix.scaleM(this.f45174k, 0, 1.0f, -1.0f, 1.0f);
                }
            }
            Matrix.scaleM(this.f45174k, 0, ((f * f2) / this.f45166c) * 1.0f, ((f3 * f2) / this.f45167d) * 1.0f, 1.0f);
            Matrix.rotateM(this.f45174k, 0, this.f45171h, 0.0f, 0.0f, -1.0f);
            Matrix.multiplyMM(fArr, 0, this.f45173j, 0, this.f45174k, 0);
        }
    }

    public C12932i(Boolean bool) {
        this.f45178o = true;
        this.f45178o = bool.booleanValue();
        this.f45180q.put(this.f45179p).position(0);
        Matrix.setIdentityM(this.f45182s, 0);
    }

    /* renamed from: a */
    public void m27854a(float[] fArr) {
        this.f45182s = fArr;
    }

    /* renamed from: c */
    public void m27848c(int i) {
        GLES20.glViewport(0, 0, this.f45166c, this.f45167d);
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
        GLES20.glClear(16640);
        GLES20.glUseProgram(this.f45183t);
        m27856a("glUseProgram");
        if (this.f45178o) {
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(36197, i);
        } else {
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, i);
        }
        this.f45180q.position(0);
        GLES20.glVertexAttribPointer(this.f45188y, 3, 5126, false, 20, (Buffer) this.f45180q);
        m27856a("glVertexAttribPointer maPosition");
        GLES20.glEnableVertexAttribArray(this.f45188y);
        m27856a("glEnableVertexAttribArray maPositionHandle");
        this.f45180q.position(3);
        GLES20.glVertexAttribPointer(this.f45189z, 2, 5126, false, 20, (Buffer) this.f45180q);
        m27856a("glVertexAttribPointer maTextureHandle");
        GLES20.glEnableVertexAttribArray(this.f45189z);
        m27856a("glEnableVertexAttribArray maTextureHandle");
        Matrix.setIdentityM(this.f45181r, 0);
        m27850b(this.f45181r);
        GLES20.glUniformMatrix4fv(this.f45186w, 1, false, this.f45181r, 0);
        GLES20.glUniformMatrix4fv(this.f45187x, 1, false, this.f45182s, 0);
        m27856a("glDrawArrays");
        GLES20.glDrawArrays(5, 0, 4);
        m27856a("glDrawArrays");
        if (this.f45178o) {
            GLES20.glBindTexture(36197, 0);
        } else {
            GLES20.glBindTexture(3553, 0);
        }
    }

    /* renamed from: d */
    public int m27846d(int i) {
        m27847d();
        int i2 = this.f45185v;
        if (i2 == -12345) {
            TXCLog.m29917d("TXTweenFilter", "invalid frame buffer id");
            return i;
        }
        GLES20.glBindFramebuffer(36160, i2);
        m27848c(i);
        GLES20.glBindFramebuffer(36160, 0);
        return this.f45184u;
    }

    /* renamed from: b */
    public void m27853b() {
        if (this.f45178o) {
            this.f45183t = m27855a("uniform mat4 uMVPMatrix;\nuniform mat4 uSTMatrix;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvoid main() {\n  gl_Position = uMVPMatrix * aPosition;\n  vTextureCoord = (uSTMatrix * aTextureCoord).xy;\n}\n", "#extension GL_OES_EGL_image_external : require\nprecision mediump float;\nvarying vec2 vTextureCoord;\nuniform samplerExternalOES sTexture;\nvoid main() {\n  gl_FragColor = texture2D(sTexture, vTextureCoord);\n}\n");
        } else {
            this.f45183t = m27855a("uniform mat4 uMVPMatrix;\nuniform mat4 uSTMatrix;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvoid main() {\n  gl_Position = uMVPMatrix * aPosition;\n  vTextureCoord = (uSTMatrix * aTextureCoord).xy;\n}\n", "varying highp vec2 vTextureCoord;\n \nuniform sampler2D sTexture;\n \nvoid main()\n{\n     gl_FragColor = texture2D(sTexture, vTextureCoord);\n}");
        }
        int i = this.f45183t;
        if (i != 0) {
            this.f45188y = GLES20.glGetAttribLocation(i, "aPosition");
            m27856a("glGetAttribLocation aPosition");
            if (this.f45188y != -1) {
                this.f45189z = GLES20.glGetAttribLocation(this.f45183t, "aTextureCoord");
                m27856a("glGetAttribLocation aTextureCoord");
                if (this.f45189z != -1) {
                    this.f45186w = GLES20.glGetUniformLocation(this.f45183t, "uMVPMatrix");
                    m27856a("glGetUniformLocation uMVPMatrix");
                    if (this.f45186w != -1) {
                        this.f45187x = GLES20.glGetUniformLocation(this.f45183t, "uSTMatrix");
                        m27856a("glGetUniformLocation uSTMatrix");
                        if (this.f45187x == -1) {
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

    /* renamed from: d */
    private void m27847d() {
        if (this.f45177n) {
            TXCLog.m29917d("TXTweenFilter", "reloadFrameBuffer. size = " + this.f45166c + "*" + this.f45167d);
            m27845e();
            int[] iArr = new int[1];
            int[] iArr2 = new int[1];
            GLES20.glGenTextures(1, iArr, 0);
            GLES20.glGenFramebuffers(1, iArr2, 0);
            this.f45184u = iArr[0];
            this.f45185v = iArr2[0];
            TXCLog.m29917d("TXTweenFilter", "frameBuffer id = " + this.f45185v + ", texture id = " + this.f45184u);
            GLES20.glBindTexture(3553, this.f45184u);
            m27856a("glBindTexture mFrameBufferTextureID");
            GLES20.glTexImage2D(3553, 0, 6408, this.f45166c, this.f45167d, 0, 6408, 5121, null);
            GLES20.glTexParameterf(3553, 10241, 9729.0f);
            GLES20.glTexParameterf(3553, 10240, 9729.0f);
            GLES20.glTexParameteri(3553, 10242, 33071);
            GLES20.glTexParameteri(3553, 10243, 33071);
            m27856a("glTexParameter");
            GLES20.glBindFramebuffer(36160, this.f45185v);
            GLES20.glFramebufferTexture2D(36160, 36064, 3553, this.f45184u, 0);
            GLES20.glBindTexture(3553, 0);
            GLES20.glBindFramebuffer(36160, 0);
            this.f45177n = false;
        }
    }

    /* renamed from: c */
    public void m27849c() {
        GLES20.glDeleteProgram(this.f45183t);
        m27845e();
    }

    /* renamed from: e */
    private void m27845e() {
        int i = this.f45185v;
        if (i != -12345) {
            GLES20.glDeleteFramebuffers(1, new int[]{i}, 0);
            this.f45185v = -12345;
        }
        int i2 = this.f45184u;
        if (i2 != -12345) {
            GLES20.glDeleteTextures(1, new int[]{i2}, 0);
            this.f45184u = -12345;
        }
    }

    /* renamed from: a */
    private int m27857a(int i, String str) {
        int glCreateShader = GLES20.glCreateShader(i);
        m27856a("glCreateShader type=" + i);
        GLES20.glShaderSource(glCreateShader, str);
        GLES20.glCompileShader(glCreateShader);
        int[] iArr = new int[1];
        GLES20.glGetShaderiv(glCreateShader, 35713, iArr, 0);
        if (iArr[0] != 0) {
            return glCreateShader;
        }
        TXCLog.m29916e("TXTweenFilter", "Could not compile shader " + i + C16737c.f52579I);
        StringBuilder sb = new StringBuilder();
        sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        sb.append(GLES20.glGetShaderInfoLog(glCreateShader));
        TXCLog.m29916e("TXTweenFilter", sb.toString());
        GLES20.glDeleteShader(glCreateShader);
        return 0;
    }

    /* renamed from: a */
    private int m27855a(String str, String str2) {
        int a;
        int a2 = m27857a(35633, str);
        if (a2 == 0 || (a = m27857a(35632, str2)) == 0) {
            return 0;
        }
        int glCreateProgram = GLES20.glCreateProgram();
        m27856a("glCreateProgram");
        if (glCreateProgram == 0) {
            TXCLog.m29916e("TXTweenFilter", "Could not create program");
        }
        GLES20.glAttachShader(glCreateProgram, a2);
        m27856a("glAttachShader");
        GLES20.glAttachShader(glCreateProgram, a);
        m27856a("glAttachShader");
        GLES20.glLinkProgram(glCreateProgram);
        int[] iArr = new int[1];
        GLES20.glGetProgramiv(glCreateProgram, 35714, iArr, 0);
        if (iArr[0] == 1) {
            return glCreateProgram;
        }
        TXCLog.m29916e("TXTweenFilter", "Could not link program: ");
        TXCLog.m29916e("TXTweenFilter", GLES20.glGetProgramInfoLog(glCreateProgram));
        GLES20.glDeleteProgram(glCreateProgram);
        return 0;
    }

    /* renamed from: a */
    private void m27856a(String str) {
        int glGetError = GLES20.glGetError();
        if (glGetError != 0) {
            TXCLog.m29916e("TXTweenFilter", str + ": glError " + glGetError);
            throw new RuntimeException(str + ": glError " + glGetError);
        }
    }
}
