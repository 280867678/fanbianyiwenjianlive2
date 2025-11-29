package com.tencent.liteav.basic.p363e;

import android.opengl.GLES20;
import java.nio.Buffer;
import java.nio.FloatBuffer;

/* renamed from: com.tencent.liteav.basic.e.h */
/* loaded from: classes5.dex */
public class C12440h extends C12431g {

    /* renamed from: t */
    private int f42647t;

    /* renamed from: s */
    private float[] f42646s = new float[16];

    /* renamed from: r */
    public boolean f42645r = false;

    public C12440h() {
        super("attribute vec4 position;\nattribute vec4 inputTextureCoordinate;\n \nuniform mat4 textureTransform;\nvarying vec2 textureCoordinate;\n \nvoid main()\n{\n    gl_Position = position;\n    textureCoordinate = (textureTransform * inputTextureCoordinate).xy;\n}", "#extension GL_OES_EGL_image_external : require\n\nvarying lowp vec2 textureCoordinate;\n \nuniform samplerExternalOES inputImageTexture;\n \nvoid main()\n{\n     gl_FragColor = texture2D(inputImageTexture, textureCoordinate);\n}");
        this.f42614o = true;
    }

    @Override // com.tencent.liteav.basic.p363e.C12431g
    /* renamed from: a */
    public boolean mo28323a() {
        boolean a = super.mo28323a();
        this.f42647t = GLES20.glGetUniformLocation(this.f42600a, "textureTransform");
        return a && GLES20.glGetError() == 0;
    }

    @Override // com.tencent.liteav.basic.p363e.C12431g
    /* renamed from: a */
    public void mo30012a(float[] fArr) {
        this.f42646s = fArr;
    }

    @Override // com.tencent.liteav.basic.p363e.C12431g
    /* renamed from: a */
    public void mo28326a(int i, FloatBuffer floatBuffer, FloatBuffer floatBuffer2) {
        GLES20.glUseProgram(this.f42600a);
        m30019k();
        if (m30016n() && this.f42646s != null) {
            floatBuffer.position(0);
            GLES20.glVertexAttribPointer(this.f42601b, 2, 5126, false, 0, (Buffer) floatBuffer);
            GLES20.glEnableVertexAttribArray(this.f42601b);
            floatBuffer2.position(0);
            GLES20.glVertexAttribPointer(this.f42603d, 2, 5126, false, 0, (Buffer) floatBuffer2);
            GLES20.glEnableVertexAttribArray(this.f42603d);
            GLES20.glUniformMatrix4fv(this.f42647t, 1, false, this.f42646s, 0);
            if (i != -1) {
                GLES20.glActiveTexture(33984);
                GLES20.glBindTexture(36197, i);
                GLES20.glUniform1i(this.f42602c, 0);
            }
            GLES20.glDrawArrays(5, 0, 4);
            GLES20.glDisableVertexAttribArray(this.f42601b);
            GLES20.glDisableVertexAttribArray(this.f42603d);
            GLES20.glBindTexture(36197, 0);
        }
    }
}
