package com.niming.weipa.ui.hot_video;

import android.annotation.SuppressLint;
import android.opengl.GLES20;
import android.opengl.Matrix;
import com.shuyu.gsyvideoplayer.j.b.q;
import com.shuyu.gsyvideoplayer.j.c.b;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

/* compiled from: GSYVideoGLViewCustomRender4.java */
@SuppressLint({"ViewConstructor"})
/* loaded from: classes2.dex */
public class a extends b {
    private int U0;

    @Override // com.shuyu.gsyvideoplayer.j.c.a
    public void g() {
        Matrix.scaleM(this.r0, 0, 1.0f, 1.0f, 1.0f);
    }

    @Override // com.shuyu.gsyvideoplayer.j.c.b, android.opengl.GLSurfaceView.Renderer
    public void onDrawFrame(GL10 gl10) {
        super.onDrawFrame(gl10);
        GLES20.glUseProgram(this.U0);
        float[] fArr = new float[16];
        Matrix.setIdentityM(fArr, 0);
        Matrix.scaleM(fArr, 0, this.t0 / this.q0.getWidth(), this.u0 / this.q0.getHeight(), 1.0f);
        GLES20.glUniformMatrix4fv(o(), 1, false, this.s0, 0);
        GLES20.glUniformMatrix4fv(n(), 1, false, fArr, 0);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glFinish();
    }

    @Override // com.shuyu.gsyvideoplayer.j.c.b, android.opengl.GLSurfaceView.Renderer
    public void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
        super.onSurfaceCreated(gl10, eGLConfig);
        this.U0 = a(s(), new q().a(this.q0));
    }
}
