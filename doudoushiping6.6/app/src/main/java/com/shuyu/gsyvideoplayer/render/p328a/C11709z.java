package com.shuyu.gsyvideoplayer.render.p328a;

import android.opengl.GLSurfaceView;
import com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView;

/* renamed from: com.shuyu.gsyvideoplayer.render.a.z */
/* loaded from: classes4.dex */
public class C11709z implements GSYVideoGLView.AbstractC11717a {

    /* renamed from: c */
    private float f39883c;

    /* renamed from: a */
    private int f39881a = 0;

    /* renamed from: b */
    private int f39882b = 0;

    /* renamed from: d */
    private final float f39884d = 0.85f;

    public C11709z(float f) {
        this.f39883c = 0.0f;
        f = f < 0.0f ? 0.0f : f;
        this.f39883c = f > 1.0f ? 1.0f : f;
    }

    /* renamed from: b */
    private void m32959b(GLSurfaceView gLSurfaceView) {
        this.f39881a = gLSurfaceView.getWidth();
        this.f39882b = gLSurfaceView.getHeight();
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView.AbstractC11717a
    /* renamed from: a */
    public String mo32910a(GLSurfaceView gLSurfaceView) {
        m32959b(gLSurfaceView);
        float[] fArr = new float[2];
        int i = this.f39881a;
        int i2 = this.f39882b;
        if (i > i2) {
            fArr[0] = 1.0f;
            fArr[1] = i2 / i;
        } else {
            fArr[0] = i / i2;
            fArr[1] = 1.0f;
        }
        String[] strArr = {"scale[0] = " + fArr[0] + ";\n", "scale[1] = " + fArr[1] + ";\n"};
        return "#extension GL_OES_EGL_image_external : require\nprecision mediump float;\nuniform samplerExternalOES sTexture;\n float range;\n float inv_max_dist;\n float shade;\n vec2 scale;\nvarying vec2 vTextureCoord;\nvoid main() {\n" + strArr[0] + strArr[1] + ("inv_max_dist = " + (1.0f / (((float) Math.sqrt((fArr[0] * fArr[0]) + (fArr[1] * fArr[1]))) * 0.5f)) + ";\n") + "shade = 0.85;\n" + ("range = " + (1.3f - (((float) Math.sqrt((double) this.f39883c)) * 0.7f)) + ";\n") + "  const float slope = 20.0;\n  vec2 coord = vTextureCoord - vec2(0.5, 0.5);\n  float dist = length(coord * scale);\n  float lumen = shade / (1.0 + exp((dist * inv_max_dist - range) * slope)) + (1.0 - shade);\n  vec4 color = texture2D(sTexture, vTextureCoord);\n  gl_FragColor = vec4(color.rgb * lumen, color.a);\n}\n";
    }
}
