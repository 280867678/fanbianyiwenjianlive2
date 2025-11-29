package io.agora.rtc.video;

import android.content.Context;
import android.graphics.RectF;

public abstract class VideoCapture {
    public static final int kCaptureFpsDefault = 0;
    public static final int kCaptureFpsLowPower = 1;
    public static final int kCaptureFpsUnknown = -1;
    private static final int kVideoI420 = 0;
    private static final int kVideoNV12 = 11;
    private static final int kVideoNV21 = 12;
    private static final int kVideoUnknown = 99;
    private static final int kVideoYUY2 = 2;
    private static final int kVideoYV12 = 1;
    protected int mCameraNativeOrientation;
    protected final Context mContext;
    protected final int mId;
    private int mLastRotation = -1;
    protected long mNativeVideoCaptureDeviceAndroid;
    protected int mPQFirst = -1;

    public static int translateToAndroidFormat(int i) {
        return i != 0 ? i != 1 ? i != 2 ? i != 12 ? 0 : 17 : 20 : 842094169 : 35;
    }

    public static int translateToEngineFormat(int i) {
        return i != 17 ? i != 20 ? i != 35 ? i != 842094169 ? 99 : 1 : 0 : 2 : 12;
    }

    public native void NotifyCameraExposureAreaChanged(float f, float f2, float f3, float f4, long j);

    public native void NotifyCameraFocusAreaChanged(float f, float f2, float f3, float f4, long j);

    public native void NotifyFaceDetection(int i, int i2, RectF[] rectFArr, long j, long j2);

    public native void ProvideCameraFrame(byte[] bArr, int i, long j);

    public native void ProvideCameraTexture(byte[] bArr, int i, long j);

    public abstract int UnRegisterNativeHandle();

    public abstract int allocate();

    public abstract void deallocate();

    public abstract float getMaxZoom();

    public native boolean isAutoFaceFocusEnabled(long j);

    public abstract boolean isAutoFaceFocusSupported();

    public abstract boolean isExposureSupported();

    public native boolean isFaceDetectionEnabled(long j);

    public abstract boolean isFocusSupported();

    public abstract boolean isTorchSupported();

    public abstract boolean isZoomSupported();

    public native void onCameraError(long j, String str);

    public abstract int setAutoFaceFocus(boolean z);

    public abstract int setCaptureFormat(int i);

    public abstract int setExposure(float f, float f2, boolean z);

    public abstract int setFaceDetection(boolean z);

    public abstract int setFocus(float f, float f2, boolean z);

    public abstract int setTorchMode(boolean z);

    public abstract int setZoom(float f);

    public abstract int startCapture(int i, int i2, int i3);

    public abstract int stopCapture();

    VideoCapture(Context context, int i, long j, int i2) {
        this.mContext = context;
        this.mId = i;
        this.mNativeVideoCaptureDeviceAndroid = j;
        this.mPQFirst = i2;
    }

    public static String fetchCapability(int i, Context context, String str) {
        context = context.getSharedPreferences("CamCaps2", 0);
        String string = context.getString("CaptureName", null);
        if (string != null) {
            if (string.equals(str) != null) {
                str = new StringBuilder();
                str.append("Cam_");
                str.append(i);
                return context.getString(str.toString(), null);
            }
        }
        i = context.edit();
        i.clear();
        i.commit();
        return null;
    }

    public static void clearCapabilityCache(Context context) {
        context.getSharedPreferences("CamCaps2", 0).edit().clear().commit();
    }

    public static void cacheCapability(int i, Context context, String str, String str2) {
        context = context.getSharedPreferences("CamCaps2", 0).edit();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Cam_");
        stringBuilder.append(i);
        context.putString(stringBuilder.toString(), str);
        context.putString("CaptureName", str2);
        context.commit();
    }

