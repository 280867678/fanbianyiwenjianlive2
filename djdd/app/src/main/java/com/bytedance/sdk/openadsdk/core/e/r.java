package com.bytedance.sdk.openadsdk.core.e;

import com.pgl.sys.ces.out.ISdkLite;
import org.json.JSONObject;

/* compiled from: VideoInfo.java */
/* loaded from: classes.dex */
public class r {

    /* renamed from: a  reason: collision with root package name */
    private int f2123a;

    /* renamed from: b  reason: collision with root package name */
    private int f2124b;

    /* renamed from: c  reason: collision with root package name */
    private long f2125c;

    /* renamed from: d  reason: collision with root package name */
    private double f2126d;

    /* renamed from: e  reason: collision with root package name */
    private String f2127e;

    /* renamed from: f  reason: collision with root package name */
    private String f2128f;

    /* renamed from: g  reason: collision with root package name */
    private String f2129g;

    /* renamed from: h  reason: collision with root package name */
    private String f2130h;

    /* renamed from: i  reason: collision with root package name */
    private String f2131i;

    /* renamed from: j  reason: collision with root package name */
    private String f2132j;

    /* renamed from: ًٌٍََُُُُّْْٖٜٕٕٜٕٜٖٕٖٙٚٓٙٔٙٔٗٛٞٗ٘٘ٓٚٚٙٓ  reason: not valid java name and contains not printable characters */
    private static int m1339(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 39058720;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٌٌٍَََُُِِّّْْْْٖٜٟٟٖٖٟٕٟٕٞٚٚٞٛ٘ٞٝٔٙٞٙ  reason: not valid java name and contains not printable characters */
    private static String m1340(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 27665));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 40391));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 23878));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public int a() {
        return this.f2123a;
    }

    public int b() {
        return this.f2124b;
    }

    public long c() {
        return this.f2125c;
    }

    public double d() {
        return this.f2126d;
    }

    public String e() {
        return this.f2127e;
    }

    public String f() {
        return this.f2128f;
    }

    public String g() {
        return this.f2129g;
    }

    public String h() {
        return this.f2130h;
    }

    public String i() {
        return this.f2131i;
    }

    public String j() {
        return this.f2132j;
    }

    public JSONObject k() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(m1340("汲鶨崰ﾚ汣鶘崮ﾚ汸鶠崮ﾋ").intern(), a());
            jSONObject.put(m1340("汲鶨崰ﾚ汣鶘崳ﾍ汽").intern(), f());
            jSONObject.put(m1340("汲鶨崰ﾚ汣鶘崱ﾖ汵鶳崮").intern(), b());
            jSONObject.put(m1340("汴鶩崢ﾜ汰鶵崢").intern(), h());
            jSONObject.put(m1340("汷鶮崪ﾚ汎鶯崧ﾌ汹").intern(), j());
            jSONObject.put(m1340("汣鶢崵ﾐ汽鶲崲ﾖ汾鶩").intern(), e());
            jSONObject.put(m1340("汢鶮崼ﾚ").intern(), c());
            jSONObject.put(m1340("汧鶮崢ﾚ汾鶘崢ﾊ汣鶦崲ﾖ汾鶩").intern(), d());
            jSONObject.put(m1340("汧鶮崢ﾚ汾鶘崳ﾍ汽").intern(), g());
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public void a(int i2) {
        this.f2123a = i2;
    }

    public void b(int i2) {
        this.f2124b = i2;
    }

    public void c(String str) {
        this.f2129g = str;
    }

    public void d(String str) {
        this.f2130h = str;
    }

    public void e(String str) {
        this.f2131i = str;
    }

    public void f(String str) {
        this.f2132j = str;
    }

    public void a(long j2) {
        this.f2125c = j2;
    }

    public void b(String str) {
        this.f2128f = str;
    }

    public void a(double d2) {
        this.f2126d = d2;
    }

    public void a(String str) {
        this.f2127e = str;
    }
}
