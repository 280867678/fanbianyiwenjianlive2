package com.duoduo.mobads.gdt.g;

import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: GdtLoadAdParams.java */
/* loaded from: classes.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    private int f4067a;

    /* renamed from: b  reason: collision with root package name */
    private c f4068b;

    /* renamed from: c  reason: collision with root package name */
    private String f4069c;

    /* renamed from: d  reason: collision with root package name */
    private String f4070d;

    /* renamed from: e  reason: collision with root package name */
    private String f4071e;

    /* renamed from: f  reason: collision with root package name */
    private int f4072f;

    /* renamed from: ًًًَََُُُِّّّْْٖٖٖٟٕٟٕٖٜٖٓ٘ٙٚٛٓٔٛٛٚٓٛٛٓٗ  reason: not valid java name and contains not printable characters */
    private static String m3027(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 64084));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 59363));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 34165));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٍٍَََُِِِِّّّْٖٟٜٜٟٖٖٜٖٟٕ٘٘ٞٛ٘ٓ٘ٚٝٗ٘ٙٓ  reason: not valid java name and contains not printable characters */
    private static int m3028(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1337480079;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public void a(c cVar) {
        this.f4068b = cVar;
    }

    public void b(int i2) {
        this.f4067a = i2;
    }

    public String c() {
        return this.f4069c;
    }

    public String d() {
        return this.f4070d;
    }

    public c e() {
        return this.f4068b;
    }

    public String f() {
        return this.f4071e;
    }

    public void a(String str) {
        this.f4069c = str;
    }

    public void b(String str) {
        this.f4070d = str;
    }

    public void c(String str) {
        this.f4071e = str;
    }

    public int a() {
        return this.f4072f;
    }

    public int b() {
        return this.f4067a;
    }

    public void a(int i2) {
        this.f4072f = i2;
    }
}
