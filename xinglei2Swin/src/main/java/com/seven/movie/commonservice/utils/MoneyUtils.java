package com.seven.movie.commonservice.utils;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;

public class MoneyUtils {
    private static final Double BILLION = Double.valueOf(1.0E8d);
    private static final String BILLION_UNIT = "b";
    private static final Double KILO = Double.valueOf(1000.0d);
    private static final String KILO_UNIT = "k";
    private static final Double MILLIONS = Double.valueOf(1000000.0d);
    private static final String MILLIONS_UNIT = "m";

    public static String getRealMoney(int i) {
        if (i == 0) {
            return "0.00";
        }
        return new DecimalFormat("#.00").format((long) i);
    }

    public static String getRealMoney(double d) {
        return String.format("%.2f", new Object[]{Double.valueOf(d)});
    }

    public static String getRealMoneyCent(long j) {
        j = (double) j;
        Double.isNaN(j);
        return getRealMoney(j / 4636737291354636288L);
    }

    public static String getRealMoneyCent(double d) {
        return getRealMoney(d / 100.0d);
    }

    public static String getIntAndDoubleMoney(double d) {
        if (d == 0.0d) {
            return "0.00";
        }
        if (d % 1.0d != 0.0d) {
            return new DecimalFormat("#.00").format(d);
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((int) d);
        stringBuilder.append("");
        return stringBuilder.toString();
    }

    public static String getIntegerMoney(double d) {
        if (d == 0.0d) {
            return "0";
        }
        if (d % 1.0d != 0.0d) {
            return new DecimalFormat("#").format(d);
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((int) d);
        stringBuilder.append("");
        return stringBuilder.toString();
    }

    public static String getRealMoneyCorner(long j) {
        if (j % 100 == 0) {
            return getIntegerMoney((double) (j / 100));
        }
        j = (double) j;
        Double.isNaN(j);
        return getScore(j / 4636737291354636288L);
    }

    public static String getRealMoneyCorner(double d) {
        if (d % 100.0d == 0.0d) {
            return getIntegerMoney(d / 100.0d);
        }
        return getScore(d / 100.0d);
    }

    public static String getScore(double d) {
        if (d == 0.0d) {
            return "0.0";
        }
        return String.format("%.1f", new Object[]{Double.valueOf(d)});
    }

    public static String getRealIntMoney(double d) {
        if (d == 0.0d) {
            return "0";
        }
        return new DecimalFormat("#").format(d);
    }

    public static int getRealMoney(java.lang.String r0) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = java.lang.Integer.valueOf(r0);	 Catch:{ Exception -> 0x0009 }
        r0 = r0.intValue();	 Catch:{ Exception -> 0x0009 }
        goto L_0x000a;
    L_0x0009:
        r0 = 0;
    L_0x000a:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.commonservice.utils.MoneyUtils.getRealMoney(java.lang.String):int");
    }

    public static int getIntMoney(int i) {
        return i / 100;
    }

    public static long getStringToIntMoney(java.lang.String r3) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = ".";
        r1 = r3.contains(r0);
        if (r1 == 0) goto L_0x0019;
    L_0x0008:
        r0 = r3.endsWith(r0);
        if (r0 == 0) goto L_0x0019;
    L_0x000e:
        r0 = 0;
        r1 = r3.length();
        r1 = r1 + -1;
        r3 = r3.substring(r0, r1);
    L_0x0019:
        r0 = new java.math.BigDecimal;	 Catch:{ Exception -> 0x002d }
        r0.<init>(r3);	 Catch:{ Exception -> 0x002d }
        r1 = 100;	 Catch:{ Exception -> 0x002d }
        r3 = java.math.BigDecimal.valueOf(r1);	 Catch:{ Exception -> 0x002d }
        r3 = r0.multiply(r3);	 Catch:{ Exception -> 0x002d }
        r0 = r3.longValue();	 Catch:{ Exception -> 0x002d }
        return r0;
    L_0x002d:
        r0 = 0;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.commonservice.utils.MoneyUtils.getStringToIntMoney(java.lang.String):long");
    }

