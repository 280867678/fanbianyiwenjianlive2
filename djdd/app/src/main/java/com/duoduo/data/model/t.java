package com.duoduo.data.model;

import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: TaskId.java */
/* loaded from: classes.dex */
public class t {

    /* renamed from: a  reason: collision with root package name */
    public int f3709a;

    /* renamed from: b  reason: collision with root package name */
    public int f3710b;

    public t(int i2, int i3) {
        this.f3709a = i2;
        this.f3710b = i3;
    }

    /* renamed from: ًٌٌٍٍٍٍُُُُِِِِّّْٖٖٟٜٜٕٖٜٗٙٛٚٞٛٓٞ٘ٓ٘ٛٚٙ  reason: not valid java name and contains not printable characters */
    private static int m2607(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 305267525;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٌٌٍُُّّّْْٖٕٖٕٖٕٗٔ٘ٝ٘ٞٛٝٙٛ٘ٔٛٓٔٓٗ٘ٓٙ٘ٓ  reason: not valid java name and contains not printable characters */
    private static String m2608(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 40937));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 52128));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 27673));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return this.f3709a == tVar.f3709a && this.f3710b == tVar.f3710b;
    }

    public int hashCode() {
        return ((this.f3709a + 31) * 31) + this.f3710b;
    }

    public String toString() {
        return this.f3709a + m2608("\u9fd3").intern() + this.f3710b;
    }
}
