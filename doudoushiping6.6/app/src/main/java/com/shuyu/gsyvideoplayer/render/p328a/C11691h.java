package com.shuyu.gsyvideoplayer.render.p328a;

import android.graphics.Color;
import android.opengl.GLSurfaceView;
import android.support.p019v4.view.InputDeviceCompat;
import com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView;

/* renamed from: com.shuyu.gsyvideoplayer.render.a.h */
/* loaded from: classes4.dex */
public class C11691h implements GSYVideoGLView.AbstractC11717a {

    /* renamed from: a */
    private int f39856a;

    /* renamed from: b */
    private int f39857b;

    public C11691h(int i, int i2) {
        this.f39856a = -65281;
        this.f39857b = InputDeviceCompat.SOURCE_ANY;
        this.f39856a = i;
        this.f39857b = i2;
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView.AbstractC11717a
    /* renamed from: a */
    public String mo32910a(GLSurfaceView gLSurfaceView) {
        float[] fArr = {Color.red(this.f39856a) / 255.0f, Color.green(this.f39856a) / 255.0f, Color.blue(this.f39856a) / 255.0f};
        float[] fArr2 = {Color.red(this.f39857b) / 255.0f, Color.green(this.f39857b) / 255.0f, Color.blue(this.f39857b) / 255.0f};
        String[] strArr = {"first[0] = " + fArr[0] + ";\n", "first[1] = " + fArr[1] + ";\n", "first[2] = " + fArr[2] + ";\n"};
        String[] strArr2 = {"second[0] = " + fArr2[0] + ";\n", "second[1] = " + fArr2[1] + ";\n", "second[2] = " + fArr2[2] + ";\n"};
        return "#extension GL_OES_EGL_image_external : require\nprecision mediump float;\nuniform samplerExternalOES sTexture;\n vec3 first;\n vec3 second;\nvarying vec2 vTextureCoord;\nvoid main() {\n" + strArr[0] + strArr[1] + strArr[2] + strArr2[0] + strArr2[1] + strArr2[2] + "  vec4 color = texture2D(sTexture, vTextureCoord);\n  float energy = (color.r + color.g + color.b) * 0.3333;\n  vec3 new_color = (1.0 - energy) * first + energy * second;\n  gl_FragColor = vec4(new_color.rgb, color.a);\n}\n";
    }
}