    public static boolean isEmulator() {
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
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = android.os.Build.MANUFACTURER;
        r1 = "nokia";
        r0 = r1.equalsIgnoreCase(r0);
        r1 = 0;
        if (r0 == 0) goto L_0x0020;
    L_0x000b:
        r0 = android.os.Build.DEVICE;
        r2 = "Nokia_N1";
        r0 = r2.equalsIgnoreCase(r0);
        if (r0 != 0) goto L_0x001f;
    L_0x0015:
        r0 = android.os.Build.MODEL;
        r2 = "N1";
        r0 = r2.equalsIgnoreCase(r0);
        if (r0 == 0) goto L_0x0020;
    L_0x001f:
        return r1;
    L_0x0020:
        r0 = "/system/bin/cat";	 Catch:{ IOException -> 0x006f }
        r2 = "/proc/cpuinfo";	 Catch:{ IOException -> 0x006f }
        r0 = new java.lang.String[]{r0, r2};	 Catch:{ IOException -> 0x006f }
        r2 = new java.lang.ProcessBuilder;	 Catch:{ IOException -> 0x006f }
        r2.<init>(r0);	 Catch:{ IOException -> 0x006f }
        r0 = r2.start();	 Catch:{ IOException -> 0x006f }
        r2 = new java.lang.StringBuffer;	 Catch:{ IOException -> 0x006f }
        r2.<init>();	 Catch:{ IOException -> 0x006f }
        r3 = new java.io.BufferedReader;	 Catch:{ IOException -> 0x006f }
        r4 = new java.io.InputStreamReader;	 Catch:{ IOException -> 0x006f }
        r0 = r0.getInputStream();	 Catch:{ IOException -> 0x006f }
        r5 = "utf-8";	 Catch:{ IOException -> 0x006f }
        r4.<init>(r0, r5);	 Catch:{ IOException -> 0x006f }
        r3.<init>(r4);	 Catch:{ IOException -> 0x006f }
    L_0x0046:
        r0 = r3.readLine();	 Catch:{ IOException -> 0x006f }
        if (r0 == 0) goto L_0x0050;	 Catch:{ IOException -> 0x006f }
    L_0x004c:
        r2.append(r0);	 Catch:{ IOException -> 0x006f }
        goto L_0x0046;	 Catch:{ IOException -> 0x006f }
    L_0x0050:
        r3.close();	 Catch:{ IOException -> 0x006f }
        r0 = r2.toString();	 Catch:{ IOException -> 0x006f }
        r0 = r0.toLowerCase();	 Catch:{ IOException -> 0x006f }
        r2 = "intel";
        r2 = r0.contains(r2);
        if (r2 != 0) goto L_0x006d;
    L_0x0063:
        r2 = "amd";
        r0 = r0.contains(r2);
        if (r0 == 0) goto L_0x006c;
    L_0x006b:
        goto L_0x006d;
    L_0x006c:
        return r1;
    L_0x006d:
        r0 = 1;
        return r0;
    L_0x006f:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: io.agora.rtc.video.VideoCapture.isEmulator():boolean");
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
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r2 = this;
        r0 = r2.mContext;
        if (r0 == 0) goto L_0x0029;
    L_0x0004:
        r1 = "window";
        r0 = r0.getSystemService(r1);
        if (r0 == 0) goto L_0x0029;
    L_0x000c:
        r0 = r2.mContext;
        r0 = r0.getSystemService(r1);
        r0 = (android.view.WindowManager) r0;
        r0 = r0.getDefaultDisplay();
        if (r0 == 0) goto L_0x0029;
    L_0x001a:
        r0 = r0.getRotation();	 Catch:{ RuntimeException -> 0x001f }
        return r0;
    L_0x001f:
        r0 = "VideoCapture";
        r1 = "video capture checkOrientation display getRotation throwout exception";
        io.agora.rtc.internal.Logging.e(r0, r1);
        r0 = r2.mLastRotation;
        return r0;
    L_0x0029:
        r0 = r2.mLastRotation;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: io.agora.rtc.video.VideoCapture.checkOrientation():int");
    }
}
