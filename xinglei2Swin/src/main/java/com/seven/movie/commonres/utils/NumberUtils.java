package com.seven.movie.commonres.utils;

import android.text.TextUtils;
import android.util.ArrayMap;
import com.common.use.util.EncryptUtils;
import com.common.use.util.StringUtils;
import com.common.use.util.TimeUtils;
import com.seven.movie.commonservice.utils.MoneyUtils;
import com.slzhibo.library.utils.DateUtils;
import com.zzz.ipfssdk.CodeState;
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

public class NumberUtils {
    public static int formatMillisecond(int i) {
        return i * 1000;
    }

    private NumberUtils() {
    }

    public static int string2int(String str) {
        return string2int(str, 0);
    }

    public static int string2int(java.lang.String r1, int r2) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = android.text.TextUtils.isEmpty(r1);
        if (r0 == 0) goto L_0x0007;
    L_0x0006:
        return r2;
    L_0x0007:
        r1 = java.lang.Integer.parseInt(r1);	 Catch:{ Exception -> 0x000c }
        return r1;
    L_0x000c:
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.commonres.utils.NumberUtils.string2int(java.lang.String, int):int");
    }

    public static long string2long(java.lang.String r3) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = android.text.TextUtils.isEmpty(r3);
        r1 = 0;
        if (r0 == 0) goto L_0x0009;
    L_0x0008:
        return r1;
    L_0x0009:
        r0 = java.lang.Long.parseLong(r3);	 Catch:{ Exception -> 0x000e }
        return r0;
    L_0x000e:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.commonres.utils.NumberUtils.string2long(java.lang.String):long");
    }

    public static double string2Double(java.lang.String r3) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = android.text.TextUtils.isEmpty(r3);
        r1 = 0;
        if (r0 == 0) goto L_0x0009;
    L_0x0008:
        return r1;
    L_0x0009:
        r0 = java.lang.Double.parseDouble(r3);	 Catch:{ Exception -> 0x000e }
        return r0;
    L_0x000e:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.commonres.utils.NumberUtils.string2Double(java.lang.String):double");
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
        double d = (double) (i + 1);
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
        NumberFormat decimalFormat = new DecimalFormat(str);
        decimalFormat.setGroupingUsed(null);
        decimalFormat.setRoundingMode(roundingMode);
        return decimalFormat.format(d);
    }

    public static String CovertFloat(String str) {
        CharSequence charSequence = ".";
        if (str.contains(charSequence)) {
            String substring = str.substring(str.length() - 1);
            if (substring.equals("0")) {
                return CovertFloat(str.substring(0, str.length() - 1));
            }
            if (substring.equals(charSequence)) {
                str = str.substring(0, str.length() - 1);
            }
        }
        return str;
    }

    public static String formatNumberToWan(int i) {
        if (i <= 0) {
            return "0";
        }
        if (i < 10000) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(i);
            stringBuilder.append("");
            return stringBuilder.toString();
        }
        stringBuilder = new StringBuilder();
        double d = (double) i;
        Double.isNaN(d);
        stringBuilder.append(MoneyUtils.keepNumDigits(Double.valueOf(d / 10000.0d), 1));
        stringBuilder.append("万");
        return stringBuilder.toString();
    }

    public static String formatNumberToW(int i) {
        if (i <= 0) {
            return "0";
        }
        if (i < 10000) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(i);
            stringBuilder.append("");
            return stringBuilder.toString();
        }
        stringBuilder = new StringBuilder();
        double d = (double) i;
        Double.isNaN(d);
        stringBuilder.append(MoneyUtils.keepNumDigits(Double.valueOf(d / 10000.0d), 1));
        stringBuilder.append("w");
        return stringBuilder.toString();
    }

    public static String formatNumberToWan2(int i) {
        if (i <= 0) {
            return "0";
        }
        if (i <= CodeState.IPFSSDKCodeTimeout) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(i);
            stringBuilder.append("");
            return stringBuilder.toString();
        }
        Object[] objArr = new Object[1];
        double d = (double) ((float) i);
        Double.isNaN(d);
        objArr[0] = Double.valueOf(d / 10000.0d);
        return String.format("%.2f万", objArr);
    }

    public static String getLimitLengthString(String str, int i, String str2) throws UnsupportedEncodingException {
        String str3 = "GBK";
        byte[] bytes = str.getBytes(str3);
        if (bytes.length <= i) {
            return str;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            if (bytes[i3] < (byte) 0) {
                i2++;
            }
        }
        if (i2 % 2 == 0) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(new String(bytes, 0, i, str3));
            stringBuilder.append(str2);
            return stringBuilder.toString();
        }
        stringBuilder = new StringBuilder();
        stringBuilder.append(new String(bytes, 0, i - 1, str3));
        stringBuilder.append(str2);
        return stringBuilder.toString();
    }

    public static String secondsFormat(long j) {
        if (j <= 0) {
            return "";
        }
        j = (int) Math.ceil((double) (((float) j) / 60.0f));
        String str = "分钟";
        if (j < 60) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(j);
            stringBuilder.append(str);
            return stringBuilder.toString();
        }
        StringBuilder stringBuilder2 = new StringBuilder();
        int i = j / 60;
        j %= 60;
        String str2 = "小时";
        if (i < 24) {
            stringBuilder2.append(i);
            stringBuilder2.append(str2);
            if (j > null) {
                stringBuilder2.append(j);
                stringBuilder2.append(str);
            }
            return stringBuilder2.toString();
        }
        int i2 = i / 24;
        i %= 24;
        stringBuilder2.append(i2);
        stringBuilder2.append("天");
        if (i > 0) {
            stringBuilder2.append(i);
            stringBuilder2.append(str2);
        }
        if (j > null) {
            stringBuilder2.append(j);
            stringBuilder2.append(str);
        }
        return stringBuilder2.toString();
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
            return String.format(Locale.getDefault(), "%d分钟前", new Object[]{Long.valueOf(j2 / 60000)});
        } else if (j2 < DateUtils.ONE_DAY_MILLIONS) {
            return String.format(Locale.getDefault(), "%d小时前", new Object[]{Long.valueOf(j2 / DateUtils.ONE_HOUR_MILLIONS)});
        } else if (j2 < 345600000) {
            return String.format(Locale.getDefault(), "%d天前", new Object[]{Long.valueOf(j2 / DateUtils.ONE_DAY_MILLIONS)});
        } else {
            Calendar instance = Calendar.getInstance();
            instance.setTime(new Date(currentTimeMillis));
            int i = instance.get(1);
            instance.setTime(new Date(j));
            if (i > instance.get(1)) {
                return TimeUtils.millis2String(j, new SimpleDateFormat("yyyy-MM-dd"));
            }
            return TimeUtils.millis2String(j, new SimpleDateFormat(DateUtils.C_DATE_PATTON_DATE_CHINA_10));
        }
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
            double d2 = (charAt <= '\u0000' || charAt >= '') ? 1.0d : 0.5d;
            d += d2;
        }
        return Math.round(d);
    }

    public static String getNineNum(String str) {
        if (str == null) {
            return "";
        }
        if (str.length() > 9) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(str.substring(0, 9));
            stringBuilder.append("...");
            str = stringBuilder.toString();
        }
        return str;
    }

    public static int getStrintToInt(java.lang.String r0) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = java.lang.Integer.parseInt(r0);	 Catch:{ Exception -> 0x0005 }
        return r0;
    L_0x0005:
        r0 = 0;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.commonres.utils.NumberUtils.getStrintToInt(java.lang.String):int");
    }

    public static String getLastFourText(String str) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(getMonth(str));
        stringBuilder.append(HelpFormatter.DEFAULT_OPT_PREFIX);
        stringBuilder.append(getDay(str));
        return stringBuilder.toString();
    }

    public static String getDate(String str) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(getYear(str));
        String str2 = HelpFormatter.DEFAULT_OPT_PREFIX;
        stringBuilder.append(str2);
        stringBuilder.append(getMonth(str));
        stringBuilder.append(str2);
        stringBuilder.append(getDay(str));
        return stringBuilder.toString();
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
        str = getTrialDurationMap(str);
        if (str.size() > 0) {
            List list = (List) str.get(Integer.valueOf(0));
            List list2 = (List) str.get(Integer.valueOf(1));
            for (int size = list.size() - 1; size >= 0; size--) {
                if (j >= ((long) ((Integer) list.get(size)).intValue())) {
                    return ((Integer) list2.get(size)).intValue();
                }
            }
        }
        return 10;
    }

    public static int getMinTrialDuration(String str) {
        str = getTrialDurationMap(str);
        if (str.size() <= 0) {
            return 10;
        }
        List list = (List) str.get(Integer.valueOf(0));
        return ((Integer) ((List) str.get(Integer.valueOf(1))).get(0)).intValue();
    }

    public static ArrayMap<Integer, List<Integer>> getTrialDurationMap(String str) {
        ArrayMap<Integer, List<Integer>> arrayMap = new ArrayMap();
        List arrayList = new ArrayList();
        List arrayList2 = new ArrayList();
        if (!TextUtils.isEmpty(str)) {
            str = str.split(",");
            if (str.length > 0) {
                for (String split : str) {
                    String[] split2 = split.split(":");
                    if (split2.length >= 2) {
                        arrayList.add(Integer.valueOf(split2[0]));
                        arrayList2.add(Integer.valueOf(split2[1]));
                    }
                }
            }
        }
        if (arrayList.size() > null) {
            arrayMap.put(Integer.valueOf(0), arrayList);
            arrayMap.put(Integer.valueOf(1), arrayList2);
        }
        return arrayMap;
    }

    public static String getDecryptCode(int i) {
        String uuid = UUID.randomUUID().toString();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(i);
        stringBuilder.append(uuid);
        return EncryptUtils.encryptMD5ToString(stringBuilder.toString());
    }
}
