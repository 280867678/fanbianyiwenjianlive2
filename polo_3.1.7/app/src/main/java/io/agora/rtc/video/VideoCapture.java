package io.agora.rtc.video;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.RectF;
import android.os.Build;
import android.view.Display;
import android.view.WindowManager;
import com.slzhibo.library.http.utils.EncryptUtil;
import io.agora.rtc.internal.Logging;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/* loaded from: classes2.dex */
public abstract class VideoCapture {
    public static final int kCaptureFpsDefault = 0;
    public static final int kCaptureFpsLowPower = 1;
    public static final int kCaptureFpsUnknown = -1;
    public static final int kVideoI420 = 0;
    public static final int kVideoNV12 = 11;
    public static final int kVideoNV21 = 12;
    public static final int kVideoUnknown = 99;
    public static final int kVideoYUY2 = 2;
    public static final int kVideoYV12 = 1;
    public int mCameraNativeOrientation;
    public final Context mContext;
    public final int mId;
    public int mLastRotation = -1;
    public long mNativeVideoCaptureDeviceAndroid;
    public int mPQFirst;

    public VideoCapture(Context context, int i2, long j, int i3) {
        this.mPQFirst = -1;
        this.mContext = context;
        this.mId = i2;
        this.mNativeVideoCaptureDeviceAndroid = j;
        this.mPQFirst = i3;
    }

    public static void cacheCapability(int i2, Context context, String str, String str2) {
        SharedPreferences.Editor edit = context.getSharedPreferences("CamCaps2", 0).edit();
        edit.putString("Cam_" + i2, str);
        edit.putString("CaptureName", str2);
        edit.commit();
    }

    private int checkOrientation() {
        Display defaultDisplay;
        Context context = this.mContext;
        if (context == null || context.getSystemService("window") == null || (defaultDisplay = ((WindowManager) this.mContext.getSystemService("window")).getDefaultDisplay()) == null) {
            return this.mLastRotation;
        }
        try {
            return defaultDisplay.getRotation();
        } catch (RuntimeException unused) {
            Logging.e("VideoCapture", "video capture checkOrientation display getRotation throwout exception");
            return this.mLastRotation;
        }
    }

    public static void clearCapabilityCache(Context context) {
        context.getSharedPreferences("CamCaps2", 0).edit().clear().commit();
    }

    public static String fetchCapability(int i2, Context context, String str) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("CamCaps2", 0);
        String string = sharedPreferences.getString("CaptureName", null);
        if (string == null || !string.equals(str)) {
            SharedPreferences.Editor edit = sharedPreferences.edit();
            edit.clear();
            edit.commit();
            return null;
        }
        return sharedPreferences.getString("Cam_" + i2, null);
    }

    public static boolean isEmulator() {
        if ("nokia".equalsIgnoreCase(Build.MANUFACTURER) && ("Nokia_N1".equalsIgnoreCase(Build.DEVICE) || "N1".equalsIgnoreCase(Build.MODEL))) {
            return false;
        }
        try {
            Process start = new ProcessBuilder("/system/bin/cat", "/proc/cpuinfo").start();
            StringBuffer stringBuffer = new StringBuffer();
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(start.getInputStream(), EncryptUtil.CHARSET));
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                stringBuffer.append(readLine);
            }
            bufferedReader.close();
            String lowerCase = stringBuffer.toString().toLowerCase();
            return lowerCase.contains("intel") || lowerCase.contains("amd");
        } catch (IOException unused) {
            return false;
        }
    }

    public static int translateToAndroidFormat(int i2) {
        if (i2 == 0) {
            return 35;
        }
        if (i2 == 1) {
            return 842094169;
        }
        if (i2 != 2) {
            return i2 != 12 ? 0 : 17;
        }
        return 20;
    }

    public static int translateToEngineFormat(int i2) {
        if (i2 == 17) {
            return 12;
        }
        if (i2 == 20) {
            return 2;
        }
        if (i2 != 35) {
            return i2 != 842094169 ? 99 : 1;
        }
        return 0;
    }

    public native void NotifyCameraExposureAreaChanged(float f2, float f3, float f4, float f5, long j);

    public native void NotifyCameraFocusAreaChanged(float f2, float f3, float f4, float f5, long j);

    public native void NotifyFaceDetection(int i2, int i3, RectF[] rectFArr, long j, long j2);

    public native void ProvideCameraFrame(byte[] bArr, int i2, long j);

    public native void ProvideCameraTexture(byte[] bArr, int i2, long j);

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

    public abstract int setCaptureFormat(int i2);

    public abstract int setExposure(float f2, float f3, boolean z);

    public abstract int setFaceDetection(boolean z);

    public abstract int setFocus(float f2, float f3, boolean z);

    public abstract int setTorchMode(boolean z);

    public abstract int setZoom(float f2);

    public abstract int startCapture(int i2, int i3, int i4);

    public abstract int stopCapture();
}
