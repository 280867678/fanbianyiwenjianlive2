package com.niming.weipa.utils;

import com.blankj.utilcode.constant.CacheConstants;
import com.blankj.utilcode.util.LogUtils;

/* renamed from: com.niming.weipa.utils.ac */
/* loaded from: classes2.dex */
public class TimeUtil {
    /* renamed from: a */
    public static String m6625a(long j) {
        int i = (int) (j / 86400);
        long j2 = j - ((i * CacheConstants.f12259c) * 24);
        int i2 = (int) (j2 / 3600);
        long j3 = j2 - (i2 * CacheConstants.f12259c);
        int i3 = (int) (j3 / 60);
        int i4 = (int) (j3 - (i3 * 60));
        String c = m6623c(i);
        String c2 = m6623c(i2);
        String c3 = m6623c(i3);
        String c4 = m6623c(i4);
        LogUtils.m31413b(c + ":" + c2 + ":" + c3 + ":" + c4);
        if (i > 0) {
            return i + "天" + c2 + ":" + c3 + ":" + c4;
        }
        return c2 + ":" + c3 + ":" + c4;
    }

    /* renamed from: b */
    public static String m6624b(long j) {
        int i = (int) (j / 86400);
        long j2 = j - ((i * CacheConstants.f12259c) * 24);
        int i2 = (int) (j2 / 3600);
        long j3 = j2 - (i2 * CacheConstants.f12259c);
        int i3 = (int) (j3 / 60);
        int i4 = (int) (j3 - (i3 * 60));
        String c = m6623c(i);
        String c2 = m6623c(i2);
        String c3 = m6623c(i3);
        String c4 = m6623c(i4);
        LogUtils.m31413b(c + ":" + c2 + ":" + c3 + ":" + c4);
        return c3 + ":" + c4;
    }

    /* renamed from: c */
    private static String m6623c(long j) {
        if (j == 0) {
            return "00";
        }
        if (j < 10) {
            return "0" + j;
        }
        return j + "";
    }
}
