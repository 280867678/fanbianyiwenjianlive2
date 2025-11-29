package defpackage;

import com.tomatolive.library.utils.DateUtils;
import java.text.SimpleDateFormat;

/* compiled from: DateUtils.java */
/* renamed from: jh  reason: default package */
/* loaded from: classes.dex */
public class jh {
    private static SimpleDateFormat a = new SimpleDateFormat(DateUtils.C_DATE_PATTON_DATE_CHINA_5);

    public static int a(long j) {
        try {
            return (int) Math.abs(Long.parseLong(String.valueOf(System.currentTimeMillis()).substring(0, 10)) - j);
        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    public static String b(long j) {
        if (j > 1000) {
            return c(j);
        }
        long j2 = j / DateUtils.ONE_MINUTE_MILLIONS;
        long round = Math.round(((float) (j % DateUtils.ONE_MINUTE_MILLIONS)) / 1000.0f);
        String str = "";
        if (j2 < 10) {
            str = str + "0";
        }
        String str2 = str + j2 + ":";
        if (round < 10) {
            str2 = str2 + "0";
        }
        return str2 + round;
    }

    public static String c(long j) {
        try {
            return a.format(Long.valueOf(j));
        } catch (Exception e) {
            e.printStackTrace();
            return "0:00";
        }
    }
}
