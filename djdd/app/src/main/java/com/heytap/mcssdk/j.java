package com.heytap.mcssdk;

import com.pgl.sys.ces.out.ISdkLite;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class j {

    /* renamed from: a  reason: collision with root package name */
    private static final a f5325a = new a(null);

    private j() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ a a() {
        return f5325a;
    }

    /* renamed from: ًًًًٌٌٌٌٍٍٍٍُُُِِٕٟٕٕٟٜٟٟٜٙٗٛٛ٘ٝٗٞٔٓٔٝٚ٘  reason: not valid java name and contains not printable characters */
    private static String m4365(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 19099));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 58559));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 32618));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًًٌٌُُِِِّّّْٖٖٕٖٕٓٚٛٞ٘ٔٛ٘ٝٝٗ٘ٓٙٚ٘ٙٛٙٚ  reason: not valid java name and contains not printable characters */
    private static int m4366(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1508107417;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }
}
