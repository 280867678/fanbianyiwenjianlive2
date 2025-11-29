package com.tencent.liteav.renderer;

import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.opengl.Matrix;
import com.tencent.liteav.basic.log.TXCLog;
import com.tomatolive.library.utils.ConstantUtils;
import com.xiaomi.mipush.sdk.C16737c;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/* renamed from: com.tencent.liteav.renderer.c */
/* loaded from: classes5.dex */
public class C12921c {

    /* renamed from: c */
    private FloatBuffer f45093c;

    /* renamed from: f */
    private int f45096f;

    /* renamed from: h */
    private int f45098h;

    /* renamed from: i */
    private int f45099i;

    /* renamed from: j */
    private int f45100j;

    /* renamed from: k */
    private int f45101k;

    /* renamed from: m */
    private boolean f45103m;

    /* renamed from: a */
    private final float[] f45091a = {-1.0f, -1.0f, 0.0f, 0.0f, 0.0f, 1.0f, -1.0f, 0.0f, 1.0f, 0.0f, -1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 1.0f, 1.0f};

    /* renamed from: b */
    private final float[] f45092b = {1.0f, -1.0f, 0.0f, 1.0f, 1.0f, -1.0f, -1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 1.0f, 0.0f, -1.0f, 1.0f, 0.0f, 0.0f, 0.0f};

    /* renamed from: d */
    private float[] f45094d = new float[16];

    /* renamed from: e */
    private float[] f45095e = new float[16];

    /* renamed from: g */
    private int f45097g = -12345;

    /* renamed from: l */
    private boolean f45102l = false;

    /* renamed from: n */
    private boolean f45104n = false;

    /* renamed from: o */
    private int f45105o = -1;

    /* renamed from: p */
    private int f45106p = 0;

    /* renamed from: q */
    private int f45107q = 0;

