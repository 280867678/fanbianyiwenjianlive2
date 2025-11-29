package com.shuyu.gsyvideoplayer.j.b;

import android.opengl.GLSurfaceView;
import com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView;
import java.util.Date;
import java.util.Random;

/* compiled from: GrainEffect.java */
/* loaded from: classes2.dex */
public class l implements GSYVideoGLView.c {

    /* renamed from: a  reason: collision with root package name */
    private int f9493a;

    /* renamed from: b  reason: collision with root package name */
    private int f9494b;

    /* renamed from: c  reason: collision with root package name */
    private float f9495c;

    /* renamed from: d  reason: collision with root package name */
    private Random f9496d;

    public l(float f) {
        f = f < 0.0f ? 0.0f : f;
        this.f9495c = f > 1.0f ? 1.0f : f;
    }

    private void b(GLSurfaceView gLSurfaceView) {
        this.f9493a = gLSurfaceView.getWidth();
        this.f9494b = gLSurfaceView.getHeight();
        this.f9496d = new Random(new Date().getTime());
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView.c
    public String a(GLSurfaceView gLSurfaceView) {
        b(gLSurfaceView);
        float[] fArr = {this.f9496d.nextFloat(), this.f9496d.nextFloat()};
        String[] strArr = {"seed[0] = " + fArr[0] + ";\n", "seed[1] = " + fArr[1] + ";\n"};
        return "#extension GL_OES_EGL_image_external : require\nprecision mediump float;\n vec2 seed;\nvarying vec2 vTextureCoord;\nuniform samplerExternalOES tex_sampler_0;\nuniform samplerExternalOES tex_sampler_1;\nfloat scale;\n float stepX;\n float stepY;\nfloat rand(vec2 loc) {\n  float theta1 = dot(loc, vec2(0.9898, 0.233));\n  float theta2 = dot(loc, vec2(12.0, 78.0));\n  float value = cos(theta1) * sin(theta2) + sin(theta1) * cos(theta2);\n  float temp = mod(197.0 * value, 1.0) + value;\n  float part1 = mod(220.0 * temp, 1.0) + temp;\n  float part2 = value * 0.5453;\n  float part3 = cos(theta1 + theta2) * 0.43758;\n  float sum = (part1 + part2 + part3);\n  return fract(sum)*scale;\n}\nvoid main() {\n" + strArr[0] + strArr[1] + ("scale = " + this.f9495c + ";\n") + ("stepX = " + (0.5f / this.f9493a) + ";\n") + ("stepY = " + (0.5f / ((float) this.f9494b)) + ";\n") + "  float noise = texture2D(tex_sampler_1, vTextureCoord + vec2(-stepX, -stepY)).r * 0.224;\n  noise += texture2D(tex_sampler_1, vTextureCoord + vec2(-stepX, stepY)).r * 0.224;\n  noise += texture2D(tex_sampler_1, vTextureCoord + vec2(stepX, -stepY)).r * 0.224;\n  noise += texture2D(tex_sampler_1, vTextureCoord + vec2(stepX, stepY)).r * 0.224;\n  noise += 0.4448;\n  noise *= scale;\n  vec4 color = texture2D(tex_sampler_0, vTextureCoord);\n  float energy = 0.33333 * color.r + 0.33333 * color.g + 0.33333 * color.b;\n  float mask = (1.0 - sqrt(energy));\n  float weight = 1.0 - 1.333 * mask * noise;\n  gl_FragColor = vec4(color.rgb * weight, color.a);\n  gl_FragColor = gl_FragColor+vec4(rand(vTextureCoord + seed), rand(vTextureCoord + seed),rand(vTextureCoord + seed),1);\n}\n";
    }
}
