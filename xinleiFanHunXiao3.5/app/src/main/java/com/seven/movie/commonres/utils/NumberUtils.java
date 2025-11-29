package com.seven.movie.commonres.utils;

import android.text.TextUtils;
import android.util.ArrayMap;
import com.common.use.util.EncryptUtils;
import com.common.use.util.Md5Utils;
import com.common.use.util.StringUtils;
import com.common.use.util.TimeUtils;
import com.seven.movie.commonservice.utils.MoneyUtils;
import com.slzhibo.library.utils.DateUtils;
import java.io.UnsupportedEncodingException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.UUID;
import org.apache.commons.cli.HelpFormatter;

/* loaded from: classes10.dex */
public class NumberUtils {
    public static int formatMillisecond(int i) {
        return i * 1000;
    }

    private NumberUtils() {
    }

    public static int string2int(String str) {
        return string2int(str, 0);
    }

    public static int string2int(String str, int i) {
        if (TextUtils.isEmpty(str)) {
            return i;
        }
        try {
            return Integer.parseInt(str);
        } catch (Exception unused) {
            return i;
        }
    }

    public static long string2long(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        try {
            return Long.parseLong(str);
        } catch (Exception unused) {
            return 0L;
        }
    }

    public static double string2Double(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0.0d;
        }
        try {
            return Double.parseDouble(str);
        } catch (Exception unused) {
            return 0.0d;
        }
    }

    public static String formatDoubleStr(double d) {
        return new DecimalFormat("#.00").format(d);
    }

    public static int getRandom(int i, int i2) {
        int abs = Math.abs(i2 - i);
        if (i > i2) {
            i = i2;
        }
        return i + new Random(System.currentTimeMillis()).nextInt(abs);
    }

    public static int getIntRandom(int i) {
        return new Random().nextInt(i);
    }

    public static int getRandom(int i) {
        double random = Math.random();
        double d = i + 1;
        Double.isNaN(d);
        return (int) (random * d);
    }

    public static String doubleFormat(double d) {
        NumberFormat instance = NumberFormat.getInstance();
        instance.setGroupingUsed(false);
        return instance.format(d);
    }

    public static String formatDoubleNumberToString(double d, String str, RoundingMode roundingMode) {
        if (TextUtils.isEmpty(str)) {
            str = "###0.00";
        }
        if (roundingMode == null) {
            roundingMode = RoundingMode.HALF_UP;
        }
        DecimalFormat decimalFormat = new DecimalFormat(str);
        decimalFormat.setGroupingUsed(false);
        decimalFormat.setRoundingMode(roundingMode);
        return decimalFormat.format(d);
    }

    public static String CovertFloat(String str) {
        if (!str.contains(".")) {
            return str;
        }
        String substring = str.substring(str.length() - 1);
        if (substring.equals("0")) {
            return CovertFloat(str.substring(0, str.length() - 1));
        }
        return substring.equals(".") ? str.substring(0, str.length() - 1) : str;
    }

    public static String formatNumberToWan(int i) {
        if (i <= 0) {
            return "0";
        }
        if (i < 10000) {
            return i + "";
        }
        StringBuilder sb = new StringBuilder();
        double d = i;
        Double.isNaN(d);
        sb.append(MoneyUtils.keepNumDigits(Double.valueOf(d / 10000.0d), 1));
        sb.append("万");
        return sb.toString();
    }

    public static String formatNumberToW(int i) {
        if (i <= 0) {
            return "0";
        }
        if (i < 10000) {
            return i + "";
        }
        StringBuilder sb = new StringBuilder();
        double d = i;
        Double.isNaN(d);
        sb.append(MoneyUtils.keepNumDigits(Double.valueOf(d / 10000.0d), 1));
        sb.append("w");
        return sb.toString();
    }

    public static String formatNumberToWan2(int i) {
        if (i <= 0) {
            return "0";
        }
        if (i <= 9999) {
            return i + "";
        }
        double d = i;
        Double.isNaN(d);
        return String.format("%.2f万", Double.valueOf(d / 10000.0d));
    }

    public static String getLimitLengthString(String str, int i, String str2) throws UnsupportedEncodingException {
        byte[] bytes = str.getBytes("GBK");
        if (bytes.length <= i) {
            return str;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            if (bytes[i3] < 0) {
                i2++;
            }
        }
        if (i2 % 2 == 0) {
            return new String(bytes, 0, i, "GBK") + str2;
        }
        return new String(bytes, 0, i - 1, "GBK") + str2;
    }

    public static String secondsFormat(long j) {
        if (j <= 0) {
            return "";
        }
        int ceil = (int) Math.ceil(((float) j) / 60.0f);
        if (ceil < 60) {
            return ceil + "分钟";
        }
        StringBuilder sb = new StringBuilder();
        int i = ceil / 60;
        int i2 = ceil % 60;
        if (i < 24) {
            sb.append(i);
            sb.append("小时");
            if (i2 > 0) {
                sb.append(i2);
                sb.append("分钟");
            }
            return sb.toString();
        }
        int i3 = i / 24;
        int i4 = i % 24;
        sb.append(i3);
        sb.append("天");
        if (i4 > 0) {
            sb.append(i4);
            sb.append("小时");
        }
        if (i2 > 0) {
            sb.append(i2);
            sb.append("分钟");
        }
        return sb.toString();
    }

    public static String getFriendlyTimeSpanByNow(long j) {
        if (Long.toString(j).length() < 13) {
            j *= 1000;
        }
        long currentTimeMillis = System.currentTimeMillis();
        long j2 = currentTimeMillis - j;
        if (j2 < 60000) {
            return "刚刚";
        }
        if (j2 < DateUtils.ONE_HOUR_MILLIONS) {
            return String.format(Locale.getDefault(), "%d分钟前", Long.valueOf(j2 / 60000));
        }
        if (j2 < DateUtils.ONE_DAY_MILLIONS) {
            return String.format(Locale.getDefault(), "%d小时前", Long.valueOf(j2 / DateUtils.ONE_HOUR_MILLIONS));
        }
        if (j2 < 345600000) {
            return String.format(Locale.getDefault(), "%d天前", Long.valueOf(j2 / DateUtils.ONE_DAY_MILLIONS));
        }
        Calendar instance = Calendar.getInstance();
        instance.setTime(new Date(currentTimeMillis));
        int i = instance.get(1);
        instance.setTime(new Date(j));
        if (i > instance.get(1)) {
            return TimeUtils.millis2String(j, new SimpleDateFormat("yyyy-MM-dd"));
        }
        return TimeUtils.millis2String(j, new SimpleDateFormat(DateUtils.C_DATE_PATTON_DATE_CHINA_10));
    }

    public static double mul(double d, double d2) {
        return new BigDecimal(Double.toString(d)).multiply(new BigDecimal(Double.toString(d2))).doubleValue();
    }

    public static double add(double d, double d2) {
        return new BigDecimal(Double.toString(d)).add(new BigDecimal(Double.toString(d2))).doubleValue();
    }

    public static double sub(double d, double d2) {
        return new BigDecimal(Double.toString(d)).subtract(new BigDecimal(Double.toString(d2))).doubleValue();
    }

    public static String formatThreeNumStr(String str) {
        return formatThreeNumStr(string2long(str));
    }

    public static String formatThreeNumStr(long j) {
        return new DecimalFormat("#,###").format(j);
    }

    public static long calculateLength(CharSequence charSequence) {
        double d = 0.0d;
        for (int i = 0; i < charSequence.length(); i++) {
            char charAt = charSequence.charAt(i);
            d += (charAt <= 0 || charAt >= 127) ? 1.0d : 0.5d;
        }
        return Math.round(d);
    }

    public static String getNineNum(String str) {
        if (str == null) {
            return "";
        }
        if (str.length() <= 9) {
            return str;
        }
        return str.substring(0, 9) + "...";
    }

    public static int getStrintToInt(String str) {
        try {
            return Integer.parseInt(str);
        } catch (Exception unused) {
            return 0;
        }
    }

    public static String getLastFourText(String str) {
        return getMonth(str) + HelpFormatter.DEFAULT_OPT_PREFIX + getDay(str);
    }

    public static String getDate(String str) {
        return getYear(str) + HelpFormatter.DEFAULT_OPT_PREFIX + getMonth(str) + HelpFormatter.DEFAULT_OPT_PREFIX + getDay(str);
    }

    public static String getYear(String str) {
        if (StringUtils.emptyString(str).length() >= 4) {
            return str.substring(0, 4);
        }
        return StringUtils.emptyString(str);
    }

    public static String getMonth(String str) {
        if (StringUtils.emptyString(str).length() >= 6) {
            return str.substring(4, 6);
        }
        return StringUtils.emptyString(str);
    }

    public static String getDay(String str) {
        if (StringUtils.emptyString(str).length() >= 8) {
            return str.substring(6, 8);
        }
        return StringUtils.emptyString(str);
    }

    public static int getMaxTrialDuration(long j, String str) {
        ArrayMap<Integer, List<Integer>> trialDurationMap = getTrialDurationMap(str);
        if (trialDurationMap.size() <= 0) {
            return 10;
        }
        List<Integer> list = trialDurationMap.get(0);
        List<Integer> list2 = trialDurationMap.get(1);
        for (int size = list.size() - 1; size >= 0; size--) {
            if (j >= list.get(size).intValue()) {
                return list2.get(size).intValue();
            }
        }
        return 10;
    }

    public static int getMinTrialDuration(String str) {
        ArrayMap<Integer, List<Integer>> trialDurationMap = getTrialDurationMap(str);
        if (trialDurationMap.size() <= 0) {
            return 10;
        }
        trialDurationMap.get(0);
        return trialDurationMap.get(1).get(0).intValue();
    }

    public static ArrayMap<Integer, List<Integer>> getTrialDurationMap(String str) {
        ArrayMap<Integer, List<Integer>> arrayMap = new ArrayMap<>();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (!TextUtils.isEmpty(str)) {
            String[] split = str.split(CommonUtils.COMMA_STR);
            if (split.length > 0) {
                for (String str2 : split) {
                    String[] split2 = str2.split(":");
                    if (split2.length >= 2) {
                        arrayList.add(Integer.valueOf(split2[0]));
                        arrayList2.add(Integer.valueOf(split2[1]));
                    }
                }
            }
        }
        if (arrayList.size() > 0) {
            arrayMap.put(0, arrayList);
            arrayMap.put(1, arrayList2);
        }
        return arrayMap;
    }

    public static String getDecryptCode(int i) {
        String uuid = UUID.randomUUID().toString();
        return EncryptUtils.encryptMD5ToString(i + uuid);
    }

    public static String getMd5MovieId6(String str) {
        return Md5Utils.MD5(str).substring(0, 6);
    }
}
