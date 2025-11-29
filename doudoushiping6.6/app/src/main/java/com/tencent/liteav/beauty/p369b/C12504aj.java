package com.tencent.liteav.beauty.p369b;

import android.opengl.GLES20;
import android.opengl.Matrix;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.basic.p363e.C12431g;
import java.nio.Buffer;
import java.nio.FloatBuffer;

/* renamed from: com.tencent.liteav.beauty.b.aj */
/* loaded from: classes5.dex */
public class C12504aj extends C12431g {

    /* renamed from: x */
    private static String f42992x = "ZoomInOut";

    /* renamed from: r */
    private int f42993r = -1;

    /* renamed from: s */
    private int f42994s = -1;

    /* renamed from: t */
    private int f42995t = -1;

    /* renamed from: u */
    private int f42996u = -1;

    /* renamed from: v */
    private int f42997v = -1;

    /* renamed from: w */
    private float f42998w = 0.3f;

    /* renamed from: y */
    private final float[] f42999y = {1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f};

    /* renamed from: z */
    private float[] f43000z = (float[]) this.f42999y.clone();

    public C12504aj() {
        super("attribute vec4 position;\nattribute vec4 inputTextureCoordinate;\n \nuniform mat4 textureTransform;\nvarying vec2 textureCoordinate;\n \nvoid main()\n{\n    gl_Position = position;\n    textureCoordinate = (textureTransform * inputTextureCoordinate).xy;\n}", "precision highp float;\nvarying lowp vec2 textureCoordinate;\n \nuniform sampler2D inputImageTexture;\nuniform lowp float alphaLevel;\nuniform vec2 offsetR; \nuniform vec2 offsetG;\nuniform vec2 offsetB;\n\nvoid main()\n{\n\tmediump vec4 fout;\n\tfout.r = texture2D(inputImageTexture, textureCoordinate + offsetR).r; \n\tfout.g = texture2D(inputImageTexture, textureCoordinate + offsetG).g; \n\tfout.b = texture2D(inputImageTexture, textureCoordinate + offsetB).b; \n\tfout.a = alphaLevel;\n\n    gl_FragColor = fout;\n}\n\n");
    }

    @Override // com.tencent.liteav.basic.p363e.C12431g
    /* renamed from: a */
    public boolean mo28323a() {
        if (!super.mo28323a()) {
            TXCLog.m29916e(f42992x, "onInit failed");
            return false;
        }
        this.f42993r = GLES20.glGetUniformLocation(this.f42600a, "textureTransform");
        this.f42997v = GLES20.glGetUniformLocation(this.f42600a, "alphaLevel");
        this.f42994s = GLES20.glGetUniformLocation(this.f42600a, "offsetR");
        this.f42995t = GLES20.glGetUniformLocation(this.f42600a, "offsetG");
        this.f42996u = GLES20.glGetUniformLocation(this.f42600a, "offsetB");
        m29725a(this.f42998w);
        return true;
    }

    /* renamed from: a */
    public void m29723a(float[] fArr, float[] fArr2, float[] fArr3) {
        m30032a(this.f42994s, fArr);
        m30032a(this.f42995t, fArr2);
        m30032a(this.f42996u, fArr3);
    }

    /* renamed from: a */
    public void m29725a(float f) {
        this.f42998w = f;
        m30037a(this.f42997v, this.f42998w);
    }

    /* renamed from: a */
    public void m29724a(float f, int i) {
        if (f <= 0.0f) {
            this.f43000z = (float[]) this.f42999y.clone();
            return;
        }
        this.f43000z = (float[]) this.f42999y.clone();
        for (int i2 = 0; i2 < i; i2++) {
            float[] fArr = new float[16];
            Matrix.setIdentityM(fArr, 0);
            Matrix.scaleM(fArr, 0, f, f, 1.0f);
            float[] fArr2 = this.f43000z;
            Matrix.multiplyMM(fArr2, 0, fArr, 0, fArr2, 0);
            Matrix.setIdentityM(fArr, 0);
            Matrix.translateM(fArr, 0, 0.02f, 0.02f, 1.0f);
            float[] fArr3 = this.f43000z;
            Matrix.multiplyMM(fArr3, 0, fArr, 0, fArr3, 0);
        }
    }

    @Override // com.tencent.liteav.basic.p363e.C12431g
    /* renamed from: a */
    public int mo29296a(int i) {
        return mo28357a(i, this.f42612m, this.f42613n);
    }

    @Override // com.tencent.liteav.basic.p363e.C12431g
    /* renamed from: a */
    public void mo28326a(int i, FloatBuffer floatBuffer, FloatBuffer floatBuffer2) {
        GLES20.glUseProgram(this.f42600a);
        m30019k();
        if (m30016n() && this.f43000z != null) {
            floatBuffer.position(0);
            GLES20.glVertexAttribPointer(this.f42601b, 2, 5126, false, 0, (Buffer) floatBuffer);
            GLES20.glEnableVertexAttribArray(this.f42601b);
            floatBuffer2.position(0);
            GLES20.glVertexAttribPointer(this.f42603d, 2, 5126, false, 0, (Buffer) floatBuffer2);
            GLES20.glEnableVertexAttribArray(this.f42603d);
            GLES20.glUniformMatrix4fv(this.f42993r, 1, false, this.f43000z, 0);
            if (i != -1) {
                GLES20.glActiveTexture(33984);
                GLES20.glBindTexture(3553, i);
                GLES20.glUniform1i(this.f42602c, 0);
            }
            GLES20.glDrawArrays(5, 0, 4);
            GLES20.glDisableVertexAttribArray(this.f42601b);
            GLES20.glDisableVertexAttribArray(this.f42603d);
            GLES20.glBindTexture(3553, 0);
        }
    }
}
