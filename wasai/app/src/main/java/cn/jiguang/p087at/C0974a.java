package cn.jiguang.p087at;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import cn.jiguang.p085ar.C0972a;
import cn.jiguang.p125o.AbstractC1225a;
import cn.jiguang.p125o.C1229b;
import cn.jiguang.p125o.C1232d;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: cn.jiguang.at.a */
/* loaded from: classes.dex */
public class C0974a extends AbstractC1225a {

    /* renamed from: a */
    private Context f5378a;

    /* renamed from: b */
    private Bundle f5379b;

    /* renamed from: c */
    private String f5380c = "";

    /* renamed from: d */
    private int f5381d = 0;

    /* renamed from: e */
    private int f5382e = 0;

    /* renamed from: f */
    private int f5383f = 0;

    /* renamed from: a */
    private JSONObject m20666a(String str, int i, int i2) {
        int i3;
        try {
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObject2 = new JSONObject();
            jSONArray.put(i);
            jSONArray.put(i2);
            if ("core".equals(str)) {
                jSONArray.put(C1232d.m19103d());
                i3 = this.f5383f;
            } else {
                if ("push".equals(str)) {
                    jSONArray.put(C1232d.m19088h());
                    i3 = this.f5383f;
                }
                jSONObject2.put(str, jSONArray);
                jSONObject.put("type", "sdk_type");
                jSONObject.put("itime", C1232d.m19087h(this.f5378a));
                jSONObject.put("sdk", jSONObject2);
                return jSONObject;
            }
            jSONArray.put(i3);
            jSONObject2.put(str, jSONArray);
            jSONObject.put("type", "sdk_type");
            jSONObject.put("itime", C1232d.m19087h(this.f5378a));
            jSONObject.put("sdk", jSONObject2);
            return jSONObject;
        } catch (JSONException e) {
            C0972a.m20675e("JType", "package json exception: " + e.getMessage());
            return null;
        }
    }

    /* renamed from: a */
    private static boolean m20667a(Context context, String str, int i, int i2, int i3) {
        if (TextUtils.isEmpty(str) || i < 0 || i2 < 0) {
            return false;
        }
        int q = C1229b.m19151q(context, str);
        C0972a.m20678b("JType", "[isTypeReportEnable],lastversion:" + q + ",curversion:" + i3 + ",type:" + str);
        if (q != i3) {
            return true;
        }
        String p = C1229b.m19153p(context, str);
        return !p.equals(i + "," + i2);
    }

    @Override // cn.jiguang.p125o.AbstractC1225a
    /* renamed from: a */
    protected String mo18965a(Context context) {
        this.f5378a = context;
        return "JType";
    }

    @Override // cn.jiguang.p125o.AbstractC1225a
    /* renamed from: a */
    protected void mo19215a(String str, Bundle bundle) {
        this.f5379b = bundle;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.jiguang.p125o.AbstractC1225a
    /* renamed from: c */
    public void mo18962c(Context context, String str) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.jiguang.p125o.AbstractC1225a
    /* renamed from: d */
    public void mo18961d(Context context, String str) {
        JSONObject a = m20666a(this.f5380c, this.f5381d, this.f5382e);
        if (a == null) {
            C0972a.m20675e("JType", "there are no data to report");
        } else {
            C1232d.m19127a(context, (Object) a);
        }
    }

    @Override // cn.jiguang.p125o.AbstractC1225a
    /* renamed from: d */
    protected boolean mo19210d() {
        Bundle bundle = this.f5379b;
        if (bundle == null) {
            return false;
        }
        this.f5380c = bundle.getString("name");
        this.f5381d = this.f5379b.getInt("custom", 0);
        this.f5382e = this.f5379b.getInt("dynamic", 0);
        this.f5383f = this.f5379b.getInt("sdk_v", 0);
        C0972a.m20678b("JType", "parseBundle type:" + this.f5380c + ",custom:" + this.f5381d + ",dynamic:" + this.f5382e + ",sdkVersion:" + this.f5383f);
        boolean a = m20667a(this.f5378a, this.f5380c, this.f5381d, this.f5382e, this.f5383f);
        if (!a) {
            C0972a.m20678b("JType", "type [" + this.f5380c + "] data not change");
        } else {
            C1229b.m19197a(this.f5378a, this.f5380c, this.f5383f);
            C1229b.m19195a(this.f5378a, this.f5380c, this.f5381d + "," + this.f5382e);
        }
        return a;
    }
}
