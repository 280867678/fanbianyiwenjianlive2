package com.iceteck.silicompressorr.videocompression;

import android.annotation.TargetApi;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.opengl.Matrix;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

@TargetApi(16)
/* renamed from: com.iceteck.silicompressorr.videocompression.g */
/* loaded from: classes4.dex */
public class C7682g {

    /* renamed from: a */
    private static final int f25574a = 4;

    /* renamed from: b */
    private static final int f25575b = 20;

    /* renamed from: c */
    private static final int f25576c = 0;

    /* renamed from: d */
    private static final int f25577d = 3;

    /* renamed from: e */
    private static final float[] f25578e = {-1.0f, -1.0f, 0.0f, 0.0f, 0.0f, 1.0f, -1.0f, 0.0f, 1.0f, 0.0f, -1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 1.0f, 1.0f};

    /* renamed from: g */
    private static final String f25579g = "uniform mat4 uMVPMatrix;\nuniform mat4 uSTMatrix;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvoid main() {\n  gl_Position = uMVPMatrix * aPosition;\n  vTextureCoord = (uSTMatrix * aTextureCoord).xy;\n}\n";

    /* renamed from: h */
    private static final String f25580h = "#extension GL_OES_EGL_image_external : require\nprecision mediump float;\nvarying vec2 vTextureCoord;\nuniform samplerExternalOES sTexture;\nvoid main() {\n  gl_FragColor = texture2D(sTexture, vTextureCoord);\n}\n";

    /* renamed from: k */
    private int f25584k;

    /* renamed from: m */
    private int f25586m;

    /* renamed from: n */
    private int f25587n;

    /* renamed from: o */
    private int f25588o;

    /* renamed from: p */
    private int f25589p;

    /* renamed from: q */
    private int f25590q;

    /* renamed from: i */
    private float[] f25582i = new float[16];

    /* renamed from: j */
    private float[] f25583j = new float[16];

    /* renamed from: l */
    private int f25585l = -12345;

    /* renamed from: f */
    private FloatBuffer f25581f = ByteBuffer.allocateDirect(f25578e.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();

    public C7682g(int i) {
        this.f25590q = 0;
        this.f25590q = i;
        this.f25581f.put(f25578e).position(0);
        Matrix.setIdentityM(this.f25583j, 0);
    }

    /* renamed from: a */
    public int m44112a() {
        return this.f25585l;
    }

    /* renamed from: a */
    public void m44110a(SurfaceTexture surfaceTexture, boolean z) {
        m44106b("onDrawFrame start");
        surfaceTexture.getTransformMatrix(this.f25583j);
        if (z) {
            float[] fArr = this.f25583j;
            fArr[5] = -fArr[5];
            fArr[13] = 1.0f - fArr[13];
        }
        GLES20.glUseProgram(this.f25584k);
        m44106b("glUseProgram");
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, this.f25585l);
        this.f25581f.position(0);
        GLES20.glVertexAttribPointer(this.f25588o, 3, 5126, false, 20, (Buffer) this.f25581f);
        m44106b("glVertexAttribPointer maPosition");
        GLES20.glEnableVertexAttribArray(this.f25588o);
        m44106b("glEnableVertexAttribArray maPositionHandle");
        this.f25581f.position(3);
        GLES20.glVertexAttribPointer(this.f25589p, 2, 5126, false, 20, (Buffer) this.f25581f);
        m44106b("glVertexAttribPointer maTextureHandle");
        GLES20.glEnableVertexAttribArray(this.f25589p);
        m44106b("glEnableVertexAttribArray maTextureHandle");
        GLES20.glUniformMatrix4fv(this.f25587n, 1, false, this.f25583j, 0);
        GLES20.glUniformMatrix4fv(this.f25586m, 1, false, this.f25582i, 0);
        GLES20.glDrawArrays(5, 0, 4);
        m44106b("glDrawArrays");
        GLES20.glFinish();
    }

    /* renamed from: b */
    public void m44107b() {
        this.f25584k = m44108a(f25579g, f25580h);
        int i = this.f25584k;
        if (i != 0) {
            this.f25588o = GLES20.glGetAttribLocation(i, "aPosition");
            m44106b("glGetAttribLocation aPosition");
            if (this.f25588o != -1) {
                this.f25589p = GLES20.glGetAttribLocation(this.f25584k, "aTextureCoord");
                m44106b("glGetAttribLocation aTextureCoord");
                if (this.f25589p != -1) {
                    this.f25586m = GLES20.glGetUniformLocation(this.f25584k, "uMVPMatrix");
                    m44106b("glGetUniformLocation uMVPMatrix");
                    if (this.f25586m != -1) {
                        this.f25587n = GLES20.glGetUniformLocation(this.f25584k, "uSTMatrix");
                        m44106b("glGetUniformLocation uSTMatrix");
                        if (this.f25587n != -1) {
                            int[] iArr = new int[1];
                            GLES20.glGenTextures(1, iArr, 0);
                            this.f25585l = iArr[0];
                            GLES20.glBindTexture(36197, this.f25585l);
                            m44106b("glBindTexture mTextureID");
                            GLES20.glTexParameterf(36197, 10241, 9728.0f);
                            GLES20.glTexParameterf(36197, 10240, 9729.0f);
                            GLES20.glTexParameteri(36197, 10242, 33071);
                            GLES20.glTexParameteri(36197, 10243, 33071);
                            m44106b("glTexParameter");
                            Matrix.setIdentityM(this.f25582i, 0);
                            int i2 = this.f25590q;
                            if (i2 != 0) {
                                Matrix.rotateM(this.f25582i, 0, i2, 0.0f, 0.0f, 1.0f);
                                return;
                            }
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

    /* renamed from: a */
    public void m44109a(String str) {
        GLES20.glDeleteProgram(this.f25584k);
        this.f25584k = m44108a(f25579g, str);
        if (this.f25584k == 0) {
            throw new RuntimeException("failed creating program");
        }
    }

    /* renamed from: a */
    private int m44111a(int i, String str) {
        int glCreateShader = GLES20.glCreateShader(i);
        m44106b("glCreateShader type=" + i);
        GLES20.glShaderSource(glCreateShader, str);
        GLES20.glCompileShader(glCreateShader);
        int[] iArr = new int[1];
        GLES20.glGetShaderiv(glCreateShader, 35713, iArr, 0);
        if (iArr[0] != 0) {
            return glCreateShader;
        }
        GLES20.glDeleteShader(glCreateShader);
        return 0;
    }

    /* renamed from: a */
    private int m44108a(String str, String str2) {
        int a;
        int a2 = m44111a(35633, str);
        if (a2 == 0 || (a = m44111a(35632, str2)) == 0) {
            return 0;
        }
        int glCreateProgram = GLES20.glCreateProgram();
        m44106b("glCreateProgram");
        if (glCreateProgram == 0) {
            return 0;
        }
        GLES20.glAttachShader(glCreateProgram, a2);
        m44106b("glAttachShader");
        GLES20.glAttachShader(glCreateProgram, a);
        m44106b("glAttachShader");
        GLES20.glLinkProgram(glCreateProgram);
        int[] iArr = new int[1];
        GLES20.glGetProgramiv(glCreateProgram, 35714, iArr, 0);
        if (iArr[0] == 1) {
            return glCreateProgram;
        }
        GLES20.glDeleteProgram(glCreateProgram);
        return 0;
    }

    /* renamed from: b */
    public void m44106b(String str) {
        int glGetError = GLES20.glGetError();
        if (glGetError != 0) {
            throw new RuntimeException(str + ": glError " + glGetError);
        }
    }
}
