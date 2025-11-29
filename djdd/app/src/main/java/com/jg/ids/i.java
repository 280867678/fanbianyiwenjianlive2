package com.jg.ids;

import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
final /* synthetic */ class i {

    /* renamed from: a  reason: collision with root package name */
    static final /* synthetic */ int[] f5472a = new int[j.values().length];

    /* renamed from: ًًٌٌٌٌٍٍَُِِِِّْٟٖٜٕٛ٘ٗٝ٘ٙٔٝٗٓٞٔٙٗ٘ٗٝٞٓٝ  reason: not valid java name and contains not printable characters */
    private static String m4515(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 6747));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 37468));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 25705));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٌٌٍٍٍَُِِّْْٕٕٕٜٜٜٖٕٟٜٜٜٜٟٟٗٙٔ٘٘ٗ٘ٙٞٚ  reason: not valid java name and contains not printable characters */
    private static int m4516(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1023075821;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    static {
        try {
            f5472a[j.f5474b.ordinal()] = 1;
        } catch (NoSuchFieldError e2) {
        }
        try {
            f5472a[j.f5475c.ordinal()] = 2;
        } catch (NoSuchFieldError e3) {
        }
        try {
            f5472a[j.f5473a.ordinal()] = 3;
        } catch (NoSuchFieldError e4) {
        }
        try {
            f5472a[j.f5476d.ordinal()] = 4;
        } catch (NoSuchFieldError e5) {
        }
        try {
            f5472a[j.f5477e.ordinal()] = 5;
        } catch (NoSuchFieldError e6) {
        }
        try {
            f5472a[j.f5478f.ordinal()] = 6;
        } catch (NoSuchFieldError e7) {
        }
        try {
            f5472a[j.f5479g.ordinal()] = 7;
        } catch (NoSuchFieldError e8) {
        }
        try {
            f5472a[j.f5480h.ordinal()] = 8;
        } catch (NoSuchFieldError e9) {
        }
        try {
            f5472a[j.f5481i.ordinal()] = 9;
        } catch (NoSuchFieldError e10) {
        }
        try {
            f5472a[j.f5482j.ordinal()] = 10;
        } catch (NoSuchFieldError e11) {
        }
        try {
            f5472a[j.f5483k.ordinal()] = 11;
        } catch (NoSuchFieldError e12) {
        }
    }
}
