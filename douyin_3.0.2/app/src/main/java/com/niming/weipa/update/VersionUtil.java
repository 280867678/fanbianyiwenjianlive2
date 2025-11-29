package com.niming.weipa.update;

/* renamed from: com.niming.weipa.update.b */
/* loaded from: classes2.dex */
public class VersionUtil {
    /* renamed from: a */
    public static boolean m6521a(String str, String str2) {
        int a = m6520a(str.split("\\."), str2.split("\\."));
        return a <= 0 && a < 0;
    }

    /* renamed from: a */
    private static int m6520a(String[] strArr, String[] strArr2) {
        int max = Math.max(strArr.length, strArr2.length);
        for (int i = 0; i < max; i++) {
            String str = "0";
            String str2 = "0";
            if (i < strArr.length) {
                str = strArr[i];
            }
            if (i < strArr2.length) {
                str2 = strArr2[i];
            }
            int b = m6519b(str, str2);
            if (b != 0) {
                return b;
            }
        }
        return 0;
    }

    /* renamed from: b */
    private static int m6519b(String str, String str2) {
        char[] charArray = str.toCharArray();
        char[] charArray2 = str2.toCharArray();
        int i = 0;
        if (charArray.length == charArray2.length) {
            for (int i2 = 0; i2 < charArray.length; i2++) {
                if (m6522a(charArray[i2]) > m6522a(charArray2[i2])) {
                    return 1;
                }
                if (m6522a(charArray[i2]) < m6522a(charArray2[i2])) {
                    return -1;
                }
            }
        }
        if (charArray.length < charArray2.length) {
            while (i < charArray.length && m6522a(charArray[i]) <= m6522a(charArray2[i])) {
                if (m6522a(charArray[i]) < m6522a(charArray2[i])) {
                    return -1;
                }
                i++;
            }
            return 1;
        } else if (charArray.length <= charArray2.length) {
            return 0;
        } else {
            while (i < charArray2.length) {
                if (m6522a(charArray[i]) > m6522a(charArray2[i]) || m6522a(charArray[i]) < m6522a(charArray2[i])) {
                    return 1;
                }
                i++;
            }
            return -1;
        }
    }

    /* renamed from: a */
    private static int m6522a(char c) {
        return String.valueOf(c).toLowerCase().hashCode();
    }
}
