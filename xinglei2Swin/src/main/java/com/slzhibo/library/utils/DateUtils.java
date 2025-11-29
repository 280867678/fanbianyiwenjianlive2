package com.slzhibo.library.utils;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.format.DateFormat;
import com.blankj.utilcode.util.TimeUtils;
import com.slzhibo.library.R;
import com.tencent.smtt.sdk.TbsDownloadConfig;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Formatter;
import java.util.Locale;

public class DateUtils {
    public static final String C_DATE_PATTON_DATE_CHINA_1 = "yyyy年MM月";
    public static final String C_DATE_PATTON_DATE_CHINA_10 = "MM-dd";
    public static final String C_DATE_PATTON_DATE_CHINA_11 = "MM-dd HH:mm";
    public static final String C_DATE_PATTON_DATE_CHINA_12 = "HH:mm:ss";
    public static final String C_DATE_PATTON_DATE_CHINA_2 = "yyyy年MM月dd日";
    public static final String C_DATE_PATTON_DATE_CHINA_3 = "yyyy年MM月dd日 HH:mm";
    public static final String C_DATE_PATTON_DATE_CHINA_4 = "dd";
    public static final String C_DATE_PATTON_DATE_CHINA_5 = "mm:ss";
    public static final String C_DATE_PATTON_DATE_CHINA_6 = "MM月dd日";
    public static final String C_DATE_PATTON_DATE_CHINA_7 = "MM月dd日 HH:mm";
    public static final String C_DATE_PATTON_DATE_CHINA_8 = "MM-dd HH:mm:ss";
    public static final String C_DATE_PATTON_DATE_CHINA_9 = "yyyyMMdd";
    public static final String C_DATE_PATTON_DEFAULT = "yyyy-MM-dd";
    public static final String C_DATE_PATTON_DEFAULT_1 = "yyyy.MM.dd";
    public static final String C_TIME_PATTON_DEFAULT = "yyyy-MM-dd HH:mm:ss";
    public static final String C_TIME_PATTON_DEFAULT_2 = "yyyy-MM-dd HH:mm";
    private static String DATE_FORMAT = "yyyy-MM-dd";
    private static String DATE_TIME_FORMAT = "yyyy-MM-dd HH:mm:ss";
    public static final long ONE_DAY_MILLIONS = 86400000;
    public static final long ONE_HOUR_MILLIONS = 3600000;
    public static final long ONE_MINUTE_MILLIONS = 60000;
    private static StringBuilder mFormatBuilder = new StringBuilder();
    private static Formatter mFormatter = new Formatter(mFormatBuilder, Locale.getDefault());

    public static String stringForTime(long j) {
        j /= 1000;
        long j2 = j % 60;
        long j3 = (j / 60) % 60;
        j /= 3600;
        mFormatBuilder.setLength(0);
        if (j > 0) {
            return mFormatter.format("%d:%02d:%02d", new Object[]{Long.valueOf(j), Long.valueOf(j3), Long.valueOf(j2)}).toString();
        }
        return mFormatter.format("%02d:%02d", new Object[]{Long.valueOf(j3), Long.valueOf(j2)}).toString();
    }

    public static String millisecond2TimeMinute(long j) {
        j /= 1000;
        long j2 = j % 60;
        long j3 = (j / 60) % 60;
        j /= 3600;
        mFormatBuilder.setLength(0);
        if (j > 0) {
            return mFormatter.format("%d'%02d'%02d'", new Object[]{Long.valueOf(j), Long.valueOf(j3), Long.valueOf(j2)}).toString();
        }
        return mFormatter.format("%02d'%02d'", new Object[]{Long.valueOf(j3), Long.valueOf(j2)}).toString();
    }

    public static String secondToMinutesString(long j) {
        long j2 = j % 60;
        j /= 60;
        mFormatBuilder.setLength(0);
        return mFormatter.format("%02d:%02d", new Object[]{Long.valueOf(j), Long.valueOf(j2)}).toString();
    }

