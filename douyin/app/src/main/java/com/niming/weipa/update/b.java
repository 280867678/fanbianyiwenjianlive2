package com.niming.weipa.update;

/* compiled from: VersionUtil.java */
/* loaded from: classes2.dex */
public class b {
    private static int a(String[] strArr, String[] strArr2) {
        int max = Math.max(strArr.length, strArr2.length);
        int i = 0;
        while (i < max) {
            String str = "0";
            String str2 = i < strArr.length ? strArr[i] : str;
            if (i < strArr2.length) {
                str = strArr2[i];
            }
            int a2 = a(str2, str);
            if (a2 != 0) {
                return a2;
            }
            i++;
        }
        return 0;
    }

    public static boolean b(String str, String str2) {
        int a2 = a(str.split("\\."), str2.split("\\."));
        return a2 <= 0 && a2 < 0;
    }

    private static int a(String str, String str2) {
        char[] charArray = str.toCharArray();
        char[] charArray2 = str2.toCharArray();
        int i = 0;
        if (charArray.length == charArray2.length) {
            for (int i2 = 0; i2 < charArray.length; i2++) {
                if (a(charArray[i2]) > a(charArray2[i2])) {
                    return 1;
                }
                if (a(charArray[i2]) < a(charArray2[i2])) {
                    return -1;
                }
            }
        }
        if (charArray.length < charArray2.length) {
            while (i < charArray.length && a(charArray[i]) <= a(charArray2[i])) {
                if (a(charArray[i]) < a(charArray2[i])) {
                    return -1;
                }
                i++;
            }
            return 1;
        } else if (charArray.length <= charArray2.length) {
            return 0;
        } else {
            while (i < charArray2.length) {
                if (a(charArray[i]) > a(charArray2[i]) || a(charArray[i]) < a(charArray2[i])) {
                    return 1;
                }
                i++;
            }
            return -1;
        }
    }

    private static int a(char c2) {
        return String.valueOf(c2).toLowerCase().hashCode();
    }
}
