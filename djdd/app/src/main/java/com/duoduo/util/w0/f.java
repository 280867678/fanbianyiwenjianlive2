package com.duoduo.util.w0;

import com.duoduo.util.t;
import com.pgl.sys.ces.out.ISdkLite;
import g.s;

/* compiled from: KwUrl.java */
/* loaded from: classes.dex */
public class f {

    /* renamed from: a  reason: collision with root package name */
    private String f5065a;

    /* renamed from: b  reason: collision with root package name */
    private int f5066b = t.T_DAY;

    /* renamed from: c  reason: collision with root package name */
    private int f5067c = 1;

    /* renamed from: d  reason: collision with root package name */
    private String f5068d;

    /* renamed from: e  reason: collision with root package name */
    private String f5069e;

    /* renamed from: f  reason: collision with root package name */
    private String f5070f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f5071g;

    /* renamed from: h  reason: collision with root package name */
    public s.a f5072h;

    /* renamed from: ًًٌٍٍٍٍٍَََُِّّْْٜٕٖٟٟٖٖٗ٘٘ٚٛٚٛٗٓٙ٘ٔٚٚٗٗ  reason: not valid java name and contains not printable characters */
    private static String m4167(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 54615));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 2179));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 20941));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٌٌٍََُّٟٕٖٜٟٖٕٟٕٖٜٕٙٝٙٔٙٔٙٔٚٞٚٓٚٔٔٓٙ٘٘  reason: not valid java name and contains not printable characters */
    private static int m4168(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1998661278;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public void a(boolean z) {
        this.f5071g = z;
    }

    public void b(String str) {
        this.f5069e = str;
    }

    public void c(String str) {
        this.f5070f = str;
        this.f5071g = true;
    }

    public int d() {
        return this.f5067c;
    }

    public String e() {
        return this.f5070f;
    }

    public s.a f() {
        return this.f5072h;
    }

    public String g() {
        return this.f5068d;
    }

    public boolean h() {
        return this.f5071g;
    }

    public String a() {
        return this.f5065a;
    }

    public String b() {
        return this.f5069e;
    }

    public void d(String str) {
        this.f5068d = str;
    }

    public void a(String str) {
        this.f5065a = str;
    }

    public void b(int i2) {
        this.f5067c = i2;
    }

    public int c() {
        return this.f5066b;
    }

    public void a(int i2) {
        this.f5066b = i2;
    }

    public void a(s.a aVar) {
        this.f5072h = aVar;
    }
}
