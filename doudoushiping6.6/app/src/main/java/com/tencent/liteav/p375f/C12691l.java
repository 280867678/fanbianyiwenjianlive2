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

/* renamed from: com.tencent.liteav.f.l */
/* loaded from: classes5.dex */
public class C12691l {

    /* renamed from: m */
    private boolean f44000m;

    /* renamed from: r */
    private int f44005r;

    /* renamed from: u */
    private int f44008u;

    /* renamed from: v */
    private int f44009v;

    /* renamed from: w */
    private int f44010w;

    /* renamed from: x */
    private int f44011x;

    /* renamed from: a */
    private int f43988a = 0;

    /* renamed from: b */
    private int f43989b = 0;

    /* renamed from: c */
    private int f43990c = 0;

    /* renamed from: d */
    private int f43991d = 0;

    /* renamed from: e */
    private int f43992e = 2;

    /* renamed from: f */
    private int f43993f = 0;

    /* renamed from: g */
    private boolean f43994g = false;

    /* renamed from: h */
    private float[] f43995h = new float[16];

    /* renamed from: i */
    private float[] f43996i = new float[16];

    /* renamed from: j */
    private float f43997j = 1.0f;

    /* renamed from: k */
    private float f43998k = 1.0f;

    /* renamed from: l */
    private boolean f43999l = false;

    /* renamed from: n */
    private final float[] f44001n = {-1.0f, -1.0f, 0.0f, 0.0f, 0.0f, 1.0f, -1.0f, 0.0f, 1.0f, 0.0f, -1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 1.0f, 1.0f};

    /* renamed from: p */
    private float[] f44003p = new float[16];

    /* renamed from: q */
    private float[] f44004q = new float[16];

    /* renamed from: s */
    private int f44006s = -12345;

    /* renamed from: t */
    private int f44007t = -12345;

    /* renamed from: o */
    private FloatBuffer f44002o = ByteBuffer.allocateDirect(this.f44001n.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();

    /* renamed from: a */
    public void m28783a(int i, int i2) {
        if (i != this.f43988a || i2 != this.f43989b) {
            TXCLog.m29917d("VideoScaleFilter", "Output resolution change: " + this.f43988a + "*" + this.f43989b + " -> " + i + "*" + i2);
            this.f43988a = i;
            this.f43989b = i2;
            if (i > i2) {
                Matrix.orthoM(this.f43995h, 0, -1.0f, 1.0f, -1.0f, 1.0f, -1.0f, 1.0f);
                this.f43997j = 1.0f;
                this.f43998k = 1.0f;
            } else {
                Matrix.orthoM(this.f43995h, 0, -1.0f, 1.0f, -1.0f, 1.0f, -1.0f, 1.0f);
                this.f43997j = 1.0f;
                this.f43998k = 1.0f;
            }
            this.f43999l = true;
        }
    }

    /* renamed from: b */
    public void m28776b(int i, int i2) {
        if (i != this.f43990c || i2 != this.f43991d) {
            TXCLog.m29917d("VideoScaleFilter", "Input resolution change: " + this.f43990c + "*" + this.f43991d + " -> " + i + "*" + i2);
            this.f43990c = i;
            this.f43991d = i2;
        }
    }

    /* renamed from: a */
    public void m28784a(int i) {
        this.f43992e = i;
    }

    /* renamed from: b */
    public void m28777b(int i) {
        this.f43993f = i;
    }

    /* renamed from: a */
    private void m28779a(float[] fArr) {
        if (this.f43989b != 0 && this.f43988a != 0) {
            int i = this.f43990c;
            int i2 = this.f43991d;
            int i3 = this.f43993f;
            if (i3 == 270 || i3 == 90) {
                i = this.f43991d;
                i2 = this.f43990c;
            }
            float f = i;
            float f2 = (this.f43988a * 1.0f) / f;
            int i4 = this.f43989b;
            float f3 = i2;
            f2 = (i4 * 1.0f) / f3;
            if (this.f43992e != 1 ? f2 * f3 > i4 : f2 * f3 <= i4) {
            }
            Matrix.setIdentityM(this.f43996i, 0);
            if (this.f43994g) {
                if (this.f43993f % 180 == 0) {
                    Matrix.scaleM(this.f43996i, 0, -1.0f, 1.0f, 1.0f);
                } else {
                    Matrix.scaleM(this.f43996i, 0, 1.0f, -1.0f, 1.0f);
                }
            }
            Matrix.scaleM(this.f43996i, 0, ((f * f2) / this.f43988a) * 1.0f, ((f3 * f2) / this.f43989b) * 1.0f, 1.0f);
            Matrix.rotateM(this.f43996i, 0, this.f43993f, 0.0f, 0.0f, -1.0f);
            Matrix.multiplyMM(fArr, 0, this.f43995h, 0, this.f43996i, 0);
        }
    }

    public C12691l(Boolean bool) {
        this.f44000m = true;
        this.f44000m = bool.booleanValue();
        this.f44002o.put(this.f44001n).position(0);
        Matrix.setIdentityM(this.f44004q, 0);
    }

    /* renamed from: c */
    public void m28774c(int i) {
        GLES20.glViewport(0, 0, this.f43988a, this.f43989b);
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
        GLES20.glClear(16640);
        GLES20.glUseProgram(this.f44005r);
        m28781a("glUseProgram");
        if (this.f44000m) {
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(36197, i);
        } else {
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, i);
        }
        this.f44002o.position(0);
        GLES20.glVertexAttribPointer(this.f44010w, 3, 5126, false, 20, (Buffer) this.f44002o);
        m28781a("glVertexAttribPointer maPosition");
        GLES20.glEnableVertexAttribArray(this.f44010w);
        m28781a("glEnableVertexAttribArray maPositionHandle");
        this.f44002o.position(3);
        GLES20.glVertexAttribPointer(this.f44011x, 2, 5126, false, 20, (Buffer) this.f44002o);
        m28781a("glVertexAttribPointer maTextureHandle");
        GLES20.glEnableVertexAttribArray(this.f44011x);
        m28781a("glEnableVertexAttribArray maTextureHandle");
        Matrix.setIdentityM(this.f44003p, 0);
        m28779a(this.f44003p);
        GLES20.glUniformMatrix4fv(this.f44008u, 1, false, this.f44003p, 0);
        GLES20.glUniformMatrix4fv(this.f44009v, 1, false, this.f44004q, 0);
        m28781a("glDrawArrays");
        GLES20.glDrawArrays(5, 0, 4);
        m28781a("glDrawArrays");
        if (this.f44000m) {
            GLES20.glBindTexture(36197, 0);
        } else {
            GLES20.glBindTexture(3553, 0);
        }
    }

