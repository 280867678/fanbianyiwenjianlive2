package io.agora.capture.video.camera;

import android.annotation.TargetApi;
import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraManager;
import android.os.Build;

@TargetApi(21)
/* loaded from: classes2.dex */
public class VideoCaptureFactory {
    private static boolean isLReleaseOrLater() {
        return Build.VERSION.SDK_INT >= 21;
    }

    private static boolean isLegacyDevice(Context context) {
        Integer num;
        CameraManager cameraManager = (CameraManager) context.getSystemService("camera");
        try {
            String[] cameraIdList = cameraManager.getCameraIdList();
            if (cameraIdList.length <= 0 || (num = (Integer) cameraManager.getCameraCharacteristics(cameraIdList[0]).get(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL)) == null) {
                return false;
            }
            return num.intValue() == 2;
        } catch (CameraAccessException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static VideoCapture createVideoCapture(Context context) {
        if (!isLReleaseOrLater() || isLegacyDevice(context)) {
            return new VideoCaptureCamera(context);
        }
        return new VideoCaptureCamera2(context);
    }
}
