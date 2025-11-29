package p063c.p118i.p119a.p120a.p165p2;

import android.content.Context;
import android.opengl.EGL14;
import android.opengl.GLES20;
import android.opengl.GLU;
import android.text.TextUtils;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;

/* renamed from: c.i.a.a.p2.q */
/* loaded from: classes.dex */
public final class C2477q {
    /* renamed from: a */
    private static void m17351a(int i, String str, int i2) {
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
            m17342j(sb.toString());
        }
        GLES20.glAttachShader(i2, glCreateShader);
        GLES20.glDeleteShader(glCreateShader);
        m17350b();
    }

    /* renamed from: b */
    public static void m17350b() {
        while (true) {
            int glGetError = GLES20.glGetError();
            if (glGetError != 0) {
                String valueOf = String.valueOf(GLU.gluErrorString(glGetError));
                C2485u.m17301c("GlUtil", valueOf.length() != 0 ? "glError ".concat(valueOf) : new String("glError "));
            } else {
                return;
            }
        }
    }

    /* renamed from: c */
    public static int m17349c(String str, String str2) {
        int glCreateProgram = GLES20.glCreateProgram();
        m17350b();
        m17351a(35633, str, glCreateProgram);
        m17351a(35632, str2, glCreateProgram);
        GLES20.glLinkProgram(glCreateProgram);
        int[] iArr = {0};
        GLES20.glGetProgramiv(glCreateProgram, 35714, iArr, 0);
        if (iArr[0] != 1) {
            String valueOf = String.valueOf(GLES20.glGetProgramInfoLog(glCreateProgram));
            m17342j(valueOf.length() != 0 ? "Unable to link shader program: \n".concat(valueOf) : new String("Unable to link shader program: \n"));
        }
        m17350b();
        return glCreateProgram;
    }

    /* renamed from: d */
    public static int m17348d(String[] strArr, String[] strArr2) {
        return m17349c(TextUtils.join("\n", strArr), TextUtils.join("\n", strArr2));
    }

    /* renamed from: e */
    public static FloatBuffer m17347e(int i) {
        return ByteBuffer.allocateDirect(i * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
    }

    /* renamed from: f */
    public static FloatBuffer m17346f(float[] fArr) {
        return (FloatBuffer) m17347e(fArr.length).put(fArr).flip();
    }

    /* renamed from: g */
    public static int m17345g() {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, IntBuffer.wrap(iArr));
        GLES20.glBindTexture(36197, iArr[0]);
        GLES20.glTexParameteri(36197, 10241, 9729);
        GLES20.glTexParameteri(36197, 10240, 9729);
        GLES20.glTexParameteri(36197, 10242, 33071);
        GLES20.glTexParameteri(36197, 10243, 33071);
        m17350b();
        return iArr[0];
    }

    /* renamed from: h */
    public static boolean m17344h(Context context) {
        String eglQueryString;
        int i = C2476p0.f10472a;
        if (i < 24) {
            return false;
        }
        if (i < 26 && ("samsung".equals(C2476p0.f10474c) || "XT1650".equals(C2476p0.f10475d))) {
            return false;
        }
        return (i >= 26 || context.getPackageManager().hasSystemFeature("android.hardware.vr.high_performance")) && (eglQueryString = EGL14.eglQueryString(EGL14.eglGetDisplay(0), 12373)) != null && eglQueryString.contains("EGL_EXT_protected_content");
    }

    /* renamed from: i */
    public static boolean m17343i() {
        String eglQueryString;
        return C2476p0.f10472a >= 17 && (eglQueryString = EGL14.eglQueryString(EGL14.eglGetDisplay(0), 12373)) != null && eglQueryString.contains("EGL_KHR_surfaceless_context");
    }

    /* renamed from: j */
    private static void m17342j(String str) {
        C2485u.m17301c("GlUtil", str);
    }
}
