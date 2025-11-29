package com.shuyu.gsyvideoplayer.render.p298a;

import android.graphics.Color;
import android.opengl.GLSurfaceView;
import androidx.core.view.InputDeviceCompat;
import com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView;

/* renamed from: com.shuyu.gsyvideoplayer.render.a.h */
/* loaded from: classes2.dex */
public class DuotoneEffect implements GSYVideoGLView.AbstractC5681a {

    /* renamed from: a */
    private int f30347a;

    /* renamed from: b */
    private int f30348b;

    public DuotoneEffect(int i, int i2) {
        this.f30347a = -65281;
        this.f30348b = InputDeviceCompat.f4092u;
        this.f30347a = i;
        this.f30348b = i2;
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView.AbstractC5681a
    /* renamed from: a */
    public String mo5212a(GLSurfaceView gLSurfaceView) {
        float[] fArr = {Color.red(this.f30347a) / 255.0f, Color.green(this.f30347a) / 255.0f, Color.blue(this.f30347a) / 255.0f};
        float[] fArr2 = {Color.red(this.f30348b) / 255.0f, Color.green(this.f30348b) / 255.0f, Color.blue(this.f30348b) / 255.0f};
        String[] strArr = {"first[0] = " + fArr[0] + ";\n", "first[1] = " + fArr[1] + ";\n", "first[2] = " + fArr[2] + ";\n"};
        String[] strArr2 = {"second[0] = " + fArr2[0] + ";\n", "second[1] = " + fArr2[1] + ";\n", "second[2] = " + fArr2[2] + ";\n"};
        return "#extension GL_OES_EGL_image_external : require\nprecision mediump float;\nuniform samplerExternalOES sTexture;\n vec3 first;\n vec3 second;\nvarying vec2 vTextureCoord;\nvoid main() {\n" + strArr[0] + strArr[1] + strArr[2] + strArr2[0] + strArr2[1] + strArr2[2] + "  vec4 color = texture2D(sTexture, vTextureCoord);\n  float energy = (color.r + color.g + color.b) * 0.3333;\n  vec3 new_color = (1.0 - energy) * first + energy * second;\n  gl_FragColor = vec4(new_color.rgb, color.a);\n}\n";
    }
}
