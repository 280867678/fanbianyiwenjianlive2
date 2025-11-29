package io.agora.rtc.video;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.opengl.GLDebugHelper;
import android.util.AttributeSet;
import android.util.Log;
import android.view.TextureView;
import android.view.TextureView.SurfaceTextureListener;
import android.view.View;
import android.view.View.OnLayoutChangeListener;
import com.slzhibo.library.utils.ConstantUtils;
import java.io.Writer;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import javax.microedition.khronos.opengles.GL;
import javax.microedition.khronos.opengles.GL10;

public class GLTextureView extends TextureView implements SurfaceTextureListener, OnLayoutChangeListener {
    public static final int DEBUG_CHECK_GL_ERROR = 1;
    public static final int DEBUG_LOG_GL_CALLS = 2;
    private static final boolean LOG_ATTACH_DETACH = true;
    private static final boolean LOG_EGL = true;
    private static final boolean LOG_PAUSE_RESUME = true;
    private static final boolean LOG_RENDERER = true;
    private static final boolean LOG_RENDERER_DRAW_FRAME = false;
    private static final boolean LOG_SURFACE = true;
    private static final boolean LOG_THREADS = true;
    public static final int RENDERMODE_CONTINUOUSLY = 1;
    public static final int RENDERMODE_WHEN_DIRTY = 0;
    private static final String TAG = "GLTextureView";
    private static final GLThreadManager sGLThreadManager = new GLThreadManager();
    private int mDebugFlags;
    private boolean mDetached;
    private EGLConfigChooser mEGLConfigChooser;
    private int mEGLContextClientVersion;
    private EGLContextFactory mEGLContextFactory;
    private EGLWindowSurfaceFactory mEGLWindowSurfaceFactory;
    private GLThread mGLThread;
    private GLWrapper mGLWrapper;
    private boolean mPreserveEGLContextOnPause;
    private Renderer mRenderer;
    private final WeakReference<GLTextureView> mThisWeakRef = new WeakReference(this);

    public interface EGLConfigChooser {
        EGLConfig chooseConfig(EGL10 egl10, EGLDisplay eGLDisplay);
    }

    private abstract class BaseConfigChooser implements EGLConfigChooser {
        protected int[] mConfigSpec;

        abstract EGLConfig chooseConfig(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig[] eGLConfigArr);

        public BaseConfigChooser(int[] iArr) {
            this.mConfigSpec = filterConfigSpec(iArr);
        }

        public EGLConfig chooseConfig(EGL10 egl10, EGLDisplay eGLDisplay) {
            int[] iArr = new int[1];
            if (egl10.eglChooseConfig(eGLDisplay, this.mConfigSpec, null, 0, iArr)) {
                int i = iArr[0];
                if (i > 0) {
                    EGLConfig[] eGLConfigArr = new EGLConfig[i];
                    if (egl10.eglChooseConfig(eGLDisplay, this.mConfigSpec, eGLConfigArr, i, iArr)) {
                        egl10 = chooseConfig(egl10, eGLDisplay, eGLConfigArr);
                        if (egl10 != null) {
                            return egl10;
                        }
                        throw new IllegalArgumentException("No config chosen");
                    }
                    throw new IllegalArgumentException("eglChooseConfig#2 failed");
                }
                throw new IllegalArgumentException("No configs match configSpec");
            }
            throw new IllegalArgumentException("eglChooseConfig failed");
        }

        private int[] filterConfigSpec(int[] iArr) {
            if (GLTextureView.this.mEGLContextClientVersion != 2) {
                return iArr;
            }
            int length = iArr.length;
            Object obj = new int[(length + 2)];
            int i = length - 1;
            System.arraycopy(iArr, 0, obj, 0, i);
            obj[i] = 12352;
            obj[length] = 4;
            obj[length + 1] = 12344;
            return obj;
        }
    }

    private class ComponentSizeChooser extends BaseConfigChooser {
        protected int mAlphaSize;
        protected int mBlueSize;
        protected int mDepthSize;
        protected int mGreenSize;
        protected int mRedSize;
        protected int mStencilSize;
        private int[] mValue = new int[1];

        public ComponentSizeChooser(int i, int i2, int i3, int i4, int i5, int i6) {
            super(new int[]{12324, i, 12323, i2, 12322, i3, 12321, i4, 12325, i5, 12326, i6, 12344});
            this.mRedSize = i;
            this.mGreenSize = i2;
            this.mBlueSize = i3;
            this.mAlphaSize = i4;
            this.mDepthSize = i5;
            this.mStencilSize = i6;
        }

        public EGLConfig chooseConfig(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig[] eGLConfigArr) {
            for (EGLConfig eGLConfig : eGLConfigArr) {
                EGL10 egl102 = egl10;
                EGLDisplay eGLDisplay2 = eGLDisplay;
                EGLConfig eGLConfig2 = eGLConfig;
                int findConfigAttrib = findConfigAttrib(egl102, eGLDisplay2, eGLConfig2, 12325, 0);
                int findConfigAttrib2 = findConfigAttrib(egl102, eGLDisplay2, eGLConfig2, 12326, 0);
                if (findConfigAttrib >= this.mDepthSize && findConfigAttrib2 >= this.mStencilSize) {
                    egl102 = egl10;
                    eGLDisplay2 = eGLDisplay;
                    eGLConfig2 = eGLConfig;
                    findConfigAttrib = findConfigAttrib(egl102, eGLDisplay2, eGLConfig2, 12324, 0);
                    int findConfigAttrib3 = findConfigAttrib(egl102, eGLDisplay2, eGLConfig2, 12323, 0);
                    int findConfigAttrib4 = findConfigAttrib(egl102, eGLDisplay2, eGLConfig2, 12322, 0);
                    findConfigAttrib2 = findConfigAttrib(egl102, eGLDisplay2, eGLConfig2, 12321, 0);
                    if (findConfigAttrib == this.mRedSize && findConfigAttrib3 == this.mGreenSize && findConfigAttrib4 == this.mBlueSize && findConfigAttrib2 == this.mAlphaSize) {
                        return eGLConfig;
                    }
                }
            }
            return null;
        }

        private int findConfigAttrib(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, int i, int i2) {
            return egl10.eglGetConfigAttrib(eGLDisplay, eGLConfig, i, this.mValue) != null ? this.mValue[null] : i2;
        }
    }

    public interface EGLContextFactory {
        EGLContext createContext(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig);

        void destroyContext(EGL10 egl10, EGLDisplay eGLDisplay, EGLContext eGLContext);
    }

    private class DefaultContextFactory implements EGLContextFactory {
        private int EGL_CONTEXT_CLIENT_VERSION;

        private DefaultContextFactory() {
            this.EGL_CONTEXT_CLIENT_VERSION = 12440;
        }

        public EGLContext createContext(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig) {
            int[] iArr = new int[]{this.EGL_CONTEXT_CLIENT_VERSION, GLTextureView.this.mEGLContextClientVersion, 12344};
            EGLContext eGLContext = EGL10.EGL_NO_CONTEXT;
            if (GLTextureView.this.mEGLContextClientVersion == 0) {
                iArr = null;
            }
            return egl10.eglCreateContext(eGLDisplay, eGLConfig, eGLContext, iArr);
        }

