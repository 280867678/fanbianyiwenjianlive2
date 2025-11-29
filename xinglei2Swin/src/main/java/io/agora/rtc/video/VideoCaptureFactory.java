package io.agora.rtc.video;

import android.content.Context;
import android.os.Build.VERSION;
import android.util.Log;
import com.yanzhenjie.permission.Permission;
import io.agora.rtc.internal.Logging;

public class VideoCaptureFactory {
    private static final String TAG = "CAM-FACTORY";

    static class AndroidCameraInfo {
        AndroidCameraInfo() {
        }

        private static int getNumberOfCameras(Context context) {
            int i = 0;
            if (VERSION.SDK_INT < 23) {
                if (context.getPackageManager().checkPermission(Permission.CAMERA, context.getPackageName()) != 0) {
                    Log.e(VideoCaptureFactory.TAG, "Missing android.permission.CAMERA permission, no system camera available");
                    return 0;
                }
            }
            if (VideoCaptureFactory.isLReleaseOrLater()) {
                i = VideoCaptureCamera2.getNumberOfCameras(context);
            }
            return i == 0 ? VideoCaptureCamera.getNumberOfCameras() : i;
        }
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static boolean isLReleaseOrLater() {
        /*
        r0 = android.os.Build.DEVICE;
        r1 = "ocean";
        r0 = r1.equalsIgnoreCase(r0);
        r1 = 0;
        if (r0 == 0) goto L_0x0016;
    L_0x000b:
        r0 = android.os.Build.MODEL;
        r2 = "oe106";
        r0 = r2.equalsIgnoreCase(r0);
        if (r0 == 0) goto L_0x0016;
    L_0x0015:
        return r1;
    L_0x0016:
        r0 = android.os.Build.DEVICE;
        r2 = "trident";
        r0 = r2.equalsIgnoreCase(r0);
        if (r0 == 0) goto L_0x002b;
    L_0x0020:
        r0 = android.os.Build.MODEL;
        r2 = "de106";
        r0 = r2.equalsIgnoreCase(r0);
        if (r0 == 0) goto L_0x002b;
    L_0x002a:
        return r1;
    L_0x002b:
        r0 = android.os.Build.DEVICE;
        r2 = "shark";
        r0 = r2.equalsIgnoreCase(r0);
        if (r0 == 0) goto L_0x0040;
    L_0x0035:
        r0 = android.os.Build.MODEL;
        r2 = "skr-a0";
        r0 = r2.equalsIgnoreCase(r0);
        if (r0 == 0) goto L_0x0040;
    L_0x003f:
        return r1;
    L_0x0040:
        r0 = android.os.Build.DEVICE;
        r2 = "hnnem-h";
        r0 = r2.equalsIgnoreCase(r0);
        if (r0 == 0) goto L_0x004b;
    L_0x004a:
        return r1;
    L_0x004b:
        r0 = android.os.Build.DEVICE;
        r2 = "on7xelte";
        r0 = r2.equals(r0);
        if (r0 == 0) goto L_0x0060;
    L_0x0055:
        r0 = android.os.Build.MODEL;
        r2 = "SM-G610F";
        r0 = r2.equals(r0);
        if (r0 == 0) goto L_0x0060;
    L_0x005f:
        return r1;
    L_0x0060:
        r0 = android.os.Build.DEVICE;
        r2 = "m2c";
        r0 = r2.equals(r0);
        if (r0 != 0) goto L_0x0117;
    L_0x006a:
        r0 = android.os.Build.MODEL;
        r2 = "M578CA";
        r0 = r2.equals(r0);
        if (r0 == 0) goto L_0x0076;
    L_0x0074:
        goto L_0x0117;
    L_0x0076:
        r0 = android.os.Build.MANUFACTURER;
        r2 = "samsung";
        r0 = r2.equalsIgnoreCase(r0);
        if (r0 == 0) goto L_0x00fb;
    L_0x0080:
        r0 = android.os.Build.MODEL;
        if (r0 == 0) goto L_0x00fb;
    L_0x0084:
        r2 = "SM-G930";
        r0 = r0.contains(r2);
        if (r0 != 0) goto L_0x00fa;
    L_0x008c:
        r0 = android.os.Build.MODEL;
        r2 = "SM-G935";
        r0 = r0.contains(r2);
        if (r0 != 0) goto L_0x00fa;
    L_0x0096:
        r0 = android.os.Build.MODEL;
        r2 = "SM-G950";
        r0 = r0.contains(r2);
        if (r0 != 0) goto L_0x00fa;
    L_0x00a0:
        r0 = android.os.Build.MODEL;
        r2 = "SM-G955";
        r0 = r0.contains(r2);
        if (r0 != 0) goto L_0x00fa;
    L_0x00aa:
        r0 = android.os.Build.MODEL;
        r2 = "SC-02H";
        r0 = r2.equals(r0);
        if (r0 != 0) goto L_0x00fa;
    L_0x00b4:
        r0 = android.os.Build.MODEL;
        r2 = "SCV33";
        r0 = r2.equals(r0);
        if (r0 != 0) goto L_0x00fa;
    L_0x00be:
        r0 = android.os.Build.MODEL;
        r2 = "SC-02J";
        r0 = r2.equals(r0);
        if (r0 != 0) goto L_0x00fa;
    L_0x00c8:
        r0 = android.os.Build.MODEL;
        r2 = "SCV36";
        r0 = r2.equals(r0);
        if (r0 != 0) goto L_0x00fa;
    L_0x00d2:
        r0 = android.os.Build.MODEL;
        r2 = "SM-G892A";
        r0 = r2.equals(r0);
        if (r0 != 0) goto L_0x00fa;
    L_0x00dc:
        r0 = android.os.Build.MODEL;
        r2 = "SM-G892U";
        r0 = r2.equals(r0);
        if (r0 != 0) goto L_0x00fa;
    L_0x00e6:
        r0 = android.os.Build.MODEL;
        r2 = "SC-03J";
        r0 = r2.equals(r0);
        if (r0 != 0) goto L_0x00fa;
    L_0x00f0:
        r0 = android.os.Build.MODEL;
        r2 = "SCV35";
        r0 = r2.equals(r0);
        if (r0 == 0) goto L_0x00fb;
    L_0x00fa:
        return r1;
    L_0x00fb:
        r0 = android.os.Build.MANUFACTURER;
        r2 = "oneplus";
        r0 = r2.equalsIgnoreCase(r0);
        if (r0 == 0) goto L_0x0110;
    L_0x0105:
        r0 = android.os.Build.MODEL;
        r2 = "ONEPLUS A6";
        r0 = r0.contains(r2);
        if (r0 != 0) goto L_0x0110;
    L_0x010f:
        return r1;
    L_0x0110:
        r0 = android.os.Build.VERSION.SDK_INT;
        r2 = 21;
        if (r0 < r2) goto L_0x0117;
    L_0x0116:
        r1 = 1;
    L_0x0117:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: io.agora.rtc.video.VideoCaptureFactory.isLReleaseOrLater():boolean");
    }

    public static VideoCapture createVideoCapture(int i, Context context, long j, int i2, int i3, int i4) {
        if (i4 != fetchLowPowerFlag(context)) {
            cacheLowPowerFlag(context, i4);
            VideoCapture.clearCapabilityCache(context);
        }
        if (i2 != 1) {
            if (i2 != -1 || isLReleaseOrLater() == 0 || VideoCaptureCamera2.isLegacyDevice(context, i) != 0) {
                return new VideoCaptureCamera(context, i, j, i3);
            }
        }
        return new VideoCaptureCamera2(context, i, j, i3);
    }

    public static int getNumberOfCameras(Context context) {
        return AndroidCameraInfo.getNumberOfCameras(context);
    }

    public static String getDeviceName(int i, Context context, int i2) {
        if (i2 != 1) {
            if (i2 != -1 || isLReleaseOrLater() == 0 || VideoCaptureCamera2.isLegacyDevice(context, i) != 0) {
                return VideoCaptureCamera.getName(i);
            }
        }
        return VideoCaptureCamera2.getName(i, context);
    }

    public static int getDeviceOrientation(int i, Context context, int i2) {
        if (i2 != 1) {
            if (i2 != -1 || isLReleaseOrLater() == 0 || VideoCaptureCamera2.isLegacyDevice(context, i) != 0) {
                return VideoCaptureCamera.getSensorOrientation(i);
            }
        }
        return VideoCaptureCamera2.getSensorOrientation(i, context);
    }

    public static String getCapabilities(int i, Context context) {
        if (!isLReleaseOrLater() || VideoCaptureCamera2.isLegacyDevice(context, i)) {
            i = VideoCapture.fetchCapability(i, context, VideoCaptureCamera.getCaptureName());
        } else {
            i = VideoCapture.fetchCapability(i, context, VideoCaptureCamera2.getCaptureName());
        }
        if (i == 0) {
            Logging.e(TAG, "Capability hasn't been created");
        } else {
            printCameraInfo(i);
        }
        return i;
    }

    public static void cacheLowPowerFlag(Context context, int i) {
        context = context.getSharedPreferences("CamCapsLowPower", 0).edit();
        context.putInt("Cam_LowPower", i);
        context.commit();
    }

    public static int fetchLowPowerFlag(Context context) {
        context = context.getSharedPreferences("CamCapsLowPower", 0);
        if (context != null) {
            return context.getInt("Cam_LowPower", -1);
        }
        return 0;
    }

    public static int printCameraInfo(String str) {
        int length = (str.length() / 150) + 1;
        for (int i = 0; i < length; i++) {
            try {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("lines = ");
                stringBuilder.append(length);
                stringBuilder.append(":");
                String stringBuilder2 = stringBuilder.toString();
                StringBuilder stringBuilder3;
                if (i == length - 1) {
                    stringBuilder3 = new StringBuilder();
                    stringBuilder3.append(stringBuilder2);
                    stringBuilder3.append(str.substring(i * 150, str.length()));
                    stringBuilder2 = stringBuilder3.toString();
                } else {
                    stringBuilder3 = new StringBuilder();
                    stringBuilder3.append(stringBuilder2);
                    stringBuilder3.append(str.substring(i * 150, (i + 1) * 150));
                    stringBuilder2 = stringBuilder3.toString();
                }
                Logging.d("CameraInfo", stringBuilder2);
            } catch (IndexOutOfBoundsException e) {
                e.printStackTrace();
            }
        }
        return 0;
    }
}
