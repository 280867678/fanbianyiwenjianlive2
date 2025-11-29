package com.duoduo.util;

import com.pgl.sys.ces.out.ISdkLite;
import java.util.Dictionary;
import java.util.Hashtable;

/* compiled from: MultiOperationUtil.java */
/* loaded from: classes.dex */
public class b0 {

    /* renamed from: a  reason: collision with root package name */
    private static long f4786a = 500;

    /* renamed from: b  reason: collision with root package name */
    private static Dictionary<Integer, Long> f4787b = new Hashtable();

    public static Boolean a(String str) {
        return a(str, f4786a);
    }

    /* renamed from: ٌٌٍٍٍٍُِِِِّّّّّْْٟٜٖٜٟٕٟٖٕ٘ٚٙٗٙ٘ٓٗ٘ٝ٘ٙٚ  reason: not valid java name and contains not printable characters */
    private static int m3895(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1116435730;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٍُّّّّّّْْٜٜٕٖٜٖٔٓٓٔٚٛ٘ٞ٘ٞٞٙٔ٘٘ٓٙٗٞٝٛٔ  reason: not valid java name and contains not printable characters */
    private static String m3896(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 46535));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 671));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 2305));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public static Boolean a(String str, long j2) {
        int hashCode = str.hashCode();
        long currentTimeMillis = System.currentTimeMillis();
        if (f4787b.get(Integer.valueOf(hashCode)) == null) {
            f4787b.put(Integer.valueOf(hashCode), Long.valueOf(currentTimeMillis));
        } else if (currentTimeMillis - f4787b.get(Integer.valueOf(hashCode)).longValue() < j2) {
            return false;
        } else {
            f4787b.put(Integer.valueOf(hashCode), Long.valueOf(currentTimeMillis));
        }
        return true;
    }
}
