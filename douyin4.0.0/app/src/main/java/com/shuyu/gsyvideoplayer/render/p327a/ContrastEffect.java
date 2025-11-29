package com.shuyu.gsyvideoplayer.render.p327a;

import android.opengl.GLSurfaceView;
import com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView;

/* renamed from: com.shuyu.gsyvideoplayer.render.a.e */
/* loaded from: classes2.dex */
public class ContrastEffect implements GSYVideoGLView.AbstractC6753a {

    /* renamed from: a */
    private float f33976a;

    public ContrastEffect(float f) {
        f = f < 0.1f ? 0.1f : f;
        this.f33976a = f > 2.0f ? 2.0f : f;
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView.AbstractC6753a
    /* renamed from: a */
    public String mo5133a(GLSurfaceView gLSurfaceView) {
        return "#extension GL_OES_EGL_image_external : require\nprecision mediump float;\nuniform samplerExternalOES sTexture;\n float contrast;\nvarying vec2 vTextureCoord;\nvoid main() {\n  contrast =" + this.f33976a + ";\n  vec4 color = texture2D(sTexture, vTextureCoord);\n  color -= 0.5;\n  color *= contrast;\n  color += 0.5;\n  gl_FragColor = color;\n}\n";
    }
}
