package com.alipay.sdk.packet;

import android.text.TextUtils;
import com.alipay.sdk.app.statistic.c;
import com.alipay.sdk.util.i;

public class a {
    public static String a(String str) {
        String str2 = "";
        if (TextUtils.isEmpty(str)) {
            return str2;
        }
        str = str.split(com.alipay.sdk.sys.a.b);
        if (str.length == 0) {
            return str2;
        }
        Object obj = null;
        Object obj2 = obj;
        Object obj3 = obj2;
        Object obj4 = obj3;
        for (String str3 : str) {
            if (TextUtils.isEmpty(obj)) {
                obj = b(str3);
            }
            if (TextUtils.isEmpty(obj2)) {
                obj2 = c(str3);
            }
            if (TextUtils.isEmpty(obj3)) {
                obj3 = d(str3);
            }
            if (TextUtils.isEmpty(obj4)) {
                obj4 = f(str3);
            }
        }
        str = new StringBuilder();
        boolean isEmpty = TextUtils.isEmpty(obj);
        String str4 = i.b;
        if (!isEmpty) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("biz_type=");
            stringBuilder.append(obj);
            stringBuilder.append(str4);
            str.append(stringBuilder.toString());
        }
        if (!TextUtils.isEmpty(obj2)) {
            stringBuilder = new StringBuilder();
            stringBuilder.append("biz_no=");
            stringBuilder.append(obj2);
            stringBuilder.append(str4);
            str.append(stringBuilder.toString());
        }
        if (!TextUtils.isEmpty(obj3)) {
            stringBuilder = new StringBuilder();
            stringBuilder.append("trade_no=");
            stringBuilder.append(obj3);
            stringBuilder.append(str4);
            str.append(stringBuilder.toString());
        }
        if (!TextUtils.isEmpty(obj4)) {
            stringBuilder = new StringBuilder();
            stringBuilder.append("app_userid=");
            stringBuilder.append(obj4);
            stringBuilder.append(str4);
            str.append(stringBuilder.toString());
        }
        str = str.toString();
        if (str.endsWith(str4)) {
            str = str.substring(0, str.length() - 1);
        }
        return str;
    }

    private static String b(String str) {
        if (str.contains("biz_type")) {
            return e(str);
        }
        return null;
    }

    private static String c(String str) {
        if (str.contains("biz_no")) {
            return e(str);
        }
        return null;
    }

    private static String d(String str) {
        if (str.contains(c.ap)) {
            if (!str.startsWith(c.ao)) {
                return e(str);
            }
        }
        return null;
    }

    private static String e(String str) {
        str = str.split("=");
        if (str.length <= 1) {
            return null;
        }
        str = str[1];
        Object obj = "\"";
        return str.contains(obj) ? str.replaceAll(obj, "") : str;
    }

    private static String f(String str) {
        if (str.contains("app_userid")) {
            return e(str);
        }
        return null;
    }
}