    public static String secondToString(long j) {
        long j2 = j % 60;
        long j3 = (j / 60) % 60;
        j /= 3600;
        mFormatBuilder.setLength(0);
        if (j > 0) {
            return mFormatter.format("%d:%02d:%02d", new Object[]{Long.valueOf(j), Long.valueOf(j3), Long.valueOf(j2)}).toString();
        }
        return mFormatter.format("%02d:%02d", new Object[]{Long.valueOf(j3), Long.valueOf(j2)}).toString();
    }

    public static String secondToStringByDefault(long j) {
        long j2 = j % 60;
        long j3 = (j / 60) % 60;
        j /= 3600;
        mFormatBuilder.setLength(0);
        if (j > 0) {
            return mFormatter.format("%d:%02d:%02d", new Object[]{Long.valueOf(j), Long.valueOf(j3), Long.valueOf(j2)}).toString();
        }
        j = new StringBuilder();
        j.append("00:");
        j.append(mFormatter.format("%02d:%02d", new Object[]{Long.valueOf(j3), Long.valueOf(j2)}).toString());
        return j.toString();
    }

    public static String secondToMinutesStringByMLEnd(long j) {
        long j2 = j % 60;
        j /= 60;
        mFormatBuilder.setLength(0);
        return mFormatter.format("%02d'%02d''", new Object[]{Long.valueOf(j), Long.valueOf(j2)}).toString();
    }

    public static String getStartLiveTime(String str) {
        long string2long = NumberUtils.string2long(str) * 1000;
        if (string2long == 0) {
            return "";
        }
        return new SimpleDateFormat(DATE_TIME_FORMAT).format(new Date(string2long));
    }

    public static String getCurrentDate() {
        return new SimpleDateFormat(DATE_FORMAT).format(new Date());
    }

    public static String getCurrentDateTime() {
        return new SimpleDateFormat(DATE_TIME_FORMAT).format(new Date());
    }

    public static String getCurrentDateTime(String str) {
        return new SimpleDateFormat(str).format(new Date());
    }

    public static String dateToDateTime(Date date) {
        return new SimpleDateFormat(DATE_TIME_FORMAT).format(date);
    }

    public static String dateToString(Date date, String str) {
        return new SimpleDateFormat(str).format(date);
    }

    public static String dateToString(String str, String str2) {
        return new SimpleDateFormat(str2).format(stringToDate(str));
    }

    public static int getWeekOfDate(Date date) {
        Calendar instance = Calendar.getInstance();
        instance.setTime(date);
        return instance.get(7) - 1;
    }

    public static Date getLastDayOfMonth(Date date) {
        return addDay(getFirstDayOfMonth(addMonth(date, 1)), -1);
    }

    public static Date addDay(Date date, int i) {
        Calendar instance = Calendar.getInstance();
        instance.setTime(date);
        instance.add(5, i);
        return instance.getTime();
    }

    public static Date getFirstDayOfMonth(Date date) {
        Calendar instance = Calendar.getInstance();
        instance.setTime(date);
        instance.set(5, 1);
        return instance.getTime();
    }

    public static Date addMonth(Date date, int i) {
        Calendar instance = Calendar.getInstance();
        instance.setTime(date);
        instance.add(2, i);
        return instance.getTime();
    }

    public static boolean isLeapYEAR(Date date) {
        Calendar instance = Calendar.getInstance();
        instance.setTime(date);
        int i = instance.get(1);
        if (i % 4 == 0 && i % 100 != 0) {
            return true;
        }
        if (i % 400 == 0) {
            return true;
        }
        return null;
    }

    public static Date getDateByYMD(int i, int i2, int i3) {
        Calendar instance = Calendar.getInstance();
        instance.set(i, i2 - 1, i3);
        return instance.getTime();
    }

    public static Date getYearCycleOfDate(Date date, int i) {
        Calendar instance = Calendar.getInstance();
        instance.setTime(date);
        instance.add(1, i);
        return instance.getTime();
    }

    public static Date getMonthCycleOfDate(Date date, int i) {
        Calendar instance = Calendar.getInstance();
        instance.setTime(date);
        instance.add(2, i);
        return instance.getTime();
    }

