package com.github.mjdev.libaums.f;

import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: PartitionTableEntry.java */
/* loaded from: classes.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    int f5282a;

    /* renamed from: b  reason: collision with root package name */
    int f5283b;

    /* renamed from: c  reason: collision with root package name */
    int f5284c;

    public c(int i2, int i3, int i4) {
        this.f5282a = i2;
        this.f5283b = i3;
        this.f5284c = i4;
    }

    /* renamed from: ًًٌٍََُُُِّّْْْْٕٕٟٖٖٚٚٝٔٝٓٔٗٓ٘ٛٝٞٙٙٔٗٓٔ  reason: not valid java name and contains not printable characters */
    private static int m4293(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-2142817453);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ٌٌٌٍََُُُُِِّّّْٟٕٖٜٟٓٔٓٛٚٚٙٗٝٛٞٞٗٝٚٞٛٔٔ  reason: not valid java name and contains not printable characters */
    private static String m4294(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 37094));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 13829));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 47061));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public int a() {
        return this.f5283b;
    }

    public int b() {
        return this.f5282a;
    }

    public int c() {
        return this.f5284c;
    }
}
