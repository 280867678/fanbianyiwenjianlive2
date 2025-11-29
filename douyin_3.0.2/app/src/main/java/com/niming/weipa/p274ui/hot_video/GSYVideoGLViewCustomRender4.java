package com.niming.weipa.p274ui.hot_video;

import android.annotation.SuppressLint;
import android.opengl.GLES20;
import android.opengl.Matrix;
import com.shuyu.gsyvideoplayer.render.p298a.NoEffect;
import com.shuyu.gsyvideoplayer.render.p299b.GSYVideoGLViewSimpleRender;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

@SuppressLint({"ViewConstructor"})
/* renamed from: com.niming.weipa.ui.hot_video.a */
/* loaded from: classes2.dex */
public class GSYVideoGLViewCustomRender4 extends GSYVideoGLViewSimpleRender {

    /* renamed from: o */
    private int f27703o;

    @Override // com.shuyu.gsyvideoplayer.render.p299b.GSYVideoGLViewSimpleRender, android.opengl.GLSurfaceView.Renderer
    public void onDrawFrame(GL10 gl10) {
        super.onDrawFrame(gl10);
        GLES20.glUseProgram(this.f27703o);
        float[] fArr = new float[16];
        Matrix.setIdentityM(fArr, 0);
        Matrix.scaleM(fArr, 0, this.f30381f / this.f30378c.getWidth(), this.f30382g / this.f30378c.getHeight(), 1.0f);
        GLES20.glUniformMatrix4fv(m5231o(), 1, false, this.f30380e, 0);
        GLES20.glUniformMatrix4fv(m5232n(), 1, false, fArr, 0);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glFinish();
    }

    @Override // com.shuyu.gsyvideoplayer.render.p299b.GSYVideoGLViewSimpleRender, android.opengl.GLSurfaceView.Renderer
    public void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
        super.onSurfaceCreated(gl10, eGLConfig);
        this.f27703o = m5252a(m5226t(), new NoEffect().mo5212a(this.f30378c));
    }

    @Override // com.shuyu.gsyvideoplayer.render.p299b.GSYVideoGLViewBaseRender
    /* renamed from: a */
    public void mo5261a() {
        Matrix.scaleM(this.f30379d, 0, 1.0f, 1.0f, 1.0f);
    }
}
