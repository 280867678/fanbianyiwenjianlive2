package com.bytedance.sdk.openadsdk.f.a;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.i;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.f.a.d;
import com.bytedance.sdk.openadsdk.utils.af;
import com.bytedance.sdk.openadsdk.utils.u;
import com.bytedance.sdk.openadsdk.utils.v;
import com.pgl.sys.ces.out.ISdkLite;
import org.json.JSONObject;

/* compiled from: LogStatsBase.java */
/* loaded from: classes.dex */
public class d<T extends d> implements b {

    /* renamed from: a  reason: collision with root package name */
    private String f3052a;

    /* renamed from: b  reason: collision with root package name */
    private String f3053b;

    /* renamed from: c  reason: collision with root package name */
    private String f3054c;

    /* renamed from: e  reason: collision with root package name */
    private String f3056e;

    /* renamed from: h  reason: collision with root package name */
    private String f3059h;

    /* renamed from: j  reason: collision with root package name */
    private String f3061j;

    /* renamed from: k  reason: collision with root package name */
    private String f3062k;
    private String l;
    private String m;

    /* renamed from: d  reason: collision with root package name */
    private String f3055d = m2061("꽇⢇⸑\uffd1꽀⢇⸒").intern();

    /* renamed from: f  reason: collision with root package name */
    private long f3057f = System.currentTimeMillis() / 1000;

    /* renamed from: g  reason: collision with root package name */
    private int f3058g = 0;

    /* renamed from: i  reason: collision with root package name */
    private int f3060i = 0;

    public static d<d> b() {
        return new d<>();
    }

    private JSONObject p() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(m2061("꼚⣚").intern(), 1);
            jSONObject.put(m2061("꼜⣄\u2e43ﾖ").intern(), i.d(n.a()));
            jSONObject.put(m2061("꼚⣈\u2e4fﾛ").intern(), v.a());
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    private T q() {
        return this;
    }

    /* renamed from: ًًٌٌٌَََََُُِِِّّْٟٟٟٜٓٛٗٞٙٙٚٚ٘ٗٙٓٙٓٙٚ٘ٙ  reason: not valid java name and contains not printable characters */
    private static String m2061(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 44917));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 10409));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 11814));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًًًٌُٟٕٜٜٜٜٖٟٖٕٟٕٞ٘ٚٗٝٚٛٙٚٗٚٛٔٛ٘ٞٞ٘ٞٚٛ  reason: not valid java name and contains not printable characters */
    private static int m2062(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1149177583);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.bytedance.sdk.openadsdk.f.a.b
    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        try {
            if (!TextUtils.isEmpty(c())) {
                jSONObject.put(m2061("꼁⣐\u2e56ﾚ").intern(), c());
            }
            if (!TextUtils.isEmpty(e())) {
                jSONObject.put(m2061("꼇⣀\u2e52").intern(), e());
            }
            if (!TextUtils.isEmpty(f())) {
                jSONObject.put(m2061("꼖⣛\u2e43ﾞ꼁⣀\u2e50ﾚ꼪⣀\u2e42").intern(), f());
            }
            if (!TextUtils.isEmpty(g())) {
                jSONObject.put(m2061("꼔⣍\u2e79ﾌ꼑⣂\u2e79ﾉ꼐⣛\u2e55ﾖ꼚⣇").intern(), g());
            }
            boolean isEmpty = TextUtils.isEmpty(h());
            String intern = m2061("꼔⣙\u2e56ﾠ꼃⣌\u2e54ﾌ꼜⣆\u2e48").intern();
            if (!isEmpty) {
                jSONObject.put(intern, h());
            } else {
                jSONObject.put(intern, af.f());
            }
            if (i() > 0) {
                jSONObject.put(m2061("꼁⣀\u2e4bﾚ꼆⣝\u2e47ﾒ꼅").intern(), i());
            }
            if (j() > 0) {
                jSONObject.put(m2061("꼔⣍\u2e52ﾆ꼅⣌").intern(), j());
            }
            if (!TextUtils.isEmpty(k())) {
                jSONObject.put(m2061("꼇⣌\u2e57ﾠ꼜⣍").intern(), k());
            }
            jSONObject.put(m2061("꼐⣛\u2e54ﾐ꼇⣶\u2e45ﾐ꼑⣌").intern(), l());
            if (!TextUtils.isEmpty(m())) {
                jSONObject.put(m2061("꼐⣛\u2e54ﾐ꼇⣶\u2e4bﾌ꼒").intern(), m());
            }
            if (!TextUtils.isEmpty(n())) {
                jSONObject.put(m2061("꼐⣑\u2e52ﾍ꼔").intern(), n());
            }
            if (!TextUtils.isEmpty(o())) {
                jSONObject.put(m2061("꼜⣄\u2e47ﾘ꼐⣶\u2e53ﾍ꼙").intern(), o());
            }
            if (!TextUtils.isEmpty(d())) {
                jSONObject.put(m2061("꼐⣟\u2e43ﾑ꼁⣶\u2e43ﾇ꼁⣛\u2e47").intern(), d());
            }
            jSONObject.put(m2061("꼖⣆\u2e48ﾑ꼪⣝\u2e5fﾏ꼐").intern(), u.b(n.a()));
            jSONObject.put(m2061("꼑⣌\u2e50ﾖ꼖⣌\u2e79ﾖ꼛⣏\u2e49").intern(), p());
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return jSONObject;
    }

    public String c() {
        return this.f3052a;
    }

    public String d() {
        return this.m;
    }

    public String e() {
        return this.f3053b;
    }

    public String f() {
        return this.f3054c;
    }

    public String g() {
        return this.f3055d;
    }

    public String h() {
        return this.f3056e;
    }

    public long i() {
        return this.f3057f;
    }

    public int j() {
        return this.f3058g;
    }

    public String k() {
        return this.f3059h;
    }

    public int l() {
        return this.f3060i;
    }

    public String m() {
        return this.f3061j;
    }

    public String n() {
        return this.f3062k;
    }

    public String o() {
        return this.l;
    }

    public T b(String str) {
        this.m = str;
        return q();
    }

    public T c(String str) {
        this.f3053b = str;
        return q();
    }

    public T d(String str) {
        this.f3054c = str;
        return q();
    }

    public T e(String str) {
        this.f3055d = str;
        return q();
    }

    public T f(String str) {
        this.f3059h = str;
        return q();
    }

    public T g(String str) {
        this.f3061j = str;
        return q();
    }

    public T h(String str) {
        this.f3062k = str;
        return q();
    }

    public T i(String str) {
        this.l = str;
        return q();
    }

    public T b(int i2) {
        this.f3060i = i2;
        return q();
    }

    public T c(long j2) {
        this.f3057f = j2;
        return q();
    }

    public T a(String str) {
        this.f3052a = str;
        return q();
    }

    public T a(int i2) {
        this.f3058g = i2;
        return q();
    }
}
