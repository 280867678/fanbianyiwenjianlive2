package com.heytap.mcssdk.n;

import android.text.TextUtils;
import com.pgl.sys.ces.out.ISdkLite;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class e {

    /* renamed from: h  reason: collision with root package name */
    private static final String f5345h = "globalID";

    /* renamed from: i  reason: collision with root package name */
    private static final String f5346i = "taskID";

    /* renamed from: j  reason: collision with root package name */
    private static final String f5347j = "appPackage";

    /* renamed from: k  reason: collision with root package name */
    private static final String f5348k = "eventID";
    private static final String l = "property";
    private static final String m = "messageType";
    private static final String n = "eventTime";

    /* renamed from: a  reason: collision with root package name */
    private int f5349a;

    /* renamed from: b  reason: collision with root package name */
    private String f5350b;

    /* renamed from: c  reason: collision with root package name */
    private String f5351c;

    /* renamed from: d  reason: collision with root package name */
    private String f5352d;

    /* renamed from: e  reason: collision with root package name */
    private String f5353e;

    /* renamed from: f  reason: collision with root package name */
    private String f5354f;

    /* renamed from: g  reason: collision with root package name */
    private long f5355g;

    public e() {
        this.f5349a = d.MESSAGE_BASE;
        this.f5355g = System.currentTimeMillis();
    }

    public e(int i2, String str, String str2, String str3) {
        this(i2, str, null, null, str2, str3);
    }

    public e(int i2, String str, String str2, String str3, String str4, String str5) {
        this.f5349a = d.MESSAGE_BASE;
        this.f5355g = System.currentTimeMillis();
        b(i2);
        a(str);
        c(str2);
        e(str3);
        b(str4);
        d(str5);
    }

    public e(String str, String str2) {
        this(d.MESSAGE_BASE, str, null, null, str2, "");
    }

    public e(String str, String str2, String str3) {
        this(d.MESSAGE_BASE, str, null, null, str2, str3);
    }

    public static e f(String str) {
        e eVar = new e();
        try {
            JSONObject jSONObject = new JSONObject(str);
            eVar.b(jSONObject.optInt(m4381("凨饙쵛ﾌ凤饛쵍ﾫ凼饌쵍").intern(), 0));
            eVar.a(jSONObject.optString(m4381("凤饌쵘ﾯ凤饟쵃ﾞ凢饙").intern()));
            eVar.b(jSONObject.optString(m4381("几饊쵍ﾑ凱饵쵬").intern()));
            eVar.c(jSONObject.optString(m4381("凢饐쵇ﾝ凤饐쵡ﾻ").intern(), ""));
            eVar.e(jSONObject.optString(m4381("凱饝쵛ﾔ凌饸").intern(), ""));
            eVar.d(jSONObject.optString(m4381("凵饎쵇ﾏ几饎최ﾆ").intern(), ""));
            eVar.a(jSONObject.optLong(m4381("几饊쵍ﾑ凱饨쵁ﾒ几").intern(), System.currentTimeMillis()));
            return eVar;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    /* renamed from: ًًٌٍٍٍَََََِِّّّْْٜٟٖٖٟٜٓٓٙٓ٘ٔٙٓٞٝٞٛٚٝٙٗ  reason: not valid java name and contains not printable characters */
    private static String m4381(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 20869));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 39228));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 52520));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًًٌٌٍََُّّْٟٕٟٖٟٟٜ٘ٚٚ٘ٞٓٔٞٓٛٝٔٞٗٔٝٚٔٛٙ  reason: not valid java name and contains not printable characters */
    private static int m4382(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1658938585);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public String a() {
        return this.f5350b;
    }

    public void a(int i2) {
        this.f5353e = String.valueOf(i2);
    }

    public void a(long j2) {
        this.f5355g = j2;
    }

    public void a(String str) {
        this.f5350b = str;
    }

    public String b() {
        return this.f5351c;
    }

    public void b(int i2) {
        this.f5349a = i2;
    }

    public void b(String str) {
        this.f5351c = str;
    }

    public long c() {
        return this.f5355g;
    }

    public void c(String str) {
        this.f5352d = str;
    }

    public String d() {
        return this.f5352d;
    }

    public void d(String str) {
        this.f5354f = str;
    }

    public String e() {
        return this.f5354f;
    }

    public void e(String str) {
        this.f5353e = str;
    }

    public String f() {
        return this.f5353e;
    }

    public int g() {
        return this.f5349a;
    }

    public String h() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt(m4381("凨饙쵛ﾌ凤饛쵍ﾫ凼饌쵍").intern(), Integer.valueOf(this.f5349a));
            jSONObject.putOpt(m4381("几饊쵍ﾑ凱饵쵬").intern(), this.f5351c);
            jSONObject.putOpt(m4381("凤饌쵘ﾯ凤饟쵃ﾞ凢饙").intern(), this.f5350b);
            jSONObject.putOpt(m4381("几饊쵍ﾑ凱饨쵁ﾒ几").intern(), Long.valueOf(this.f5355g));
            if (!TextUtils.isEmpty(this.f5352d)) {
                jSONObject.putOpt(m4381("凢饐쵇ﾝ凤饐쵡ﾻ").intern(), this.f5352d);
            }
            if (!TextUtils.isEmpty(this.f5353e)) {
                jSONObject.putOpt(m4381("凱饝쵛ﾔ凌饸").intern(), this.f5353e);
            }
            if (!TextUtils.isEmpty(this.f5354f)) {
                jSONObject.putOpt(m4381("凵饎쵇ﾏ几饎최ﾆ").intern(), this.f5354f);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return jSONObject.toString();
    }
}
