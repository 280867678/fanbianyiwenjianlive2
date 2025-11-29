package com.wasai.apk.p436j;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

/* renamed from: com.wasai.apk.j.s */
/* loaded from: classes2.dex */
public class TimeUtil {

    /* renamed from: a */
    private static String[] f23075a = {"周日", "周一", "周二", "周三", "周四", "周五", "周六"};

    /* renamed from: a */
    public static String m3826a(long j) {
        if (j == 0) {
            return "";
        }
        Calendar instance = Calendar.getInstance();
        instance.setTimeInMillis(j * 1000);
        Date time = instance.getTime();
        Calendar instance2 = Calendar.getInstance();
        instance2.set(11, 23);
        instance2.set(12, 59);
        if (instance2.before(instance)) {
            try {
                return new SimpleDateFormat("yyyy年MM月activity_third_switch日", Locale.CHINA).format(time);
            } catch (Exception unused) {
            }
        }
        instance2.set(11, 0);
        instance2.set(12, 0);
        instance2.set(13, 0);
        instance2.set(14, 0);
        if (instance2.before(instance)) {
            return new SimpleDateFormat("HH:mm", Locale.CHINA).format(time);
        }
        instance2.add(5, -1);
        if (instance2.before(instance)) {
            return "昨天";
        }
        instance2.set(5, 1);
        instance2.set(2, 0);
        try {
            if (instance2.before(instance)) {
                return new SimpleDateFormat("M月d日", Locale.CHINA).format(time);
            }
            return new SimpleDateFormat("yyyy年MM月activity_third_switch日", Locale.CHINA).format(time);
        } catch (Exception unused2) {
            return "";
        }
    }

    /* renamed from: b */
    public static String m3825b(long j) {
        int i = (int) (j / 1000);
        int i2 = i % 60;
        int i3 = (i / 60) % 60;
        int i4 = i / 3600;
        return i4 > 0 ? String.format(Locale.CHINA, "%02d:%02d:%02d", Integer.valueOf(i4), Integer.valueOf(i3), Integer.valueOf(i2)) : String.format(Locale.CHINA, "%02d:%02d", Integer.valueOf(i3), Integer.valueOf(i2));
    }

    /* renamed from: c */
    public static String m3824c(long j) {
        return new SimpleDateFormat("yyyy-MM-activity_third_switch", Locale.CHINA).format(Long.valueOf(j));
    }
}
