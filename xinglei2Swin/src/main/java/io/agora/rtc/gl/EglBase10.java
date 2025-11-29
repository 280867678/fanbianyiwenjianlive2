package io.agora.rtc.gl;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceHolder.Callback;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;

public class EglBase10 extends EglBase {
    private static final int EGL_CONTEXT_CLIENT_VERSION = 12440;
    private final EGL10 egl = ((EGL10) EGLContext.getEGL());
    private EGLConfig eglConfig;
    private EGLContext eglContext;
    private EGLDisplay eglDisplay = getEglDisplay();
    private EGLSurface eglSurface = EGL10.EGL_NO_SURFACE;

    /* renamed from: io.agora.rtc.gl.EglBase10$1FakeSurfaceHolder */
    class AnonymousClass1FakeSurfaceHolder implements SurfaceHolder {
        private final Surface surface;

        public void addCallback(Callback callback) {
        }

        public Rect getSurfaceFrame() {
            return null;
        }

        public boolean isCreating() {
            return false;
        }

        public Canvas lockCanvas() {
            return null;
        }

        public Canvas lockCanvas(Rect rect) {
            return null;
        }

        public void removeCallback(Callback callback) {
        }

        public void setFixedSize(int i, int i2) {
        }

        public void setFormat(int i) {
        }

        public void setKeepScreenOn(boolean z) {
        }

        public void setSizeFromLayout() {
        }

        @Deprecated
        public void setType(int i) {
        }

        public void unlockCanvasAndPost(Canvas canvas) {
        }

        AnonymousClass1FakeSurfaceHolder(Surface surface) {
            this.surface = surface;
        }

        public Surface getSurface() {
            return this.surface;
        }
    }

    public static class Context implements io.agora.rtc.gl.EglBase.Context {
        private final EGLContext eglContext;

        public long getNativeEglContext() {
            return 0;
        }

        public Context(EGLContext eGLContext) {
            this.eglContext = eGLContext;
        }
    }

    public EglBase10(Context context, int[] iArr) {
        this.eglConfig = getEglConfig(this.eglDisplay, iArr);
        this.eglContext = createEglContext(context, this.eglDisplay, this.eglConfig);
    }

    public void createSurface(Surface surface) {
        createSurfaceInternal(new AnonymousClass1FakeSurfaceHolder(surface));
    }

    public void createSurface(SurfaceTexture surfaceTexture) {
        createSurfaceInternal(surfaceTexture);
    }

