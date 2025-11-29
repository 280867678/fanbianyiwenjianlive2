package com.tencent.liteav.beauty.p369b;

import android.opengl.GLES20;
import android.opengl.Matrix;
import com.google.android.exoplayer2.text.p214f.C6639b;
import com.tencent.liteav.basic.p363e.C12431g;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/* renamed from: com.tencent.liteav.beauty.b.x */
/* loaded from: classes5.dex */
public class C12538x extends C12431g {

    /* renamed from: r */
    private static String f43171r = "precision mediump float;\nvarying mediump vec2 textureCoordinate;\nuniform sampler2D inputImageTexture;\nuniform float scale;\n uniform mediump float alpha;\n\nvoid main(void) {\n    gl_FragColor = vec4(texture2D(inputImageTexture, textureCoordinate).rgb, alpha); \n}\n";

    /* renamed from: B */
    private boolean f43173B;

    /* renamed from: s */
    private int f43174s;

    /* renamed from: t */
    private int f43175t;

    /* renamed from: v */
    private int f43177v = -1;

    /* renamed from: w */
    private int f43178w = -1;

    /* renamed from: x */
    private int f43179x = -1;

    /* renamed from: z */
    private float f43181z = 1.0f;

    /* renamed from: A */
    private float f43172A = 1.0f;

    /* renamed from: u */
    private float[] f43176u = new float[16];

    /* renamed from: y */
    private float[] f43180y = new float[16];

    public C12538x() {
        super("attribute vec4 position;\n attribute vec4 inputTextureCoordinate;\n \n uniform mat4 transformMatrix;\n uniform mat4 orthographicMatrix;\n \n varying vec2 textureCoordinate;\n void main()\n {\n     gl_Position = transformMatrix * vec4(position.xyz, 1.0) * orthographicMatrix;\n     textureCoordinate = inputTextureCoordinate.xy;\n }", f43171r);
        Matrix.orthoM(this.f43176u, 0, -1.0f, 1.0f, -1.0f, 1.0f, -1.0f, 1.0f);
        Matrix.setIdentityM(this.f43180y, 0);
    }

    @Override // com.tencent.liteav.basic.p363e.C12431g
    /* renamed from: a */
    public boolean mo28323a() {
        boolean a = super.mo28323a();
        this.f43174s = GLES20.glGetUniformLocation(m30013q(), "transformMatrix");
        this.f43175t = GLES20.glGetUniformLocation(m30013q(), "orthographicMatrix");
        this.f43177v = GLES20.glGetUniformLocation(m30013q(), "scale");
        this.f43178w = GLES20.glGetUniformLocation(m30013q(), C6639b.f21501J);
        this.f43179x = GLES20.glGetUniformLocation(m30013q(), "alpha");
        m30022d(this.f43174s, this.f43180y);
        m30022d(this.f43175t, this.f43176u);
        m30037a(this.f43177v, this.f43181z);
        m29647b(this.f43172A);
        m30032a(this.f43178w, new float[]{0.5f, 0.5f});
        return a;
    }

    @Override // com.tencent.liteav.basic.p363e.C12431g
    /* renamed from: d */
    public void mo29645d() {
        super.mo29645d();
    }

    @Override // com.tencent.liteav.basic.p363e.C12431g
    /* renamed from: a */
    public void mo28335a(int i, int i2) {
        if (this.f42605f != i2 || this.f42604e != i) {
            super.mo28335a(i, i2);
            if (!this.f43173B) {
                float f = i2;
                float f2 = i;
                Matrix.orthoM(this.f43176u, 0, -1.0f, 1.0f, ((-1.0f) * f) / f2, (f * 1.0f) / f2, -1.0f, 1.0f);
                m30022d(this.f43175t, this.f43176u);
            }
        }
    }

    @Override // com.tencent.liteav.basic.p363e.C12431g
    /* renamed from: a */
    public int mo28357a(int i, int i2, int i3) {
        if (!this.f42606g) {
            return -1;
        }
        GLES20.glBindFramebuffer(36160, i2);
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        GLES20.glClear(16640);
        mo28326a(i, this.f42607h, this.f42608i);
        if (this.f42611l instanceof C12431g.AbstractC12439a) {
            this.f42611l.mo27460a(i3);
        }
        GLES20.glBindFramebuffer(36160, 0);
        return i3;
    }

    @Override // com.tencent.liteav.basic.p363e.C12431g
    /* renamed from: a */
    public void mo28326a(int i, FloatBuffer floatBuffer, FloatBuffer floatBuffer2) {
        if (!this.f43173B) {
            floatBuffer.position(0);
            floatBuffer.get(r0);
            float p = m30014p() / m30015o();
            float[] fArr = {0.0f, fArr[1] * p, 0.0f, fArr[3] * p, 0.0f, fArr[5] * p, 0.0f, fArr[7] * p};
            floatBuffer = ByteBuffer.allocateDirect(fArr.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
            floatBuffer.put(fArr).position(0);
        }
        super.mo28326a(i, floatBuffer, floatBuffer2);
    }

    /* renamed from: a */
    public void m29650a(float f) {
        m29648a((float[]) null, f);
    }

    /* renamed from: a */
    private float[] m29648a(float[] fArr, float f) {
        if (fArr == null) {
            fArr = new float[16];
            Matrix.setIdentityM(fArr, 0);
        }
        Matrix.setRotateM(fArr, 0, f, 0.0f, 0.0f, 1.0f);
        this.f43180y = fArr;
        m30022d(this.f43174s, this.f43180y);
        return fArr;
    }

    /* renamed from: b */
    private float[] m29646b(float[] fArr, float f) {
        if (fArr == null) {
            fArr = new float[16];
            Matrix.setIdentityM(fArr, 0);
        }
        Matrix.scaleM(fArr, 0, f, f, 1.0f);
        this.f43180y = fArr;
        m30022d(this.f43174s, this.f43180y);
        return fArr;
    }

    /* renamed from: a */
    public float[] m29649a(float f, float f2) {
        return m29646b(m29648a((float[]) null, f), f2);
    }

    /* renamed from: b */
    public void m29647b(float f) {
        m30037a(this.f43179x, f);
    }
}
