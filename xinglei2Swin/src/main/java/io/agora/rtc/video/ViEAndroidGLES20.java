package io.agora.rtc.video;

import android.app.ActivityManager;
import android.content.Context;
import android.content.res.Configuration;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.opengl.GLSurfaceView.EGLConfigChooser;
import android.opengl.GLSurfaceView.Renderer;
import io.agora.rtc.internal.Logging;
import java.util.concurrent.locks.ReentrantLock;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.opengles.GL10;

public class ViEAndroidGLES20 extends GLSurfaceView implements Renderer {
    private static final boolean DEBUG = false;
    private static String TAG = "ViEAndroidGLES20";
    private int mLastRotation = -1;
    private ReentrantLock nativeFunctionLock = new ReentrantLock();
    private boolean nativeFunctionsRegisted = false;
    private int nativeGLPragram = 0;
    private boolean nativeGLResourceUpdated = false;
    private int[] nativeGLTextureId = new int[]{0, 0, 0};
    private long nativeObject = 0;
    private boolean openGLCreated = false;
    private boolean surfaceCreated = false;
    private int viewHeight = 0;
    private int viewWidth = 0;

    private static class ConfigChooser implements EGLConfigChooser {
        private static int EGL_OPENGL_ES2_BIT = 4;
        private static int[] s_configAttribs2 = new int[]{12324, 4, 12323, 4, 12322, 4, 12352, EGL_OPENGL_ES2_BIT, 12344};
        protected int mAlphaSize;
        protected int mBlueSize;
        protected int mDepthSize;
        protected int mGreenSize;
        protected int mRedSize;
        protected int mStencilSize;
        private int[] mValue = new int[1];

        public ConfigChooser(int i, int i2, int i3, int i4, int i5, int i6) {
            this.mRedSize = i;
            this.mGreenSize = i2;
            this.mBlueSize = i3;
            this.mAlphaSize = i4;
            this.mDepthSize = i5;
            this.mStencilSize = i6;
        }

        public EGLConfig chooseConfig(EGL10 egl10, EGLDisplay eGLDisplay) {
            int[] iArr = new int[1];
            egl10.eglChooseConfig(eGLDisplay, s_configAttribs2, null, 0, iArr);
            int i = iArr[0];
            if (i <= 0) {
                Logging.w(ViEAndroidGLES20.TAG, "no configurations found");
                return null;
            }
            EGLConfig[] eGLConfigArr = new EGLConfig[i];
            egl10.eglChooseConfig(eGLDisplay, s_configAttribs2, eGLConfigArr, i, iArr);
            return chooseConfig(egl10, eGLDisplay, eGLConfigArr);
        }

