package com.shuyu.gsyvideoplayer.render.p327a;

import android.opengl.GLSurfaceView;
import com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView;

/* renamed from: com.shuyu.gsyvideoplayer.render.a.m */
/* loaded from: classes2.dex */
public class GreyScaleEffect implements GSYVideoGLView.AbstractC6753a {
    @Override // com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView.AbstractC6753a
    /* renamed from: a */
    public String mo5133a(GLSurfaceView gLSurfaceView) {
        return "#extension GL_OES_EGL_image_external : require\nprecision mediump float;\nuniform samplerExternalOES sTexture;\nvarying vec2 vTextureCoord;\nvoid main() {\n  vec4 color = texture2D(sTexture, vTextureCoord);\n  float y = dot(color, vec4(0.299, 0.587, 0.114, 0));\n  gl_FragColor = vec4(y, y, y, color.a);\n}\n";
    }
}