    /* renamed from: d */
    public int m28772d(int i) {
        m28775c();
        int i2 = this.f44007t;
        if (i2 == -12345) {
            TXCLog.m29917d("VideoScaleFilter", "invalid frame buffer id");
            return i;
        }
        GLES20.glBindFramebuffer(36160, i2);
        m28774c(i);
        GLES20.glBindFramebuffer(36160, 0);
        return this.f44006s;
    }

    /* renamed from: a */
    public void m28785a() {
        if (this.f44000m) {
            this.f44005r = m28780a("uniform mat4 uMVPMatrix;\nuniform mat4 uSTMatrix;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvoid main() {\n  gl_Position = uMVPMatrix * aPosition;\n  vTextureCoord = (uSTMatrix * aTextureCoord).xy;\n}\n", "#extension GL_OES_EGL_image_external : require\nprecision mediump float;\nvarying vec2 vTextureCoord;\nuniform samplerExternalOES sTexture;\nvoid main() {\n  gl_FragColor = texture2D(sTexture, vTextureCoord);\n}\n");
        } else {
            this.f44005r = m28780a("uniform mat4 uMVPMatrix;\nuniform mat4 uSTMatrix;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvoid main() {\n  gl_Position = uMVPMatrix * aPosition;\n  vTextureCoord = (uSTMatrix * aTextureCoord).xy;\n}\n", "varying highp vec2 vTextureCoord;\n \nuniform sampler2D sTexture;\n \nvoid main()\n{\n     gl_FragColor = texture2D(sTexture, vTextureCoord);\n}");
        }
        int i = this.f44005r;
        if (i != 0) {
            this.f44010w = GLES20.glGetAttribLocation(i, "aPosition");
            m28781a("glGetAttribLocation aPosition");
            if (this.f44010w != -1) {
                this.f44011x = GLES20.glGetAttribLocation(this.f44005r, "aTextureCoord");
                m28781a("glGetAttribLocation aTextureCoord");
                if (this.f44011x != -1) {
                    this.f44008u = GLES20.glGetUniformLocation(this.f44005r, "uMVPMatrix");
                    m28781a("glGetUniformLocation uMVPMatrix");
                    if (this.f44008u != -1) {
                        this.f44009v = GLES20.glGetUniformLocation(this.f44005r, "uSTMatrix");
                        m28781a("glGetUniformLocation uSTMatrix");
                        if (this.f44009v == -1) {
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
    private void m28775c() {
        if (this.f43999l) {
            TXCLog.m29917d("VideoScaleFilter", "reloadFrameBuffer. size = " + this.f43988a + "*" + this.f43989b);
            m28773d();
            int[] iArr = new int[1];
            int[] iArr2 = new int[1];
            GLES20.glGenTextures(1, iArr, 0);
            GLES20.glGenFramebuffers(1, iArr2, 0);
            this.f44006s = iArr[0];
            this.f44007t = iArr2[0];
            TXCLog.m29917d("VideoScaleFilter", "frameBuffer id = " + this.f44007t + ", texture id = " + this.f44006s);
            GLES20.glBindTexture(3553, this.f44006s);
            m28781a("glBindTexture mFrameBufferTextureID");
            GLES20.glTexImage2D(3553, 0, 6408, this.f43988a, this.f43989b, 0, 6408, 5121, null);
            GLES20.glTexParameterf(3553, 10241, 9729.0f);
            GLES20.glTexParameterf(3553, 10240, 9729.0f);
            GLES20.glTexParameteri(3553, 10242, 33071);
            GLES20.glTexParameteri(3553, 10243, 33071);
            m28781a("glTexParameter");
            GLES20.glBindFramebuffer(36160, this.f44007t);
            GLES20.glFramebufferTexture2D(36160, 36064, 3553, this.f44006s, 0);
            GLES20.glBindTexture(3553, 0);
            GLES20.glBindFramebuffer(36160, 0);
            this.f43999l = false;
        }
    }

    /* renamed from: b */
    public void m28778b() {
        GLES20.glDeleteProgram(this.f44005r);
        m28773d();
    }

    /* renamed from: d */
    private void m28773d() {
        int i = this.f44007t;
        if (i != -12345) {
            GLES20.glDeleteFramebuffers(1, new int[]{i}, 0);
            this.f44007t = -12345;
        }
        int i2 = this.f44006s;
        if (i2 != -12345) {
            GLES20.glDeleteTextures(1, new int[]{i2}, 0);
            this.f44006s = -12345;
        }
    }

    /* renamed from: a */
    private int m28782a(int i, String str) {
        int glCreateShader = GLES20.glCreateShader(i);
        m28781a("glCreateShader type=" + i);
        GLES20.glShaderSource(glCreateShader, str);
        GLES20.glCompileShader(glCreateShader);
        int[] iArr = new int[1];
        GLES20.glGetShaderiv(glCreateShader, 35713, iArr, 0);
        if (iArr[0] != 0) {
            return glCreateShader;
        }
        TXCLog.m29916e("VideoScaleFilter", "Could not compile shader " + i + C16737c.f52579I);
        StringBuilder sb = new StringBuilder();
        sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        sb.append(GLES20.glGetShaderInfoLog(glCreateShader));
        TXCLog.m29916e("VideoScaleFilter", sb.toString());
        GLES20.glDeleteShader(glCreateShader);
        return 0;
    }

    /* renamed from: a */
    private int m28780a(String str, String str2) {
        int a;
        int a2 = m28782a(35633, str);
        if (a2 == 0 || (a = m28782a(35632, str2)) == 0) {
            return 0;
        }
        int glCreateProgram = GLES20.glCreateProgram();
        m28781a("glCreateProgram");
        if (glCreateProgram == 0) {
            TXCLog.m29916e("VideoScaleFilter", "Could not create program");
        }
        GLES20.glAttachShader(glCreateProgram, a2);
        m28781a("glAttachShader");
        GLES20.glAttachShader(glCreateProgram, a);
        m28781a("glAttachShader");
        GLES20.glLinkProgram(glCreateProgram);
        int[] iArr = new int[1];
        GLES20.glGetProgramiv(glCreateProgram, 35714, iArr, 0);
        if (iArr[0] == 1) {
            return glCreateProgram;
        }
        TXCLog.m29916e("VideoScaleFilter", "Could not link program: ");
        TXCLog.m29916e("VideoScaleFilter", GLES20.glGetProgramInfoLog(glCreateProgram));
        GLES20.glDeleteProgram(glCreateProgram);
        return 0;
    }

    /* renamed from: a */
    private void m28781a(String str) {
        int glGetError = GLES20.glGetError();
        if (glGetError != 0) {
            TXCLog.m29916e("VideoScaleFilter", str + ": glError " + glGetError);
            throw new RuntimeException(str + ": glError " + glGetError);
        }
    }
}
