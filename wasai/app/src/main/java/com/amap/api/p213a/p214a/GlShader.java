package com.amap.api.p213a.p214a;

import android.opengl.GLES20;

/* renamed from: com.amap.api.a.a.cy */
/* loaded from: classes.dex */
public class GlShader {

    /* renamed from: a */
    private boolean f9209a;

    /* renamed from: d */
    public int f9210d;

    /* renamed from: e */
    public int f9211e;

    /* renamed from: f */
    public int f9212f;

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public boolean m15682a(String str, String str2) {
        this.f9210d = m15679b(str, str2);
        return this.f9210d != 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public boolean m15683a(String str) {
        this.f9210d = m15676d(str);
        return this.f9210d != 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public int m15680b(String str) {
        return GLES20.glGetAttribLocation(this.f9210d, str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: c */
    public int m15677c(String str) {
        return GLES20.glGetUniformLocation(this.f9210d, str);
    }

    /* renamed from: a */
    public void m15685a() {
        GLES20.glUseProgram(this.f9210d);
    }

    /* renamed from: d */
    public int m15676d(String str) {
        String str2 = "amap_sdk_shaders/" + str;
        String a = AndroidAssets.m15579a(str2);
        if (a != null) {
            int indexOf = a.indexOf(36);
            if (indexOf < 0 || a.charAt(indexOf + 1) != '$') {
                throw new IllegalArgumentException("not a shader file " + str2);
            }
            return m15679b(a.substring(0, indexOf), a.substring(indexOf + 2));
        }
        throw new IllegalArgumentException("shader file not found: " + str2);
    }

    /* renamed from: b */
    public int m15679b(String str, String str2) {
        this.f9211e = m15684a(35633, str);
        this.f9212f = m15684a(35632, str2);
        int glCreateProgram = GLES20.glCreateProgram();
        GLES20.glAttachShader(glCreateProgram, this.f9211e);
        GLES20.glAttachShader(glCreateProgram, this.f9212f);
        GLES20.glLinkProgram(glCreateProgram);
        return glCreateProgram;
    }

    /* renamed from: a */
    public int m15684a(int i, String str) {
        int glCreateShader = GLES20.glCreateShader(i);
        GLES20.glShaderSource(glCreateShader, str);
        GLES20.glCompileShader(glCreateShader);
        return glCreateShader;
    }

    /* renamed from: b */
    public void m15681b() {
        int i = this.f9210d;
        if (i >= 0) {
            GLES20.glDeleteProgram(i);
        }
        int i2 = this.f9211e;
        if (i2 >= 0) {
            GLES20.glDeleteShader(i2);
        }
        int i3 = this.f9212f;
        if (i3 >= 0) {
            GLES20.glDeleteShader(i3);
        }
        this.f9209a = true;
    }

    /* renamed from: c */
    public boolean m15678c() {
        return this.f9209a;
    }
}