    private void createSurfaceInternal(Object obj) {
        if (!(obj instanceof SurfaceHolder)) {
            if (!(obj instanceof SurfaceTexture)) {
                throw new IllegalStateException("Input must be either a SurfaceHolder or SurfaceTexture");
            }
        }
        checkIsNotReleased();
        if (this.eglSurface == EGL10.EGL_NO_SURFACE) {
            this.eglSurface = this.egl.eglCreateWindowSurface(this.eglDisplay, this.eglConfig, obj, new int[]{12344});
            if (this.eglSurface == EGL10.EGL_NO_SURFACE) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Failed to create window surface: 0x");
                stringBuilder.append(Integer.toHexString(this.egl.eglGetError()));
                throw new RuntimeException(stringBuilder.toString());
            }
            return;
        }
        throw new RuntimeException("Already has an EGLSurface");
    }

    public void createDummyPbufferSurface() {
        createPbufferSurface(1, 1);
    }

    public void createPbufferSurface(int i, int i2) {
        checkIsNotReleased();
        if (this.eglSurface == EGL10.EGL_NO_SURFACE) {
            this.eglSurface = this.egl.eglCreatePbufferSurface(this.eglDisplay, this.eglConfig, new int[]{12375, i, 12374, i2, 12344});
            if (this.eglSurface == EGL10.EGL_NO_SURFACE) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Failed to create pixel buffer surface with size ");
                stringBuilder.append(i);
                stringBuilder.append("x");
                stringBuilder.append(i2);
                stringBuilder.append(": 0x");
                stringBuilder.append(Integer.toHexString(this.egl.eglGetError()));
                throw new RuntimeException(stringBuilder.toString());
            }
            return;
        }
        throw new RuntimeException("Already has an EGLSurface");
    }

    public io.agora.rtc.gl.EglBase.Context getEglBaseContext() {
        return new Context(this.eglContext);
    }

    public boolean hasSurface() {
        return this.eglSurface != EGL10.EGL_NO_SURFACE;
    }

    public int surfaceWidth() {
        int[] iArr = new int[1];
        this.egl.eglQuerySurface(this.eglDisplay, this.eglSurface, 12375, iArr);
        return iArr[0];
    }

    public int surfaceHeight() {
        int[] iArr = new int[1];
        this.egl.eglQuerySurface(this.eglDisplay, this.eglSurface, 12374, iArr);
        return iArr[0];
    }

    public void releaseSurface() {
        EGLSurface eGLSurface = this.eglSurface;
        if (eGLSurface != EGL10.EGL_NO_SURFACE) {
            this.egl.eglDestroySurface(this.eglDisplay, eGLSurface);
            this.eglSurface = EGL10.EGL_NO_SURFACE;
        }
    }

    private void checkIsNotReleased() {
        if (this.eglDisplay == EGL10.EGL_NO_DISPLAY || this.eglContext == EGL10.EGL_NO_CONTEXT || this.eglConfig == null) {
            throw new RuntimeException("This object has been released");
        }
    }

    public void release() {
        checkIsNotReleased();
        releaseSurface();
        detachCurrent();
        this.egl.eglDestroyContext(this.eglDisplay, this.eglContext);
        this.egl.eglTerminate(this.eglDisplay);
        this.eglContext = EGL10.EGL_NO_CONTEXT;
        this.eglDisplay = EGL10.EGL_NO_DISPLAY;
        this.eglConfig = null;
    }

    public void makeCurrent() {
        checkIsNotReleased();
        if (this.eglSurface != EGL10.EGL_NO_SURFACE) {
            synchronized (EglBase.lock) {
                if (this.egl.eglMakeCurrent(this.eglDisplay, this.eglSurface, this.eglSurface, this.eglContext)) {
                } else {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("eglMakeCurrent failed: 0x");
                    stringBuilder.append(Integer.toHexString(this.egl.eglGetError()));
                    throw new RuntimeException(stringBuilder.toString());
                }
            }
            return;
        }
        throw new RuntimeException("No EGLSurface - can't make current");
    }

    public void detachCurrent() {
        synchronized (EglBase.lock) {
            if (this.egl.eglMakeCurrent(this.eglDisplay, EGL10.EGL_NO_SURFACE, EGL10.EGL_NO_SURFACE, EGL10.EGL_NO_CONTEXT)) {
            } else {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("eglDetachCurrent failed: 0x");
                stringBuilder.append(Integer.toHexString(this.egl.eglGetError()));
                throw new RuntimeException(stringBuilder.toString());
            }
        }
    }

    public void swapBuffers() {
        checkIsNotReleased();
        if (this.eglSurface != EGL10.EGL_NO_SURFACE) {
            synchronized (EglBase.lock) {
                this.egl.eglSwapBuffers(this.eglDisplay, this.eglSurface);
            }
            return;
        }
        throw new RuntimeException("No EGLSurface - can't swap buffers");
    }

    public void swapBuffers(long j) {
        swapBuffers();
    }

    private EGLDisplay getEglDisplay() {
        EGLDisplay eglGetDisplay = this.egl.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        if (eglGetDisplay != EGL10.EGL_NO_DISPLAY) {
            if (this.egl.eglInitialize(eglGetDisplay, new int[2])) {
                return eglGetDisplay;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Unable to initialize EGL10: 0x");
            stringBuilder.append(Integer.toHexString(this.egl.eglGetError()));
            throw new RuntimeException(stringBuilder.toString());
        }
        stringBuilder = new StringBuilder();
        stringBuilder.append("Unable to get EGL10 display: 0x");
        stringBuilder.append(Integer.toHexString(this.egl.eglGetError()));
        throw new RuntimeException(stringBuilder.toString());
    }

    private EGLConfig getEglConfig(EGLDisplay eGLDisplay, int[] iArr) {
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        int[] iArr2 = new int[1];
        if (this.egl.eglChooseConfig(eGLDisplay, iArr, eGLConfigArr, eGLConfigArr.length, iArr2) == null) {
            iArr = new StringBuilder();
            iArr.append("eglChooseConfig failed: 0x");
            iArr.append(Integer.toHexString(this.egl.eglGetError()));
            throw new RuntimeException(iArr.toString());
        } else if (iArr2[0] > null) {
            eGLDisplay = eGLConfigArr[0];
            if (eGLDisplay != null) {
                return eGLDisplay;
            }
            throw new RuntimeException("eglChooseConfig returned null");
        } else {
            throw new RuntimeException("Unable to find any matching EGL config");
        }
    }

    private EGLContext createEglContext(Context context, EGLDisplay eGLDisplay, EGLConfig eGLConfig) {
        if (context != null) {
            if (context.eglContext == EGL10.EGL_NO_CONTEXT) {
                throw new RuntimeException("Invalid sharedContext");
            }
        }
        int[] iArr = new int[]{EGL_CONTEXT_CLIENT_VERSION, 2, 12344};
        if (context == null) {
            context = EGL10.EGL_NO_CONTEXT;
        } else {
            context = context.eglContext;
        }
        synchronized (EglBase.lock) {
            EGLContext eglCreateContext = this.egl.eglCreateContext(eGLDisplay, eGLConfig, context, iArr);
            if (this.egl.eglGetError() != 12288) {
                eglCreateContext = this.egl.eglCreateContext(eGLDisplay, eGLConfig, context, new int[]{EGL_CONTEXT_CLIENT_VERSION, 3, 12344});
            }
        }
        if (eglCreateContext != EGL10.EGL_NO_CONTEXT) {
            return eglCreateContext;
        }
        eGLDisplay = new StringBuilder();
        eGLDisplay.append("Failed to create EGL context: 0x");
        eGLDisplay.append(Integer.toHexString(this.egl.eglGetError()));
        throw new RuntimeException(eGLDisplay.toString());
    }
}
