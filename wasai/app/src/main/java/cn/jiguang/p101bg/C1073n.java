package cn.jiguang.p101bg;

import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: cn.jiguang.bg.n */
/* loaded from: classes.dex */
public class C1073n {

    /* renamed from: a */
    public int f5713a;

    /* renamed from: b */
    public String f5714b;

    /* renamed from: c */
    public String f5715c;

    /* renamed from: d */
    public long f5716d;

    /* renamed from: e */
    public String f5717e;

    /* renamed from: f */
    public double f5718f;

    /* renamed from: g */
    public double f5719g;

    /* renamed from: h */
    public long f5720h;

    /* renamed from: i */
    private int f5721i = 0;

    /* renamed from: j */
    private int f5722j = 0;

    public C1073n(int i, String str, String str2, long j, String str3, double d, double d2, long j2) {
        this.f5713a = i;
        this.f5714b = str;
        this.f5715c = str2;
        this.f5716d = j;
        this.f5717e = str3;
        this.f5718f = d;
        this.f5719g = d2;
        this.f5720h = j2;
    }

    /* renamed from: a */
    private static boolean m20148a(double d, double d2) {
        return d > -90.0d && d < 90.0d && d2 > -180.0d && d2 < 180.0d;
    }

    /* renamed from: a */
    public JSONObject m20147a(Set<String> set) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", this.f5713a);
            jSONObject.put("appkey", this.f5714b);
            jSONObject.put("sdkver", this.f5715c);
            jSONObject.put("platform", 0);
            if (this.f5716d != 0) {
                jSONObject.put("uid", this.f5716d);
            }
            if (this.f5717e != null) {
                jSONObject.put("opera", this.f5717e);
            }
            if (m20148a(this.f5718f, this.f5719g)) {
                jSONObject.put("lat", this.f5718f);
                jSONObject.put("lng", this.f5719g);
                jSONObject.put("time", this.f5720h);
            }
            if (set != null && !set.isEmpty()) {
                JSONArray jSONArray = new JSONArray();
                for (String str : set) {
                    jSONArray.put(str);
                }
                jSONObject.put("fail_ips", jSONArray);
            }
            if (this.f5721i != 0) {
                jSONObject.put("ips_flag", this.f5721i);
            }
            if (this.f5722j != 0) {
                jSONObject.put("report_flag", this.f5722j);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject;
    }
}
