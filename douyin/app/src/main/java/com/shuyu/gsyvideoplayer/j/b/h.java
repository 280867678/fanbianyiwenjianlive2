package com.shuyu.gsyvideoplayer.j.b;

import android.graphics.Color;
import android.opengl.GLSurfaceView;
import androidx.core.view.i;
import com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView;

/* compiled from: DuotoneEffect.java */
/* loaded from: classes2.dex */
public class h implements GSYVideoGLView.c {

    /* renamed from: a  reason: collision with root package name */
    private int f9485a;

    /* renamed from: b  reason: collision with root package name */
    private int f9486b;

    public h(int i, int i2) {
        this.f9485a = -65281;
        this.f9486b = i.u;
        this.f9485a = i;
        this.f9486b = i2;
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView.c
    public String a(GLSurfaceView gLSurfaceView) {
        float[] fArr = {Color.red(this.f9485a) / 255.0f, Color.green(this.f9485a) / 255.0f, Color.blue(this.f9485a) / 255.0f};
        float[] fArr2 = {Color.red(this.f9486b) / 255.0f, Color.green(this.f9486b) / 255.0f, Color.blue(this.f9486b) / 255.0f};
        String[] strArr = {"first[0] = " + fArr[0] + ";\n", "first[1] = " + fArr[1] + ";\n", "first[2] = " + fArr[2] + ";\n"};
        String[] strArr2 = {"second[0] = " + fArr2[0] + ";\n", "second[1] = " + fArr2[1] + ";\n", "second[2] = " + fArr2[2] + ";\n"};
        return "#extension GL_OES_EGL_image_external : require\nprecision mediump float;\nuniform samplerExternalOES sTexture;\n vec3 first;\n vec3 second;\nvarying vec2 vTextureCoord;\nvoid main() {\n" + strArr[0] + strArr[1] + strArr[2] + strArr2[0] + strArr2[1] + strArr2[2] + "  vec4 color = texture2D(sTexture, vTextureCoord);\n  float energy = (color.r + color.g + color.b) * 0.3333;\n  vec3 new_color = (1.0 - energy) * first + energy * second;\n  gl_FragColor = vec4(new_color.rgb, color.a);\n}\n";
    }
}