    public static int getYearByMinusDate(Date date, Date date2) {
        Calendar instance = Calendar.getInstance();
        instance.setTime(date);
        date = Calendar.getInstance();
        date.setTime(date2);
        return date.get(1) - instance.get(1);
    }

    public static int getMonthByMinusDate(Date date, Date date2) {
        Calendar instance = Calendar.getInstance();
        instance.setTime(date);
        date = Calendar.getInstance();
        date.setTime(date2);
        return ((date.get(1) * 12) + date.get(2)) - ((instance.get(1) * 12) + instance.get(2));
    }

    public static long getDayByMinusDate(Object obj, Object obj2) {
        obj = chgObject(obj);
        obj2 = chgObject(obj2);
        return (obj2.getTime() - obj.getTime()) / ONE_DAY_MILLIONS;
    }

    public static Date chgObject(Object obj) {
        if (obj instanceof Date) {
            return (Date) obj;
        }
        if (obj instanceof String) {
            return stringToDate((String) obj);
        }
        return new Date();
    }

    public static java.util.Date stringToDate(java.lang.String r2) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        if (r2 == 0) goto L_0x001e;
    L_0x0002:
        r0 = "";
        r0 = r2.equals(r0);
        if (r0 == 0) goto L_0x000b;
    L_0x000a:
        goto L_0x001e;
    L_0x000b:
        r0 = new java.text.SimpleDateFormat;
        r1 = DATE_FORMAT;
        r0.<init>(r1);
        r2 = r0.parse(r2);	 Catch:{ ParseException -> 0x0017 }
        goto L_0x001d;
    L_0x0017:
        r0 = "yyyyMMdd";
        r2 = stringToDate(r2, r0);
    L_0x001d:
        return r2;
    L_0x001e:
        r2 = 0;
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.DateUtils.stringToDate(java.lang.String):java.util.Date");
    }

    public static Date stringToDate(String str, String str2) {
        Date date = new Date();
        try {
            date = new SimpleDateFormat(str2).parse(str);
        } catch (String str3) {
            str3.printStackTrace();
        }
        return date;
    }

    public static int calcAge(Date date, Date date2) {
        int yearOfDate = getYearOfDate(date2);
        int monthOfDate = getMonthOfDate(date2);
        date2 = getDayOfDate(date2);
        int yearOfDate2 = getYearOfDate(date);
        int monthOfDate2 = getMonthOfDate(date);
        date = getDayOfDate(date);
        if (monthOfDate <= monthOfDate2) {
            if (monthOfDate != monthOfDate2 || date2 <= date) {
                return (yearOfDate - 1) - yearOfDate2;
            }
        }
        return yearOfDate - yearOfDate2;
    }

    public static int getYearOfDate(Date date) {
        Calendar instance = Calendar.getInstance();
        instance.setTime(date);
        return instance.get(1);
    }

    public static int getMonthOfDate(Date date) {
        Calendar instance = Calendar.getInstance();
        instance.setTime(date);
        return instance.get(2) + 1;
    }

    public static int getDayOfDate(Date date) {
        Calendar instance = Calendar.getInstance();
        instance.setTime(date);
        return instance.get(5);
    }

    public static String getBirthDayFromIDCard(String str) {
        Calendar instance = Calendar.getInstance();
        if (str.length() == 15) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("19");
            stringBuilder.append(str.substring(6, 8));
            instance.set(1, Integer.valueOf(stringBuilder.toString()).intValue());
            instance.set(2, Integer.valueOf(str.substring(8, 10)).intValue() - 1);
            instance.set(5, Integer.valueOf(str.substring(10, 12)).intValue());
        } else if (str.length() == 18) {
            instance.set(1, Integer.valueOf(str.substring(6, 10)).intValue());
            instance.set(2, Integer.valueOf(str.substring(10, 12)).intValue() - 1);
            instance.set(5, Integer.valueOf(str.substring(12, 14)).intValue());
        }
        return dateToString(instance.getTime());
    }

    public static String dateToString(Date date) {
        return new SimpleDateFormat(DATE_FORMAT).format(date);
    }

    public static Date addYear(Date date, int i) {
        Calendar instance = Calendar.getInstance();
        instance.setTime(date);
        instance.add(1, i);
        return instance.getTime();
    }

    public static long getAgeByBirthday(String str) {
        return ((new Date().getTime() - stringToDate(str, "yyyy-MM-dd").getTime()) / ONE_DAY_MILLIONS) / 365;
    }

    public static String getClearTime(String str) {
        Calendar instance = Calendar.getInstance();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(DATE_TIME_FORMAT);
        instance.add(13, NumberUtils.string2int(str));
        return simpleDateFormat.format(instance.getTime());
    }

    public static String getShortTime(long j) {
        if (j == 0) {
            return "";
        }
        Date date = new Date(j);
        j = new Date();
        long time = j.getTime() - date.getTime();
        int calculateDayStatus = calculateDayStatus(date, new Date());
        if (time <= 600000) {
            j = SystemUtils.getResString(R.string.fq_just_now);
        } else if (time < ONE_HOUR_MILLIONS) {
            j = new StringBuilder();
            j.append(time / 60000);
            j.append(SystemUtils.getResString(R.string.fq_minute_ago));
            j = j.toString();
        } else if (calculateDayStatus == 0) {
            j = new StringBuilder();
            j.append(time / ONE_HOUR_MILLIONS);
            j.append(SystemUtils.getResString(R.string.fq_hour_ago));
            j = j.toString();
        } else if (calculateDayStatus == -1) {
            j = new StringBuilder();
            j.append(time / ONE_HOUR_MILLIONS);
            j.append(SystemUtils.getResString(R.string.fq_hour_ago));
            j = j.toString();
        } else if (isSameYear(date, j) == null || calculateDayStatus >= -1) {
            j = DateFormat.format("yyyy-MM-dd", date).toString();
        } else {
            j = new StringBuilder();
            j.append(time / ONE_DAY_MILLIONS);
            j.append(SystemUtils.getResString(R.string.fq_day_ago));
            j = j.toString();
        }
        return j;
    }

    public static String getLaveMinuteTimeSpan(long j) {
        long j2 = j / TbsDownloadConfig.DEFAULT_RETRY_INTERVAL_SEC;
        long j3 = (j % TbsDownloadConfig.DEFAULT_RETRY_INTERVAL_SEC) / 3600;
        long j4 = (j % 3600) / 60;
        j %= 60;
        if (j2 > 0) {
            j = new StringBuilder();
            j.append(j2);
            j.append("天");
            j = j.toString();
        } else if (j3 > 0) {
            j = new StringBuilder();
            j.append(j3);
            j.append("小时");
            j = j.toString();
        } else if (j4 > 0) {
            j = new StringBuilder();
            j.append(j4);
            j.append("分钟");
            j = j.toString();
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(j);
            stringBuilder.append("秒");
            j = stringBuilder.toString();
        }
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("剩余");
        stringBuilder2.append(j);
        return stringBuilder2.toString();
    }

    public static boolean isSameYear(Date date, Date date2) {
        Calendar instance = Calendar.getInstance();
        instance.setTime(date);
        int i = instance.get(1);
        Calendar instance2 = Calendar.getInstance();
        instance2.setTime(date2);
        if (i == instance2.get(1)) {
            return true;
        }
        return null;
    }

    public static int calculateDayStatus(Date date, Date date2) {
        Calendar instance = Calendar.getInstance();
        instance.setTime(date);
        int i = instance.get(6);
        Calendar instance2 = Calendar.getInstance();
        instance2.setTime(date2);
        return i - instance2.get(6);
    }

    public static Date formatStr2Date(String str) {
        return formatStr2Date(str, null);
    }

    public static Date formatStr2Date(String str, String str2) {
        if (str == null) {
            return null;
        }
        if (str2 == null || str2.equals("")) {
            str2 = C_TIME_PATTON_DEFAULT;
        }
        return getSimpleDateFormat(str2).parse(str, new ParsePosition(0));
    }

    public static SimpleDateFormat getSimpleDateFormat() {
        return getSimpleDateFormat(null);
    }

    @SuppressLint({"SimpleDateFormat"})
    public static SimpleDateFormat getSimpleDateFormat(String str) {
        if (str == null) {
            return new SimpleDateFormat(C_TIME_PATTON_DEFAULT);
        }
        return new SimpleDateFormat(str);
    }

    public static boolean isEffectiveDate(Date date, Date date2, Date date3) {
        Calendar instance = Calendar.getInstance();
        instance.setTime(date);
        date = Calendar.getInstance();
        date.setTime(date2);
        date2 = Calendar.getInstance();
        date2.setTime(date3);
        return (instance.after(date) == null || instance.before(date2) == null) ? null : true;
    }

    public static Calendar getCalendarFormat(String str) {
        str = formatStr2Date(str, "yyyy-MM-dd");
        Calendar instance = Calendar.getInstance();
        instance.setTime(str);
        return instance;
    }

    public static boolean isYesterday(long j) {
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(DATE_FORMAT);
            Date parse = simpleDateFormat.parse(simpleDateFormat.format(new Date()));
            if (j >= parse.getTime() || j <= parse.getTime() - ONE_DAY_MILLIONS) {
                return false;
            }
            return true;
        } catch (long j2) {
            j2.printStackTrace();
            return false;
        }
    }

    public static String getFriendlyTimeSpanByNow(Context context, long j) {
        if (context == null) {
            return "";
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(C_DATE_PATTON_DATE_CHINA_7);
        Calendar instance = Calendar.getInstance();
        instance.set(11, 0);
        instance.set(13, 0);
        instance.set(12, 0);
        instance.set(14, 0);
        long timeInMillis = instance.getTimeInMillis();
        context = context.getResources().getStringArray(R.array.fq_date_time_format_tips);
        if (j >= timeInMillis) {
            return String.format(context[0], new Object[]{Long.valueOf(j)});
        } else if (j >= timeInMillis - ONE_DAY_MILLIONS) {
            return String.format(context[1], new Object[]{Long.valueOf(j)});
        } else {
            long j2 = timeInMillis - 172800000;
            if (j >= j2) {
                return String.format(context[2], new Object[]{Long.valueOf(j)});
            } else if (j < j2 && j >= timeInMillis - 1471228928) {
                return simpleDateFormat.format(new Date(j));
            } else {
                return String.format(context[3], new Object[]{Long.valueOf(j)});
            }
        }
    }

    public static String getFriendlyTimeSpanByNow_2(Context context, long j) {
        if (context == null) {
            return "";
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(C_DATE_PATTON_DATE_CHINA_2);
        Calendar instance = Calendar.getInstance();
        instance.set(11, 0);
        instance.set(13, 0);
        instance.set(12, 0);
        instance.set(14, 0);
        long timeInMillis = instance.getTimeInMillis();
        context = context.getResources().getStringArray(R.array.fq_date_time_format_label_tips);
        if (j >= timeInMillis) {
            return context[0];
        }
        if (j >= timeInMillis - ONE_DAY_MILLIONS) {
            return context[1];
        }
        if (isSameYear(new Date(timeInMillis), new Date(j)) != null) {
            return new SimpleDateFormat(C_DATE_PATTON_DATE_CHINA_6).format(new Date(j));
        }
        return simpleDateFormat.format(new Date(j));
    }

    public static String formatSecondToDateFormat(long j, String str) {
        return formatMillisecondToDateFormat(j * 1000, str);
    }

    public static String formatSecondToDateFormat(String str, String str2) {
        return formatSecondToDateFormat(NumberUtils.string2long(str), str2);
    }

    public static String formatMillisecondToDateFormat(long j, String str) {
        return TimeUtils.millis2String(j, new SimpleDateFormat(str));
    }

    public static String formatMillisecondToDateFormat(String str, String str2) {
        return formatMillisecondToDateFormat(NumberUtils.string2long(str), str2);
    }

    public static String getTimeStrFromLongSecond(String str, String str2) {
        return formatSecondToDateFormat(str, str2);
    }
}
