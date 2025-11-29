package com.one.tomato.utils;

import android.text.TextUtils;
import com.one.fq.ad.R;
import com.tomatolive.library.utils.DateUtils;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

/* compiled from: FormatUtil.java */
/* loaded from: classes2.dex */
public class n {
    private static SimpleDateFormat a = new SimpleDateFormat();

    public static String a(Double d) {
        return new DecimalFormat("##0.0").format(Double.valueOf(new BigDecimal(d + "").setScale(1, 4).doubleValue()));
    }

    public static String b(Double d) {
        return new DecimalFormat("##0.00").format(Double.valueOf(new BigDecimal(d + "").setScale(2, 4).doubleValue()));
    }

    public static long c(String str) {
        if (TextUtils.isEmpty(str)) {
            return System.currentTimeMillis();
        }
        return Long.valueOf(str).longValue();
    }

    public static String a(String str) {
        double parseDouble;
        if (TextUtils.isEmpty(str)) {
            return "0";
        }
        try {
            if (Double.parseDouble(str) > 10000.0d) {
                str = a(Double.valueOf(parseDouble / 10000.0d)) + "万";
            }
            return str;
        } catch (NumberFormatException e) {
            e.printStackTrace();
            return "0";
        }
    }

    public static String b(String str) {
        if (TextUtils.isEmpty(str)) {
            return "0";
        }
        return new DecimalFormat("##0.00").format(Double.valueOf(new BigDecimal(str).setScale(2, 4).doubleValue()));
    }

    public static String a(String str, Date date) {
        a.applyPattern(str);
        return a.format(date);
    }

    public static Date b(String str, String str2) {
        try {
            a.applyPattern(str);
            return a.parse(str2);
        } catch (ParseException e) {
            e.printStackTrace();
            return new Date();
        }
    }

    public static String a(Date date, Date date2) {
        long time = date2.getTime() - date.getTime();
        long j = time / DateUtils.ONE_DAY_MILLIONS;
        if (j > 120) {
            return a(DateUtils.C_DATE_PATTON_DEFAULT, date);
        }
        if (j > 90) {
            return d.a((int) R.string.format_three_month_ago);
        }
        if (j > 60) {
            return d.a((int) R.string.format_two_month_ago);
        }
        if (j > 30) {
            return d.a((int) R.string.format_one_month_ago);
        }
        if (j > 0) {
            return j + d.a((int) R.string.format_some_days_ago);
        }
        long j2 = time % DateUtils.ONE_DAY_MILLIONS;
        long j3 = j2 / DateUtils.ONE_HOUR_MILLIONS;
        if (j3 > 0) {
            return j3 + d.a((int) R.string.format_some_hours_ago);
        }
        long j4 = (j2 % DateUtils.ONE_HOUR_MILLIONS) / DateUtils.ONE_MINUTE_MILLIONS;
        if (j4 < 5) {
            return d.a((int) R.string.format_recent);
        }
        if (j4 > 0) {
            return j4 + d.a((int) R.string.format_some_minutes_ago);
        }
        return j + d.a((int) R.string.format_day) + j3 + d.a((int) R.string.format_hour) + j4 + d.a((int) R.string.format_minute);
    }

    public static String a(String str, String str2) {
        try {
            return Long.valueOf(str).longValue() > Long.valueOf(str2).longValue() ? str : str2;
        } catch (Exception e) {
            e.printStackTrace();
            return String.valueOf(System.currentTimeMillis());
        }
    }
}
