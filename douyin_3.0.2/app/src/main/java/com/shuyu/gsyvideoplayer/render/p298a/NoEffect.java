package com.shuyu.gsyvideoplayer.render.p298a;

import android.opengl.GLSurfaceView;
import com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView;

/* renamed from: com.shuyu.gsyvideoplayer.render.a.q */
/* loaded from: classes2.dex */
public class NoEffect implements GSYVideoGLView.AbstractC5681a {
    @Override // com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView.AbstractC5681a
    /* renamed from: a */
    public String mo5212a(GLSurfaceView gLSurfaceView) {
        return "#extension GL_OES_EGL_image_external : require\nprecision mediump float;\nvarying vec2 vTextureCoord;\nuniform samplerExternalOES sTexture;\nvoid main() {\n  gl_FragColor = texture2D(sTexture, vTextureCoord);\n}\n";
    }
}
