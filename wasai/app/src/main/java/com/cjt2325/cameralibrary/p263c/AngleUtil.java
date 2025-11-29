package com.cjt2325.cameralibrary.p263c;

import com.tencent.openqq.protocol.imsdk.im_common;

/* renamed from: com.cjt2325.cameralibrary.c.a */
/* loaded from: classes.dex */
public class AngleUtil {
    /* renamed from: a */
    public static int m10287a(float f, float f2) {
        return Math.abs(f) > Math.abs(f2) ? f > 4.0f ? im_common.WPA_QZONE : f < -4.0f ? 90 : 0 : (f2 <= 7.0f && f2 < -7.0f) ? 180 : 0;
    }
}
