package com.tencent.qcloud.tim.uikit.utils;

import java.util.Calendar;
import java.util.Date;

/* loaded from: classes2.dex */
public class DateTimeUtil {
    private static final long day = 86400000;
    private static final long hour = 3600000;
    private static final long minute = 60000;
    private static final long month = 2678400000L;
    private static final long year = 32140800000L;

    public static String getTimeFormatText(Date date) {
        String str;
        if (date == null) {
            return null;
        }
        Calendar instance = Calendar.getInstance();
        int i = instance.get(6);
        int i2 = instance.get(1);
        instance.setTime(date);
        int i3 = instance.get(1);
        int i4 = instance.get(6);
        int i5 = instance.get(12);
        String str2 = instance.get(11) + ":";
        if (i5 < 10) {
            str = str2 + "0" + i5;
        } else {
            str = str2 + i5;
        }
        instance.get(7);
        if (i == i4) {
            return str;
        }
        int i6 = i - i4;
        if (i6 == 1 && i2 == i3) {
            return "昨天 " + str;
        } else if (i6 <= 1 || i2 != i3) {
            return i3 + "年" + Integer.valueOf(instance.get(2) + 1) + "月" + instance.get(5) + "日" + str + " ";
        } else {
            return Integer.valueOf(instance.get(2) + 1) + "月" + instance.get(5) + "日 " + str + " ";
        }
    }

    public static String formatSeconds(long j) {
        String str = j + "秒";
        if (j <= 60) {
            return str;
        }
        long j2 = j % 60;
        long j3 = j / 60;
        String str2 = j3 + "分" + j2 + "秒";
        if (j3 <= 60) {
            return str2;
        }
        long j4 = j3 % 60;
        long j5 = j3 / 60;
        String str3 = j5 + "小时" + j4 + "分" + j2 + "秒";
        long j6 = j5 % 24;
        if (j6 == 0) {
            return (j5 / 24) + "天";
        } else if (j5 <= 24) {
            return str3;
        } else {
            return (j5 / 24) + "天" + j6 + "小时" + j4 + "分" + j2 + "秒";
        }
    }
}