    public static long getStringToLongMoney(java.lang.String r2) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = java.lang.Long.parseLong(r2);	 Catch:{ Exception -> 0x0005 }
        return r0;
    L_0x0005:
        r0 = 0;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.commonservice.utils.MoneyUtils.getStringToLongMoney(java.lang.String):long");
    }

    public static double getStringToDoubleMoney(java.lang.String r2) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = java.lang.Double.parseDouble(r2);	 Catch:{ Exception -> 0x0005 }
        return r0;
    L_0x0005:
        r0 = 0;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.commonservice.utils.MoneyUtils.getStringToDoubleMoney(java.lang.String):double");
    }

    public static String amountConversion(double d) {
        String.valueOf(d);
        if (d < KILO.doubleValue()) {
            return getRealMoney(d);
        }
        StringBuilder stringBuilder;
        if (d >= KILO.doubleValue() && d < MILLIONS.doubleValue()) {
            d /= KILO.doubleValue();
            KILO.doubleValue();
            d = formatNumber(d, 2, false).doubleValue();
            stringBuilder = new StringBuilder();
            stringBuilder.append(zeroFill(d));
            stringBuilder.append(KILO_UNIT);
            return stringBuilder.toString();
        } else if (d >= MILLIONS.doubleValue() && d < BILLION.doubleValue()) {
            d /= MILLIONS.doubleValue();
            MILLIONS.doubleValue();
            d = formatNumber(d, 2, false).doubleValue();
            stringBuilder = new StringBuilder();
            stringBuilder.append(zeroFill(d));
            stringBuilder.append("m");
            return stringBuilder.toString();
        } else if (d < BILLION.doubleValue()) {
            return zeroFill(d);
        } else {
            d /= BILLION.doubleValue();
            BILLION.doubleValue();
            d = formatNumber(d, 2, false).doubleValue();
            stringBuilder = new StringBuilder();
            stringBuilder.append(zeroFill(d));
            stringBuilder.append(BILLION_UNIT);
            return stringBuilder.toString();
        }
    }

    public static String getGoodsNum(int i) {
        if (i < 10000) {
            return String.valueOf(i);
        }
        int i2 = i / 1000;
        StringBuilder stringBuilder = new StringBuilder();
        double d = (double) i;
        Double.isNaN(d);
        stringBuilder.append(getScore(d / 10000.0d));
        stringBuilder.append("w");
        return stringBuilder.toString();
    }

    public static Double formatNumber(double d, int i, boolean z) {
        BigDecimal bigDecimal = new BigDecimal(d);
        if (z) {
            return Double.valueOf(bigDecimal.setScale(i, RoundingMode.HALF_UP).doubleValue());
        }
        return Double.valueOf(bigDecimal.setScale(i, RoundingMode.DOWN).doubleValue());
    }

    public static Double formatFourNumber(double d) {
        return formatNumber(d, 4, true);
    }

    public static Double formatNumber(double d, int i) {
        return Double.valueOf(new BigDecimal(d).setScale(i, RoundingMode.UP).doubleValue());
    }

    public static Double formatTwoUpNumber(double d) {
        return Double.valueOf(new BigDecimal(d).setScale(2, RoundingMode.UP).doubleValue());
    }

    public static String zeroFill(double d) {
        d = String.valueOf(d);
        String str = ".";
        StringBuilder stringBuilder;
        if (d.indexOf(str) < 0) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(d);
            stringBuilder.append(".00");
            return stringBuilder.toString();
        } else if (d.substring(d.indexOf(str) + 1).length() >= 2) {
            return d;
        } else {
            stringBuilder = new StringBuilder();
            stringBuilder.append(d);
            stringBuilder.append("0");
            return stringBuilder.toString();
        }
    }

    public static String keepNumDigits(Double d, int i) {
        DecimalFormat decimalFormat = new DecimalFormat();
        decimalFormat.setMaximumFractionDigits(i);
        decimalFormat.setMinimumFractionDigits(i);
        decimalFormat.setGroupingSize(0);
        decimalFormat.setRoundingMode(RoundingMode.FLOOR);
        return decimalFormat.format(d);
    }

    public static String getRewardMoney(double d) {
        if (d < 100000.0d) {
            return String.valueOf((int) d);
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(keepNumDigits(Double.valueOf(d / 10000.0d), 1));
        stringBuilder.append("w");
        return stringBuilder.toString();
    }
}
