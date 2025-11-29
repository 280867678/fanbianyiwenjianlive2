package io.agora.rtc.video;

import android.hardware.Camera;
import io.agora.rtc.internal.Logging;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class CameraHelper {
    public static final String TAG = "CameraHelper";

    /* loaded from: classes2.dex */
    public static class Capability {
        public static final int CAMERA_FACING_BACK = 0;
        public static final int CAMERA_FACING_FRONT = 1;
        public int facing;
        public int height;
        public int id;
        public int maxFps;
        public int width;

        public Capability(int i2, int i3, int i4, int i5, int i6) {
            this.id = i2;
            this.facing = i3;
            this.width = i4;
            this.height = i5;
            this.maxFps = i6;
        }
    }

    public static boolean checkPermission() {
        return true;
    }

    public static Capability createCapability(int i2, int i3, Camera.Parameters parameters) {
        List<Camera.Size> supportedPreviewSizes = parameters.getSupportedPreviewSizes();
        List<int[]> supportedPreviewFpsRange = parameters.getSupportedPreviewFpsRange();
        if (supportedPreviewSizes.isEmpty() || supportedPreviewFpsRange.isEmpty()) {
            Logging.e(TAG, "failed get preview size/fps, parameters = " + parameters.flatten());
            throw new IllegalArgumentException(parameters.flatten());
        }
        Camera.Size size = supportedPreviewSizes.get(0);
        for (Camera.Size size2 : supportedPreviewSizes) {
            if (size2.width * size2.height > size.width * size.height) {
                size = size2;
            }
        }
        int i4 = supportedPreviewFpsRange.get(0)[1] / 1000;
        Logging.d(TAG, "creaet capability for camera " + i2 + " : width: " + size.width + " , height: " + size.height + " max fps: " + i4);
        return new Capability(i2, i3, size.width, size.height, i4);
    }

    public static synchronized List<Capability> getCameraCapability() {
        ArrayList arrayList;
        synchronized (CameraHelper.class) {
            arrayList = new ArrayList();
            int numberOfCameras = Camera.getNumberOfCameras();
            if (numberOfCameras >= 1) {
                for (int i2 = 0; i2 < numberOfCameras; i2++) {
                    Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
                    Camera.getCameraInfo(i2, cameraInfo);
                    try {
                        Camera open = Camera.open(i2);
                        arrayList.add(createCapability(i2, cameraInfo.facing, open.getParameters()));
                        open.release();
                    } catch (RuntimeException e2) {
                        throw e2;
                    }
                }
            } else {
                throw new RuntimeException("no camera device");
            }
        }
        return arrayList;
    }
}
