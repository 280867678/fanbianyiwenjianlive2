package io.agora.rtc.utils;

import android.content.Context;
import android.view.WindowManager;
import com.amap.api.maps.utils.SpatialRelationUtil;
import com.tencent.openqq.protocol.imsdk.im_common;
import io.agora.rtc.internal.RtcEngineImpl;

/* loaded from: classes2.dex */
public class AgoraUtils {
    private static final String TAG = "AgoraUtils";

    public static boolean ensureNativeLibsInitialized() {
        return RtcEngineImpl.initializeNativeLibs();
    }

    public static int getFrameOrientation(int i, int i2, boolean z, boolean z2) {
        if (!z) {
            return ((i2 - i) + SpatialRelationUtil.A_CIRCLE_DEGREE) % SpatialRelationUtil.A_CIRCLE_DEGREE;
        }
        int i3 = (i2 + i) % SpatialRelationUtil.A_CIRCLE_DEGREE;
        return z2 ? (360 - i3) % SpatialRelationUtil.A_CIRCLE_DEGREE : i3;
    }

    public static int getDisplayRotation(Context context) {
        switch (((WindowManager) context.getSystemService("window")).getDefaultDisplay().getRotation()) {
            case 0:
                return 0;
            case 1:
                return 90;
            case 2:
                return 180;
            case 3:
                return im_common.WPA_QZONE;
            default:
                return 0;
        }
    }
}
