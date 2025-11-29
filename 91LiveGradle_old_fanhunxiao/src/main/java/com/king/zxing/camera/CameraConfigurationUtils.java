package com.king.zxing.camera;

import android.graphics.Point;
import android.graphics.Rect;
import android.hardware.Camera;
import com.king.zxing.util.LogUtils;
import com.tencent.smtt.sdk.TbsListener;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;

public final class CameraConfigurationUtils {
    static {
        Pattern.compile(";");
    }

    public static void setFocus(Camera.Parameters parameters, boolean z, boolean z2, boolean z3) {
        List<String> supportedFocusModes = parameters.getSupportedFocusModes();
        String findSettableValue = z ? (z3 || z2) ? findSettableValue("focus mode", supportedFocusModes, "auto") : findSettableValue("focus mode", supportedFocusModes, "continuous-picture", "continuous-video", "auto") : null;
        if (!z3 && findSettableValue == null) {
            findSettableValue = findSettableValue("focus mode", supportedFocusModes, "macro", "edof");
        }
        if (findSettableValue == null) {
            return;
        }
        if (findSettableValue.equals(parameters.getFocusMode())) {
            LogUtils.m1938d("Focus mode already set to " + findSettableValue);
            return;
        }
        parameters.setFocusMode(findSettableValue);
    }

    public static void setTorch(Camera.Parameters parameters, boolean z) {
        String str;
        List<String> supportedFlashModes = parameters.getSupportedFlashModes();
        if (z) {
            str = findSettableValue("flash mode", supportedFlashModes, "torch", "on");
        } else {
            str = findSettableValue("flash mode", supportedFlashModes, "off");
        }
        if (str == null) {
            return;
        }
        if (str.equals(parameters.getFlashMode())) {
            LogUtils.m1938d("Flash mode already set to " + str);
            return;
        }
        LogUtils.m1938d("Setting flash mode to " + str);
        parameters.setFlashMode(str);
    }

    public static void setBestExposure(Camera.Parameters parameters, boolean z) {
        int minExposureCompensation = parameters.getMinExposureCompensation();
        int maxExposureCompensation = parameters.getMaxExposureCompensation();
        float exposureCompensationStep = parameters.getExposureCompensationStep();
        if (!(minExposureCompensation == 0 && maxExposureCompensation == 0)) {
            float f = 0.0f;
            if (exposureCompensationStep > 0.0f) {
                if (!z) {
                    f = 1.5f;
                }
                int round = Math.round(f / exposureCompensationStep);
                float f2 = exposureCompensationStep * ((float) round);
                int max = Math.max(Math.min(round, maxExposureCompensation), minExposureCompensation);
                if (parameters.getExposureCompensation() == max) {
                    LogUtils.m1938d("Exposure compensation already set to " + max + " / " + f2);
                    return;
                }
                LogUtils.m1938d("Setting exposure compensation to " + max + " / " + f2);
                parameters.setExposureCompensation(max);
                return;
            }
        }
        LogUtils.m1938d("Camera does not support exposure compensation");
    }

    public static void setFocusArea(Camera.Parameters parameters) {
        if (parameters.getMaxNumFocusAreas() > 0) {
            LogUtils.m1938d("Old focus areas: " + toString(parameters.getFocusAreas()));
            List<Camera.Area> buildMiddleArea = buildMiddleArea(TbsListener.ErrorCode.INFO_CODE_BASE);
            LogUtils.m1938d("Setting focus area to : " + toString(buildMiddleArea));
            parameters.setFocusAreas(buildMiddleArea);
            return;
        }
        LogUtils.m1938d("Device does not support focus areas");
    }

    public static void setMetering(Camera.Parameters parameters) {
        if (parameters.getMaxNumMeteringAreas() > 0) {
            LogUtils.m1938d("Old metering areas: " + parameters.getMeteringAreas());
            List<Camera.Area> buildMiddleArea = buildMiddleArea(TbsListener.ErrorCode.INFO_CODE_BASE);
            LogUtils.m1938d("Setting metering area to : " + toString(buildMiddleArea));
            parameters.setMeteringAreas(buildMiddleArea);
            return;
        }
        LogUtils.m1938d("Device does not support metering areas");
    }

    private static List<Camera.Area> buildMiddleArea(int i) {
        int i2 = -i;
        return Collections.singletonList(new Camera.Area(new Rect(i2, i2, i, i), 1));
    }

    public static void setVideoStabilization(Camera.Parameters parameters) {
        if (!parameters.isVideoStabilizationSupported()) {
            LogUtils.m1938d("This device does not support video stabilization");
        } else if (parameters.getVideoStabilization()) {
            LogUtils.m1938d("Video stabilization already enabled");
        } else {
            LogUtils.m1938d("Enabling video stabilization...");
            parameters.setVideoStabilization(true);
        }
    }

