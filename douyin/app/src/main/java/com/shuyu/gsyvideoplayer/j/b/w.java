package com.shuyu.gsyvideoplayer.j.b;

import android.opengl.GLSurfaceView;
import com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView;

/* compiled from: SharpnessEffect.java */
/* loaded from: classes2.dex */
public class w implements GSYVideoGLView.c {

    /* renamed from: a  reason: collision with root package name */
    private int f9504a;

    /* renamed from: b  reason: collision with root package name */
    private int f9505b;

    /* renamed from: c  reason: collision with root package name */
    private float f9506c;

    public w(float f) {
        this.f9506c = 0.0f;
        f = f < 0.0f ? 0.0f : f;
        this.f9506c = f > 1.0f ? 1.0f : f;
    }

    private void b(GLSurfaceView gLSurfaceView) {
        this.f9504a = gLSurfaceView.getWidth();
        this.f9505b = gLSurfaceView.getHeight();
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView.c
    public String a(GLSurfaceView gLSurfaceView) {
        b(gLSurfaceView);
        return "#extension GL_OES_EGL_image_external : require\nprecision mediump float;\nuniform samplerExternalOES sTexture;\n float scale;\n float stepsizeX;\n float stepsizeY;\nvarying vec2 vTextureCoord;\nvoid main() {\n" + ("stepsizeX = " + (1.0f / this.f9504a) + ";\n") + ("stepsizeY = " + (1.0f / this.f9505b) + ";\n") + ("scale = " + this.f9506c + ";\n") + "  vec3 nbr_color = vec3(0.0, 0.0, 0.0);\n  vec2 coord;\n  vec4 color = texture2D(sTexture, vTextureCoord);\n  coord.x = vTextureCoord.x - 0.5 * stepsizeX;\n  coord.y = vTextureCoord.y - stepsizeY;\n  nbr_color += texture2D(sTexture, coord).rgb - color.rgb;\n  coord.x = vTextureCoord.x - stepsizeX;\n  coord.y = vTextureCoord.y + 0.5 * stepsizeY;\n  nbr_color += texture2D(sTexture, coord).rgb - color.rgb;\n  coord.x = vTextureCoord.x + stepsizeX;\n  coord.y = vTextureCoord.y - 0.5 * stepsizeY;\n  nbr_color += texture2D(sTexture, coord).rgb - color.rgb;\n  coord.x = vTextureCoord.x + stepsizeX;\n  coord.y = vTextureCoord.y + 0.5 * stepsizeY;\n  nbr_color += texture2D(sTexture, coord).rgb - color.rgb;\n  gl_FragColor = vec4(color.rgb - 2.0 * scale * nbr_color, color.a);\n}\n";
    }
}
