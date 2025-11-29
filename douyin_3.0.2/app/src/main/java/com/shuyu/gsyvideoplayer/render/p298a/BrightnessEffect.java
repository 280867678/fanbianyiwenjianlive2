package com.shuyu.gsyvideoplayer.render.p298a;

import android.opengl.GLSurfaceView;
import com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView;

/* renamed from: com.shuyu.gsyvideoplayer.render.a.d */
/* loaded from: classes2.dex */
public class BrightnessEffect implements GSYVideoGLView.AbstractC5681a {

    /* renamed from: a */
    private float f30342a;

    public BrightnessEffect(float f) {
        f = f < 0.1f ? 0.1f : f;
        this.f30342a = f > 2.0f ? 2.0f : f;
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView.AbstractC5681a
    /* renamed from: a */
    public String mo5212a(GLSurfaceView gLSurfaceView) {
        return "#extension GL_OES_EGL_image_external : require\nprecision mediump float;\nuniform samplerExternalOES sTexture;\nfloat brightness ;\nvarying vec2 vTextureCoord;\nvoid main() {\n  brightness =" + this.f30342a + ";\n  vec4 color = texture2D(sTexture, vTextureCoord);\n  gl_FragColor = brightness * color;\n}\n";
    }
}
