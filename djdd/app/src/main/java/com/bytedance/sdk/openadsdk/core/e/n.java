package com.bytedance.sdk.openadsdk.core.e;

import a.b.a.h0;
import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: SplashAdCache.java */
/* loaded from: classes.dex */
public class n {

    /* renamed from: a  reason: collision with root package name */
    private k f2103a;

    /* renamed from: b  reason: collision with root package name */
    private byte[] f2104b;

    /* renamed from: c  reason: collision with root package name */
    private a f2105c;

    public n(a aVar, k kVar, byte[] bArr) {
        this.f2105c = aVar;
        this.f2103a = kVar;
        this.f2104b = bArr;
    }

    /* renamed from: ًٌٌٍٍٍُِِّْْٖٕٜٖٕٕٕٖٟٔٔٔٔٔٗ٘ٙٞٚ٘ٙٚٓٔ٘ٚٔ٘  reason: not valid java name and contains not printable characters */
    private static int m1329(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 955251169;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًٌٌٌٌٌٍٍٍُُُِِْٟٜٜٟٜٕٟٔٛٗٞٝٙٔٚٗٞ٘٘ٓٙٗٞ  reason: not valid java name and contains not printable characters */
    private static String m1330(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 36334));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 51620));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 25138));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @h0
    public k a() {
        return this.f2103a;
    }

    @h0
    public byte[] b() {
        return this.f2104b;
    }

    @h0
    public a c() {
        return this.f2105c;
    }

    public void a(k kVar) {
        this.f2103a = kVar;
        k kVar2 = this.f2103a;
        if (kVar2 != null) {
            kVar2.c(true);
        }
    }

    public void a(byte[] bArr) {
        this.f2104b = bArr;
    }
}
