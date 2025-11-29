package com.ta.utdid2.device;

import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public class a {

    /* renamed from: d  reason: collision with root package name */
    private String f6088d = "";

    /* renamed from: e  reason: collision with root package name */
    private String f6089e = "";

    /* renamed from: f  reason: collision with root package name */
    private String f6090f = "";

    /* renamed from: g  reason: collision with root package name */
    private String f6091g = "";

    /* renamed from: a  reason: collision with root package name */
    private long f6086a = 0;

    /* renamed from: b  reason: collision with root package name */
    private long f6087b = 0;

    /* renamed from: ًًًٌٌٌٌٌٌٌٍَُُُِِِْٖٖٖٟٟٜٗ٘ٛٝٞٛٙ٘ٗٗٓٔٔٚٔ  reason: not valid java name and contains not printable characters */
    private static int m5207(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1586102661);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٍٍُُُِِِّّّْٟٖٜٕٖٜٟٜٖٙٔٝ٘ٛٞٚٙ٘ٛٞٝٞٚٓ٘ٛٔ  reason: not valid java name and contains not printable characters */
    private static String m5208(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 57175));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 12578));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 54965));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(long j2) {
        this.f6087b = j2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(long j2) {
        this.f6086a = j2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c(String str) {
        this.f6089e = str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void d(String str) {
        this.f6090f = str;
    }

    public String e() {
        return this.f6088d;
    }

    public String f() {
        return this.f6091g;
    }

    public String getDeviceId() {
        return this.f6090f;
    }

    public String getImsi() {
        return this.f6089e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long a() {
        return this.f6086a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(String str) {
        this.f6088d = str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void e(String str) {
        this.f6091g = str;
    }
}
