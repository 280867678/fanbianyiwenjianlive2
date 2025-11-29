package com.seven.movie.commonres.utils;

import com.common.use.util.StringUtils;

public class HideUtils {
    public static String hideCardNo(String str) {
        if (StringUtils.isEmpty(str)) {
            return StringUtils.emptyString(str);
        }
        int length = str.length();
        StringBuffer stringBuffer = new StringBuffer();
        for (int i = 0; i < length; i++) {
            if (i >= 4) {
                if (i < length - 4) {
                    stringBuffer.append("*");
                }
            }
            stringBuffer.append(str.charAt(i));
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
        String str2 = "@";
        Object obj = ".";
        Object obj2 = (str.contains(str2) && str.contains(obj)) ? 1 : null;
        StringBuffer stringBuffer = new StringBuffer();
        String str3 = "****";
        if (obj2 != null) {
            str = str.split(str2);
            String str4 = str[0];
            str = str[1];
            if (str4.length() <= 2) {
                stringBuffer.append(str4);
                stringBuffer.append(str3);
            } else {
                stringBuffer.append(str4.substring(0, 2));
                stringBuffer.append(str3);
            }
            stringBuffer.append(str2);
            str = str.split("[.]");
            str2 = str[0];
            if (str2.length() <= 1) {
                stringBuffer.append(str2);
                stringBuffer.append(str3);
            } else {
                stringBuffer.append(str2.charAt(0));
                stringBuffer.append(str3);
                stringBuffer.append(str2.charAt(str2.length() - 1));
            }
            stringBuffer.append(obj);
            stringBuffer.append(str[1]);
        } else if (str.length() > 8) {
            str2 = str.substring(0, 4);
            str = str.substring(str.length() - 4, str.length());
            stringBuffer.append(str2);
            stringBuffer.append(str3);
            stringBuffer.append(str);
        } else if (str.length() < 4) {
            return str;
        } else {
            str2 = str.substring(0, 2);
            str = str.substring(str.length() - 2, str.length());
            stringBuffer.append(str2);
            stringBuffer.append(str3);
            stringBuffer.append(str);
        }
        return stringBuffer.toString();
    }

    public static String hidePhoneNo(String str) {
        if (StringUtils.isEmpty(str)) {
            return StringUtils.emptyString(str);
        }
        int i;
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
            if (i3 >= i2) {
                if (i3 < length - i) {
                    stringBuffer.append("*");
                }
            }
            stringBuffer.append(str.charAt(i3));
        }
        return stringBuffer.toString();
    }

    public static String hideUsdtNo(String str) {
        String emptyString = StringUtils.emptyString(str);
        if (emptyString.length() <= 4) {
            return str;
        }
        str = new StringBuilder();
        str.append(emptyString.substring(0, 2));
        str.append("**********");
        str.append(emptyString.substring(emptyString.length() - 4));
        return str.toString();
    }
}
