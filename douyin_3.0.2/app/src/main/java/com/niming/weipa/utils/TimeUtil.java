package com.niming.weipa.utils;

import com.blankj.utilcode.constant.CacheConstants;
import com.blankj.utilcode.util.LogUtils;

/* renamed from: com.niming.weipa.utils.y */
/* loaded from: classes2.dex */
public class TimeUtil {
    /* renamed from: a */
    public static String m6331a(int i) {
        int i2 = i / CacheConstants.f10734c;
        int i3 = i - (i2 * CacheConstants.f10734c);
        int i4 = i3 / 60;
        String b = m6330b(i2);
        String b2 = m6330b(i4);
        String b3 = m6330b(i3 - (i4 * 60));
        LogUtils.m27671b(b + ":" + b2 + ":" + b3);
        return b + ":" + b2 + ":" + b3;
    }

    /* renamed from: b */
    private static String m6330b(int i) {
        if (i == 0) {
            return "00";
        }
        if (i < 10) {
            return "0" + i;
        }
        return i + "";
    }
}
