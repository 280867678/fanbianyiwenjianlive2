package com.mh.webappStart.util;

import android.annotation.SuppressLint;
import com.microsoft.appcenter.Constants;
import com.slzhibo.library.utils.DateUtils;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

@SuppressLint({"SimpleDateFormat"})
public class TimeUtils {
    private static SimpleDateFormat defaultDateFormat = new SimpleDateFormat("yyyy年MM月dd日 HH时mm分ss秒");
    private static SimpleDateFormat onlyDateFormat = new SimpleDateFormat(DateUtils.C_DATE_PATTON_DATE_CHINA_2);
    private static SimpleDateFormat remoteUploadDateFormat = new SimpleDateFormat("yyyyMMddHHmmss");

    public static String getCurrentTimeForMakeName() {
        return new SimpleDateFormat("yyyyMMddHHmmss", Locale.getDefault()).format(new Date());
    }

    public static String calculatTimeHMS(long j) {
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
            return str + Constants.COMMON_SCHEMA_PREFIX_SEPARATOR + str2 + Constants.COMMON_SCHEMA_PREFIX_SEPARATOR + str3;
        }
        return str2 + Constants.COMMON_SCHEMA_PREFIX_SEPARATOR + str3;
    }
}
