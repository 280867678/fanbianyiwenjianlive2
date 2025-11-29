package cn.bertsir.zbar;

import android.content.Context;
import android.graphics.Point;
import android.hardware.Camera;
import android.hardware.Camera.Parameters;
import android.hardware.Camera.Size;
import android.os.Build.VERSION;
import android.util.Log;
import android.view.Display;
import android.view.WindowManager;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

public final class CameraConfiguration {
    private static final double MAX_ASPECT_DISTORTION = 0.15d;
    private static final int MIN_PREVIEW_PIXELS = 153600;
    private static final String TAG = "CameraConfiguration";
    private Point cameraResolution;
    private final Context context;
    private Point screenResolution;

    public CameraConfiguration(Context context) {
        this.context = context;
    }

    public void initFromCameraParameters(Camera camera) {
        camera = camera.getParameters();
        this.screenResolution = getDisplaySize(((WindowManager) this.context.getSystemService("window")).getDefaultDisplay());
        Point point = new Point();
        Point point2 = this.screenResolution;
        point.x = point2.x;
        point.y = point2.y;
        int i = point2.x;
        int i2 = point2.y;
        if (i < i2) {
            point.x = i2;
            point.y = point2.x;
        }
        this.cameraResolution = findBestPreviewSizeValue(camera, point);
    }

    private Point getDisplaySize(Display display) {
        Point point = new Point();
        if (VERSION.SDK_INT >= 13) {
            display.getSize(point);
        } else {
            point.set(display.getWidth(), display.getHeight());
        }
        return point;
    }

    public void setDesiredCameraParameters(Camera camera, boolean z) {
        z = camera.getParameters();
        if (z) {
            Point point = this.cameraResolution;
            z.setPreviewSize(point.x, point.y);
            camera.setParameters(z);
            z = camera.getParameters().getPreviewSize();
            if (z) {
                point = this.cameraResolution;
                if (!(point.x == z.width && point.y == z.height)) {
                    point = this.cameraResolution;
                    point.x = z.width;
                    point.y = z.height;
                }
            }
            camera.setDisplayOrientation(true);
            return;
        }
        Log.w(TAG, "Device error: no camera parameters are available. Proceeding without configuration.");
    }

    public Point getCameraResolution() {
        return this.cameraResolution;
    }

    public Point getScreenResolution() {
        return this.screenResolution;
    }

    private Point findBestPreviewSizeValue(Parameters parameters, Point point) {
        Point point2 = point;
        Collection supportedPreviewSizes = parameters.getSupportedPreviewSizes();
        String str = TAG;
        if (supportedPreviewSizes == null) {
            Log.w(str, "Device returned no supported preview sizes; using default");
            Size previewSize = parameters.getPreviewSize();
            return new Point(previewSize.width, previewSize.height);
        }
        StringBuilder stringBuilder;
        List<Size> arrayList = new ArrayList(supportedPreviewSizes);
        Collections.sort(arrayList, new Comparator<Size>() {
            public int compare(Size size, Size size2) {
                int i = size.height * size.width;
                size = size2.height * size2.width;
                if (size < i) {
                    return -1;
                }
                return size > i ? 1 : null;
            }
        });
        if (Log.isLoggable(str, 4)) {
            stringBuilder = new StringBuilder();
            for (Size size : arrayList) {
                stringBuilder.append(size.width);
                stringBuilder.append('x');
                stringBuilder.append(size.height);
                stringBuilder.append(' ');
            }
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Supported preview sizes: ");
            stringBuilder2.append(stringBuilder);
            Log.i(str, stringBuilder2.toString());
        }
        double d = (double) point2.x;
        double d2 = (double) point2.y;
        Double.isNaN(d);
        Double.isNaN(d2);
        d /= d2;
        Iterator it = arrayList.iterator();
        while (true) {
            int i = 0;
            if (!it.hasNext()) {
                break;
            }
            Size size2 = (Size) it.next();
            int i2 = size2.width;
            int i3 = size2.height;
            if (i2 * i3 < MIN_PREVIEW_PIXELS) {
                it.remove();
            } else {
                if (i2 < i3) {
                    i = 1;
                }
                int i4 = i != 0 ? i3 : i2;
                i = i != 0 ? i2 : i3;
                double d3 = (double) i4;
                double d4 = (double) i;
                Double.isNaN(d3);
                Double.isNaN(d4);
                if (Math.abs((d3 / d4) - d) > MAX_ASPECT_DISTORTION) {
                    it.remove();
                } else if (i4 == point2.x && i == point2.y) {
                    point2 = new Point(i2, i3);
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("Found preview size exactly matching screen size: ");
                    stringBuilder.append(point2);
                    Log.i(str, stringBuilder.toString());
                    return point2;
                }
            }
        }
        if (arrayList.isEmpty()) {
            previewSize = parameters.getPreviewSize();
            Point point3 = new Point(previewSize.width, previewSize.height);
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append("No suitable preview sizes, using default: ");
            stringBuilder3.append(point3);
            Log.i(str, stringBuilder3.toString());
            return point3;
        }
        previewSize = (Size) arrayList.get(0);
        point3 = new Point(previewSize.width, previewSize.height);
        stringBuilder3 = new StringBuilder();
        stringBuilder3.append("Using largest suitable preview size: ");
        stringBuilder3.append(point3);
        Log.i(str, stringBuilder3.toString());
        return point3;
    }
}
