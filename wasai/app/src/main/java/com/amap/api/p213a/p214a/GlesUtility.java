package com.amap.api.p213a.p214a;

import android.graphics.Color;
import android.opengl.GLES20;
import android.util.Log;
import android.view.SurfaceHolder;
import com.amap.api.p213a.p214a.GlShaderManager;
import com.autonavi.amap.mapcore.AMapNativeRenderer;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;

/* renamed from: com.amap.api.a.a.dv */
/* loaded from: classes.dex */
public class GlesUtility {
    /* renamed from: a */
    public static void m15547a(String str) {
        int glGetError = GLES20.glGetError();
        if (glGetError != 0) {
            Log.e("amap", str + ": glError " + glGetError);
            throw new RuntimeException(str + ": glError " + glGetError);
        }
    }

    /* renamed from: a */
    public static void m15549a(GlShaderManager.C2016e eVar, int i, int i2, FloatBuffer floatBuffer, float f, FloatBuffer floatBuffer2, int i3, int i4, float[] fArr) {
        m15546b(eVar, 4, i, floatBuffer2, 1.0f, i4, fArr);
        m15546b(eVar, 2, i2, floatBuffer, f, i3, fArr);
    }

    /* renamed from: a */
    public static void m15551a(GlShaderManager.C2016e eVar, int i, int i2, FloatBuffer floatBuffer, float f, int i3, float[] fArr, float f2, int i4) {
        m15546b(eVar, 6, i, floatBuffer, 1.0f, i3, fArr);
        m15545b(eVar, i, i2, floatBuffer, f, i3, fArr, f2, i4);
    }

    /* renamed from: b */
    public static void m15545b(GlShaderManager.C2016e eVar, int i, int i2, FloatBuffer floatBuffer, float f, int i3, float[] fArr, float f2, int i4) {
        if (i4 != -1) {
            m15550a(eVar, i, i2, floatBuffer, f * f2, i3, fArr, i4);
        } else {
            m15552a(eVar, i, i2, floatBuffer, f, i3, fArr);
        }
    }

    /* renamed from: b */
    public static void m15544b(GlShaderManager.C2016e eVar, int i, int i2, FloatBuffer floatBuffer, float f, FloatBuffer floatBuffer2, int i3, int i4, float[] fArr) {
        m15546b(eVar, 2, i2, floatBuffer, f, i3, fArr);
    }

