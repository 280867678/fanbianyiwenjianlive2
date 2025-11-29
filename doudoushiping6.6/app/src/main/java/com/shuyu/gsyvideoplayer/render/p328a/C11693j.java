package com.shuyu.gsyvideoplayer.render.p328a;

import android.opengl.GLSurfaceView;
import com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView;

/* renamed from: com.shuyu.gsyvideoplayer.render.a.j */
/* loaded from: classes4.dex */
public class C11693j implements GSYVideoGLView.AbstractC11717a {

    /* renamed from: a */
    private float f39859a;

    public C11693j(float f) {
        f = f < 0.0f ? 0.0f : f;
        this.f39859a = f > 2.0f ? 2.0f : f;
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView.AbstractC11717a
    /* renamed from: a */
    public String mo32910a(GLSurfaceView gLSurfaceView) {
        return "#extension GL_OES_EGL_image_external : require\nprecision mediump float;\nvarying vec2 vTextureCoord;\nuniform samplerExternalOES sTexture;\nfloat gamma=" + this.f39859a + ";\nvoid main() {\nvec4 textureColor = texture2D(sTexture, vTextureCoord);\ngl_FragColor = vec4(pow(textureColor.rgb, vec3(gamma)), textureColor.w);\n}\n";
    }
}