        public void destroyContext(EGL10 egl10, EGLDisplay eGLDisplay, EGLContext eGLContext) {
            if (!egl10.eglDestroyContext(eGLDisplay, eGLContext)) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("display:");
                stringBuilder.append(eGLDisplay);
                stringBuilder.append(" context: ");
                stringBuilder.append(eGLContext);
                eGLContext = "DefaultContextFactory";
                Log.e(eGLContext, stringBuilder.toString());
                eGLDisplay = new StringBuilder();
                eGLDisplay.append("tid=");
                eGLDisplay.append(Thread.currentThread().getId());
                Log.i(eGLContext, eGLDisplay.toString());
                EglHelper.throwEglException("eglDestroyContex", egl10.eglGetError());
            }
        }
    }

    public interface EGLWindowSurfaceFactory {
        EGLSurface createWindowSurface(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, Object obj);

        void destroySurface(EGL10 egl10, EGLDisplay eGLDisplay, EGLSurface eGLSurface);
    }

    private static class DefaultWindowSurfaceFactory implements EGLWindowSurfaceFactory {
        private DefaultWindowSurfaceFactory() {
        }

        public EGLSurface createWindowSurface(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, Object obj) {
            EGLSurface eGLSurface = null;
            try {
                eGLSurface = egl10.eglCreateWindowSurface(eGLDisplay, eGLConfig, obj, null);
            } catch (EGL10 egl102) {
                Log.e(GLTextureView.TAG, "eglCreateWindowSurface", egl102);
            }
            return eGLSurface;
        }

        public void destroySurface(EGL10 egl10, EGLDisplay eGLDisplay, EGLSurface eGLSurface) {
            egl10.eglDestroySurface(eGLDisplay, eGLSurface);
        }
    }

    private static class EglHelper {
        EGL10 mEgl;
        EGLConfig mEglConfig;
        EGLContext mEglContext;
        EGLDisplay mEglDisplay;
        EGLSurface mEglSurface;
        private WeakReference<GLTextureView> mGLSurfaceViewWeakRef;

        public EglHelper(WeakReference<GLTextureView> weakReference) {
            this.mGLSurfaceViewWeakRef = weakReference;
        }

        public void start() {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("start() tid=");
            stringBuilder.append(Thread.currentThread().getId());
            String str = "EglHelper";
            Log.w(str, stringBuilder.toString());
            this.mEgl = (EGL10) EGLContext.getEGL();
            this.mEglDisplay = this.mEgl.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
            EGLDisplay eGLDisplay = this.mEglDisplay;
            if (eGLDisplay != EGL10.EGL_NO_DISPLAY) {
                if (this.mEgl.eglInitialize(eGLDisplay, new int[2])) {
                    GLTextureView gLTextureView = (GLTextureView) this.mGLSurfaceViewWeakRef.get();
                    if (gLTextureView == null) {
                        this.mEglConfig = null;
                        this.mEglContext = null;
                    } else {
                        this.mEglConfig = gLTextureView.mEGLConfigChooser.chooseConfig(this.mEgl, this.mEglDisplay);
                        this.mEglContext = gLTextureView.mEGLContextFactory.createContext(this.mEgl, this.mEglDisplay, this.mEglConfig);
                    }
                    EGLContext eGLContext = this.mEglContext;
                    if (eGLContext == null || eGLContext == EGL10.EGL_NO_CONTEXT) {
                        this.mEglContext = null;
                        throwEglException("createContext");
                    }
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("createContext ");
                    stringBuilder.append(this.mEglContext);
                    stringBuilder.append(" tid=");
                    stringBuilder.append(Thread.currentThread().getId());
                    Log.w(str, stringBuilder.toString());
                    this.mEglSurface = null;
                    return;
                }
                throw new RuntimeException("eglInitialize failed");
            }
            throw new RuntimeException("eglGetDisplay failed");
        }

        public boolean createSurface() {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("createSurface()  tid=");
            stringBuilder.append(Thread.currentThread().getId());
            String str = "EglHelper";
            Log.w(str, stringBuilder.toString());
            if (this.mEgl == null) {
                throw new RuntimeException("egl not initialized");
            } else if (this.mEglDisplay == null) {
                throw new RuntimeException("eglDisplay not initialized");
            } else if (this.mEglConfig != null) {
                destroySurfaceImp();
                GLTextureView gLTextureView = (GLTextureView) this.mGLSurfaceViewWeakRef.get();
                if (gLTextureView != null) {
                    this.mEglSurface = gLTextureView.mEGLWindowSurfaceFactory.createWindowSurface(this.mEgl, this.mEglDisplay, this.mEglConfig, gLTextureView.getSurfaceTexture());
                } else {
                    this.mEglSurface = null;
                }
                EGLSurface eGLSurface = this.mEglSurface;
                if (eGLSurface != null) {
                    if (eGLSurface != EGL10.EGL_NO_SURFACE) {
                        if (this.mEgl.eglMakeCurrent(this.mEglDisplay, eGLSurface, eGLSurface, this.mEglContext)) {
                            return true;
                        }
                        logEglErrorAsWarning("EGLHelper", "eglMakeCurrent", this.mEgl.eglGetError());
                        return false;
                    }
                }
                if (this.mEgl.eglGetError() == 12299) {
                    Log.e(str, "createWindowSurface returned EGL_BAD_NATIVE_WINDOW.");
                }
                return false;
            } else {
                throw new RuntimeException("mEglConfig not initialized");
            }
        }

        GL createGL() {
            GL gl = this.mEglContext.getGL();
            GLTextureView gLTextureView = (GLTextureView) this.mGLSurfaceViewWeakRef.get();
            if (gLTextureView == null) {
                return gl;
            }
            if (gLTextureView.mGLWrapper != null) {
                gl = gLTextureView.mGLWrapper.wrap(gl);
            }
            if ((gLTextureView.mDebugFlags & 3) == 0) {
                return gl;
            }
            int i = 0;
            Writer writer = null;
            if ((gLTextureView.mDebugFlags & 1) != 0) {
                i = 1;
            }
            if ((gLTextureView.mDebugFlags & 2) != 0) {
                writer = new LogWriter();
            }
            return GLDebugHelper.wrap(gl, i, writer);
        }

        public int swap() {
            return !this.mEgl.eglSwapBuffers(this.mEglDisplay, this.mEglSurface) ? this.mEgl.eglGetError() : 12288;
        }

        public void destroySurface() {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("destroySurface()  tid=");
            stringBuilder.append(Thread.currentThread().getId());
            Log.w("EglHelper", stringBuilder.toString());
            destroySurfaceImp();
        }

        private void destroySurfaceImp() {
            EGLSurface eGLSurface = this.mEglSurface;
            if (eGLSurface != null) {
                EGLSurface eGLSurface2 = EGL10.EGL_NO_SURFACE;
                if (eGLSurface != eGLSurface2) {
                    this.mEgl.eglMakeCurrent(this.mEglDisplay, eGLSurface2, eGLSurface2, EGL10.EGL_NO_CONTEXT);
                    GLTextureView gLTextureView = (GLTextureView) this.mGLSurfaceViewWeakRef.get();
                    if (gLTextureView != null) {
                        gLTextureView.mEGLWindowSurfaceFactory.destroySurface(this.mEgl, this.mEglDisplay, this.mEglSurface);
                    }
                    this.mEglSurface = null;
                }
            }
        }

        public void finish() {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("finish() tid=");
            stringBuilder.append(Thread.currentThread().getId());
            Log.w("EglHelper", stringBuilder.toString());
            if (this.mEglContext != null) {
                GLTextureView gLTextureView = (GLTextureView) this.mGLSurfaceViewWeakRef.get();
                if (gLTextureView != null) {
                    gLTextureView.mEGLContextFactory.destroyContext(this.mEgl, this.mEglDisplay, this.mEglContext);
                }
                this.mEglContext = null;
            }
            EGLDisplay eGLDisplay = this.mEglDisplay;
            if (eGLDisplay != null) {
                this.mEgl.eglTerminate(eGLDisplay);
                this.mEglDisplay = null;
            }
        }

        private void throwEglException(String str) {
            throwEglException(str, this.mEgl.eglGetError());
        }

        public static void throwEglException(String str, int i) {
            str = formatEglError(str, i);
            i = new StringBuilder();
            i.append("throwEglException tid=");
            i.append(Thread.currentThread().getId());
            i.append(ConstantUtils.PLACEHOLDER_STR_ONE);
            i.append(str);
            Log.e("EglHelper", i.toString());
            throw new RuntimeException(str);
        }

        public static void logEglErrorAsWarning(String str, String str2, int i) {
            Log.w(str, formatEglError(str2, i));
        }

        public static String formatEglError(String str, int i) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append(" failed: ");
            stringBuilder.append(i);
            return stringBuilder.toString();
        }
    }

    static class GLThread extends Thread {
        private EglHelper mEglHelper;
        private ArrayList<Runnable> mEventQueue = new ArrayList();
        private boolean mExited;
        private WeakReference<GLTextureView> mGLSurfaceViewWeakRef;
        private boolean mHasSurface;
        private boolean mHaveEglContext;
        private boolean mHaveEglSurface;
        private int mHeight = 0;
        private boolean mPaused;
        private boolean mRenderComplete;
        private int mRenderMode = 1;
        private boolean mRequestPaused;
        private boolean mRequestRender = true;
        private boolean mShouldExit;
        private boolean mShouldReleaseEglContext;
        private boolean mSizeChanged = true;
        private boolean mSurfaceIsBad;
        private boolean mWaitingForSurface;
        private int mWidth = 0;

        GLThread(WeakReference<GLTextureView> weakReference) {
            this.mGLSurfaceViewWeakRef = weakReference;
        }

        public void run() {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:14)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
            /*
            r3 = this;
            r0 = new java.lang.StringBuilder;
            r0.<init>();
            r1 = "GLThread ";
            r0.append(r1);
            r1 = r3.getId();
            r0.append(r1);
            r0 = r0.toString();
            r3.setName(r0);
            r0 = new java.lang.StringBuilder;
            r0.<init>();
            r1 = "starting tid=";
            r0.append(r1);
            r1 = r3.getId();
            r0.append(r1);
            r0 = r0.toString();
            r1 = "GLThread";
            android.util.Log.i(r1, r0);
            r3.guardedRun();	 Catch:{ InterruptedException -> 0x0035, all -> 0x003d }
        L_0x0035:
            r0 = io.agora.rtc.video.GLTextureView.sGLThreadManager;
            r0.threadExiting(r3);
            goto L_0x0046;
        L_0x003d:
            r0 = move-exception;
            r1 = io.agora.rtc.video.GLTextureView.sGLThreadManager;
            r1.threadExiting(r3);
            throw r0;
        L_0x0046:
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: io.agora.rtc.video.GLTextureView.GLThread.run():void");
        }

        private void stopEglSurfaceLocked() {
            if (this.mHaveEglSurface) {
                this.mHaveEglSurface = false;
                this.mEglHelper.destroySurface();
            }
        }

        private void stopEglContextLocked() {
            if (this.mHaveEglContext) {
                this.mEglHelper.finish();
                this.mHaveEglContext = false;
                GLTextureView.sGLThreadManager.releaseEglContextLocked(this);
            }
        }

        /* JADX WARNING: inconsistent code. */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private void guardedRun() throws java.lang.InterruptedException {
            /*
            r19 = this;
            r1 = r19;
            r0 = new io.agora.rtc.video.GLTextureView$EglHelper;
            r2 = r1.mGLSurfaceViewWeakRef;
            r0.<init>(r2);
            r1.mEglHelper = r0;
            r0 = 0;
            r1.mHaveEglContext = r0;
            r1.mHaveEglSurface = r0;
            r3 = 0;
            r4 = 0;
            r5 = 0;
            r6 = 0;
            r7 = 0;
            r8 = 0;
            r9 = 0;
            r10 = 0;
            r11 = 0;
            r12 = 0;
            r13 = 0;
            r14 = 0;
        L_0x001c:
            r15 = io.agora.rtc.video.GLTextureView.sGLThreadManager;	 Catch:{ all -> 0x03fe }
            monitor-enter(r15);	 Catch:{ all -> 0x03fe }
        L_0x0021:
            r2 = r1.mShouldExit;	 Catch:{ all -> 0x03f6 }
            if (r2 == 0) goto L_0x0036;
        L_0x0025:
            monitor-exit(r15);	 Catch:{ all -> 0x03f6 }
            r2 = io.agora.rtc.video.GLTextureView.sGLThreadManager;
            monitor-enter(r2);
            r19.stopEglSurfaceLocked();	 Catch:{ all -> 0x0033 }
            r19.stopEglContextLocked();	 Catch:{ all -> 0x0033 }
            monitor-exit(r2);	 Catch:{ all -> 0x0033 }
            return;
        L_0x0033:
            r0 = move-exception;
            monitor-exit(r2);	 Catch:{ all -> 0x0033 }
            throw r0;
        L_0x0036:
            r2 = r1.mEventQueue;	 Catch:{ all -> 0x03f6 }
            r2 = r2.isEmpty();	 Catch:{ all -> 0x03f6 }
            if (r2 != 0) goto L_0x004d;
        L_0x003e:
            r2 = r1.mEventQueue;	 Catch:{ all -> 0x03f6 }
            r7 = 0;
            r2 = r2.remove(r7);	 Catch:{ all -> 0x03f6 }
            r2 = (java.lang.Runnable) r2;	 Catch:{ all -> 0x03f6 }
            r7 = r2;
            r17 = r5;
            r2 = 0;
            goto L_0x025c;
        L_0x004d:
            r2 = r1.mPaused;	 Catch:{ all -> 0x03f6 }
            r0 = r1.mRequestPaused;	 Catch:{ all -> 0x03f6 }
            if (r2 == r0) goto L_0x008b;
        L_0x0053:
            r0 = r1.mRequestPaused;	 Catch:{ all -> 0x03f6 }
            r2 = r1.mRequestPaused;	 Catch:{ all -> 0x03f6 }
            r1.mPaused = r2;	 Catch:{ all -> 0x03f6 }
            r2 = io.agora.rtc.video.GLTextureView.sGLThreadManager;	 Catch:{ all -> 0x03f6 }
            r2.notifyAll();	 Catch:{ all -> 0x03f6 }
            r2 = "GLThread";
            r16 = r0;
            r0 = new java.lang.StringBuilder;	 Catch:{ all -> 0x03f6 }
            r0.<init>();	 Catch:{ all -> 0x03f6 }
            r17 = r3;
            r3 = "mPaused is now ";
            r0.append(r3);	 Catch:{ all -> 0x03f6 }
            r3 = r1.mPaused;	 Catch:{ all -> 0x03f6 }
            r0.append(r3);	 Catch:{ all -> 0x03f6 }
            r3 = " tid=";
            r0.append(r3);	 Catch:{ all -> 0x03f6 }
            r18 = r4;
            r3 = r19.getId();	 Catch:{ all -> 0x03f6 }
            r0.append(r3);	 Catch:{ all -> 0x03f6 }
            r0 = r0.toString();	 Catch:{ all -> 0x03f6 }
            android.util.Log.i(r2, r0);	 Catch:{ all -> 0x03f6 }
            goto L_0x0091;
        L_0x008b:
            r17 = r3;
            r18 = r4;
            r16 = 0;
        L_0x0091:
            r0 = r1.mShouldReleaseEglContext;	 Catch:{ all -> 0x03f6 }
            if (r0 == 0) goto L_0x00ba;
        L_0x0095:
            r0 = "GLThread";
            r2 = new java.lang.StringBuilder;	 Catch:{ all -> 0x03f6 }
            r2.<init>();	 Catch:{ all -> 0x03f6 }
            r3 = "releasing EGL context because asked to tid=";
            r2.append(r3);	 Catch:{ all -> 0x03f6 }
            r3 = r19.getId();	 Catch:{ all -> 0x03f6 }
            r2.append(r3);	 Catch:{ all -> 0x03f6 }
            r2 = r2.toString();	 Catch:{ all -> 0x03f6 }
            android.util.Log.i(r0, r2);	 Catch:{ all -> 0x03f6 }
            r19.stopEglSurfaceLocked();	 Catch:{ all -> 0x03f6 }
            r19.stopEglContextLocked();	 Catch:{ all -> 0x03f6 }
            r0 = 0;
            r1.mShouldReleaseEglContext = r0;	 Catch:{ all -> 0x03f6 }
            r0 = 1;
            goto L_0x00bc;
        L_0x00ba:
            r0 = r17;
        L_0x00bc:
            if (r11 == 0) goto L_0x00c5;
        L_0x00be:
            r19.stopEglSurfaceLocked();	 Catch:{ all -> 0x03f6 }
            r19.stopEglContextLocked();	 Catch:{ all -> 0x03f6 }
            r11 = 0;
        L_0x00c5:
            if (r16 == 0) goto L_0x00eb;
        L_0x00c7:
            r2 = r1.mHaveEglSurface;	 Catch:{ all -> 0x03f6 }
            if (r2 == 0) goto L_0x00eb;
        L_0x00cb:
            r2 = "GLThread";
            r3 = new java.lang.StringBuilder;	 Catch:{ all -> 0x03f6 }
            r3.<init>();	 Catch:{ all -> 0x03f6 }
            r4 = "releasing EGL surface because paused tid=";
            r3.append(r4);	 Catch:{ all -> 0x03f6 }
            r17 = r5;
            r4 = r19.getId();	 Catch:{ all -> 0x03f6 }
            r3.append(r4);	 Catch:{ all -> 0x03f6 }
            r3 = r3.toString();	 Catch:{ all -> 0x03f6 }
            android.util.Log.i(r2, r3);	 Catch:{ all -> 0x03f6 }
            r19.stopEglSurfaceLocked();	 Catch:{ all -> 0x03f6 }
            goto L_0x00ed;
        L_0x00eb:
            r17 = r5;
        L_0x00ed:
            if (r16 == 0) goto L_0x012c;
        L_0x00ef:
            r2 = r1.mHaveEglContext;	 Catch:{ all -> 0x03f6 }
            if (r2 == 0) goto L_0x012c;
        L_0x00f3:
            r2 = r1.mGLSurfaceViewWeakRef;	 Catch:{ all -> 0x03f6 }
            r2 = r2.get();	 Catch:{ all -> 0x03f6 }
            r2 = (io.agora.rtc.video.GLTextureView) r2;	 Catch:{ all -> 0x03f6 }
            if (r2 != 0) goto L_0x00ff;
        L_0x00fd:
            r2 = 0;
            goto L_0x0103;
        L_0x00ff:
            r2 = r2.mPreserveEGLContextOnPause;	 Catch:{ all -> 0x03f6 }
        L_0x0103:
            if (r2 == 0) goto L_0x010f;
        L_0x0105:
            r2 = io.agora.rtc.video.GLTextureView.sGLThreadManager;	 Catch:{ all -> 0x03f6 }
            r2 = r2.shouldReleaseEGLContextWhenPausing();	 Catch:{ all -> 0x03f6 }
            if (r2 == 0) goto L_0x012c;
        L_0x010f:
            r19.stopEglContextLocked();	 Catch:{ all -> 0x03f6 }
            r2 = "GLThread";
            r3 = new java.lang.StringBuilder;	 Catch:{ all -> 0x03f6 }
            r3.<init>();	 Catch:{ all -> 0x03f6 }
            r4 = "releasing EGL context because paused tid=";
            r3.append(r4);	 Catch:{ all -> 0x03f6 }
            r4 = r19.getId();	 Catch:{ all -> 0x03f6 }
            r3.append(r4);	 Catch:{ all -> 0x03f6 }
            r3 = r3.toString();	 Catch:{ all -> 0x03f6 }
            android.util.Log.i(r2, r3);	 Catch:{ all -> 0x03f6 }
        L_0x012c:
            if (r16 == 0) goto L_0x0157;
        L_0x012e:
            r2 = io.agora.rtc.video.GLTextureView.sGLThreadManager;	 Catch:{ all -> 0x03f6 }
            r2 = r2.shouldTerminateEGLWhenPausing();	 Catch:{ all -> 0x03f6 }
            if (r2 == 0) goto L_0x0157;
        L_0x0138:
            r2 = r1.mEglHelper;	 Catch:{ all -> 0x03f6 }
            r2.finish();	 Catch:{ all -> 0x03f6 }
            r2 = "GLThread";
            r3 = new java.lang.StringBuilder;	 Catch:{ all -> 0x03f6 }
            r3.<init>();	 Catch:{ all -> 0x03f6 }
            r4 = "terminating EGL because paused tid=";
            r3.append(r4);	 Catch:{ all -> 0x03f6 }
            r4 = r19.getId();	 Catch:{ all -> 0x03f6 }
            r3.append(r4);	 Catch:{ all -> 0x03f6 }
            r3 = r3.toString();	 Catch:{ all -> 0x03f6 }
            android.util.Log.i(r2, r3);	 Catch:{ all -> 0x03f6 }
        L_0x0157:
            r2 = r1.mHasSurface;	 Catch:{ all -> 0x03f6 }
            if (r2 != 0) goto L_0x018d;
        L_0x015b:
            r2 = r1.mWaitingForSurface;	 Catch:{ all -> 0x03f6 }
            if (r2 != 0) goto L_0x018d;
        L_0x015f:
            r2 = "GLThread";
            r3 = new java.lang.StringBuilder;	 Catch:{ all -> 0x03f6 }
            r3.<init>();	 Catch:{ all -> 0x03f6 }
            r4 = "noticed surfaceView surface lost tid=";
            r3.append(r4);	 Catch:{ all -> 0x03f6 }
            r4 = r19.getId();	 Catch:{ all -> 0x03f6 }
            r3.append(r4);	 Catch:{ all -> 0x03f6 }
            r3 = r3.toString();	 Catch:{ all -> 0x03f6 }
            android.util.Log.i(r2, r3);	 Catch:{ all -> 0x03f6 }
            r2 = r1.mHaveEglSurface;	 Catch:{ all -> 0x03f6 }
            if (r2 == 0) goto L_0x0180;
        L_0x017d:
            r19.stopEglSurfaceLocked();	 Catch:{ all -> 0x03f6 }
        L_0x0180:
            r2 = 1;
            r1.mWaitingForSurface = r2;	 Catch:{ all -> 0x03f6 }
            r2 = 0;
            r1.mSurfaceIsBad = r2;	 Catch:{ all -> 0x03f6 }
            r2 = io.agora.rtc.video.GLTextureView.sGLThreadManager;	 Catch:{ all -> 0x03f6 }
            r2.notifyAll();	 Catch:{ all -> 0x03f6 }
        L_0x018d:
            r2 = r1.mHasSurface;	 Catch:{ all -> 0x03f6 }
            if (r2 == 0) goto L_0x01b9;
        L_0x0191:
            r2 = r1.mWaitingForSurface;	 Catch:{ all -> 0x03f6 }
            if (r2 == 0) goto L_0x01b9;
        L_0x0195:
            r2 = "GLThread";
            r3 = new java.lang.StringBuilder;	 Catch:{ all -> 0x03f6 }
            r3.<init>();	 Catch:{ all -> 0x03f6 }
            r4 = "noticed surfaceView surface acquired tid=";
            r3.append(r4);	 Catch:{ all -> 0x03f6 }
            r4 = r19.getId();	 Catch:{ all -> 0x03f6 }
            r3.append(r4);	 Catch:{ all -> 0x03f6 }
            r3 = r3.toString();	 Catch:{ all -> 0x03f6 }
            android.util.Log.i(r2, r3);	 Catch:{ all -> 0x03f6 }
            r2 = 0;
            r1.mWaitingForSurface = r2;	 Catch:{ all -> 0x03f6 }
            r2 = io.agora.rtc.video.GLTextureView.sGLThreadManager;	 Catch:{ all -> 0x03f6 }
            r2.notifyAll();	 Catch:{ all -> 0x03f6 }
        L_0x01b9:
            if (r14 == 0) goto L_0x01e1;
        L_0x01bb:
            r2 = "GLThread";
            r3 = new java.lang.StringBuilder;	 Catch:{ all -> 0x03f6 }
            r3.<init>();	 Catch:{ all -> 0x03f6 }
            r4 = "sending render notification tid=";
            r3.append(r4);	 Catch:{ all -> 0x03f6 }
            r4 = r19.getId();	 Catch:{ all -> 0x03f6 }
            r3.append(r4);	 Catch:{ all -> 0x03f6 }
            r3 = r3.toString();	 Catch:{ all -> 0x03f6 }
            android.util.Log.i(r2, r3);	 Catch:{ all -> 0x03f6 }
            r2 = 1;
            r1.mRenderComplete = r2;	 Catch:{ all -> 0x03f6 }
            r2 = io.agora.rtc.video.GLTextureView.sGLThreadManager;	 Catch:{ all -> 0x03f6 }
            r2.notifyAll();	 Catch:{ all -> 0x03f6 }
            r13 = 0;
            r14 = 0;
        L_0x01e1:
            r2 = r19.readyToDraw();	 Catch:{ all -> 0x03f6 }
            if (r2 == 0) goto L_0x0366;
        L_0x01e7:
            r2 = r1.mHaveEglContext;	 Catch:{ all -> 0x0361 }
            if (r2 != 0) goto L_0x0213;
        L_0x01eb:
            if (r0 == 0) goto L_0x01ef;
        L_0x01ed:
            r0 = 0;
            goto L_0x0213;
        L_0x01ef:
            r2 = io.agora.rtc.video.GLTextureView.sGLThreadManager;	 Catch:{ all -> 0x03f6 }
            r2 = r2.tryAcquireEglContextLocked(r1);	 Catch:{ all -> 0x03f6 }
            if (r2 == 0) goto L_0x0213;
        L_0x01f9:
            r2 = r1.mEglHelper;	 Catch:{ RuntimeException -> 0x020a }
            r2.start();	 Catch:{ RuntimeException -> 0x020a }
            r2 = 1;
            r1.mHaveEglContext = r2;	 Catch:{ all -> 0x03f6 }
            r2 = io.agora.rtc.video.GLTextureView.sGLThreadManager;	 Catch:{ all -> 0x03f6 }
            r2.notifyAll();	 Catch:{ all -> 0x03f6 }
            r8 = 1;
            goto L_0x0213;
        L_0x020a:
            r0 = move-exception;
            r2 = io.agora.rtc.video.GLTextureView.sGLThreadManager;	 Catch:{ all -> 0x03f6 }
            r2.releaseEglContextLocked(r1);	 Catch:{ all -> 0x03f6 }
            throw r0;	 Catch:{ all -> 0x03f6 }
        L_0x0213:
            r2 = r1.mHaveEglContext;	 Catch:{ all -> 0x0361 }
            if (r2 == 0) goto L_0x0221;
        L_0x0217:
            r2 = r1.mHaveEglSurface;	 Catch:{ all -> 0x03f6 }
            if (r2 != 0) goto L_0x0221;
        L_0x021b:
            r2 = 1;
            r1.mHaveEglSurface = r2;	 Catch:{ all -> 0x03f6 }
            r9 = 1;
            r10 = 1;
            r12 = 1;
        L_0x0221:
            r2 = r1.mHaveEglSurface;	 Catch:{ all -> 0x0361 }
            if (r2 == 0) goto L_0x0366;
        L_0x0225:
            r2 = r1.mSizeChanged;	 Catch:{ all -> 0x0361 }
            if (r2 == 0) goto L_0x024f;
        L_0x0229:
            r4 = r1.mWidth;	 Catch:{ all -> 0x03f6 }
            r6 = r1.mHeight;	 Catch:{ all -> 0x03f6 }
            r2 = "GLThread";
            r3 = new java.lang.StringBuilder;	 Catch:{ all -> 0x03f6 }
            r3.<init>();	 Catch:{ all -> 0x03f6 }
            r5 = "noticing that we want render notification tid=";
            r3.append(r5);	 Catch:{ all -> 0x03f6 }
            r12 = r19.getId();	 Catch:{ all -> 0x03f6 }
            r3.append(r12);	 Catch:{ all -> 0x03f6 }
            r3 = r3.toString();	 Catch:{ all -> 0x03f6 }
            android.util.Log.i(r2, r3);	 Catch:{ all -> 0x03f6 }
            r2 = 0;
            r1.mSizeChanged = r2;	 Catch:{ all -> 0x03f6 }
            r2 = 0;
            r9 = 1;
            r12 = 1;
            r13 = 1;
            goto L_0x0252;
        L_0x024f:
            r4 = r18;
            r2 = 0;
        L_0x0252:
            r1.mRequestRender = r2;	 Catch:{ all -> 0x0361 }
            r3 = io.agora.rtc.video.GLTextureView.sGLThreadManager;	 Catch:{ all -> 0x0361 }
            r3.notifyAll();	 Catch:{ all -> 0x0361 }
            r3 = r0;
        L_0x025c:
            monitor-exit(r15);	 Catch:{ all -> 0x0361 }
            if (r7 == 0) goto L_0x0268;
        L_0x025f:
            r7.run();	 Catch:{ all -> 0x03fe }
            r5 = r17;
            r0 = 0;
            r7 = 0;
            goto L_0x001c;
        L_0x0268:
            if (r9 == 0) goto L_0x0292;
        L_0x026a:
            r0 = "GLThread";
            r5 = "egl createSurface";
            android.util.Log.w(r0, r5);	 Catch:{ all -> 0x03fe }
            r0 = r1.mEglHelper;	 Catch:{ all -> 0x03fe }
            r0 = r0.createSurface();	 Catch:{ all -> 0x03fe }
            if (r0 != 0) goto L_0x0291;
        L_0x0279:
            r5 = io.agora.rtc.video.GLTextureView.sGLThreadManager;	 Catch:{ all -> 0x03fe }
            monitor-enter(r5);	 Catch:{ all -> 0x03fe }
            r0 = 1;
            r1.mSurfaceIsBad = r0;	 Catch:{ all -> 0x028e }
            r0 = io.agora.rtc.video.GLTextureView.sGLThreadManager;	 Catch:{ all -> 0x028e }
            r0.notifyAll();	 Catch:{ all -> 0x028e }
            monitor-exit(r5);	 Catch:{ all -> 0x028e }
            r5 = r17;
            r0 = 0;
            goto L_0x001c;
        L_0x028e:
            r0 = move-exception;
            monitor-exit(r5);	 Catch:{ all -> 0x028e }
            throw r0;	 Catch:{ all -> 0x03fe }
        L_0x0291:
            r9 = 0;
        L_0x0292:
            if (r10 == 0) goto L_0x02a6;
        L_0x0294:
            r0 = r1.mEglHelper;	 Catch:{ all -> 0x03fe }
            r0 = r0.createGL();	 Catch:{ all -> 0x03fe }
            r0 = (javax.microedition.khronos.opengles.GL10) r0;	 Catch:{ all -> 0x03fe }
            r5 = io.agora.rtc.video.GLTextureView.sGLThreadManager;	 Catch:{ all -> 0x03fe }
            r5.checkGLDriver(r0);	 Catch:{ all -> 0x03fe }
            r5 = r0;
            r10 = 0;
            goto L_0x02a8;
        L_0x02a6:
            r5 = r17;
        L_0x02a8:
            if (r8 == 0) goto L_0x02c7;
        L_0x02aa:
            r0 = "GLThread";
            r8 = "onSurfaceCreated";
            android.util.Log.w(r0, r8);	 Catch:{ all -> 0x03fe }
            r0 = r1.mGLSurfaceViewWeakRef;	 Catch:{ all -> 0x03fe }
            r0 = r0.get();	 Catch:{ all -> 0x03fe }
            r0 = (io.agora.rtc.video.GLTextureView) r0;	 Catch:{ all -> 0x03fe }
            if (r0 == 0) goto L_0x02c6;
        L_0x02bb:
            r0 = r0.mRenderer;	 Catch:{ all -> 0x03fe }
            r8 = r1.mEglHelper;	 Catch:{ all -> 0x03fe }
            r8 = r8.mEglConfig;	 Catch:{ all -> 0x03fe }
            r0.onSurfaceCreated(r5, r8);	 Catch:{ all -> 0x03fe }
        L_0x02c6:
            r8 = 0;
        L_0x02c7:
            if (r12 == 0) goto L_0x02fe;
        L_0x02c9:
            r0 = "GLThread";
            r12 = new java.lang.StringBuilder;	 Catch:{ all -> 0x03fe }
            r12.<init>();	 Catch:{ all -> 0x03fe }
            r15 = "onSurfaceChanged(";
            r12.append(r15);	 Catch:{ all -> 0x03fe }
            r12.append(r4);	 Catch:{ all -> 0x03fe }
            r15 = ", ";
            r12.append(r15);	 Catch:{ all -> 0x03fe }
            r12.append(r6);	 Catch:{ all -> 0x03fe }
            r15 = ")";
            r12.append(r15);	 Catch:{ all -> 0x03fe }
            r12 = r12.toString();	 Catch:{ all -> 0x03fe }
            android.util.Log.w(r0, r12);	 Catch:{ all -> 0x03fe }
            r0 = r1.mGLSurfaceViewWeakRef;	 Catch:{ all -> 0x03fe }
            r0 = r0.get();	 Catch:{ all -> 0x03fe }
            r0 = (io.agora.rtc.video.GLTextureView) r0;	 Catch:{ all -> 0x03fe }
            if (r0 == 0) goto L_0x02fd;
        L_0x02f6:
            r0 = r0.mRenderer;	 Catch:{ all -> 0x03fe }
            r0.onSurfaceChanged(r5, r4, r6);	 Catch:{ all -> 0x03fe }
        L_0x02fd:
            r12 = 0;
        L_0x02fe:
            r0 = r1.mGLSurfaceViewWeakRef;	 Catch:{ all -> 0x035c }
            r0 = r0.get();	 Catch:{ all -> 0x035c }
            r0 = (io.agora.rtc.video.GLTextureView) r0;	 Catch:{ all -> 0x035c }
            if (r0 == 0) goto L_0x030f;
        L_0x0308:
            r0 = r0.mRenderer;	 Catch:{ all -> 0x03fe }
            r0.onDrawFrame(r5);	 Catch:{ all -> 0x03fe }
        L_0x030f:
            r0 = r1.mEglHelper;	 Catch:{ all -> 0x035c }
            r0 = r0.swap();	 Catch:{ all -> 0x035c }
            r15 = 12288; // 0x3000 float:1.7219E-41 double:6.071E-320;
            if (r0 == r15) goto L_0x0354;
        L_0x0319:
            r15 = 12302; // 0x300e float:1.7239E-41 double:6.078E-320;
            if (r0 == r15) goto L_0x0338;
        L_0x031d:
            r15 = "GLThread";
            r2 = "eglSwapBuffers";
            io.agora.rtc.video.GLTextureView.EglHelper.logEglErrorAsWarning(r15, r2, r0);	 Catch:{ all -> 0x03fe }
            r2 = io.agora.rtc.video.GLTextureView.sGLThreadManager;	 Catch:{ all -> 0x03fe }
            monitor-enter(r2);	 Catch:{ all -> 0x03fe }
            r0 = 1;
            r1.mSurfaceIsBad = r0;	 Catch:{ all -> 0x0335 }
            r15 = io.agora.rtc.video.GLTextureView.sGLThreadManager;	 Catch:{ all -> 0x0335 }
            r15.notifyAll();	 Catch:{ all -> 0x0335 }
            monitor-exit(r2);	 Catch:{ all -> 0x0335 }
            goto L_0x0354;
        L_0x0335:
            r0 = move-exception;
            monitor-exit(r2);	 Catch:{ all -> 0x0335 }
            throw r0;	 Catch:{ all -> 0x03fe }
        L_0x0338:
            r0 = 1;
            r2 = "GLThread";
            r11 = new java.lang.StringBuilder;	 Catch:{ all -> 0x035c }
            r11.<init>();	 Catch:{ all -> 0x035c }
            r15 = "egl context lost tid=";
            r11.append(r15);	 Catch:{ all -> 0x035c }
            r0 = r19.getId();	 Catch:{ all -> 0x035c }
            r11.append(r0);	 Catch:{ all -> 0x035c }
            r0 = r11.toString();	 Catch:{ all -> 0x035c }
            android.util.Log.i(r2, r0);	 Catch:{ all -> 0x035c }
            r11 = 1;
        L_0x0354:
            if (r13 == 0) goto L_0x0357;
        L_0x0356:
            r14 = 1;
        L_0x0357:
            r0 = 0;
            r1 = r19;
            goto L_0x001c;
        L_0x035c:
            r0 = move-exception;
            r2 = r19;
            goto L_0x0400;
        L_0x0361:
            r0 = move-exception;
            r2 = r19;
            goto L_0x03f8;
        L_0x0366:
            r3 = r0;
            r0 = "GLThread";
            r1 = new java.lang.StringBuilder;	 Catch:{ all -> 0x0361 }
            r1.<init>();	 Catch:{ all -> 0x0361 }
            r2 = "waiting tid=";
            r1.append(r2);	 Catch:{ all -> 0x0361 }
            r4 = r19.getId();	 Catch:{ all -> 0x0361 }
            r1.append(r4);	 Catch:{ all -> 0x0361 }
            r2 = " mHaveEglContext: ";
            r1.append(r2);	 Catch:{ all -> 0x0361 }
            r2 = r19;
            r4 = r2.mHaveEglContext;	 Catch:{ all -> 0x03fc }
            r1.append(r4);	 Catch:{ all -> 0x03fc }
            r4 = " mHaveEglSurface: ";
            r1.append(r4);	 Catch:{ all -> 0x03fc }
            r4 = r2.mHaveEglSurface;	 Catch:{ all -> 0x03fc }
            r1.append(r4);	 Catch:{ all -> 0x03fc }
            r4 = " mPaused: ";
            r1.append(r4);	 Catch:{ all -> 0x03fc }
            r4 = r2.mPaused;	 Catch:{ all -> 0x03fc }
            r1.append(r4);	 Catch:{ all -> 0x03fc }
            r4 = " mHasSurface: ";
            r1.append(r4);	 Catch:{ all -> 0x03fc }
            r4 = r2.mHasSurface;	 Catch:{ all -> 0x03fc }
            r1.append(r4);	 Catch:{ all -> 0x03fc }
            r4 = " mSurfaceIsBad: ";
            r1.append(r4);	 Catch:{ all -> 0x03fc }
            r4 = r2.mSurfaceIsBad;	 Catch:{ all -> 0x03fc }
            r1.append(r4);	 Catch:{ all -> 0x03fc }
            r4 = " mWaitingForSurface: ";
            r1.append(r4);	 Catch:{ all -> 0x03fc }
            r4 = r2.mWaitingForSurface;	 Catch:{ all -> 0x03fc }
            r1.append(r4);	 Catch:{ all -> 0x03fc }
            r4 = " mWidth: ";
            r1.append(r4);	 Catch:{ all -> 0x03fc }
            r4 = r2.mWidth;	 Catch:{ all -> 0x03fc }
            r1.append(r4);	 Catch:{ all -> 0x03fc }
            r4 = " mHeight: ";
            r1.append(r4);	 Catch:{ all -> 0x03fc }
            r4 = r2.mHeight;	 Catch:{ all -> 0x03fc }
            r1.append(r4);	 Catch:{ all -> 0x03fc }
            r4 = " mRequestRender: ";
            r1.append(r4);	 Catch:{ all -> 0x03fc }
            r4 = r2.mRequestRender;	 Catch:{ all -> 0x03fc }
            r1.append(r4);	 Catch:{ all -> 0x03fc }
            r4 = " mRenderMode: ";
            r1.append(r4);	 Catch:{ all -> 0x03fc }
            r4 = r2.mRenderMode;	 Catch:{ all -> 0x03fc }
            r1.append(r4);	 Catch:{ all -> 0x03fc }
            r1 = r1.toString();	 Catch:{ all -> 0x03fc }
            android.util.Log.i(r0, r1);	 Catch:{ all -> 0x03fc }
            r0 = io.agora.rtc.video.GLTextureView.sGLThreadManager;	 Catch:{ all -> 0x03fc }
            r0.wait();	 Catch:{ all -> 0x03fc }
            r1 = r2;
            r5 = r17;
            r4 = r18;
            r0 = 0;
            goto L_0x0021;
        L_0x03f6:
            r0 = move-exception;
            r2 = r1;
        L_0x03f8:
            monitor-exit(r15);	 Catch:{ all -> 0x03fc }
            throw r0;	 Catch:{ all -> 0x03fa }
        L_0x03fa:
            r0 = move-exception;
            goto L_0x0400;
        L_0x03fc:
            r0 = move-exception;
            goto L_0x03f8;
        L_0x03fe:
            r0 = move-exception;
            r2 = r1;
        L_0x0400:
            r1 = io.agora.rtc.video.GLTextureView.sGLThreadManager;
            monitor-enter(r1);
            r19.stopEglSurfaceLocked();	 Catch:{ all -> 0x040d }
            r19.stopEglContextLocked();	 Catch:{ all -> 0x040d }
            monitor-exit(r1);	 Catch:{ all -> 0x040d }
            throw r0;
        L_0x040d:
            r0 = move-exception;
            monitor-exit(r1);	 Catch:{ all -> 0x040d }
            goto L_0x0411;
        L_0x0410:
            throw r0;
        L_0x0411:
            goto L_0x0410;
            */
            throw new UnsupportedOperationException("Method not decompiled: io.agora.rtc.video.GLTextureView.GLThread.guardedRun():void");
        }

        public boolean ableToDraw() {
            return this.mHaveEglContext && this.mHaveEglSurface && readyToDraw();
        }

        private boolean readyToDraw() {
            if (!this.mPaused && this.mHasSurface && !this.mSurfaceIsBad && this.mWidth > 0 && this.mHeight > 0) {
                if (this.mRequestRender) {
                    return true;
                }
                if (this.mRenderMode == 1) {
                    return true;
                }
            }
            return false;
        }

        public void setRenderMode(int i) {
            if (i < 0 || i > 1) {
                throw new IllegalArgumentException("renderMode");
            }
            synchronized (GLTextureView.sGLThreadManager) {
                this.mRenderMode = i;
                GLTextureView.sGLThreadManager.notifyAll();
            }
        }

        public int getRenderMode() {
            int i;
            synchronized (GLTextureView.sGLThreadManager) {
                i = this.mRenderMode;
            }
            return i;
        }

        public void requestRender() {
            synchronized (GLTextureView.sGLThreadManager) {
                this.mRequestRender = true;
                GLTextureView.sGLThreadManager.notifyAll();
            }
        }

        public void surfaceCreated() {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:14)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
            /*
            r5 = this;
            r0 = io.agora.rtc.video.GLTextureView.sGLThreadManager;
            monitor-enter(r0);
            r1 = "GLThread";	 Catch:{ all -> 0x0043 }
            r2 = new java.lang.StringBuilder;	 Catch:{ all -> 0x0043 }
            r2.<init>();	 Catch:{ all -> 0x0043 }
            r3 = "surfaceCreated tid=";	 Catch:{ all -> 0x0043 }
            r2.append(r3);	 Catch:{ all -> 0x0043 }
            r3 = r5.getId();	 Catch:{ all -> 0x0043 }
            r2.append(r3);	 Catch:{ all -> 0x0043 }
            r2 = r2.toString();	 Catch:{ all -> 0x0043 }
            android.util.Log.i(r1, r2);	 Catch:{ all -> 0x0043 }
            r1 = 1;	 Catch:{ all -> 0x0043 }
            r5.mHasSurface = r1;	 Catch:{ all -> 0x0043 }
            r1 = io.agora.rtc.video.GLTextureView.sGLThreadManager;	 Catch:{ all -> 0x0043 }
            r1.notifyAll();	 Catch:{ all -> 0x0043 }
        L_0x0029:
            r1 = r5.mWaitingForSurface;	 Catch:{ all -> 0x0043 }
            if (r1 == 0) goto L_0x0041;	 Catch:{ all -> 0x0043 }
        L_0x002d:
            r1 = r5.mExited;	 Catch:{ all -> 0x0043 }
            if (r1 != 0) goto L_0x0041;
        L_0x0031:
            r1 = io.agora.rtc.video.GLTextureView.sGLThreadManager;	 Catch:{ InterruptedException -> 0x0039 }
            r1.wait();	 Catch:{ InterruptedException -> 0x0039 }
            goto L_0x0029;
        L_0x0039:
            r1 = java.lang.Thread.currentThread();	 Catch:{ all -> 0x0043 }
            r1.interrupt();	 Catch:{ all -> 0x0043 }
            goto L_0x0029;	 Catch:{ all -> 0x0043 }
        L_0x0041:
            monitor-exit(r0);	 Catch:{ all -> 0x0043 }
            return;	 Catch:{ all -> 0x0043 }
        L_0x0043:
            r1 = move-exception;	 Catch:{ all -> 0x0043 }
            monitor-exit(r0);	 Catch:{ all -> 0x0043 }
            goto L_0x0047;
        L_0x0046:
            throw r1;
        L_0x0047:
            goto L_0x0046;
            */
            throw new UnsupportedOperationException("Method not decompiled: io.agora.rtc.video.GLTextureView.GLThread.surfaceCreated():void");
        }

        public void surfaceDestroyed() {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:14)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
            /*
            r5 = this;
            r0 = io.agora.rtc.video.GLTextureView.sGLThreadManager;
            monitor-enter(r0);
            r1 = "GLThread";	 Catch:{ all -> 0x0043 }
            r2 = new java.lang.StringBuilder;	 Catch:{ all -> 0x0043 }
            r2.<init>();	 Catch:{ all -> 0x0043 }
            r3 = "surfaceDestroyed tid=";	 Catch:{ all -> 0x0043 }
            r2.append(r3);	 Catch:{ all -> 0x0043 }
            r3 = r5.getId();	 Catch:{ all -> 0x0043 }
            r2.append(r3);	 Catch:{ all -> 0x0043 }
            r2 = r2.toString();	 Catch:{ all -> 0x0043 }
            android.util.Log.i(r1, r2);	 Catch:{ all -> 0x0043 }
            r1 = 0;	 Catch:{ all -> 0x0043 }
            r5.mHasSurface = r1;	 Catch:{ all -> 0x0043 }
            r1 = io.agora.rtc.video.GLTextureView.sGLThreadManager;	 Catch:{ all -> 0x0043 }
            r1.notifyAll();	 Catch:{ all -> 0x0043 }
        L_0x0029:
            r1 = r5.mWaitingForSurface;	 Catch:{ all -> 0x0043 }
            if (r1 != 0) goto L_0x0041;	 Catch:{ all -> 0x0043 }
        L_0x002d:
            r1 = r5.mExited;	 Catch:{ all -> 0x0043 }
            if (r1 != 0) goto L_0x0041;
        L_0x0031:
            r1 = io.agora.rtc.video.GLTextureView.sGLThreadManager;	 Catch:{ InterruptedException -> 0x0039 }
            r1.wait();	 Catch:{ InterruptedException -> 0x0039 }
            goto L_0x0029;
        L_0x0039:
            r1 = java.lang.Thread.currentThread();	 Catch:{ all -> 0x0043 }
            r1.interrupt();	 Catch:{ all -> 0x0043 }
            goto L_0x0029;	 Catch:{ all -> 0x0043 }
        L_0x0041:
            monitor-exit(r0);	 Catch:{ all -> 0x0043 }
            return;	 Catch:{ all -> 0x0043 }
        L_0x0043:
            r1 = move-exception;	 Catch:{ all -> 0x0043 }
            monitor-exit(r0);	 Catch:{ all -> 0x0043 }
            goto L_0x0047;
        L_0x0046:
            throw r1;
        L_0x0047:
            goto L_0x0046;
            */
            throw new UnsupportedOperationException("Method not decompiled: io.agora.rtc.video.GLTextureView.GLThread.surfaceDestroyed():void");
        }

        public void onPause() {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:14)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
            /*
            r5 = this;
            r0 = io.agora.rtc.video.GLTextureView.sGLThreadManager;
            monitor-enter(r0);
            r1 = "GLThread";	 Catch:{ all -> 0x004a }
            r2 = new java.lang.StringBuilder;	 Catch:{ all -> 0x004a }
            r2.<init>();	 Catch:{ all -> 0x004a }
            r3 = "onPause tid=";	 Catch:{ all -> 0x004a }
            r2.append(r3);	 Catch:{ all -> 0x004a }
            r3 = r5.getId();	 Catch:{ all -> 0x004a }
            r2.append(r3);	 Catch:{ all -> 0x004a }
            r2 = r2.toString();	 Catch:{ all -> 0x004a }
            android.util.Log.i(r1, r2);	 Catch:{ all -> 0x004a }
            r1 = 1;	 Catch:{ all -> 0x004a }
            r5.mRequestPaused = r1;	 Catch:{ all -> 0x004a }
            r1 = io.agora.rtc.video.GLTextureView.sGLThreadManager;	 Catch:{ all -> 0x004a }
            r1.notifyAll();	 Catch:{ all -> 0x004a }
        L_0x0029:
            r1 = r5.mExited;	 Catch:{ all -> 0x004a }
            if (r1 != 0) goto L_0x0048;	 Catch:{ all -> 0x004a }
        L_0x002d:
            r1 = r5.mPaused;	 Catch:{ all -> 0x004a }
            if (r1 != 0) goto L_0x0048;	 Catch:{ all -> 0x004a }
        L_0x0031:
            r1 = "Main thread";	 Catch:{ all -> 0x004a }
            r2 = "onPause waiting for mPaused.";	 Catch:{ all -> 0x004a }
            android.util.Log.i(r1, r2);	 Catch:{ all -> 0x004a }
            r1 = io.agora.rtc.video.GLTextureView.sGLThreadManager;	 Catch:{ InterruptedException -> 0x0040 }
            r1.wait();	 Catch:{ InterruptedException -> 0x0040 }
            goto L_0x0029;
        L_0x0040:
            r1 = java.lang.Thread.currentThread();	 Catch:{ all -> 0x004a }
            r1.interrupt();	 Catch:{ all -> 0x004a }
            goto L_0x0029;	 Catch:{ all -> 0x004a }
        L_0x0048:
            monitor-exit(r0);	 Catch:{ all -> 0x004a }
            return;	 Catch:{ all -> 0x004a }
        L_0x004a:
            r1 = move-exception;	 Catch:{ all -> 0x004a }
            monitor-exit(r0);	 Catch:{ all -> 0x004a }
            goto L_0x004e;
        L_0x004d:
            throw r1;
        L_0x004e:
            goto L_0x004d;
            */
            throw new UnsupportedOperationException("Method not decompiled: io.agora.rtc.video.GLTextureView.GLThread.onPause():void");
        }

        public void onResume() {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:14)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
            /*
            r5 = this;
            r0 = io.agora.rtc.video.GLTextureView.sGLThreadManager;
            monitor-enter(r0);
            r1 = "GLThread";	 Catch:{ all -> 0x0053 }
            r2 = new java.lang.StringBuilder;	 Catch:{ all -> 0x0053 }
            r2.<init>();	 Catch:{ all -> 0x0053 }
            r3 = "onResume tid=";	 Catch:{ all -> 0x0053 }
            r2.append(r3);	 Catch:{ all -> 0x0053 }
            r3 = r5.getId();	 Catch:{ all -> 0x0053 }
            r2.append(r3);	 Catch:{ all -> 0x0053 }
            r2 = r2.toString();	 Catch:{ all -> 0x0053 }
            android.util.Log.i(r1, r2);	 Catch:{ all -> 0x0053 }
            r1 = 0;	 Catch:{ all -> 0x0053 }
            r5.mRequestPaused = r1;	 Catch:{ all -> 0x0053 }
            r2 = 1;	 Catch:{ all -> 0x0053 }
            r5.mRequestRender = r2;	 Catch:{ all -> 0x0053 }
            r5.mRenderComplete = r1;	 Catch:{ all -> 0x0053 }
            r1 = io.agora.rtc.video.GLTextureView.sGLThreadManager;	 Catch:{ all -> 0x0053 }
            r1.notifyAll();	 Catch:{ all -> 0x0053 }
        L_0x002e:
            r1 = r5.mExited;	 Catch:{ all -> 0x0053 }
            if (r1 != 0) goto L_0x0051;	 Catch:{ all -> 0x0053 }
        L_0x0032:
            r1 = r5.mPaused;	 Catch:{ all -> 0x0053 }
            if (r1 == 0) goto L_0x0051;	 Catch:{ all -> 0x0053 }
        L_0x0036:
            r1 = r5.mRenderComplete;	 Catch:{ all -> 0x0053 }
            if (r1 != 0) goto L_0x0051;	 Catch:{ all -> 0x0053 }
        L_0x003a:
            r1 = "Main thread";	 Catch:{ all -> 0x0053 }
            r2 = "onResume waiting for !mPaused.";	 Catch:{ all -> 0x0053 }
            android.util.Log.i(r1, r2);	 Catch:{ all -> 0x0053 }
            r1 = io.agora.rtc.video.GLTextureView.sGLThreadManager;	 Catch:{ InterruptedException -> 0x0049 }
            r1.wait();	 Catch:{ InterruptedException -> 0x0049 }
            goto L_0x002e;
        L_0x0049:
            r1 = java.lang.Thread.currentThread();	 Catch:{ all -> 0x0053 }
            r1.interrupt();	 Catch:{ all -> 0x0053 }
            goto L_0x002e;	 Catch:{ all -> 0x0053 }
        L_0x0051:
            monitor-exit(r0);	 Catch:{ all -> 0x0053 }
            return;	 Catch:{ all -> 0x0053 }
        L_0x0053:
            r1 = move-exception;	 Catch:{ all -> 0x0053 }
            monitor-exit(r0);	 Catch:{ all -> 0x0053 }
            goto L_0x0057;
        L_0x0056:
            throw r1;
        L_0x0057:
            goto L_0x0056;
            */
            throw new UnsupportedOperationException("Method not decompiled: io.agora.rtc.video.GLTextureView.GLThread.onResume():void");
        }

        public void onWindowResize(int r4, int r5) {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:14)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
            /*
            r3 = this;
            r0 = io.agora.rtc.video.GLTextureView.sGLThreadManager;
            monitor-enter(r0);
            r3.mWidth = r4;	 Catch:{ all -> 0x0056 }
            r3.mHeight = r5;	 Catch:{ all -> 0x0056 }
            r4 = 1;	 Catch:{ all -> 0x0056 }
            r3.mSizeChanged = r4;	 Catch:{ all -> 0x0056 }
            r3.mRequestRender = r4;	 Catch:{ all -> 0x0056 }
            r4 = 0;	 Catch:{ all -> 0x0056 }
            r3.mRenderComplete = r4;	 Catch:{ all -> 0x0056 }
            r4 = io.agora.rtc.video.GLTextureView.sGLThreadManager;	 Catch:{ all -> 0x0056 }
            r4.notifyAll();	 Catch:{ all -> 0x0056 }
        L_0x0018:
            r4 = r3.mExited;	 Catch:{ all -> 0x0056 }
            if (r4 != 0) goto L_0x0054;	 Catch:{ all -> 0x0056 }
        L_0x001c:
            r4 = r3.mPaused;	 Catch:{ all -> 0x0056 }
            if (r4 != 0) goto L_0x0054;	 Catch:{ all -> 0x0056 }
        L_0x0020:
            r4 = r3.mRenderComplete;	 Catch:{ all -> 0x0056 }
            if (r4 != 0) goto L_0x0054;	 Catch:{ all -> 0x0056 }
        L_0x0024:
            r4 = r3.ableToDraw();	 Catch:{ all -> 0x0056 }
            if (r4 == 0) goto L_0x0054;	 Catch:{ all -> 0x0056 }
        L_0x002a:
            r4 = "Main thread";	 Catch:{ all -> 0x0056 }
            r5 = new java.lang.StringBuilder;	 Catch:{ all -> 0x0056 }
            r5.<init>();	 Catch:{ all -> 0x0056 }
            r1 = "onWindowResize waiting for render complete from tid=";	 Catch:{ all -> 0x0056 }
            r5.append(r1);	 Catch:{ all -> 0x0056 }
            r1 = r3.getId();	 Catch:{ all -> 0x0056 }
            r5.append(r1);	 Catch:{ all -> 0x0056 }
            r5 = r5.toString();	 Catch:{ all -> 0x0056 }
            android.util.Log.i(r4, r5);	 Catch:{ all -> 0x0056 }
            r4 = io.agora.rtc.video.GLTextureView.sGLThreadManager;	 Catch:{ InterruptedException -> 0x004c }
            r4.wait();	 Catch:{ InterruptedException -> 0x004c }
            goto L_0x0018;
        L_0x004c:
            r4 = java.lang.Thread.currentThread();	 Catch:{ all -> 0x0056 }
            r4.interrupt();	 Catch:{ all -> 0x0056 }
            goto L_0x0018;	 Catch:{ all -> 0x0056 }
        L_0x0054:
            monitor-exit(r0);	 Catch:{ all -> 0x0056 }
            return;	 Catch:{ all -> 0x0056 }
        L_0x0056:
            r4 = move-exception;	 Catch:{ all -> 0x0056 }
            monitor-exit(r0);	 Catch:{ all -> 0x0056 }
            goto L_0x005a;
        L_0x0059:
            throw r4;
        L_0x005a:
            goto L_0x0059;
            */
            throw new UnsupportedOperationException("Method not decompiled: io.agora.rtc.video.GLTextureView.GLThread.onWindowResize(int, int):void");
        }

        public void requestExitAndWait() {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:14)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
            /*
            r2 = this;
            r0 = io.agora.rtc.video.GLTextureView.sGLThreadManager;
            monitor-enter(r0);
            r1 = 1;
            r2.mShouldExit = r1;	 Catch:{ all -> 0x0025 }
            r1 = io.agora.rtc.video.GLTextureView.sGLThreadManager;	 Catch:{ all -> 0x0025 }
            r1.notifyAll();	 Catch:{ all -> 0x0025 }
        L_0x000f:
            r1 = r2.mExited;	 Catch:{ all -> 0x0025 }
            if (r1 != 0) goto L_0x0023;
        L_0x0013:
            r1 = io.agora.rtc.video.GLTextureView.sGLThreadManager;	 Catch:{ InterruptedException -> 0x001b }
            r1.wait();	 Catch:{ InterruptedException -> 0x001b }
            goto L_0x000f;
        L_0x001b:
            r1 = java.lang.Thread.currentThread();	 Catch:{ all -> 0x0025 }
            r1.interrupt();	 Catch:{ all -> 0x0025 }
            goto L_0x000f;	 Catch:{ all -> 0x0025 }
        L_0x0023:
            monitor-exit(r0);	 Catch:{ all -> 0x0025 }
            return;	 Catch:{ all -> 0x0025 }
        L_0x0025:
            r1 = move-exception;	 Catch:{ all -> 0x0025 }
            monitor-exit(r0);	 Catch:{ all -> 0x0025 }
            goto L_0x0029;
        L_0x0028:
            throw r1;
        L_0x0029:
            goto L_0x0028;
            */
            throw new UnsupportedOperationException("Method not decompiled: io.agora.rtc.video.GLTextureView.GLThread.requestExitAndWait():void");
        }

        public void requestReleaseEglContextLocked() {
            this.mShouldReleaseEglContext = true;
            GLTextureView.sGLThreadManager.notifyAll();
        }

        public void queueEvent(Runnable runnable) {
            if (runnable != null) {
                synchronized (GLTextureView.sGLThreadManager) {
                    this.mEventQueue.add(runnable);
                    GLTextureView.sGLThreadManager.notifyAll();
                }
                return;
            }
            throw new IllegalArgumentException("r must not be null");
        }
    }

    private static class GLThreadManager {
        private static String TAG = "GLThreadManager";
        private static final int kGLES_20 = 131072;
        private static final String kMSM7K_RENDERER_PREFIX = "Q3Dimension MSM7500 ";
        private GLThread mEglOwner;
        private boolean mGLESDriverCheckComplete;
        private int mGLESVersion;
        private boolean mGLESVersionCheckComplete;
        private boolean mLimitedGLESContexts;
        private boolean mMultipleGLESContextsAllowed;

        private GLThreadManager() {
        }

        public synchronized void threadExiting(GLThread gLThread) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("exiting tid=");
            stringBuilder.append(gLThread.getId());
            Log.i("GLThread", stringBuilder.toString());
            gLThread.mExited = true;
            if (this.mEglOwner == gLThread) {
                this.mEglOwner = null;
            }
            notifyAll();
        }

        public boolean tryAcquireEglContextLocked(GLThread gLThread) {
            GLThread gLThread2 = this.mEglOwner;
            if (gLThread2 != gLThread) {
                if (gLThread2 != null) {
                    checkGLESVersion();
                    if (this.mMultipleGLESContextsAllowed != null) {
                        return true;
                    }
                    gLThread = this.mEglOwner;
                    if (gLThread != null) {
                        gLThread.requestReleaseEglContextLocked();
                    }
                    return null;
                }
            }
            this.mEglOwner = gLThread;
            notifyAll();
            return true;
        }

        public void releaseEglContextLocked(GLThread gLThread) {
            if (this.mEglOwner == gLThread) {
                this.mEglOwner = null;
            }
            notifyAll();
        }

        public synchronized boolean shouldReleaseEGLContextWhenPausing() {
            return this.mLimitedGLESContexts;
        }

        public synchronized boolean shouldTerminateEGLWhenPausing() {
            checkGLESVersion();
            return this.mMultipleGLESContextsAllowed ^ 1;
        }

        public synchronized void checkGLDriver(GL10 gl10) {
            if (!this.mGLESDriverCheckComplete) {
                checkGLESVersion();
                gl10 = gl10.glGetString(7937);
                boolean z = false;
                if (this.mGLESVersion < 131072) {
                    this.mMultipleGLESContextsAllowed = !gl10.startsWith(kMSM7K_RENDERER_PREFIX);
                    notifyAll();
                }
                if (!this.mMultipleGLESContextsAllowed) {
                    z = true;
                }
                this.mLimitedGLESContexts = z;
                String str = TAG;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("checkGLDriver renderer = \"");
                stringBuilder.append(gl10);
                stringBuilder.append("\" multipleContextsAllowed = ");
                stringBuilder.append(this.mMultipleGLESContextsAllowed);
                stringBuilder.append(" mLimitedGLESContexts = ");
                stringBuilder.append(this.mLimitedGLESContexts);
                Log.w(str, stringBuilder.toString());
                this.mGLESDriverCheckComplete = true;
            }
        }

        private void checkGLESVersion() {
            if (!this.mGLESVersionCheckComplete) {
                this.mGLESVersionCheckComplete = true;
            }
        }
    }

    public interface GLWrapper {
        GL wrap(GL gl);
    }

    static class LogWriter extends Writer {
        private StringBuilder mBuilder = new StringBuilder();

        LogWriter() {
        }

        public void close() {
            flushBuilder();
        }

        public void flush() {
            flushBuilder();
        }

        public void write(char[] cArr, int i, int i2) {
            for (int i3 = 0; i3 < i2; i3++) {
                char c = cArr[i + i3];
                if (c == '\n') {
                    flushBuilder();
                } else {
                    this.mBuilder.append(c);
                }
            }
        }

        private void flushBuilder() {
            if (this.mBuilder.length() > 0) {
                Log.v(GLTextureView.TAG, this.mBuilder.toString());
                StringBuilder stringBuilder = this.mBuilder;
                stringBuilder.delete(0, stringBuilder.length());
            }
        }
    }

    public interface Renderer {
        void onDrawFrame(GL10 gl10);

        void onSurfaceChanged(GL10 gl10, int i, int i2);

        void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig);

        void onSurfaceDestroyed(GL10 gl10);
    }

    private class SimpleEGLConfigChooser extends ComponentSizeChooser {
        public SimpleEGLConfigChooser(boolean z) {
            super(8, 8, 8, 0, z ? 16 : 0, 0);
        }
    }

    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    public GLTextureView(Context context) {
        super(context);
        init();
    }

    public GLTextureView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init();
    }

    protected void finalize() throws Throwable {
        try {
            if (this.mGLThread != null) {
                this.mGLThread.requestExitAndWait();
            }
            super.finalize();
        } catch (Throwable th) {
            super.finalize();
        }
    }

    private void init() {
        setSurfaceTextureListener(this);
    }

    public void setGLWrapper(GLWrapper gLWrapper) {
        this.mGLWrapper = gLWrapper;
    }

    public void setDebugFlags(int i) {
        this.mDebugFlags = i;
    }

    public int getDebugFlags() {
        return this.mDebugFlags;
    }

    public void setPreserveEGLContextOnPause(boolean z) {
        this.mPreserveEGLContextOnPause = z;
    }

    public boolean getPreserveEGLContextOnPause() {
        return this.mPreserveEGLContextOnPause;
    }

    public void setRenderer(Renderer renderer) {
        checkRenderThreadState();
        if (this.mEGLConfigChooser == null) {
            this.mEGLConfigChooser = new SimpleEGLConfigChooser(true);
        }
        if (this.mEGLContextFactory == null) {
            this.mEGLContextFactory = new DefaultContextFactory();
        }
        if (this.mEGLWindowSurfaceFactory == null) {
            this.mEGLWindowSurfaceFactory = new DefaultWindowSurfaceFactory();
        }
        this.mRenderer = renderer;
        this.mGLThread = new GLThread(this.mThisWeakRef);
        this.mGLThread.start();
    }

    public void setEGLContextFactory(EGLContextFactory eGLContextFactory) {
        checkRenderThreadState();
        this.mEGLContextFactory = eGLContextFactory;
    }

    public void setEGLWindowSurfaceFactory(EGLWindowSurfaceFactory eGLWindowSurfaceFactory) {
        checkRenderThreadState();
        this.mEGLWindowSurfaceFactory = eGLWindowSurfaceFactory;
    }

    public void setEGLConfigChooser(EGLConfigChooser eGLConfigChooser) {
        checkRenderThreadState();
        this.mEGLConfigChooser = eGLConfigChooser;
    }

    public void setEGLConfigChooser(boolean z) {
        setEGLConfigChooser(new SimpleEGLConfigChooser(z));
    }

    public void setEGLConfigChooser(int i, int i2, int i3, int i4, int i5, int i6) {
        setEGLConfigChooser(new ComponentSizeChooser(i, i2, i3, i4, i5, i6));
    }

    public void setEGLContextClientVersion(int i) {
        checkRenderThreadState();
        this.mEGLContextClientVersion = i;
    }

    public void setRenderMode(int i) {
        this.mGLThread.setRenderMode(i);
    }

    public int getRenderMode() {
        return this.mGLThread.getRenderMode();
    }

    public void requestRender() {
        this.mGLThread.requestRender();
    }

    public void surfaceCreated(SurfaceTexture surfaceTexture) {
        this.mGLThread.surfaceCreated();
    }

    public void surfaceDestroyed(SurfaceTexture surfaceTexture) {
        this.mGLThread.surfaceDestroyed();
    }

    public void surfaceChanged(SurfaceTexture surfaceTexture, int i, int i2, int i3) {
        this.mGLThread.onWindowResize(i2, i3);
    }

    public void onPause() {
        this.mGLThread.onPause();
    }

    public void onResume() {
        this.mGLThread.onResume();
    }

    public void queueEvent(Runnable runnable) {
        this.mGLThread.queueEvent(runnable);
    }

    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("onAttachedToWindow reattach =");
        stringBuilder.append(this.mDetached);
        Log.d(TAG, stringBuilder.toString());
        if (this.mDetached && this.mRenderer != null) {
            GLThread gLThread = this.mGLThread;
            int renderMode = gLThread != null ? gLThread.getRenderMode() : 1;
            this.mGLThread = new GLThread(this.mThisWeakRef);
            if (renderMode != 1) {
                this.mGLThread.setRenderMode(renderMode);
            }
            this.mGLThread.start();
        }
        this.mDetached = false;
    }

    protected void onDetachedFromWindow() {
        Log.d(TAG, "onDetachedFromWindow");
        GLThread gLThread = this.mGLThread;
        if (gLThread != null) {
            gLThread.requestExitAndWait();
        }
        this.mDetached = true;
        super.onDetachedFromWindow();
    }

    public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        surfaceChanged(getSurfaceTexture(), 0, i3 - i, i4 - i2);
    }

    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        surfaceCreated(surfaceTexture);
        surfaceChanged(surfaceTexture, 0, i, i2);
    }

    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        surfaceChanged(surfaceTexture, 0, i, i2);
    }

    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        surfaceDestroyed(surfaceTexture);
        return true;
    }

    private void checkRenderThreadState() {
        if (this.mGLThread != null) {
            throw new IllegalStateException("setRenderer has already been called for this instance.");
        }
    }
}