        public EGLConfig chooseConfig(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig[] eGLConfigArr) {
            for (EGLConfig eGLConfig : eGLConfigArr) {
                EGL10 egl102 = egl10;
                EGLDisplay eGLDisplay2 = eGLDisplay;
                EGLConfig eGLConfig2 = eGLConfig;
                int findConfigAttrib = findConfigAttrib(egl102, eGLDisplay2, eGLConfig2, 12325, 0);
                int findConfigAttrib2 = findConfigAttrib(egl102, eGLDisplay2, eGLConfig2, 12326, 0);
                if (findConfigAttrib >= this.mDepthSize) {
                    if (findConfigAttrib2 >= this.mStencilSize) {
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
            }
            return null;
        }

        private int findConfigAttrib(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, int i, int i2) {
            return egl10.eglGetConfigAttrib(eGLDisplay, eGLConfig, i, this.mValue) != null ? this.mValue[null] : i2;
        }

        private void printConfigs(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig[] eGLConfigArr) {
            Logging.w(ViEAndroidGLES20.TAG, String.format("%d configurations", new Object[]{Integer.valueOf(eGLConfigArr.length)}));
            for (EGLConfig printConfig : eGLConfigArr) {
                Logging.w(ViEAndroidGLES20.TAG, String.format("Configuration %d:\n", new Object[]{Integer.valueOf(r1)}));
                printConfig(egl10, eGLDisplay, printConfig);
            }
        }

        private void printConfig(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig) {
            int[] iArr = new int[]{12320, 12321, 12322, 12323, 12324, 12325, 12326, 12327, 12328, 12329, 12330, 12331, 12332, 12333, 12334, 12335, 12336, 12337, 12338, 12339, 12340, 12343, 12342, 12341, 12345, 12346, 12347, 12348, 12349, 12350, 12351, 12352, 12354};
            String[] strArr = new String[]{"EGL_BUFFER_SIZE", "EGL_ALPHA_SIZE", "EGL_BLUE_SIZE", "EGL_GREEN_SIZE", "EGL_RED_SIZE", "EGL_DEPTH_SIZE", "EGL_STENCIL_SIZE", "EGL_CONFIG_CAVEAT", "EGL_CONFIG_ID", "EGL_LEVEL", "EGL_MAX_PBUFFER_HEIGHT", "EGL_MAX_PBUFFER_PIXELS", "EGL_MAX_PBUFFER_WIDTH", "EGL_NATIVE_RENDERABLE", "EGL_NATIVE_VISUAL_ID", "EGL_NATIVE_VISUAL_TYPE", "EGL_PRESERVED_RESOURCES", "EGL_SAMPLES", "EGL_SAMPLE_BUFFERS", "EGL_SURFACE_TYPE", "EGL_TRANSPARENT_TYPE", "EGL_TRANSPARENT_RED_VALUE", "EGL_TRANSPARENT_GREEN_VALUE", "EGL_TRANSPARENT_BLUE_VALUE", "EGL_BIND_TO_TEXTURE_RGB", "EGL_BIND_TO_TEXTURE_RGBA", "EGL_MIN_SWAP_INTERVAL", "EGL_MAX_SWAP_INTERVAL", "EGL_LUMINANCE_SIZE", "EGL_ALPHA_MASK_SIZE", "EGL_COLOR_BUFFER_TYPE", "EGL_RENDERABLE_TYPE", "EGL_CONFORMANT"};
            int[] iArr2 = new int[1];
            for (int i = 0; i < iArr.length; i++) {
                int i2 = iArr[i];
                Object obj = strArr[i];
                if (egl10.eglGetConfigAttrib(eGLDisplay, eGLConfig, i2, iArr2)) {
                    Logging.w(ViEAndroidGLES20.TAG, String.format("  %s: %d\n", new Object[]{obj, Integer.valueOf(iArr2[0])}));
                } else {
                    while (egl10.eglGetError() != 12288) {
                    }
                }
            }
        }
    }

    private native int CreateOpenGLNative(long j, int i, int i2);

    private native void DrawNative(long j);

    private native void OnCfgChangedNative(long j, int i);

    public void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
    }

    public static boolean UseOpenGL2(Object obj) {
        return ViEAndroidGLES20.class.isInstance(obj);
    }

    public ViEAndroidGLES20(Context context) {
        super(context);
        init(false, 0, 0);
    }

    public ViEAndroidGLES20(Context context, boolean z, int i, int i2) {
        super(context);
        init(z, i, i2);
    }

    private void init(boolean z, int i, int i2) {
        EGLConfigChooser configChooser;
        ViEAndroidGLES20 viEAndroidGLES20 = this;
        if (z) {
            getHolder().setFormat(-3);
        }
        setEGLContextClientVersion(2);
        if (z) {
            int i3 = i;
            int i4 = i2;
            configChooser = new ConfigChooser(8, 8, 8, 8, i3, i4);
        } else {
            EGLConfigChooser configChooser2 = new ConfigChooser(5, 6, 5, 0, i, i2);
        }
        setEGLConfigChooser(configChooser);
        setRenderer(this);
        setRenderMode(0);
    }

