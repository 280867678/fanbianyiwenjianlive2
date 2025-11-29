package com.amap.api.p213a.p214a;

import android.opengl.GLSurfaceView;
import com.amap.api.p213a.p214a.GLTextureView;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;

/* renamed from: com.amap.api.a.a.du */
/* loaded from: classes.dex */
public class GlMapSurfaceEglContextFactory implements GLSurfaceView.EGLContextFactory, GLTextureView.AbstractC2194f {
    @Override // android.opengl.GLSurfaceView.EGLContextFactory, com.amap.api.p213a.p214a.GLTextureView.AbstractC2194f
    public EGLContext createContext(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig) {
        return null;
    }

    @Override // android.opengl.GLSurfaceView.EGLContextFactory, com.amap.api.p213a.p214a.GLTextureView.AbstractC2194f
    public void destroyContext(EGL10 egl10, EGLDisplay eGLDisplay, EGLContext eGLContext) {
    }
}
