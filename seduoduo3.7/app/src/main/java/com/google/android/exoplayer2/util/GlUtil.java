package com.google.android.exoplayer2.util;

import android.content.Context;
import android.opengl.EGL14;
import android.opengl.GLES20;
import android.opengl.GLU;
import android.text.TextUtils;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;

/* loaded from: classes.dex */
public final class GlUtil {

    /* loaded from: classes.dex */
    public static final class Attribute {
    }

    /* loaded from: classes.dex */
    public static final class Uniform {
    }

    /* renamed from: a */
    public static boolean m25627a(Context context) {
        String eglQueryString;
        int i = Util.f19577a;
        if (i < 24) {
            return false;
        }
        if (i >= 26 || (!"samsung".equals(Util.f19579c) && !"XT1650".equals(Util.f19580d))) {
            return (Util.f19577a >= 26 || context.getPackageManager().hasSystemFeature("android.hardware.vr.high_performance")) && (eglQueryString = EGL14.eglQueryString(EGL14.eglGetDisplay(0), 12373)) != null && eglQueryString.contains("EGL_EXT_protected_content");
        }
        return false;
    }

    /* renamed from: b */
    public static int m25622b() {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, IntBuffer.wrap(iArr));
        GLES20.glBindTexture(36197, iArr[0]);
        GLES20.glTexParameteri(36197, 10241, 9729);
        GLES20.glTexParameteri(36197, 10240, 9729);
        GLES20.glTexParameteri(36197, 10242, 33071);
        GLES20.glTexParameteri(36197, 10243, 33071);
        m25630a();
        return iArr[0];
    }

    /* renamed from: c */
    public static boolean m25621c() {
        String eglQueryString;
        return Util.f19577a >= 17 && (eglQueryString = EGL14.eglQueryString(EGL14.eglGetDisplay(0), 12373)) != null && eglQueryString.contains("EGL_KHR_surfaceless_context");
    }

    /* renamed from: a */
    public static void m25630a() {
        while (true) {
            int glGetError = GLES20.glGetError();
            if (glGetError != 0) {
                String valueOf = String.valueOf(GLU.gluErrorString(glGetError));
                Log.m25596b("GlUtil", valueOf.length() != 0 ? "glError ".concat(valueOf) : new String("glError "));
            } else {
                return;
            }
        }
    }

    /* renamed from: a */
    public static int m25623a(String[] strArr, String[] strArr2) {
        return m25625a(TextUtils.join("\n", strArr), TextUtils.join("\n", strArr2));
    }

    /* renamed from: a */
    public static int m25625a(String str, String str2) {
        int glCreateProgram = GLES20.glCreateProgram();
        m25630a();
        m25628a(35633, str, glCreateProgram);
        m25628a(35632, str2, glCreateProgram);
        GLES20.glLinkProgram(glCreateProgram);
        int[] iArr = {0};
        GLES20.glGetProgramiv(glCreateProgram, 35714, iArr, 0);
        if (iArr[0] != 1) {
            String valueOf = String.valueOf(GLES20.glGetProgramInfoLog(glCreateProgram));
            m25626a(valueOf.length() != 0 ? "Unable to link shader program: \n".concat(valueOf) : new String("Unable to link shader program: \n"));
        }
        m25630a();
        return glCreateProgram;
    }

    /* renamed from: a */
    public static FloatBuffer m25624a(float[] fArr) {
        return (FloatBuffer) m25629a(fArr.length).put(fArr).flip();
    }

    /* renamed from: a */
    public static FloatBuffer m25629a(int i) {
        return ByteBuffer.allocateDirect(i * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
    }

    /* renamed from: a */
    public static void m25628a(int i, String str, int i2) {
        int glCreateShader = GLES20.glCreateShader(i);
        GLES20.glShaderSource(glCreateShader, str);
        GLES20.glCompileShader(glCreateShader);
        int[] iArr = {0};
        GLES20.glGetShaderiv(glCreateShader, 35713, iArr, 0);
        if (iArr[0] != 1) {
            String glGetShaderInfoLog = GLES20.glGetShaderInfoLog(glCreateShader);
            StringBuilder sb = new StringBuilder(String.valueOf(glGetShaderInfoLog).length() + 10 + String.valueOf(str).length());
            sb.append(glGetShaderInfoLog);
            sb.append(", source: ");
            sb.append(str);
            m25626a(sb.toString());
        }
        GLES20.glAttachShader(i2, glCreateShader);
        GLES20.glDeleteShader(glCreateShader);
        m25630a();
    }

    /* renamed from: a */
    public static void m25626a(String str) {
        Log.m25596b("GlUtil", str);
    }
}