    private static void checkEglError(java.lang.String r5, javax.microedition.khronos.egl.EGL10 r6) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
    L_0x0000:
        r0 = r6.eglGetError();
        r1 = 12288; // 0x3000 float:1.7219E-41 double:6.071E-320;
        if (r0 == r1) goto L_0x0029;
    L_0x0008:
        r1 = TAG;	 Catch:{ Exception -> 0x0021 }
        r2 = "%s: EGL error: 0x%x";	 Catch:{ Exception -> 0x0021 }
        r3 = 2;	 Catch:{ Exception -> 0x0021 }
        r3 = new java.lang.Object[r3];	 Catch:{ Exception -> 0x0021 }
        r4 = 0;	 Catch:{ Exception -> 0x0021 }
        r3[r4] = r5;	 Catch:{ Exception -> 0x0021 }
        r4 = 1;	 Catch:{ Exception -> 0x0021 }
        r0 = java.lang.Integer.valueOf(r0);	 Catch:{ Exception -> 0x0021 }
        r3[r4] = r0;	 Catch:{ Exception -> 0x0021 }
        r0 = java.lang.String.format(r2, r3);	 Catch:{ Exception -> 0x0021 }
        io.agora.rtc.internal.Logging.e(r1, r0);	 Catch:{ Exception -> 0x0021 }
        goto L_0x0000;
    L_0x0021:
        r0 = "AGORA_SDK";
        r1 = "egl error!!, video may not displayed!!";
        android.util.Log.e(r0, r1);
        goto L_0x0000;
    L_0x0029:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: io.agora.rtc.video.ViEAndroidGLES20.checkEglError(java.lang.String, javax.microedition.khronos.egl.EGL10):void");
    }

    public static boolean IsSupported(Context context) {
        context = ((ActivityManager) context.getSystemService("activity")).getDeviceConfigurationInfo();
        if (context != null && context.reqGlEsVersion >= 131072) {
            return true;
        }
        return false;
    }

    public void onDrawFrame(GL10 gl10) {
        updateOrientation();
        this.nativeFunctionLock.lock();
        if (this.nativeFunctionsRegisted != null) {
            if (this.surfaceCreated != null) {
                if (this.openGLCreated == null) {
                    if (CreateOpenGLNative(this.nativeObject, this.viewWidth, this.viewHeight) != null) {
                        this.nativeFunctionLock.unlock();
                        return;
                    }
                    this.openGLCreated = true;
                }
                DrawNative(this.nativeObject);
                this.nativeFunctionLock.unlock();
                return;
            }
        }
        this.nativeFunctionLock.unlock();
    }

