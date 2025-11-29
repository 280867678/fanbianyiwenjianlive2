package org.apache.http.conn.util;

import java.util.regex.Pattern;

/* loaded from: classes3.dex */
public class InetAddressUtils {

    /* renamed from: a */
    public static final Pattern f42913a = Pattern.compile("^(([1-9]|[1-9][0-9]|1[0-9]{2}|2[0-4][0-9]|25[0-5])\\.){1}(([0-9]|[1-9][0-9]|1[0-9]{2}|2[0-4][0-9]|25[0-5])\\.){2}([0-9]|[1-9][0-9]|1[0-9]{2}|2[0-4][0-9]|25[0-5])$");

    /* renamed from: b */
    public static final Pattern f42914b = Pattern.compile("^::[fF]{4}:(([1-9]|[1-9][0-9]|1[0-9]{2}|2[0-4][0-9]|25[0-5])\\.){1}(([0-9]|[1-9][0-9]|1[0-9]{2}|2[0-4][0-9]|25[0-5])\\.){2}([0-9]|[1-9][0-9]|1[0-9]{2}|2[0-4][0-9]|25[0-5])$");

    /* renamed from: c */
    public static final Pattern f42915c = Pattern.compile("^[0-9a-fA-F]{1,4}(:[0-9a-fA-F]{1,4}){7}$");

    /* renamed from: d */
    public static final Pattern f42916d = Pattern.compile("^(([0-9A-Fa-f]{1,4}(:[0-9A-Fa-f]{1,4}){0,5})?)::(([0-9A-Fa-f]{1,4}(:[0-9A-Fa-f]{1,4}){0,5})?)$");

    /* renamed from: a */
    public static boolean m1776a(String str) {
        return f42913a.matcher(str).matches();
    }

    /* renamed from: b */
    public static boolean m1775b(String str) {
        return m1773d(str) || m1774c(str);
    }

    /* renamed from: c */
    public static boolean m1774c(String str) {
        int i = 0;
        for (int i2 = 0; i2 < str.length(); i2++) {
            if (str.charAt(i2) == ':') {
                i++;
            }
        }
        return i <= 7 && f42916d.matcher(str).matches();
    }

    /* renamed from: d */
    public static boolean m1773d(String str) {
        return f42915c.matcher(str).matches();
    }
}
