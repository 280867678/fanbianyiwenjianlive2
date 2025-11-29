package com.duoduo.util;

import a.b.v.l.j;
import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: DownloadPathMgr.java */
/* loaded from: classes.dex */
public class k {

    /* renamed from: b  reason: collision with root package name */
    private static final String f4848b = "DownloadPathMgr";

    /* renamed from: a  reason: collision with root package name */
    private j<String> f4849a = new j<>();

    /* compiled from: DownloadPathMgr.java */
    /* loaded from: classes.dex */
    private static class a {

        /* renamed from: a  reason: collision with root package name */
        private static k f4850a = new k();

        private a() {
        }

        /* renamed from: ٌٍٍٍٍٍََُُُُُِّّْْْْٟٜٕٜٕٗٛٓٓٛٗٚٔٓٙٚٗٗٝٚ  reason: not valid java name and contains not printable characters */
        private static String m3955(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 64573));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 8070));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 35458));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ٍٍَََُِّّّْْٖٜٟٜٟٕٕٜٜٙٚٗٝٝ٘ٞٛٞٞٛٓ٘ٔٚٛٝٚٓ  reason: not valid java name and contains not printable characters */
        private static int m3956(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 2016529765;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }
    }

    public static k a() {
        return a.f4850a;
    }

    /* renamed from: ًًًٌٍٍٍُِِِّّْْٖٕٕٜٜٕٕٟٔٚٛ٘ٙٞٞٝٓٔٓٚٚٔٚٝٙ  reason: not valid java name and contains not printable characters */
    private static String m3953(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 41112));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 26427));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 4071));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًًًًٌٍَِْٖٕٖٕٟٕٕٖٕٖ٘ٚٚ٘ٚٗ٘ٓٙٔٙٚ٘٘ٞٚٙٞٞ  reason: not valid java name and contains not printable characters */
    private static int m3954(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-697340107);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public void a(long j2, String str) {
        if (!k0.e(str) && k0.e(this.f4849a.c(j2))) {
            this.f4849a.c(j2, str);
        }
    }

    public String a(long j2) {
        String c2 = this.f4849a.c(j2);
        if (!k0.e(c2)) {
            this.f4849a.e(j2);
        }
        return c2;
    }

    public boolean a(String str) {
        if (!k0.e(str)) {
            for (int i2 = 0; i2 < this.f4849a.c(); i2++) {
                String c2 = this.f4849a.c(i2);
                if (!k0.e(c2) && c2.equals(str)) {
                    return true;
                }
            }
        }
        return false;
    }
}