    public C12921c(boolean z) {
        this.f45103m = true;
        this.f45103m = z;
        if (this.f45103m) {
            this.f45093c = ByteBuffer.allocateDirect(this.f45091a.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
            this.f45093c.put(this.f45091a).position(0);
        } else {
            this.f45093c = ByteBuffer.allocateDirect(this.f45092b.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
            this.f45093c.put(this.f45092b).position(0);
        }
        Matrix.setIdentityM(this.f45095e, 0);
    }

    /* renamed from: a */
    public int m27924a() {
        return this.f45097g;
    }

    /* renamed from: a */
    public void m27920a(SurfaceTexture surfaceTexture) {
        if (surfaceTexture != null) {
            m27919a("onDrawFrame start");
            surfaceTexture.getTransformMatrix(this.f45095e);
            m27916b(36197, this.f45097g);
        }
    }

    /* renamed from: a */
    public void m27923a(int i, int i2) {
        this.f45106p = i;
        this.f45107q = i2;
    }

    /* renamed from: a */
    public void m27921a(int i, boolean z, int i2) {
        if (!(this.f45104n == z && this.f45105o == i2)) {
            this.f45104n = z;
            this.f45105o = i2;
            float[] fArr = new float[20];
            for (int i3 = 0; i3 < 20; i3++) {
                fArr[i3] = this.f45092b[i3];
            }
            if (this.f45104n) {
                fArr[0] = -fArr[0];
                fArr[5] = -fArr[5];
                fArr[10] = -fArr[10];
                fArr[15] = -fArr[15];
            }
            int i4 = i2 / 90;
            for (int i5 = 0; i5 < i4; i5++) {
                float f = fArr[3];
                float f2 = fArr[4];
                fArr[3] = fArr[8];
                fArr[4] = fArr[9];
                fArr[8] = fArr[18];
                fArr[9] = fArr[19];
                fArr[18] = fArr[13];
                fArr[19] = fArr[14];
                fArr[13] = f;
                fArr[14] = f2;
            }
            this.f45093c.clear();
            this.f45093c.put(fArr).position(0);
        }
        m27916b(3553, i);
    }

    /* renamed from: b */
    private void m27916b(int i, int i2) {
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
        GLES20.glClear(16640);
        if (this.f45102l) {
            this.f45102l = false;
            return;
        }
        GLES20.glUseProgram(this.f45096f);
        m27919a("glUseProgram");
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(i, i2);
        this.f45093c.position(0);
        GLES20.glVertexAttribPointer(this.f45100j, 3, 5126, false, 20, (Buffer) this.f45093c);
        m27919a("glVertexAttribPointer maPosition");
        GLES20.glEnableVertexAttribArray(this.f45100j);
        m27919a("glEnableVertexAttribArray maPositionHandle");
        this.f45093c.position(3);
        GLES20.glVertexAttribPointer(this.f45101k, 2, 5126, false, 20, (Buffer) this.f45093c);
        m27919a("glVertexAttribPointer maTextureHandle");
        GLES20.glEnableVertexAttribArray(this.f45101k);
        m27919a("glEnableVertexAttribArray maTextureHandle");
        Matrix.setIdentityM(this.f45094d, 0);
        GLES20.glUniformMatrix4fv(this.f45098h, 1, false, this.f45094d, 0);
        int i3 = this.f45106p;
        if (i3 % 8 != 0) {
            Matrix.scaleM(this.f45095e, 0, ((i3 - 1) * 1.0f) / (((i3 + 7) / 8) * 8), 1.0f, 1.0f);
        }
        int i4 = this.f45107q;
        if (i4 % 8 != 0) {
            Matrix.scaleM(this.f45095e, 0, 1.0f, ((i4 - 1) * 1.0f) / (((i4 + 7) / 8) * 8), 1.0f);
        }
        GLES20.glUniformMatrix4fv(this.f45099i, 1, false, this.f45095e, 0);
        GLES20.glDrawArrays(5, 0, 4);
        m27919a("glDrawArrays");
        GLES20.glFinish();
    }

    /* renamed from: b */
    public void m27917b() {
        if (this.f45103m) {
            this.f45096f = m27918a("uniform mat4 uMVPMatrix;\nuniform mat4 uSTMatrix;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvoid main() {\n  gl_Position = uMVPMatrix * aPosition;\n  vTextureCoord = (uSTMatrix * aTextureCoord).xy;\n}\n", "#extension GL_OES_EGL_image_external : require\nprecision mediump float;\nvarying vec2 vTextureCoord;\nuniform samplerExternalOES sTexture;\nvoid main() {\n  gl_FragColor = texture2D(sTexture, vTextureCoord);\n}\n");
        } else {
            this.f45096f = m27918a("uniform mat4 uMVPMatrix;\nuniform mat4 uSTMatrix;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvoid main() {\n  gl_Position = uMVPMatrix * aPosition;\n  vTextureCoord = (uSTMatrix * aTextureCoord).xy;\n}\n", "varying highp vec2 vTextureCoord;\n \nuniform sampler2D sTexture;\n \nvoid main()\n{\n     gl_FragColor = texture2D(sTexture, vTextureCoord);\n}");
        }
        int i = this.f45096f;
        if (i != 0) {
            this.f45100j = GLES20.glGetAttribLocation(i, "aPosition");
            m27919a("glGetAttribLocation aPosition");
            if (this.f45100j != -1) {
                this.f45101k = GLES20.glGetAttribLocation(this.f45096f, "aTextureCoord");
                m27919a("glGetAttribLocation aTextureCoord");
                if (this.f45101k != -1) {
                    this.f45098h = GLES20.glGetUniformLocation(this.f45096f, "uMVPMatrix");
                    m27919a("glGetUniformLocation uMVPMatrix");
                    if (this.f45098h != -1) {
                        this.f45099i = GLES20.glGetUniformLocation(this.f45096f, "uSTMatrix");
                        m27919a("glGetUniformLocation uSTMatrix");
                        if (this.f45099i != -1) {
                            if (this.f45103m) {
                                m27914d();
                            }
                            GLES20.glTexParameterf(36197, 10241, 9729.0f);
                            GLES20.glTexParameterf(36197, 10240, 9729.0f);
                            GLES20.glTexParameteri(36197, 10242, 33071);
                            GLES20.glTexParameteri(36197, 10243, 33071);
                            m27919a("glTexParameter");
                            return;
                        }
                        throw new RuntimeException("Could not get attrib location for uSTMatrix");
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
    public void m27915c() {
        int i = this.f45096f;
        if (i != 0) {
            GLES20.glDeleteProgram(i);
        }
        GLES20.glDeleteTextures(1, new int[]{this.f45097g}, 0);
        this.f45097g = -1;
    }

    /* renamed from: d */
    private void m27914d() {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        this.f45097g = iArr[0];
        GLES20.glBindTexture(36197, this.f45097g);
        m27919a("glBindTexture mTextureID");
    }

    /* renamed from: a */
    private int m27922a(int i, String str) {
        int glCreateShader = GLES20.glCreateShader(i);
        m27919a("glCreateShader type=" + i);
        GLES20.glShaderSource(glCreateShader, str);
        GLES20.glCompileShader(glCreateShader);
        int[] iArr = new int[1];
        GLES20.glGetShaderiv(glCreateShader, 35713, iArr, 0);
        if (iArr[0] != 0) {
            return glCreateShader;
        }
        TXCLog.m29916e("TXCOesTextureRender", "Could not compile shader " + i + C16737c.f52579I);
        StringBuilder sb = new StringBuilder();
        sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        sb.append(GLES20.glGetShaderInfoLog(glCreateShader));
        TXCLog.m29916e("TXCOesTextureRender", sb.toString());
        GLES20.glDeleteShader(glCreateShader);
        return 0;
    }

    /* renamed from: a */
    private int m27918a(String str, String str2) {
        int a;
        int a2 = m27922a(35633, str);
        if (a2 == 0 || (a = m27922a(35632, str2)) == 0) {
            return 0;
        }
        int glCreateProgram = GLES20.glCreateProgram();
        m27919a("glCreateProgram");
        if (glCreateProgram == 0) {
            TXCLog.m29916e("TXCOesTextureRender", "Could not create program");
        }
        GLES20.glAttachShader(glCreateProgram, a2);
        m27919a("glAttachShader");
        GLES20.glAttachShader(glCreateProgram, a);
        m27919a("glAttachShader");
        GLES20.glLinkProgram(glCreateProgram);
        int[] iArr = new int[1];
        GLES20.glGetProgramiv(glCreateProgram, 35714, iArr, 0);
        if (iArr[0] == 1) {
            return glCreateProgram;
        }
        TXCLog.m29916e("TXCOesTextureRender", "Could not link program: ");
        TXCLog.m29916e("TXCOesTextureRender", GLES20.glGetProgramInfoLog(glCreateProgram));
        GLES20.glDeleteProgram(glCreateProgram);
        return 0;
    }

    /* renamed from: a */
    public void m27919a(String str) {
        int glGetError = GLES20.glGetError();
        if (glGetError != 0) {
            TXCLog.m29916e("TXCOesTextureRender", str + ": glError " + glGetError);
        }
    }
}