    public static void setBarcodeSceneMode(Camera.Parameters parameters) {
        if ("barcode".equals(parameters.getSceneMode())) {
            LogUtils.m1938d("Barcode scene mode already set");
            return;
        }
        String findSettableValue = findSettableValue("scene mode", parameters.getSupportedSceneModes(), "barcode");
        if (findSettableValue != null) {
            parameters.setSceneMode(findSettableValue);
        }
    }

    public static void setInvertColor(Camera.Parameters parameters) {
        if ("negative".equals(parameters.getColorEffect())) {
            LogUtils.m1938d("Negative effect already set");
            return;
        }
        String findSettableValue = findSettableValue("color effect", parameters.getSupportedColorEffects(), "negative");
        if (findSettableValue != null) {
            parameters.setColorEffect(findSettableValue);
        }
    }

    public static Point findBestPreviewSizeValue(Camera.Parameters parameters, Point point) {
        double d;
        int i;
        List<Camera.Size> supportedPreviewSizes = parameters.getSupportedPreviewSizes();
        if (supportedPreviewSizes == null) {
            LogUtils.m1940w("Device returned no supported preview sizes; using default");
            Camera.Size previewSize = parameters.getPreviewSize();
            if (previewSize != null) {
                return new Point(previewSize.width, previewSize.height);
            }
            throw new IllegalStateException("Parameters contained no preview size!");
        }
        if (LogUtils.isShowLog()) {
            StringBuilder sb = new StringBuilder();
            for (Camera.Size size : supportedPreviewSizes) {
                sb.append(size.width);
                sb.append('x');
                sb.append(size.height);
                sb.append(' ');
            }
            LogUtils.m1938d("Supported preview sizes: " + ((Object) sb));
        }
        int i2 = point.x;
        int i3 = point.y;
        double d2 = i2 < i3 ? ((double) i2) / ((double) i3) : ((double) i3) / ((double) i2);
        LogUtils.m1938d("screenAspectRatio: " + d2);
        Camera.Size size2 = null;
        char c = 0;
        int i4 = 0;
        for (Camera.Size size3 : supportedPreviewSizes) {
            int i5 = size3.width;
            int i6 = size3.height;
            int i7 = i5 * i6;
            if (i7 < 153600) {
                d = d2;
                i = i4;
            } else {
                boolean z = i5 < i6;
                int i8 = z ? i5 : i6;
                int i9 = z ? i6 : i5;
                Object[] objArr = new Object[2];
                objArr[c] = Integer.valueOf(i8);
                objArr[1] = Integer.valueOf(i9);
                LogUtils.m1938d(String.format("maybeFlipped:%d * %d", objArr));
                d = d2;
                i = i4;
                double d3 = ((double) i8) / ((double) i9);
                LogUtils.m1938d("aspectRatio: " + d3);
                double abs = Math.abs(d3 - d);
                LogUtils.m1938d("distortion: " + abs);
                if (abs <= 0.05d) {
                    if (i8 == point.x && i9 == point.y) {
                        Point point2 = new Point(i5, i6);
                        LogUtils.m1938d("Found preview size exactly matching screen size: " + point2);
                        return point2;
                    } else if (i7 > i) {
                        size2 = size3;
                        i4 = i7;
                        d2 = d;
                        c = 0;
                    }
                }
            }
            i4 = i;
            d2 = d;
            c = 0;
        }
        if (size2 != null) {
            Point point3 = new Point(size2.width, size2.height);
            LogUtils.m1938d("Using largest suitable preview size: " + point3);
            return point3;
        }
        Camera.Size previewSize2 = parameters.getPreviewSize();
        if (previewSize2 != null) {
            Point point4 = new Point(previewSize2.width, previewSize2.height);
            LogUtils.m1938d("No suitable preview sizes, using default: " + point4);
            return point4;
        }
        throw new IllegalStateException("Parameters contained no preview size!");
    }

    private static String findSettableValue(String str, Collection<String> collection, String... strArr) {
        LogUtils.m1938d("Requesting " + str + " value from among: " + Arrays.toString(strArr));
        LogUtils.m1938d("Supported " + str + " values: " + collection);
        if (collection != null) {
            for (String str2 : strArr) {
                if (collection.contains(str2)) {
                    LogUtils.m1938d("Can set " + str + " to: " + str2);
                    return str2;
                }
            }
        }
        LogUtils.m1938d("No supported values match");
        return null;
    }

    private static String toString(Iterable<Camera.Area> iterable) {
        if (iterable == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (Camera.Area area : iterable) {
            sb.append(area.rect);
            sb.append(':');
            sb.append(area.weight);
            sb.append(' ');
        }
        return sb.toString();
    }
}
