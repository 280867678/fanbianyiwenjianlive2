package com.shuyu.gsyvideoplayer.render.p328a;

import android.opengl.GLSurfaceView;
import com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView;

/* renamed from: com.shuyu.gsyvideoplayer.render.a.i */
/* loaded from: classes4.dex */
public class C11692i implements GSYVideoGLView.AbstractC11717a {

    /* renamed from: a */
    private float f39858a;

    public C11692i(float f) {
        this.f39858a = 0.0f;
        f = f < 0.0f ? 0.0f : f;
        this.f39858a = f > 1.0f ? 1.0f : f;
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView.AbstractC11717a
    /* renamed from: a */
    public String mo32910a(GLSurfaceView gLSurfaceView) {
        float f;
        return "#extension GL_OES_EGL_image_external : require\nprecision mediump float;\nuniform samplerExternalOES sTexture;\n float mult;\n float igamma;\nvarying vec2 vTextureCoord;\nvoid main()\n{\n" + ("mult = " + (1.0f / (((1.0f - this.f39858a) * 0.7f) + 0.3f)) + ";\n") + ("igamma = " + (1.0f / ((0.7f * f) + 0.3f)) + ";\n") + "  const vec3 color_weights = vec3(0.25, 0.5, 0.25);\n  vec4 color = texture2D(sTexture, vTextureCoord);\n  float lightmask = dot(color.rgb, color_weights);\n  float backmask = (1.0 - lightmask);\n  vec3 ones = vec3(1.0, 1.0, 1.0);\n  vec3 diff = pow(mult * color.rgb, igamma * ones) - color.rgb;\n  diff = min(diff, 1.0);\n  vec3 new_color = min(color.rgb + diff * backmask, 1.0);\n  gl_FragColor = vec4(new_color, color.a);\n}\n";
    }
}
