package com.p262mh.webappStart.util;

import android.annotation.SuppressLint;
import com.tomatolive.library.utils.DateUtils;
import com.xiaomi.mipush.sdk.C16737c;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

@SuppressLint({"SimpleDateFormat"})
/* renamed from: com.mh.webappStart.util.o */
/* loaded from: classes4.dex */
public class C8266o {

    /* renamed from: a */
    private static SimpleDateFormat f26519a = new SimpleDateFormat("yyyy年MM月dd日 HH时mm分ss秒");

    /* renamed from: b */
    private static SimpleDateFormat f26520b = new SimpleDateFormat(DateUtils.C_DATE_PATTON_DATE_CHINA_2);

    /* renamed from: c */
    private static SimpleDateFormat f26521c = new SimpleDateFormat("yyyyMMddHHmmss");

    /* renamed from: a */
    public static String m43306a() {
        return new SimpleDateFormat("yyyyMMddHHmmss", Locale.getDefault()).format(new Date());
    }

    /* renamed from: a */
    public static String m43305a(long j) {
        String str;
        String str2;
        String str3;
        long j2 = j / DateUtils.ONE_HOUR_MILLIONS;
        long j3 = j - (((j2 * 60) * 60) * 1000);
        long j4 = j3 / 60000;
        long j5 = (j3 - ((j4 * 60) * 1000)) / 1000;
        if (j5 >= 60) {
            j5 %= 60;
            j4 += j5 / 60;
        }
        if (j4 >= 60) {
            j4 %= 60;
            j2 += j4 / 60;
        }
        if (j2 < 10) {
            str = "0" + String.valueOf(j2);
        } else {
            str = String.valueOf(j2);
        }
        if (j4 < 10) {
            str2 = "0" + String.valueOf(j4);
        } else {
            str2 = String.valueOf(j4);
        }
        if (j5 < 10) {
            str3 = "0" + String.valueOf(j5);
        } else {
            str3 = String.valueOf(j5);
        }
        if (j2 > 0) {
            return str + C16737c.f52579I + str2 + C16737c.f52579I + str3;
        }
        return str2 + C16737c.f52579I + str3;
    }
}
