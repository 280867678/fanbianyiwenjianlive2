package com.shuyu.gsyvideoplayer.p366p.p367b;

import android.opengl.GLSurfaceView;
import com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView;

/* renamed from: com.shuyu.gsyvideoplayer.p.b.a */
/* loaded from: classes.dex */
public class C6598a implements GSYVideoGLView.AbstractC6607c {
    @Override // com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView.AbstractC6607c
    /* renamed from: a */
    public String mo5027a(GLSurfaceView gLSurfaceView) {
        return "#extension GL_OES_EGL_image_external : require\nprecision mediump float;\nvarying vec2 vTextureCoord;\nuniform samplerExternalOES sTexture;\nvoid main() {\n  gl_FragColor = texture2D(sTexture, vTextureCoord);\n}\n";
    }
}
