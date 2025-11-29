package com.niming.weipa.utils;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Locale;

/* loaded from: classes2.dex */
public class NumericFormatUtils {

    /* loaded from: classes2.dex */
    public enum NumericFormatTypeEnum {
        CHINESE,
        ENGLISH
    }

    /* renamed from: a */
    public static String m6498a(String str) {
        BigDecimal bigDecimal = new BigDecimal(str);
        if (bigDecimal.compareTo(new BigDecimal("1000")) < 0) {
            return str;
        }
        BigDecimal bigDecimal2 = new BigDecimal("10000");
        BigDecimal bigDecimal3 = new BigDecimal("100000000");
        if (bigDecimal.compareTo(bigDecimal2) >= 0) {
            String str2 = Locale.getDefault().getLanguage().equals(Locale.CHINESE.getLanguage()) ? "w" : "w";
            return bigDecimal.divide(bigDecimal2, 1, RoundingMode.HALF_UP) + str2;
        } else if (bigDecimal.compareTo(bigDecimal3) < 0) {
            return str;
        } else {
            String str3 = Locale.getDefault().getLanguage().equals(Locale.CHINESE.getLanguage()) ? "y" : "y";
            return bigDecimal.divide(bigDecimal3, 1, RoundingMode.HALF_UP) + str3;
        }
    }
}