    public void onSurfaceChanged(javax.microedition.khronos.opengles.GL10 r5, int r6, int r7) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r4 = this;
        r5 = 1;
        r4.surfaceCreated = r5;
        r4.viewWidth = r6;
        r4.viewHeight = r7;
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r1 = "Surface changed to width ";
        r0.append(r1);
        r0.append(r6);
        r1 = " height ";
        r0.append(r1);
        r0.append(r7);
        r0 = r0.toString();
        r1 = "AGORA_SDK";
        android.util.Log.i(r1, r0);
        r0 = r4.nativeFunctionLock;
        r0.lock();
        r0 = r4.nativeFunctionsRegisted;	 Catch:{ Exception -> 0x0040 }
        if (r0 == 0) goto L_0x0038;	 Catch:{ Exception -> 0x0040 }
    L_0x002e:
        r2 = r4.nativeObject;	 Catch:{ Exception -> 0x0040 }
        r6 = r4.CreateOpenGLNative(r2, r6, r7);	 Catch:{ Exception -> 0x0040 }
        if (r6 != 0) goto L_0x0038;	 Catch:{ Exception -> 0x0040 }
    L_0x0036:
        r4.openGLCreated = r5;	 Catch:{ Exception -> 0x0040 }
    L_0x0038:
        r5 = r4.nativeFunctionLock;
        r5.unlock();
        goto L_0x0046;
    L_0x003e:
        r5 = move-exception;
        goto L_0x0047;
    L_0x0040:
        r5 = "Exception occurs when create RtcEngine";	 Catch:{ all -> 0x003e }
        android.util.Log.w(r1, r5);	 Catch:{ all -> 0x003e }
        goto L_0x0038;
    L_0x0046:
        return;
    L_0x0047:
        r6 = r4.nativeFunctionLock;
        r6.unlock();
        goto L_0x004e;
    L_0x004d:
        throw r5;
    L_0x004e:
        goto L_0x004d;
        */
        throw new UnsupportedOperationException("Method not decompiled: io.agora.rtc.video.ViEAndroidGLES20.onSurfaceChanged(javax.microedition.khronos.opengles.GL10, int, int):void");
    }

    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        updateOrientation();
    }

    private int checkOrientation() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r2 = this;
        r0 = r2.getContext();
        if (r0 == 0) goto L_0x0031;
    L_0x0006:
        r0 = r2.getContext();
        r1 = "window";
        r0 = r0.getSystemService(r1);
        if (r0 == 0) goto L_0x0031;
    L_0x0012:
        r0 = r2.getContext();
        r0 = r0.getSystemService(r1);
        r0 = (android.view.WindowManager) r0;
        r0 = r0.getDefaultDisplay();
        if (r0 == 0) goto L_0x0031;
    L_0x0022:
        r0 = r0.getRotation();	 Catch:{ RuntimeException -> 0x0027 }
        return r0;
    L_0x0027:
        r0 = TAG;
        r1 = "checkOrientation display getRotation throwout exception";
        io.agora.rtc.internal.Logging.e(r0, r1);
        r0 = r2.mLastRotation;
        return r0;
    L_0x0031:
        r0 = r2.mLastRotation;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: io.agora.rtc.video.ViEAndroidGLES20.checkOrientation():int");
    }

    private void updateOrientation() {
        int checkOrientation = checkOrientation();
        if (checkOrientation != this.mLastRotation) {
            this.nativeFunctionLock.lock();
            if (this.nativeFunctionsRegisted) {
                OnCfgChangedNative(this.nativeObject, checkOrientation);
            }
            this.mLastRotation = checkOrientation;
            this.nativeFunctionLock.unlock();
        }
    }

    public void RegisterNativeObject(long j) {
        this.nativeFunctionLock.lock();
        this.nativeObject = j;
        this.nativeFunctionsRegisted = 1;
        this.nativeFunctionLock.unlock();
    }

    public void DeRegisterNativeObject() {
        this.nativeFunctionLock.lock();
        this.nativeFunctionsRegisted = false;
        this.openGLCreated = false;
        this.nativeObject = 0;
        this.nativeFunctionLock.unlock();
        releaseOpenGLResource();
    }

    public void ReDraw() {
        if (this.surfaceCreated) {
            requestRender();
        }
    }

    public void UpdateOpenGLResource(int[] iArr) {
        this.nativeGLPragram = iArr[0];
        int i = 0;
        while (i < 3) {
            int i2 = i + 1;
            this.nativeGLTextureId[i] = iArr[i2];
            i = i2;
        }
        this.nativeGLResourceUpdated = true;
        String str = TAG;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("UpdateOpenGLResource, program = ");
        stringBuilder.append(iArr[0]);
        stringBuilder.append(" texture[0~2] = ");
        stringBuilder.append(iArr[1]);
        String str2 = " ,";
        stringBuilder.append(str2);
        stringBuilder.append(iArr[2]);
        stringBuilder.append(str2);
        stringBuilder.append(iArr[3]);
        Logging.i(str, stringBuilder.toString());
    }

    public void releaseOpenGLResource() {
        if (this.nativeGLResourceUpdated) {
            queueEvent(new Runnable() {
                public void run() {
                    String access$000 = ViEAndroidGLES20.TAG;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("releaseOpenGLResource, value = ");
                    stringBuilder.append(ViEAndroidGLES20.this.nativeGLPragram);
                    String str = " ,";
                    stringBuilder.append(str);
                    stringBuilder.append(ViEAndroidGLES20.this.nativeGLTextureId[0]);
                    stringBuilder.append(str);
                    stringBuilder.append(ViEAndroidGLES20.this.nativeGLTextureId[1]);
                    stringBuilder.append(str);
                    stringBuilder.append(ViEAndroidGLES20.this.nativeGLTextureId[2]);
                    Logging.i(access$000, stringBuilder.toString());
                    GLES20.glDeleteProgram(ViEAndroidGLES20.this.nativeGLPragram);
                    GLES20.glDeleteTextures(3, ViEAndroidGLES20.this.nativeGLTextureId, 0);
                    int glGetError = GLES20.glGetError();
                    if (glGetError != 0) {
                        String access$0002 = ViEAndroidGLES20.TAG;
                        StringBuilder stringBuilder2 = new StringBuilder();
                        stringBuilder2.append("glDelete error: ");
                        stringBuilder2.append(glGetError);
                        Logging.e(access$0002, stringBuilder2.toString());
                    }
                }
            });
            this.nativeGLResourceUpdated = false;
        }
    }
}
