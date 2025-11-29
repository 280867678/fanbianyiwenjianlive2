package p114io.agora.rtc.video;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.util.Log;
import p114io.agora.rtc.internal.Logging;

/* renamed from: io.agora.rtc.video.VideoCaptureFactory */
public class VideoCaptureFactory {
    private static final String TAG = "CAM-FACTORY";

    /* renamed from: io.agora.rtc.video.VideoCaptureFactory$AndroidCameraInfo */
    static class AndroidCameraInfo {
        AndroidCameraInfo() {
        }

        /* access modifiers changed from: private */
        public static int getNumberOfCameras(Context context) {
            int i = 0;
            if (Build.VERSION.SDK_INT >= 23 || context.getPackageManager().checkPermission("android.permission.CAMERA", context.getPackageName()) == 0) {
                if (VideoCaptureFactory.isLReleaseOrLater()) {
                    i = VideoCaptureCamera2.getNumberOfCameras(context);
                }
                return i == 0 ? VideoCaptureCamera.getNumberOfCameras() : i;
            }
            Log.e(VideoCaptureFactory.TAG, "Missing android.permission.CAMERA permission, no system camera available");
            return 0;
        }
    }

    /* access modifiers changed from: private */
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
        if ("samsung".equalsIgnoreCase(Build.MANUFACTURER) && (str = Build.MODEL) != null && (str.contains("SM-G930") || Build.MODEL.contains("SM-G935") || Build.MODEL.contains("SM-G950") || Build.MODEL.contains("SM-G955") || "SC-02H".equals(Build.MODEL) || "SCV33".equals(Build.MODEL) || "SC-02J".equals(Build.MODEL) || "SCV36".equals(Build.MODEL) || "SM-G892A".equals(Build.MODEL) || "SM-G892U".equals(Build.MODEL) || "SC-03J".equals(Build.MODEL) || "SCV35".equals(Build.MODEL))) {
            return false;
        }
        if ((!"oneplus".equalsIgnoreCase(Build.MANUFACTURER) || Build.MODEL.contains("ONEPLUS A6")) && Build.VERSION.SDK_INT >= 21) {
            return true;
        }
        return false;
    }

    public static VideoCapture createVideoCapture(int i, Context context, long j, int i2, int i3, int i4) {
        if (i4 != fetchLowPowerFlag(context)) {
            cacheLowPowerFlag(context, i4);
            VideoCapture.clearCapabilityCache(context);
        }
        if (i2 == 1 || (i2 == -1 && isLReleaseOrLater() && !VideoCaptureCamera2.isLegacyDevice(context, i))) {
            return new VideoCaptureCamera2(context, i, j, i3);
        }
        return new VideoCaptureCamera(context, i, j, i3);
    }

    public static int getNumberOfCameras(Context context) {
        return AndroidCameraInfo.getNumberOfCameras(context);
    }

    public static String getDeviceName(int i, Context context, int i2) {
        if (i2 == 1 || (i2 == -1 && isLReleaseOrLater() && !VideoCaptureCamera2.isLegacyDevice(context, i))) {
            return VideoCaptureCamera2.getName(i, context);
        }
        return VideoCaptureCamera.getName(i);
    }

    public static int getDeviceOrientation(int i, Context context, int i2) {
        if (i2 == 1 || (i2 == -1 && isLReleaseOrLater() && !VideoCaptureCamera2.isLegacyDevice(context, i))) {
            return VideoCaptureCamera2.getSensorOrientation(i, context);
        }
        return VideoCaptureCamera.getSensorOrientation(i);
    }

    public static String getCapabilities(int i, Context context) {
        String str;
        if (!isLReleaseOrLater() || VideoCaptureCamera2.isLegacyDevice(context, i)) {
            str = VideoCapture.fetchCapability(i, context, VideoCaptureCamera.getCaptureName());
        } else {
            str = VideoCapture.fetchCapability(i, context, VideoCaptureCamera2.getCaptureName());
        }
        if (str == null) {
            Logging.m3300e(TAG, "Capability hasn't been created");
        } else {
            printCameraInfo(str);
        }
        return str;
    }

    public static void cacheLowPowerFlag(Context context, int i) {
        SharedPreferences.Editor edit = context.getSharedPreferences("CamCapsLowPower", 0).edit();
        edit.putInt("Cam_LowPower", i);
        edit.commit();
    }

    public static int fetchLowPowerFlag(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("CamCapsLowPower", 0);
        if (sharedPreferences != null) {
            return sharedPreferences.getInt("Cam_LowPower", -1);
        }
        return 0;
    }

    public static int printCameraInfo(String str) {
        int length = (str.length() / 150) + 1;
        for (int i = 0; i < length; i++) {
            try {
                String str2 = "lines = " + length + ":";
                Logging.m3298d("CameraInfo", i == length - 1 ? str2 + str.substring(i * 150, str.length()) : str2 + str.substring(i * 150, (i + 1) * 150));
            } catch (IndexOutOfBoundsException e) {
                e.printStackTrace();
            }
        }
        return 0;
    }
}
