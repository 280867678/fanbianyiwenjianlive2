package com.niming.weipa.p298ui.hot_video;

import android.annotation.SuppressLint;
import android.opengl.GLES20;
import android.opengl.Matrix;
import com.shuyu.gsyvideoplayer.render.p327a.NoEffect;
import com.shuyu.gsyvideoplayer.render.p328b.GSYVideoGLViewSimpleRender;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

@SuppressLint({"ViewConstructor"})
/* renamed from: com.niming.weipa.ui.hot_video.a */
/* loaded from: classes2.dex */
public class GSYVideoGLViewCustomRender4 extends GSYVideoGLViewSimpleRender {

    /* renamed from: o */
    private int f30666o;

    @Override // com.shuyu.gsyvideoplayer.render.p328b.GSYVideoGLViewSimpleRender, android.opengl.GLSurfaceView.Renderer
    public void onDrawFrame(GL10 gl10) {
        super.onDrawFrame(gl10);
        GLES20.glUseProgram(this.f30666o);
        float[] fArr = new float[16];
        Matrix.setIdentityM(fArr, 0);
        Matrix.scaleM(fArr, 0, this.f34014f / this.f34011c.getWidth(), this.f34015g / this.f34011c.getHeight(), 1.0f);
        GLES20.glUniformMatrix4fv(m5152o(), 1, false, this.f34013e, 0);
        GLES20.glUniformMatrix4fv(m5153n(), 1, false, fArr, 0);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glFinish();
    }

    @Override // com.shuyu.gsyvideoplayer.render.p328b.GSYVideoGLViewSimpleRender, android.opengl.GLSurfaceView.Renderer
    public void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
        super.onSurfaceCreated(gl10, eGLConfig);
        this.f30666o = m5173a(m5147t(), new NoEffect().mo5133a(this.f34011c));
    }

    @Override // com.shuyu.gsyvideoplayer.render.p328b.GSYVideoGLViewBaseRender
    /* renamed from: a */
    public void mo5182a() {
        Matrix.scaleM(this.f34012d, 0, 1.0f, 1.0f, 1.0f);
    }
}
