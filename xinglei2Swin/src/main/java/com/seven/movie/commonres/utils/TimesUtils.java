package com.seven.movie.commonres.utils;

import android.text.TextUtils;
import com.common.use.util.TimeUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.DateUtils;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import org.apache.commons.cli.HelpFormatter;

public class TimesUtils {
    public static boolean isTimeWithIn(long j, long j2, long j3) {
        return j >= j2 && j <= j3;
    }

    public static boolean isTimeWithIn(int i, int i2) {
        String format = new SimpleDateFormat("yyyy-MM-dd").format(new Date(System.currentTimeMillis()));
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(format);
        String str = HelpFormatter.DEFAULT_OPT_PREFIX;
        stringBuilder.append(str);
        stringBuilder.append(i);
        i = stringBuilder.toString();
        stringBuilder = new StringBuilder();
        stringBuilder.append(format);
        stringBuilder.append(str);
        stringBuilder.append(i2);
        i2 = stringBuilder.toString();
        return isTimeWithIn(System.currentTimeMillis(), getTime(i), getTime(i2) + DateUtils.ONE_HOUR_MILLIONS);
    }

    public static long getTime(String str) {
        DateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd-HH");
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("Asia/Shanghai"));
        try {
            str = simpleDateFormat.parse(str);
            Calendar instance = Calendar.getInstance();
            instance.setTime(str);
            return instance.getTimeInMillis();
        } catch (String str2) {
            str2.printStackTrace();
            return 0;
        }
    }

    public static boolean isThisYear(long j) {
        return isThisTime(j, "yyyy");
    }

    public static boolean isThisTime(long j, String str) {
        Date date = new Date(j);
        j = new SimpleDateFormat(str);
        return j.format(date).equals(j.format(new Date())) != null ? 1 : 0;
    }

    public static String getHMSTime(long j, String str) {
        return new SimpleDateFormat(str).format(Long.valueOf(j));
    }

    public static String commentTime(long j) {
        if (isThisYear(j)) {
            return getHMSTime(j, DateUtils.C_DATE_PATTON_DATE_CHINA_10);
        }
        return getHMSTime(j, "yyyy-MM-dd");
    }

    public static long getHMSTime(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        try {
            return new SimpleDateFormat(DateUtils.C_TIME_PATTON_DEFAULT).parse(str).getTime();
        } catch (String str2) {
            str2.printStackTrace();
            return 0;
        }
    }

    public static String getHMSTime(long j) {
        return new SimpleDateFormat(DateUtils.C_TIME_PATTON_DEFAULT).format(Long.valueOf(j));
    }

    public static String getYMDTime(long j) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT+8:00"));
        return simpleDateFormat.format(Long.valueOf(j));
    }

    public static String getEastEightTime(long j) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(DateUtils.C_TIME_PATTON_DEFAULT);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT+8:00"));
        return simpleDateFormat.format(Long.valueOf(j));
    }

    public static long getEastEightTimeZone(String str) {
        String hLWTime = TimeUtils.getHLWTime(System.currentTimeMillis());
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(hLWTime);
        stringBuilder.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        stringBuilder.append(str);
        stringBuilder.append(":00:00");
        str = stringBuilder.toString();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(DateUtils.C_TIME_PATTON_DEFAULT);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT+8:00"));
        try {
            return simpleDateFormat.parse(str).getTime();
        } catch (String str2) {
            str2.printStackTrace();
            return 0;
        }
    }

    public static String getMiniteToTime(long j) {
        String stringBuilder;
        j *= 1000;
        long j2 = j / DateUtils.ONE_HOUR_MILLIONS;
        j -= DateUtils.ONE_HOUR_MILLIONS * j2;
        long j3 = j / 60000;
        j = (j - (60000 * j3)) / 1000;
        String str = "0";
        String str2 = ":";
        StringBuilder stringBuilder2;
        if (j2 < 10) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append(str);
            stringBuilder2.append(j2);
            stringBuilder2.append(str2);
            stringBuilder = stringBuilder2.toString();
        } else {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append(j2);
            stringBuilder2.append(str2);
            stringBuilder = stringBuilder2.toString();
        }
        StringBuilder stringBuilder3;
        if (j3 < 10) {
            stringBuilder3 = new StringBuilder();
            stringBuilder3.append(stringBuilder);
            stringBuilder3.append(str);
            stringBuilder3.append(j3);
            stringBuilder3.append(str2);
            str2 = stringBuilder3.toString();
        } else {
            stringBuilder3 = new StringBuilder();
            stringBuilder3.append(stringBuilder);
            stringBuilder3.append(j3);
            stringBuilder3.append(str2);
            str2 = stringBuilder3.toString();
        }
        if (j < 10) {
            StringBuilder stringBuilder4 = new StringBuilder();
            stringBuilder4.append(str2);
            stringBuilder4.append(str);
            stringBuilder4.append(j);
            return stringBuilder4.toString();
        }
        StringBuilder stringBuilder5 = new StringBuilder();
        stringBuilder5.append(str2);
        stringBuilder5.append(j);
        return stringBuilder5.toString();
    }

    public static List<String> getMiniteToTimes(long j) {
        StringBuilder stringBuilder;
        List<String> arrayList = new ArrayList();
        long j2 = j / DateUtils.ONE_DAY_MILLIONS;
        j -= DateUtils.ONE_DAY_MILLIONS * j2;
        long j3 = j / DateUtils.ONE_HOUR_MILLIONS;
        j -= DateUtils.ONE_HOUR_MILLIONS * j3;
        long j4 = j / 60000;
        j = (j - (60000 * j4)) / 1000;
        String str = "0";
        String str2 = "";
        StringBuilder stringBuilder2;
        if (j2 < 10) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append(str);
            stringBuilder2.append(j2);
            arrayList.add(stringBuilder2.toString());
        } else {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append(j2);
            stringBuilder2.append(str2);
            arrayList.add(stringBuilder2.toString());
        }
        if (j3 < 10) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append(j3);
            arrayList.add(stringBuilder.toString());
        } else {
            stringBuilder = new StringBuilder();
            stringBuilder.append(j3);
            stringBuilder.append(str2);
            arrayList.add(stringBuilder.toString());
        }
        if (j4 < 10) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append(j4);
            arrayList.add(stringBuilder.toString());
        } else {
            stringBuilder = new StringBuilder();
            stringBuilder.append(j4);
            stringBuilder.append(str2);
            arrayList.add(stringBuilder.toString());
        }
        if (j < 10) {
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append(str);
            stringBuilder3.append(j);
            arrayList.add(stringBuilder3.toString());
        } else {
            StringBuilder stringBuilder4 = new StringBuilder();
            stringBuilder4.append(j);
            stringBuilder4.append(str2);
            arrayList.add(stringBuilder4.toString());
        }
        return arrayList;
    }

    public static List<Integer> getMiniteToTimesInt(long j) {
        List<Integer> arrayList = new ArrayList();
        int i = (int) (j / DateUtils.ONE_DAY_MILLIONS);
        j -= (long) (86400000 * i);
        int i2 = (int) (j / DateUtils.ONE_HOUR_MILLIONS);
        j -= (long) (3600000 * i2);
        int i3 = (int) (j / 60000);
        int i4 = (int) ((j - ((long) (60000 * i3))) / 1000);
        arrayList.add(Integer.valueOf(i));
        arrayList.add(Integer.valueOf(i2));
        arrayList.add(Integer.valueOf(i3));
        arrayList.add(Integer.valueOf(i4));
        return arrayList;
    }

    public static int differentDays(Date date, Date date2) {
        Calendar instance = Calendar.getInstance();
        instance.setTime(date);
        date = Calendar.getInstance();
        date.setTime(date2);
        int i = instance.get(6);
        date2 = date.get(6);
        int i2 = instance.get(1);
        date = date.get(1);
        if (i2 == date) {
            return date2 - i;
        }
        int i3 = 0;
        while (i2 < date) {
            i3 = ((i2 % 4 != 0 || i2 % 100 == 0) && i2 % 400 != 0) ? i3 + 365 : i3 + 366;
            i2++;
        }
        return i3 + (date2 - i);
    }

    public static Date getNextMonday(Date date) {
        Calendar instance = Calendar.getInstance();
        instance.setTime(date);
        date = instance.get(7);
        int i = 1;
        if (date != 1) {
            i = 9 - date;
        }
        instance.add(5, i);
        return instance.getTime();
    }

    public static String getNextMonday(long j) {
        return getHMSTime(getNextMonday(new Date(j)).getTime(), "YYYY-MM-dd");
    }

    public static String getWeekOfDate(Date date) {
        String[] strArr = new String[]{"日", "一", "二", "三", "四", "五", "六"};
        Calendar instance = Calendar.getInstance(TimeZone.getTimeZone("GMT+8:00"), Locale.CHINESE);
        instance.setTime(date);
        date = instance.get(7) - 1;
        if (date < null) {
            date = null;
        }
        return strArr[date];
    }

    public static String getWeekOfDate(long j) {
        return getWeekOfDate(new Date(j));
    }

    public static List<Integer> getYears() {
        List<Integer> arrayList = new ArrayList();
        int currentYear = getCurrentYear();
        if (2000 != currentYear) {
            for (int i = 0; i <= currentYear - 2000; i++) {
                arrayList.add(Integer.valueOf(2000 + i));
            }
        } else {
            arrayList.add(Integer.valueOf(2000));
        }
        return arrayList;
    }

    public static List<Integer> getMonths(int i) {
        List<Integer> arrayList = new ArrayList();
        int currentYear = getCurrentYear();
        int currentMonth = getCurrentMonth();
        if (i != currentYear) {
            currentMonth = 12;
        }
        i = 0;
        while (i < currentMonth) {
            i++;
            arrayList.add(Integer.valueOf(i));
        }
        return arrayList;
    }

    public static List<Integer> getDays(int i, int i2) {
        int i3;
        List<Integer> arrayList = new ArrayList();
        boolean isLeapYear = TimeUtils.isLeapYear(i);
        int currentYear = getCurrentYear();
        int currentMonth = getCurrentMonth();
        int currentDay = getCurrentDay();
        switch (i2) {
            case 1:
            case 3:
            case 5:
            case 7:
            case 8:
            case 10:
            case 12:
                i3 = 31;
                break;
            case 2:
                if (!isLeapYear) {
                    i3 = 28;
                    break;
                }
                i3 = 29;
                break;
            default:
                i3 = 30;
                break;
        }
        if (currentYear == i && currentMonth == i2) {
            i3 = currentDay;
        }
        i = 0;
        while (i < i3) {
            i++;
            arrayList.add(Integer.valueOf(i));
        }
        return arrayList;
    }

    public static int getCurrentYear() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = java.lang.System.currentTimeMillis();
        r2 = 86400000; // 0x5265c00 float:7.82218E-36 double:4.2687272E-316;
        r0 = r0 - r2;
        r2 = "yyyy";
        r0 = getHMSTime(r0, r2);
        r0 = java.lang.Integer.parseInt(r0);	 Catch:{ Exception -> 0x0013 }
        return r0;
    L_0x0013:
        r0 = 0;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.commonres.utils.TimesUtils.getCurrentYear():int");
    }

    public static int getCurrentMonth() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = java.lang.System.currentTimeMillis();
        r2 = 86400000; // 0x5265c00 float:7.82218E-36 double:4.2687272E-316;
        r0 = r0 - r2;
        r2 = "MM";
        r0 = getHMSTime(r0, r2);
        r0 = java.lang.Integer.parseInt(r0);	 Catch:{ Exception -> 0x0013 }
        return r0;
    L_0x0013:
        r0 = 0;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.commonres.utils.TimesUtils.getCurrentMonth():int");
    }

    public static int getCurrentDay() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = java.lang.System.currentTimeMillis();
        r2 = 86400000; // 0x5265c00 float:7.82218E-36 double:4.2687272E-316;
        r0 = r0 - r2;
        r2 = "dd";
        r0 = getHMSTime(r0, r2);
        r0 = java.lang.Integer.parseInt(r0);	 Catch:{ Exception -> 0x0013 }
        return r0;
    L_0x0013:
        r0 = 0;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.commonres.utils.TimesUtils.getCurrentDay():int");
    }
}
