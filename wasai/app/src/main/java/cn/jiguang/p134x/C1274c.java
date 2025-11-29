package cn.jiguang.p134x;

import android.text.TextUtils;
import cn.jiguang.p119i.C1199a;
import org.json.JSONObject;

/* renamed from: cn.jiguang.x.c */
/* loaded from: classes.dex */
public class C1274c {

    /* renamed from: a */
    public String f6409a;

    /* renamed from: b */
    public String f6410b;

    /* renamed from: c */
    public String f6411c;

    /* renamed from: a */
    public JSONObject m18924a() {
        JSONObject jSONObject = new JSONObject();
        try {
            if (C1199a.m19304a().m19303a(1024)) {
                jSONObject.put("imei", TextUtils.isEmpty(this.f6409a) ? "" : this.f6409a);
            }
            if (C1199a.m19304a().m19303a(1023)) {
                jSONObject.put("iccid", TextUtils.isEmpty(this.f6411c) ? "" : this.f6411c);
            }
            if (C1199a.m19304a().m19303a(1025)) {
                jSONObject.put("imsi", TextUtils.isEmpty(this.f6410b) ? "" : this.f6410b);
            }
            return jSONObject;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: b */
    public boolean m18923b() {
        return TextUtils.isEmpty(this.f6409a) && TextUtils.isEmpty(this.f6410b);
    }

    public String toString() {
        return "JDeviceSimInfo{imei='" + this.f6409a + "', imsi='" + this.f6410b + "', iccid='" + this.f6411c + "'}";
    }
}
