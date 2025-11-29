package io.agora.rtc.video;

import android.content.Context;
import android.hardware.Camera;
import android.hardware.Camera.CameraInfo;
import android.view.WindowManager;
import io.agora.rtc.internal.Logging;

public class CameraUtil {
    private static final String TAG = "CAMERA_UTIL";

    public static int getCameraDisplayOrientation(Context context, int i) {
        CameraInfo cameraInfo = new CameraInfo();
        Camera.getCameraInfo(i, cameraInfo);
        i = 90;
        if (context != null) {
            String str = "window";
            if (context.getSystemService(str) != null) {
                context = ((WindowManager) context.getSystemService(str)).getDefaultDisplay();
                if (context == null) {
                    Logging.e(TAG, "display is null");
                    return 90;
                }
                context = context.getRotation();
                if (context != null) {
                    if (context != 1) {
                        if (context == 2) {
                            i = 180;
                        } else if (context == 3) {
                            i = 270;
                        }
                    }
                    i = cameraInfo.facing != 1 ? (360 - ((cameraInfo.orientation + i) % 360)) % 360 : ((cameraInfo.orientation - i) + 360) % 360;
                }
                i = 0;
                if (cameraInfo.facing != 1) {
                }
            }
        }
        return i;
    }
}
