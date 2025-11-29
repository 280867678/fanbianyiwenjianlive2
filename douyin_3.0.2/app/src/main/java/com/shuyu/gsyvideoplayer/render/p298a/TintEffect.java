package com.shuyu.gsyvideoplayer.render.p298a;

import android.graphics.Color;
import android.opengl.GLSurfaceView;
import com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView;

/* renamed from: com.shuyu.gsyvideoplayer.render.a.y */
/* loaded from: classes2.dex */
public class TintEffect implements GSYVideoGLView.AbstractC5681a {

    /* renamed from: a */
    private int f30371a;

    public TintEffect(int i) {
        this.f30371a = -16776961;
        this.f30371a = i;
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView.AbstractC5681a
    /* renamed from: a */
    public String mo5212a(GLSurfaceView gLSurfaceView) {
        float[] fArr = {0.21f, 0.71f, 0.07f};
        String[] strArr = {"color_ratio[0] = " + fArr[0] + ";\n", "color_ratio[1] = " + fArr[1] + ";\n", "color_ratio[2] = " + fArr[2] + ";\n"};
        float[] fArr2 = {((float) Color.red(this.f30371a)) / 255.0f, ((float) Color.green(this.f30371a)) / 255.0f, ((float) Color.blue(this.f30371a)) / 255.0f};
        String[] strArr2 = {"tint[0] = " + fArr2[0] + ";\n", "tint[1] = " + fArr2[1] + ";\n", "tint[2] = " + fArr2[2] + ";\n"};
        return "#extension GL_OES_EGL_image_external : require\nprecision mediump float;\nuniform samplerExternalOES sTexture;\n vec3 tint;\n vec3 color_ratio;\nvarying vec2 vTextureCoord;\nvoid main() {\n" + strArr[0] + strArr[1] + strArr[2] + strArr2[0] + strArr2[1] + strArr2[2] + "  vec4 color = texture2D(sTexture, vTextureCoord);\n  float avg_color = dot(color_ratio, color.rgb);\n  vec3 new_color = min(0.8 * avg_color + 0.2 * tint, 1.0);\n  gl_FragColor = vec4(new_color.rgb, color.a);\n}\n";
    }
}
