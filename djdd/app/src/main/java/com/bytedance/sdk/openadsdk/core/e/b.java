package com.bytedance.sdk.openadsdk.core.e;

import com.bytedance.sdk.openadsdk.utils.s;
import com.pgl.sys.ces.out.ISdkLite;
import org.json.JSONObject;

/* compiled from: AppInfo.java */
/* loaded from: classes.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    private String f1998a;

    /* renamed from: b  reason: collision with root package name */
    private String f1999b;

    /* renamed from: c  reason: collision with root package name */
    private String f2000c;

    /* renamed from: d  reason: collision with root package name */
    private int f2001d;

    /* renamed from: e  reason: collision with root package name */
    private int f2002e;

    /* renamed from: f  reason: collision with root package name */
    private int f2003f;

    /* renamed from: g  reason: collision with root package name */
    private String f2004g;

    /* renamed from: ًٌٌٍَََُُِِِّّّْْٖٕٜٖٟٜٕٓٔٛٝٓٓٚٙٗ٘ٓ٘ٗٛ٘ٛ  reason: not valid java name and contains not printable characters */
    private static int m1295(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 94445964;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٍٍَِِّّْٕٖٟٟٟٜٕٜٙٞ٘ٙٗٝٝٞٚ٘ٛٝٝ٘ٛٛٚٛٞٗٛٓ  reason: not valid java name and contains not printable characters */
    private static String m1296(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 13243));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 39915));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 40050));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public String a() {
        return this.f2004g;
    }

    public String b() {
        return this.f1998a;
    }

    public String c() {
        return this.f1999b;
    }

    public String d() {
        return this.f2000c;
    }

    public int e() {
        return this.f2001d;
    }

    public int f() {
        return this.f2002e;
    }

    public int g() {
        return this.f2003f;
    }

    public JSONObject h() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(m1296("㏚鮛鰂ﾠ㏕鮊鰟ﾚ").intern(), c());
            jSONObject.put(m1296("㏚鮛鰂ﾠ㏈鮂鰈ﾚ").intern(), g());
            jSONObject.put(m1296("㏘鮄鰟ﾒ㏞鮅鰆ﾠ㏕鮞鰟").intern(), f());
            jSONObject.put(m1296("㏟鮄鰅ﾑ㏗鮄鰓ﾛ㏤鮞鰀ﾓ").intern(), b());
            jSONObject.put(m1296("㏋鮊鰑ﾔ㏚鮌鰗ﾠ㏕鮊鰟ﾚ").intern(), d());
            jSONObject.put(m1296("㏈鮈鰝ﾍ㏞").intern(), e());
        } catch (Exception e2) {
            s.b(e2.toString());
        }
        return jSONObject;
    }

    public void a(String str) {
        this.f2004g = str;
    }

    public void b(String str) {
        this.f1998a = str;
    }

    public void c(String str) {
        this.f1999b = str;
    }

    public void d(String str) {
        this.f2000c = str;
    }

    public void a(int i2) {
        this.f2001d = i2;
    }

    public void b(int i2) {
        this.f2002e = i2;
    }

    public void c(int i2) {
        this.f2003f = i2;
    }
}
