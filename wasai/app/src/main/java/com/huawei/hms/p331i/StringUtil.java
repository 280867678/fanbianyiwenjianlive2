package com.huawei.hms.p331i;

/* renamed from: com.huawei.hms.i.l */
/* loaded from: classes.dex */
public class StringUtil {
    /* renamed from: a */
    public static String m8233a(String str, int i, char c) {
        int length = str.length();
        if (length == i) {
            return str;
        }
        if (length > i) {
            return str.substring(length - i);
        }
        StringBuffer stringBuffer = new StringBuffer();
        while (length < i) {
            stringBuffer.append(c);
            length++;
        }
        stringBuffer.append(str);
        return stringBuffer.toString();
    }
}
