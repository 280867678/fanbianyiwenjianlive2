package io.agora.rtc.video;

import android.hardware.Camera;
import android.hardware.Camera.CameraInfo;
import android.hardware.Camera.Parameters;
import android.hardware.Camera.Size;
import io.agora.rtc.internal.Logging;
import java.util.ArrayList;
import java.util.List;

public class CameraHelper {
    private static final String TAG = "CameraHelper";

    public static class Capability {
        public static final int CAMERA_FACING_BACK = 0;
        public static final int CAMERA_FACING_FRONT = 1;
        public int facing;
        public int height;
        public int id;
        public int maxFps;
        public int width;

        public Capability(int i, int i2, int i3, int i4, int i5) {
            this.id = i;
            this.facing = i2;
            this.width = i3;
            this.height = i4;
            this.maxFps = i5;
        }
    }

    public static boolean checkPermission() {
        return true;
    }

    public static Capability createCapability(int i, int i2, Parameters parameters) {
        List<Size> supportedPreviewSizes = parameters.getSupportedPreviewSizes();
        List supportedPreviewFpsRange = parameters.getSupportedPreviewFpsRange();
        boolean isEmpty = supportedPreviewSizes.isEmpty();
        String str = TAG;
        if (isEmpty || supportedPreviewFpsRange.isEmpty()) {
            i = new StringBuilder();
            i.append("failed get preview size/fps, parameters = ");
            i.append(parameters.flatten());
            Logging.e(str, i.toString());
            throw new IllegalArgumentException(parameters.flatten());
        }
        Size size = (Size) supportedPreviewSizes.get(0);
        for (Size size2 : supportedPreviewSizes) {
            if (size2.width * size2.height > size.width * size.height) {
                size = size2;
            }
        }
        int i3 = ((int[]) supportedPreviewFpsRange.get(0))[1] / 1000;
        parameters = new StringBuilder();
        parameters.append("creaet capability for camera ");
        parameters.append(i);
        parameters.append(" : width: ");
        parameters.append(size.width);
        parameters.append(" , height: ");
        parameters.append(size.height);
        parameters.append(" max fps: ");
        parameters.append(i3);
        Logging.d(str, parameters.toString());
        return new Capability(i, i2, size.width, size.height, i3);
    }

    public static synchronized List<Capability> getCameraCapability() {
        List<Capability> arrayList;
        synchronized (CameraHelper.class) {
            arrayList = new ArrayList();
            int numberOfCameras = Camera.getNumberOfCameras();
            if (numberOfCameras >= 1) {
                int i = 0;
                while (i < numberOfCameras) {
                    CameraInfo cameraInfo = new CameraInfo();
                    Camera.getCameraInfo(i, cameraInfo);
                    try {
                        Camera open = Camera.open(i);
                        arrayList.add(createCapability(i, cameraInfo.facing, open.getParameters()));
                        open.release();
                        i++;
                    } catch (RuntimeException e) {
                        throw e;
                    }
                }
            } else {
                throw new RuntimeException("no camera device");
            }
        }
        return arrayList;
    }
}
