package com.tencent.liteav.basic.e;

import android.opengl.GLES20;
import java.nio.Buffer;
import java.nio.FloatBuffer;

/* compiled from: TXCGPUOESTextureFilter.java */
/* loaded from: classes3.dex */
public class h extends g {
    private int t;
    private float[] s = new float[16];
    public boolean r = false;

    public h() {
        super("attribute vec4 position;\nattribute vec4 inputTextureCoordinate;\n \nuniform mat4 textureTransform;\nvarying vec2 textureCoordinate;\n \nvoid main()\n{\n    gl_Position = position;\n    textureCoordinate = (textureTransform * inputTextureCoordinate).xy;\n}", "#extension GL_OES_EGL_image_external : require\n\nvarying lowp vec2 textureCoordinate;\n \nuniform samplerExternalOES inputImageTexture;\n \nvoid main()\n{\n     gl_FragColor = texture2D(inputImageTexture, textureCoordinate);\n}");
        this.o = true;
    }

    @Override // com.tencent.liteav.basic.e.g
    public boolean a() {
        boolean a2 = super.a();
        this.t = GLES20.glGetUniformLocation(this.f823a, "textureTransform");
        return a2 && GLES20.glGetError() == 0;
    }

    @Override // com.tencent.liteav.basic.e.g
    public void a(float[] fArr) {
        this.s = fArr;
    }

    @Override // com.tencent.liteav.basic.e.g
    public void a(int i, FloatBuffer floatBuffer, FloatBuffer floatBuffer2) {
        GLES20.glUseProgram(this.f823a);
        k();
        if (n() && this.s != null) {
            floatBuffer.position(0);
            GLES20.glVertexAttribPointer(this.f824b, 2, 5126, false, 0, (Buffer) floatBuffer);
            GLES20.glEnableVertexAttribArray(this.f824b);
            floatBuffer2.position(0);
            GLES20.glVertexAttribPointer(this.d, 2, 5126, false, 0, (Buffer) floatBuffer2);
            GLES20.glEnableVertexAttribArray(this.d);
            GLES20.glUniformMatrix4fv(this.t, 1, false, this.s, 0);
            if (i != -1) {
                GLES20.glActiveTexture(33984);
                GLES20.glBindTexture(36197, i);
                GLES20.glUniform1i(this.c, 0);
            }
            GLES20.glDrawArrays(5, 0, 4);
            GLES20.glDisableVertexAttribArray(this.f824b);
            GLES20.glDisableVertexAttribArray(this.d);
            GLES20.glBindTexture(36197, 0);
        }
    }
}
