package com.mh.webappStart.util;

import android.annotation.SuppressLint;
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
        String stringBuilder;
        String stringBuilder2;
        long j2 = j / DateUtils.ONE_HOUR_MILLIONS;
        j -= ((j2 * 60) * 60) * 1000;
        long j3 = j / 60000;
        j = (j - ((j3 * 60) * 1000)) / 1000;
        if (j >= 60) {
            j %= 60;
            j3 += j / 60;
        }
        if (j3 >= 60) {
            j3 %= 60;
            j2 += j3 / 60;
        }
        String str = "0";
        if (j2 < 10) {
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append(str);
            stringBuilder3.append(String.valueOf(j2));
            stringBuilder = stringBuilder3.toString();
        } else {
            stringBuilder = String.valueOf(j2);
        }
        if (j3 < 10) {
            StringBuilder stringBuilder4 = new StringBuilder();
            stringBuilder4.append(str);
            stringBuilder4.append(String.valueOf(j3));
            stringBuilder2 = stringBuilder4.toString();
        } else {
            stringBuilder2 = String.valueOf(j3);
        }
        if (j < 10) {
            StringBuilder stringBuilder5 = new StringBuilder();
            stringBuilder5.append(str);
            stringBuilder5.append(String.valueOf(j));
            j = stringBuilder5.toString();
        } else {
            j = String.valueOf(j);
        }
        String str2 = ":";
        if (j2 > 0) {
            StringBuilder stringBuilder6 = new StringBuilder();
            stringBuilder6.append(stringBuilder);
            stringBuilder6.append(str2);
            stringBuilder6.append(stringBuilder2);
            stringBuilder6.append(str2);
            stringBuilder6.append(j);
            return stringBuilder6.toString();
        }
        stringBuilder6 = new StringBuilder();
        stringBuilder6.append(stringBuilder2);
        stringBuilder6.append(str2);
        stringBuilder6.append(j);
        return stringBuilder6.toString();
    }
}
