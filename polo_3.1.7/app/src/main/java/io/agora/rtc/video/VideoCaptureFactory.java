package io.agora.rtc.video;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.util.Log;
import io.agora.rtc.internal.Logging;

/* loaded from: classes2.dex */
public class VideoCaptureFactory {
    public static final String TAG = "CAM-FACTORY";

    /* loaded from: classes2.dex */
    public static class AndroidCameraInfo {
        public static int getNumberOfCameras(Context context) {
            int i2 = 0;
            if (Build.VERSION.SDK_INT >= 23 || context.getPackageManager().checkPermission("android.permission.CAMERA", context.getPackageName()) == 0) {
                if (VideoCaptureFactory.isLReleaseOrLater()) {
                    i2 = VideoCaptureCamera2.getNumberOfCameras(context);
                }
                return i2 == 0 ? VideoCaptureCamera.getNumberOfCameras() : i2;
            }
            Log.e(VideoCaptureFactory.TAG, "Missing android.permission.CAMERA permission, no system camera available");
            return 0;
        }
    }

    public static void cacheLowPowerFlag(Context context, int i2) {
        SharedPreferences.Editor edit = context.getSharedPreferences("CamCapsLowPower", 0).edit();
        edit.putInt("Cam_LowPower", i2);
        edit.commit();
    }

    public static VideoCapture createVideoCapture(int i2, Context context, long j, int i3, int i4, int i5) {
        if (i5 != fetchLowPowerFlag(context)) {
            cacheLowPowerFlag(context, i5);
            VideoCapture.clearCapabilityCache(context);
        }
        if (i3 == 1 || (i3 == -1 && isLReleaseOrLater() && !VideoCaptureCamera2.isLegacyDevice(context, i2))) {
            return new VideoCaptureCamera2(context, i2, j, i4);
        }
        return new VideoCaptureCamera(context, i2, j, i4);
    }

    public static int fetchLowPowerFlag(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("CamCapsLowPower", 0);
        if (sharedPreferences != null) {
            return sharedPreferences.getInt("Cam_LowPower", -1);
        }
        return 0;
    }

    public static String getCapabilities(int i2, Context context) {
        String str;
        if (!isLReleaseOrLater() || VideoCaptureCamera2.isLegacyDevice(context, i2)) {
            str = VideoCapture.fetchCapability(i2, context, VideoCaptureCamera.getCaptureName());
        } else {
            str = VideoCapture.fetchCapability(i2, context, VideoCaptureCamera2.getCaptureName());
        }
        if (str == null) {
            Logging.e(TAG, "Capability hasn't been created");
        } else {
            printCameraInfo(str);
        }
        return str;
    }

    public static String getDeviceName(int i2, Context context, int i3) {
        if (i3 == 1 || (i3 == -1 && isLReleaseOrLater() && !VideoCaptureCamera2.isLegacyDevice(context, i2))) {
            return VideoCaptureCamera2.getName(i2, context);
        }
        return VideoCaptureCamera.getName(i2);
    }

    public static int getDeviceOrientation(int i2, Context context, int i3) {
        if (i3 == 1 || (i3 == -1 && isLReleaseOrLater() && !VideoCaptureCamera2.isLegacyDevice(context, i2))) {
            return VideoCaptureCamera2.getSensorOrientation(i2, context);
        }
        return VideoCaptureCamera.getSensorOrientation(i2);
    }

    public static int getNumberOfCameras(Context context) {
        return AndroidCameraInfo.getNumberOfCameras(context);
    }

    public static boolean isLReleaseOrLater() {
        String str;
        if ("ocean".equalsIgnoreCase(Build.DEVICE) && "oe106".equalsIgnoreCase(Build.MODEL)) {
            return false;
        }
        if ("trident".equalsIgnoreCase(Build.DEVICE) && "de106".equalsIgnoreCase(Build.MODEL)) {
            return false;
        }
        if (("shark".equalsIgnoreCase(Build.DEVICE) && "skr-a0".equalsIgnoreCase(Build.MODEL)) || "hnnem-h".equalsIgnoreCase(Build.DEVICE)) {
            return false;
        }
        if (("on7xelte".equals(Build.DEVICE) && "SM-G610F".equals(Build.MODEL)) || "m2c".equals(Build.DEVICE) || "M578CA".equals(Build.MODEL)) {
            return false;
        }
        if (!"samsung".equalsIgnoreCase(Build.MANUFACTURER) || (str = Build.MODEL) == null || (!str.contains("SM-G930") && !Build.MODEL.contains("SM-G935") && !Build.MODEL.contains("SM-G950") && !Build.MODEL.contains("SM-G955") && !"SC-02H".equals(Build.MODEL) && !"SCV33".equals(Build.MODEL) && !"SC-02J".equals(Build.MODEL) && !"SCV36".equals(Build.MODEL) && !"SM-G892A".equals(Build.MODEL) && !"SM-G892U".equals(Build.MODEL) && !"SC-03J".equals(Build.MODEL) && !"SCV35".equals(Build.MODEL))) {
            return (!"oneplus".equalsIgnoreCase(Build.MANUFACTURER) || Build.MODEL.contains("ONEPLUS A6")) && Build.VERSION.SDK_INT >= 21;
        }
        return false;
    }

    public static int printCameraInfo(String str) {
        int length = (str.length() / 150) + 1;
        for (int i2 = 0; i2 < length; i2++) {
            try {
                String str2 = "lines = " + length + ":";
                Logging.d("CameraInfo", i2 == length - 1 ? str2 + str.substring(i2 * 150, str.length()) : str2 + str.substring(i2 * 150, (i2 + 1) * 150));
            } catch (IndexOutOfBoundsException e2) {
                e2.printStackTrace();
            }
        }
        return 0;
    }
}
