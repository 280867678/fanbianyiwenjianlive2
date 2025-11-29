package com.bytedance.sdk.openadsdk.i;

import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: TrackInfo.java */
/* loaded from: classes.dex */
class e {

    /* renamed from: a  reason: collision with root package name */
    private String f3357a;

    /* renamed from: b  reason: collision with root package name */
    private String f3358b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f3359c;

    /* renamed from: d  reason: collision with root package name */
    private int f3360d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(String str, String str2, boolean z, int i2) {
        this.f3357a = str;
        this.f3358b = str2;
        this.f3359c = z;
        this.f3360d = i2;
    }

    /* renamed from: ًًٍٍَََََُُُّّّّّْٕٜٕٖٜٖٟٕٜٚٚ٘ٝ٘٘ٙٞٞٝٙٞٙ  reason: not valid java name and contains not printable characters */
    private static int m2285(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 208989324;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًٌٌٍٍٍٍَََِِّّّْْٟٜٟٖٕٟٜٛٗٝٔٝ٘ٙٞٛٞٗٓٗٚ  reason: not valid java name and contains not printable characters */
    private static String m2286(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 8229));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 51725));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 3952));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public String a() {
        return this.f3357a;
    }

    public String b() {
        return this.f3358b;
    }

    public boolean c() {
        return this.f3359c;
    }

    public int d() {
        return this.f3360d;
    }

    public void a(int i2) {
        this.f3360d = i2;
    }
}
