package com.shuyu.gsyvideoplayer.p362p.p363b;

import android.opengl.GLSurfaceView;
import com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView;

/* renamed from: com.shuyu.gsyvideoplayer.p.b.a */
/* loaded from: classes.dex */
public class C6229a implements GSYVideoGLView.AbstractC6238c {
    @Override // com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView.AbstractC6238c
    /* renamed from: a */
    public String mo22649a(GLSurfaceView gLSurfaceView) {
        return "#extension GL_OES_EGL_image_external : require\nprecision mediump float;\nvarying vec2 vTextureCoord;\nuniform samplerExternalOES sTexture;\nvoid main() {\n  gl_FragColor = texture2D(sTexture, vTextureCoord);\n}\n";
    }
}
