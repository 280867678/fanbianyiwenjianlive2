package com.bytedance.sdk.openadsdk.core.e;

import com.pgl.sys.ces.out.ISdkLite;
import java.util.ArrayList;
import java.util.List;

/* compiled from: AdInfo.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private String f1992a;

    /* renamed from: b  reason: collision with root package name */
    private int f1993b;

    /* renamed from: c  reason: collision with root package name */
    private String f1994c;

    /* renamed from: d  reason: collision with root package name */
    private List<k> f1995d = new ArrayList();

    /* renamed from: e  reason: collision with root package name */
    private String f1996e;

    /* renamed from: f  reason: collision with root package name */
    private long f1997f;

    /* renamed from: ٌٌٌٌٍٍَُِِِّّّّٟٖٟٜٟٜٜٟٖ٘ٓٔٓٝٞٞٛٞ٘ٙٝٛٞٝ٘  reason: not valid java name and contains not printable characters */
    private static String m1293(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 14757));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 56096));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 21288));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٌٍَِِِِّّّٟٜٜٜٟٖٟٟٜٖٓٔٞٞٝ٘ٗٚٛٗٛٙٓ٘ٞٛٓ  reason: not valid java name and contains not printable characters */
    private static int m1294(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-338689137);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public String a() {
        return this.f1992a;
    }

    public int b() {
        return this.f1993b;
    }

    public List<k> c() {
        return this.f1995d;
    }

    public String d() {
        return this.f1996e;
    }

    public void a(String str) {
        this.f1992a = str;
    }

    public void b(String str) {
        this.f1994c = str;
    }

    public void c(String str) {
        this.f1996e = str;
    }

    public void a(int i2) {
        this.f1993b = i2;
    }

    public void a(k kVar) {
        this.f1995d.add(kVar);
    }

    public void a(long j2) {
        this.f1997f = j2;
    }
}
