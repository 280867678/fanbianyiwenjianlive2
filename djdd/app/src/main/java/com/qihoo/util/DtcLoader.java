package com.qihoo.util;

import android.content.Context;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public class DtcLoader {
    /* renamed from: ٍٍَََُُِِِّّّٟٜٜٕٕٕٟٔ٘ٛٙٓٚٛٚ٘ٞ٘ٓٚٙٚٝٔٓٔٔ  reason: not valid java name and contains not printable characters */
    private static String m4621(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 6508));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 14493));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 5768));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًٌٌٍٍُُّّّّْٜٜٖٜٖٟٟٕٕٜٞٔٞٔٛ٘ٛٞٓٛٓٚ٘ٞٗٔ  reason: not valid java name and contains not printable characters */
    private static int m4622(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1151666771;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    static {
        try {
            System.loadLibrary(m4621("ᤆ㣺᛬ﾋᤏ").intern());
        } catch (Throwable th) {
            System.load(m4623());
        }
    }

    /* renamed from: ᵢˋ  reason: contains not printable characters */
    private static String m4623() {
        try {
            Class<?> cls = Class.forName(C0123.m4632(m4621("\u191d㣣\u16fcﾝᤓ㣤\u16fc\uffc1\u191d㣽ᛨ\uffc1\u193d㣮᛬ﾆᤊ㣤᛬ﾖᤨ㣥ᛪﾊ\u191d㣩").intern()));
            return ((Context) cls.getDeclaredMethod(C0123.m4632(m4621("ᤛ㣨᛬ﾼᤅ㣾᛬ﾊᤑ㣎\u16f7ﾁᤈ㣨ᛠﾛ").intern()), null).invoke(cls.getDeclaredMethod(C0123.m4632(m4621("\u191f㣸ᛪﾝᤙ㣣᛬ﾮ\u191f㣹\u16f1ﾙᤕ㣹ᛡﾻᤔ㣿\u16fdﾎᤘ").intern()), null).invoke(null, new Object[0]), new Object[0])).getPackageManager().getApplicationInfo(m4621("\u193c㣜ᛋﾴ\u192d㣚ᛍﾱ\u192d㣐ᛍ").intern(), 0).nativeLibraryDir + m4621("\u1943㣱ᛡﾝᤆ㣺᛬ﾋᤏ㢳\u16fbﾐ").intern();
        } catch (Throwable th) {
            return m4621("\u1943㣹ᛩﾋᤍ㢲᛬ﾞᤘ㣼ᚧﾯ\u192d㣞ᛃﾾᤫ㣘ᛆﾾᤡ㣘ᚧﾓᤅ㣿ᚧﾓᤅ㣿ᛢﾘᤈ㣩᛫\uffd1\u191f㣲").intern();
        }
    }

    public static void init() {
    }
}