    /* renamed from: a */
    private static void m15550a(GlShaderManager.C2016e eVar, int i, int i2, FloatBuffer floatBuffer, float f, int i3, float[] fArr, int i4) {
        try {
            float alpha = Color.alpha(i2) / 255.0f;
            float red = Color.red(i2) / 255.0f;
            float green = Color.green(i2) / 255.0f;
            float blue = Color.blue(i2) / 255.0f;
            if (i3 >= 3) {
                int i5 = (i3 - 2) * 3;
                if (floatBuffer != null && floatBuffer.limit() >= i5 + 3) {
                    float[] fArr2 = new float[i5];
                    for (int i6 = 0; i6 < i5; i6++) {
                        fArr2[i6] = floatBuffer.get(i6 + 3);
                    }
                    AMapNativeRenderer.nativeDrawLineByTextureID(fArr2, fArr2.length, f, i4, red, green, blue, alpha, 0.0f, true, true, false, fArr, 3, 0);
                }
            }
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "GlesUtility", "drawCircleLine");
        }
    }

    /* renamed from: a */
    private static void m15552a(GlShaderManager.C2016e eVar, int i, int i2, FloatBuffer floatBuffer, float f, int i3, float[] fArr) {
        m15553a(eVar, 2, i2, floatBuffer, f, 1, i3 - 1, fArr);
    }

    /* renamed from: b */
    private static void m15546b(GlShaderManager.C2016e eVar, int i, int i2, FloatBuffer floatBuffer, float f, int i3, float[] fArr) {
        m15553a(eVar, i, i2, floatBuffer, f, 0, i3, fArr);
    }

    /* renamed from: a */
    private static void m15553a(GlShaderManager.C2016e eVar, int i, int i2, FloatBuffer floatBuffer, float f, int i3, int i4, float[] fArr) {
        if (f != 0.0f && eVar != null) {
            eVar.m15685a();
            GLES20.glEnable(3042);
            GLES20.glDisable(2929);
            GLES20.glBlendFunc(770, 771);
            float[] fArr2 = {Color.red(i2) / 255.0f, Color.green(i2) / 255.0f, Color.blue(i2) / 255.0f, Color.alpha(i2) / 255.0f};
            GLES20.glLineWidth(f);
            GLES20.glEnableVertexAttribArray(eVar.f9244b);
            GLES20.glVertexAttribPointer(eVar.f9244b, 3, 5126, false, 0, (Buffer) floatBuffer);
            GLES20.glUniform4fv(eVar.f9245c, 1, fArr2, 0);
            GLES20.glUniformMatrix4fv(eVar.f9243a, 1, false, fArr, 0);
            GLES20.glDrawArrays(i, i3, i4);
            GLES20.glDisableVertexAttribArray(eVar.f9244b);
            GLES20.glDisable(3042);
            GLES20.glUseProgram(0);
        }
    }

    /* renamed from: a */
    public static void m15548a(IGLSurfaceView lnVar, int i, int i2, int i3, int i4, int i5, int i6) {
        SurfaceHolder holder;
        if (i4 > 0 && (holder = lnVar.getHolder()) != null) {
            holder.setFormat(-3);
        }
        lnVar.mo13877a(new C2035b());
        lnVar.mo13878a(new C2034a(i, i2, i3, i4, i5, i6));
    }

    /* compiled from: GlesUtility.java */
    /* renamed from: com.amap.api.a.a.dv$b */
    /* loaded from: classes.dex */
    public static class C2035b extends GlMapSurfaceEglContextFactory {
        @Override // com.amap.api.p213a.p214a.GlMapSurfaceEglContextFactory, android.opengl.GLSurfaceView.EGLContextFactory, com.amap.api.p213a.p214a.GLTextureView.AbstractC2194f
        public EGLContext createContext(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig) {
            try {
                return egl10.eglCreateContext(eGLDisplay, eGLConfig, EGL10.EGL_NO_CONTEXT, new int[]{12440, 2, 12344});
            } catch (Throwable th) {
                th.printStackTrace();
                return null;
            }
        }

        @Override // com.amap.api.p213a.p214a.GlMapSurfaceEglContextFactory, android.opengl.GLSurfaceView.EGLContextFactory, com.amap.api.p213a.p214a.GLTextureView.AbstractC2194f
        public void destroyContext(EGL10 egl10, EGLDisplay eGLDisplay, EGLContext eGLContext) {
            egl10.eglDestroyContext(eGLDisplay, eGLContext);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: GlesUtility.java */
    /* renamed from: com.amap.api.a.a.dv$c */
    /* loaded from: classes.dex */
    public static class C2036c {

        /* renamed from: a */
        public int[] f9371a;

        /* renamed from: b */
        public int[] f9372b;

        private C2036c() {
            this.f9371a = null;
            this.f9372b = new int[1];
        }
    }

    /* compiled from: GlesUtility.java */
    /* renamed from: com.amap.api.a.a.dv$a */
    /* loaded from: classes.dex */
    public static class C2034a extends GLMapSurfaceConfigChooser {

        /* renamed from: g */
        private static int f9363g = 4;

        /* renamed from: a */
        protected int f9364a;

        /* renamed from: b */
        protected int f9365b;

        /* renamed from: c */
        protected int f9366c;

        /* renamed from: d */
        protected int f9367d;

        /* renamed from: e */
        protected int f9368e;

        /* renamed from: f */
        protected int f9369f;

        /* renamed from: h */
        private int[] f9370h = new int[1];

        public C2034a(int i, int i2, int i3, int i4, int i5, int i6) {
            this.f9364a = i;
            this.f9365b = i2;
            this.f9366c = i3;
            this.f9367d = i4;
            this.f9368e = i5;
            this.f9369f = i6;
        }

        /* renamed from: a */
        private int[] m15543a(int i, boolean z) {
            return i == 2 ? new int[]{12324, this.f9364a, 12323, this.f9365b, 12322, this.f9366c, 12321, this.f9367d, 12325, this.f9368e, 12326, this.f9369f, 12338, z ? 1 : 0, 12352, f9363g, 12344} : z ? new int[]{12324, this.f9364a, 12323, this.f9365b, 12322, this.f9366c, 12338, 1, 12344} : new int[]{12324, this.f9364a, 12323, this.f9365b, 12322, this.f9366c, 12344};
        }

        /* renamed from: a */
        private C2036c m15542a(EGL10 egl10, EGLDisplay eGLDisplay) {
            C2036c cVar = new C2036c();
            cVar.f9371a = m15543a(2, true);
            egl10.eglChooseConfig(eGLDisplay, cVar.f9371a, null, 0, cVar.f9372b);
            if (cVar.f9372b[0] <= 0) {
                cVar.f9371a = m15543a(2, false);
                egl10.eglChooseConfig(eGLDisplay, cVar.f9371a, null, 0, cVar.f9372b);
                if (cVar.f9372b[0] <= 0) {
                    return null;
                }
            }
            return cVar;
        }

        @Override // com.amap.api.p213a.p214a.GLMapSurfaceConfigChooser, android.opengl.GLSurfaceView.EGLConfigChooser, com.amap.api.p213a.p214a.GLTextureView.AbstractC2193e
        public EGLConfig chooseConfig(EGL10 egl10, EGLDisplay eGLDisplay) {
            C2036c a = m15542a(egl10, eGLDisplay);
            if (a == null || a.f9371a == null) {
                return null;
            }
            EGLConfig[] eGLConfigArr = new EGLConfig[a.f9372b[0]];
            egl10.eglChooseConfig(eGLDisplay, a.f9371a, eGLConfigArr, a.f9372b[0], a.f9372b);
            EGLConfig a2 = m15540a(egl10, eGLDisplay, eGLConfigArr);
            if (a2 != null) {
                return a2;
            }
            this.f9364a = 8;
            this.f9365b = 8;
            this.f9366c = 8;
            C2036c a3 = m15542a(egl10, eGLDisplay);
            if (a3 == null || a3.f9371a == null) {
                return a2;
            }
            EGLConfig[] eGLConfigArr2 = new EGLConfig[a3.f9372b[0]];
            egl10.eglChooseConfig(eGLDisplay, a3.f9371a, eGLConfigArr2, a3.f9372b[0], a3.f9372b);
            return m15540a(egl10, eGLDisplay, eGLConfigArr2);
        }

        /* renamed from: a */
        public EGLConfig m15540a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig[] eGLConfigArr) {
            for (EGLConfig eGLConfig : eGLConfigArr) {
                int a = m15541a(egl10, eGLDisplay, eGLConfig, 12325, 0);
                int a2 = m15541a(egl10, eGLDisplay, eGLConfig, 12326, 0);
                if (a >= this.f9368e && a2 >= this.f9369f) {
                    int a3 = m15541a(egl10, eGLDisplay, eGLConfig, 12324, 0);
                    int a4 = m15541a(egl10, eGLDisplay, eGLConfig, 12323, 0);
                    int a5 = m15541a(egl10, eGLDisplay, eGLConfig, 12322, 0);
                    int a6 = m15541a(egl10, eGLDisplay, eGLConfig, 12321, 0);
                    if (a3 == this.f9364a && a4 == this.f9365b && a5 == this.f9366c && a6 == this.f9367d) {
                        return eGLConfig;
                    }
                }
            }
            return null;
        }

        /* renamed from: a */
        private int m15541a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, int i, int i2) {
            return egl10.eglGetConfigAttrib(eGLDisplay, eGLConfig, i, this.f9370h) ? this.f9370h[0] : i2;
        }
    }
}
