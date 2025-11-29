package com.ss.android.socialbase.downloader.d;

import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: DownloadHttpException.java */
/* loaded from: classes.dex */
public class c extends a {

    /* renamed from: c  reason: collision with root package name */
    private final int f5843c;

    public c(int i2, int i3, String str) {
        super(i2, str);
        this.f5843c = i3;
    }

    /* renamed from: ًٌٍَََُُِِّّّْْْٟٖٕٜٕٖٞٓٞٞٛٛٛٗٗٗٔٙٗٛٙٛٚٛ  reason: not valid java name and contains not printable characters */
    private static String m4980(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 50363));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 32287));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 35041));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌُُِِّّّْٜٕٜٟٕٜٛٗٝٔٚٗٛ٘ٞ٘ٞٞ٘ٔٔٚٛٝٞٓ٘ٓ٘  reason: not valid java name and contains not printable characters */
    private static int m4981(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-2075119021);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public int c() {
        return this.f5843c;
    }
}
