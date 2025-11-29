package com.shuyu.gsyvideoplayer.render.p328a;

import android.opengl.GLSurfaceView;
import com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView;

/* renamed from: com.shuyu.gsyvideoplayer.render.a.q */
/* loaded from: classes4.dex */
public class C11700q implements GSYVideoGLView.AbstractC11717a {
    @Override // com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView.AbstractC11717a
    /* renamed from: a */
    public String mo32910a(GLSurfaceView gLSurfaceView) {
        return "#extension GL_OES_EGL_image_external : require\nprecision mediump float;\nvarying vec2 vTextureCoord;\nuniform samplerExternalOES sTexture;\nvoid main() {\n  gl_FragColor = texture2D(sTexture, vTextureCoord);\n}\n";
    }
}
