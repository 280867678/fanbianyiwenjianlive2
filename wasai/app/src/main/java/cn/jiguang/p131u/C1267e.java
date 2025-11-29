package cn.jiguang.p131u;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import cn.jiguang.p069ab.C0913a;
import cn.jiguang.p085ar.C0972a;
import cn.jiguang.p119i.C1199a;
import cn.jiguang.p125o.AbstractC1225a;
import cn.jiguang.p125o.C1229b;
import cn.jiguang.p125o.C1232d;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: cn.jiguang.u.e */
/* loaded from: classes.dex */
public class C1267e extends AbstractC1225a {
    @SuppressLint({"StaticFieldLeak"})

    /* renamed from: c */
    private static volatile C1267e f6381c;

    /* renamed from: a */
    private Context f6382a;

    /* renamed from: b */
    private JSONObject f6383b;

    /* renamed from: a */
    public static C1267e m18974a() {
        if (f6381c == null) {
            synchronized (C1267e.class) {
                if (f6381c == null) {
                    f6381c = new C1267e();
                }
            }
        }
        return f6381c;
    }

    /* renamed from: a */
    private boolean m18973a(JSONObject jSONObject) {
        String o = C1229b.m19156o(this.f6382a);
        if (TextUtils.isEmpty(o)) {
            C0972a.m20678b("JDeviceIds", "ids cache is empty");
        } else {
            try {
                return !o.equals(C1232d.m19100d(jSONObject.toString()));
            } catch (Exception e) {
                C0972a.m20675e("JDeviceIds", "[checkIdsChanged] toMD5 error: " + e.getMessage());
            }
        }
        return true;
    }

    /* renamed from: e */
    private void m18972e() {
        try {
            Object obj = this.f6383b.get("data");
            if (obj != null) {
                String d = C1232d.m19100d(C1232d.m19086h(obj.toString()));
                C1229b.m19135y(this.f6382a, d);
                C0972a.m20678b("JDeviceIds", "device ids refresh cache success, md5-ids: " + d);
            }
        } catch (Exception e) {
            C0972a.m20675e("JDeviceIds", "ids encrypted failed, err: " + e.getMessage());
        }
    }

    @Override // cn.jiguang.p125o.AbstractC1225a
    /* renamed from: a */
    protected String mo18965a(Context context) {
        this.f6382a = context;
        return "JDeviceIds";
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.jiguang.p125o.AbstractC1225a
    /* renamed from: c */
    public void mo18962c(Context context, String str) {
        String str2;
        if (C1199a.m19304a().m19303a(1900)) {
            try {
                JSONObject a = C0913a.m20872a(context);
                if (a == null) {
                    C0972a.m20675e("JDeviceIds", "ids collect failed");
                } else if (!m18973a(a)) {
                    C0972a.m20678b("JDeviceIds", "ids not changed, need not report");
                } else {
                    try {
                        str2 = C1232d.m19089g(a.toString());
                    } catch (Exception e) {
                        str2 = "";
                        C0972a.m20675e("JDeviceIds", "ids encrypted failed, err: " + e.getMessage());
                    }
                    if (!TextUtils.isEmpty(str2)) {
                        if (this.f6383b == null) {
                            this.f6383b = new JSONObject();
                        }
                        this.f6383b.put("data", str2);
                        C0972a.m20678b("JDeviceIds", "collect success:" + this.f6383b + ", origin ids: " + a.toString());
                        super.mo18962c(context, str);
                    }
                }
            } catch (JSONException e2) {
                C0972a.m20675e("JDeviceIds", "packageJson exception: " + e2.getMessage());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.jiguang.p125o.AbstractC1225a
    /* renamed from: d */
    public void mo18961d(Context context, String str) {
        if (C1199a.m19304a().m19303a(1900)) {
            JSONObject jSONObject = this.f6383b;
            if (jSONObject == null) {
                C0972a.m20675e("JDeviceIds", "there are no data to report");
                return;
            }
            C1232d.m19122a(context, jSONObject, "sdk_joa");
            C1232d.m19127a(context, (Object) this.f6383b);
            super.mo18961d(context, str);
            m18972e();
            C0972a.m20678b("JDeviceIds", str + "report success, reportData: " + this.f6383b);
            this.f6383b = null;
        }
    }
}
