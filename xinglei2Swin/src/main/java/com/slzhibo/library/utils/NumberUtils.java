package com.slzhibo.library.utils;

import android.text.TextUtils;
import com.slzhibo.library.R;
import com.slzhibo.library.SLLiveSDK;
import java.io.UnsupportedEncodingException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.Random;

public class NumberUtils {
    public static int formatMillisecond(int i) {
        return i * 1000;
    }

    private NumberUtils() {
    }

    public static int string2int(String str) {
        return string2int(str, 0);
    }

    public static int dp2px(float f) {
        return (int) ((f * SLLiveSDK.getSingleton().getApplication().getResources().getDisplayMetrics().density) + 0.5f);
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
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.NumberUtils.string2int(java.lang.String, int):int");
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
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.NumberUtils.string2long(java.lang.String):long");
    }

    public static long string2long(java.lang.String r1, long r2) {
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
        r1 = java.lang.Long.parseLong(r1);	 Catch:{ Exception -> 0x000c }
        return r1;
    L_0x000c:
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.NumberUtils.string2long(java.lang.String, long):long");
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
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.NumberUtils.string2Double(java.lang.String):double");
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

    public static String formatStarNum(long j, boolean z) {
        if (j < 10000) {
            return String.valueOf(j);
        }
        String str = "###0.00";
        String str2 = "###0.0";
        NumberFormat decimalFormat;
        if (j > 10000000) {
            j = (double) j;
            Double.isNaN(j);
            j /= 4711630319722168320L;
            decimalFormat = new DecimalFormat(str2);
            if (z) {
                decimalFormat = new DecimalFormat(str);
            }
            decimalFormat.setGroupingUsed(false);
            decimalFormat.setRoundingMode(RoundingMode.HALF_UP);
            z = new StringBuilder();
            z.append(decimalFormat.format(j));
            z.append(SystemUtils.getResString(R.string.fq_count_unit_qw));
            return z.toString();
        } else if (j < 10000) {
            return "0";
        } else {
            j = (double) j;
            Double.isNaN(j);
            j /= 4666723172467343360L;
            decimalFormat = new DecimalFormat(str2);
            if (z) {
                decimalFormat = new DecimalFormat(str);
            }
            decimalFormat.setGroupingUsed(false);
            decimalFormat.setRoundingMode(RoundingMode.HALF_UP);
            z = new StringBuilder();
            z.append(CovertFloat(decimalFormat.format(j)));
            z.append(SystemUtils.getResString(R.string.fq_count_unit_w));
            return z.toString();
        }
    }

    public static String formatStarNum(long j, boolean z, boolean z2) {
        if (j >= 10000) {
            return formatStarNum(j, z);
        }
        NumberFormat instance = NumberFormat.getInstance();
        instance.setGroupingUsed(z2);
        if (j > 0 && z) {
            instance.setMinimumFractionDigits(true);
        }
        return instance.format(j);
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
        NumberFormat instance = NumberFormat.getInstance();
        instance.setGroupingUsed(true);
        return instance.format(j);
    }

    public static String formatThreeNumStr(double d) {
        NumberFormat instance = NumberFormat.getInstance();
        instance.setGroupingUsed(true);
        return instance.format(d);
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
}
