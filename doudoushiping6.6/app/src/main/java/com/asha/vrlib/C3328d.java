package com.asha.vrlib;

import android.content.Context;
import android.opengl.GLES20;
import com.asha.vrlib.common.C3323b;

/* renamed from: com.asha.vrlib.d */
/* loaded from: classes2.dex */
public class C3328d {

    /* renamed from: a */
    private int f9924a;

    /* renamed from: b */
    private int f9925b;

    /* renamed from: c */
    private int f9926c;

    /* renamed from: d */
    private int f9927d;

    /* renamed from: e */
    private int f9928e;

    /* renamed from: f */
    private int f9929f;

    /* renamed from: g */
    private int f9930g;

    /* renamed from: h */
    private int f9931h;

    /* renamed from: i */
    private int f9932i;

    /* renamed from: j */
    private int f9933j;

    public C3328d(int i) {
        this.f9933j = i;
    }

    /* renamed from: a */
    public void m60851a(Context context) {
        this.f9929f = C3323b.m60881a(C3323b.m60880a(35633, m60849b(context)), C3323b.m60880a(35632, m60847c(context)), new String[]{"a_Position", "a_TexCoordinate"});
        this.f9924a = GLES20.glGetUniformLocation(this.f9929f, "u_MVPMatrix");
        this.f9925b = GLES20.glGetUniformLocation(this.f9929f, "u_MVMatrix");
        this.f9926c = GLES20.glGetUniformLocation(this.f9929f, "u_Texture");
        this.f9927d = GLES20.glGetAttribLocation(this.f9929f, "a_Position");
        this.f9928e = GLES20.glGetAttribLocation(this.f9929f, "a_TexCoordinate");
        this.f9930g = GLES20.glGetUniformLocation(this.f9929f, "u_STMatrix");
        this.f9931h = GLES20.glGetUniformLocation(this.f9929f, "u_UseSTM");
        this.f9932i = GLES20.glGetUniformLocation(this.f9929f, "u_IsSkybox");
    }

    /* renamed from: b */
    protected String m60849b(Context context) {
        return C3323b.m60878a(context, C3281R.raw.per_pixel_vertex_shader);
    }

    /* renamed from: c */
    protected String m60847c(Context context) {
        return C3329a.m60840a(context, this.f9933j);
    }

    /* renamed from: a */
    public void m60852a() {
        GLES20.glUseProgram(this.f9929f);
    }

    /* renamed from: b */
    public int m60850b() {
        return this.f9924a;
    }

    /* renamed from: c */
    public int m60848c() {
        return this.f9925b;
    }

    /* renamed from: d */
    public int m60846d() {
        return this.f9926c;
    }

    /* renamed from: e */
    public int m60845e() {
        return this.f9927d;
    }

    /* renamed from: f */
    public int m60844f() {
        return this.f9930g;
    }

    /* renamed from: g */
    public int m60843g() {
        return this.f9931h;
    }

    /* renamed from: h */
    public int m60842h() {
        return this.f9932i;
    }

    /* renamed from: i */
    public int m60841i() {
        return this.f9928e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.asha.vrlib.d$a */
    /* loaded from: classes2.dex */
    public static class C3329a {
        private C3329a() {
        }

        /* renamed from: a */
        static String m60840a(Context context, int i) {
            int i2;
            if (i == 1) {
                i2 = C3281R.raw.per_pixel_fragment_shader_bitmap;
            } else if (i == 2) {
                i2 = C3281R.raw.per_pixel_fragment_shader_bitmap_fbo;
            } else if (i != 3) {
                i2 = C3281R.raw.per_pixel_fragment_shader;
            } else {
                i2 = C3281R.raw.per_pixel_fragment_shader_cubemap;
            }
            return C3323b.m60878a(context, i2);
        }
    }
}
