package com.cjt2325.cameralibrary.p263c;

import android.content.Context;
import android.hardware.Camera;
import android.util.Log;
import android.view.WindowManager;
import com.amap.api.maps.utils.SpatialRelationUtil;
import com.tencent.openqq.protocol.imsdk.im_common;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.cjt2325.cameralibrary.c.b */
/* loaded from: classes.dex */
public class CameraParamUtil {

    /* renamed from: b */
    private static CameraParamUtil f14544b;

    /* renamed from: a */
    private C2954a f14545a = new C2954a();

    private CameraParamUtil() {
    }

    /* renamed from: a */
    public static CameraParamUtil m10286a() {
        CameraParamUtil bVar = f14544b;
        if (bVar != null) {
            return bVar;
        }
        f14544b = new CameraParamUtil();
        return f14544b;
    }

    /* renamed from: a */
    public Camera.Size m10281a(List<Camera.Size> list, int i, float f) {
        Collections.sort(list, this.f14545a);
        Iterator<Camera.Size> it2 = list.iterator();
        int i2 = 0;
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Camera.Size next = it2.next();
            if (next.width > i && m10284a(next, f)) {
                Log.i("JCameraView", "MakeSure Preview :w = " + next.width + " h = " + next.height);
                break;
            }
            i2++;
        }
        if (i2 == list.size()) {
            return m10283a(list, f);
        }
        return list.get(i2);
    }

    /* renamed from: b */
    public Camera.Size m10279b(List<Camera.Size> list, int i, float f) {
        Collections.sort(list, this.f14545a);
        Iterator<Camera.Size> it2 = list.iterator();
        int i2 = 0;
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Camera.Size next = it2.next();
            if (next.width > i && m10284a(next, f)) {
                Log.i("JCameraView", "MakeSure Picture :w = " + next.width + " h = " + next.height);
                break;
            }
            i2++;
        }
        if (i2 == list.size()) {
            return m10283a(list, f);
        }
        return list.get(i2);
    }

    /* renamed from: a */
    private Camera.Size m10283a(List<Camera.Size> list, float f) {
        int i = 0;
        float f2 = 100.0f;
        for (int i2 = 0; i2 < list.size(); i2++) {
            Camera.Size size = list.get(i2);
            float f3 = f - (size.width / size.height);
            if (Math.abs(f3) < f2) {
                f2 = Math.abs(f3);
                i = i2;
            }
        }
        return list.get(i);
    }

    /* renamed from: a */
    private boolean m10284a(Camera.Size size, float f) {
        return ((double) Math.abs((((float) size.width) / ((float) size.height)) - f)) <= 0.2d;
    }

    /* renamed from: a */
    public boolean m10280a(List<String> list, String str) {
        for (int i = 0; i < list.size(); i++) {
            if (str.equals(list.get(i))) {
                Log.i("JCameraView", "FocusMode supported " + str);
                return true;
            }
        }
        Log.i("JCameraView", "FocusMode not supported " + str);
        return false;
    }

    /* renamed from: a */
    public boolean m10282a(List<Integer> list, int i) {
        for (int i2 = 0; i2 < list.size(); i2++) {
            if (i == list.get(i2).intValue()) {
                Log.i("JCameraView", "Formats supported " + i);
                return true;
            }
        }
        Log.i("JCameraView", "Formats not supported " + i);
        return false;
    }

    /* compiled from: CameraParamUtil.java */
    /* renamed from: com.cjt2325.cameralibrary.c.b$a */
    /* loaded from: classes.dex */
    private class C2954a implements Comparator<Camera.Size> {
        private C2954a() {
        }

        /* renamed from: a */
        public int compare(Camera.Size size, Camera.Size size2) {
            if (size.width == size2.width) {
                return 0;
            }
            return size.width > size2.width ? 1 : -1;
        }
    }

    /* renamed from: a */
    public int m10285a(Context context, int i) {
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        Camera.getCameraInfo(i, cameraInfo);
        int i2 = 0;
        switch (((WindowManager) context.getSystemService("window")).getDefaultDisplay().getRotation()) {
            case 1:
                i2 = 90;
                break;
            case 2:
                i2 = 180;
                break;
            case 3:
                i2 = im_common.WPA_QZONE;
                break;
        }
        if (cameraInfo.facing == 1) {
            return (360 - ((cameraInfo.orientation + i2) % SpatialRelationUtil.A_CIRCLE_DEGREE)) % SpatialRelationUtil.A_CIRCLE_DEGREE;
        }
        return ((cameraInfo.orientation - i2) + SpatialRelationUtil.A_CIRCLE_DEGREE) % SpatialRelationUtil.A_CIRCLE_DEGREE;
    }
}
