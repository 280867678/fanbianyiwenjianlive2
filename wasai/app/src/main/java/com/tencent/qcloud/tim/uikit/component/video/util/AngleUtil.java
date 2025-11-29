package com.tencent.qcloud.tim.uikit.component.video.util;

import com.tencent.openqq.protocol.imsdk.im_common;

/* loaded from: classes.dex */
public class AngleUtil {
    public static int getSensorAngle(float f, float f2) {
        return Math.abs(f) > Math.abs(f2) ? f > 4.0f ? im_common.WPA_QZONE : f < -4.0f ? 90 : 0 : (f2 <= 7.0f && f2 < -7.0f) ? 180 : 0;
    }
}
