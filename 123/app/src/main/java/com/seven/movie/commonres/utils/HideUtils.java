package com.seven.movie.commonres.utils;

import com.common.use.util.StringUtils;

/* loaded from: classes10.dex */
public class HideUtils {
    public static String hideCardNo(String str) {
        if (StringUtils.isEmpty(str)) {
            return StringUtils.emptyString(str);
        }
        int length = str.length();
        StringBuffer stringBuffer = new StringBuffer();
        for (int i = 0; i < length; i++) {
            if (i < 4 || i >= length - 4) {
                stringBuffer.append(str.charAt(i));
            } else {
                stringBuffer.append("*");
            }
        }
        return stringBuffer.toString();
    }

    public static String hideName(String str) {
        if (StringUtils.isEmpty(str)) {
            return StringUtils.emptyString(str);
        }
        int length = str.length();
        StringBuffer stringBuffer = new StringBuffer();
        for (int i = 0; i < length; i++) {
            if (i == length - 1) {
                stringBuffer.append(str.charAt(i));
            } else {
                stringBuffer.append("*");
            }
        }
        return stringBuffer.toString();
    }

    public static String hideAliAccount(String str) {
        boolean z = str.contains("@") && str.contains(".");
        StringBuffer stringBuffer = new StringBuffer();
        if (z) {
            String[] split = str.split("@");
            String str2 = split[0];
            String str3 = split[1];
            if (str2.length() <= 2) {
                stringBuffer.append(str2);
                stringBuffer.append("****");
            } else {
                stringBuffer.append(str2.substring(0, 2));
                stringBuffer.append("****");
            }
            stringBuffer.append("@");
            String[] split2 = str3.split("[.]");
            String str4 = split2[0];
            if (str4.length() <= 1) {
                stringBuffer.append(str4);
                stringBuffer.append("****");
            } else {
                stringBuffer.append(str4.charAt(0));
                stringBuffer.append("****");
                stringBuffer.append(str4.charAt(str4.length() - 1));
            }
            stringBuffer.append(".");
            stringBuffer.append(split2[1]);
        } else if (str.length() > 8) {
            String substring = str.substring(0, 4);
            String substring2 = str.substring(str.length() - 4, str.length());
            stringBuffer.append(substring);
            stringBuffer.append("****");
            stringBuffer.append(substring2);
        } else if (str.length() < 4) {
            return str;
        } else {
            String substring3 = str.substring(0, 2);
            String substring4 = str.substring(str.length() - 2, str.length());
            stringBuffer.append(substring3);
            stringBuffer.append("****");
            stringBuffer.append(substring4);
        }
        return stringBuffer.toString();
    }

    public static String hidePhoneNo(String str) {
        int i;
        if (StringUtils.isEmpty(str)) {
            return StringUtils.emptyString(str);
        }
        int length = str.length();
        int i2 = 2;
        if (length > 7) {
            i2 = 3;
            i = 4;
        } else {
            i = 2;
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (int i3 = 0; i3 < length; i3++) {
            if (i3 < i2 || i3 >= length - i) {
                stringBuffer.append(str.charAt(i3));
            } else {
                stringBuffer.append("*");
            }
        }
        return stringBuffer.toString();
    }

    public static String hideUsdtNo(String str) {
        String emptyString = StringUtils.emptyString(str);
        if (emptyString.length() <= 4) {
            return str;
        }
        return emptyString.substring(0, 2) + "**********" + emptyString.substring(emptyString.length() - 4);
    }
}
