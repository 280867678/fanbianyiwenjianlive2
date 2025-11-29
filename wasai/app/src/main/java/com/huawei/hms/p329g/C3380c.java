package com.huawei.hms.p329g;

import android.text.TextUtils;
import java.io.UnsupportedEncodingException;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.huawei.hms.g.c */
/* loaded from: classes.dex */
public class C3380c {

    /* renamed from: a */
    private String f15934a;

    /* renamed from: b */
    private String f15935b;

    /* renamed from: c */
    private String f15936c;

    /* renamed from: d */
    private List<C3376bq> f15937d;

    /* renamed from: e */
    private String f15938e;

    public C3380c(String str, String str2, String str3, List<C3376bq> list, String str4) {
        this.f15934a = str;
        this.f15935b = str2;
        this.f15936c = str3;
        this.f15937d = list;
        this.f15938e = str4;
    }

    /* renamed from: a */
    private String m8446a(String str, String str2) {
        String str3;
        String c = AbstractC3353ax.m8623c(str, str2);
        if (TextUtils.isEmpty(c)) {
            C3385g.m8417a("DataReportHandler", "No report address,TAG : %s,TYPE: %s ", str, str2);
            return "";
        }
        if ("oper".equals(str2)) {
            str3 = "{url}/common/hmshioperqrt";
        } else if ("maint".equals(str2)) {
            str3 = "{url}/common/hmshimaintqrt";
        } else if (!"diffprivacy".equals(str2)) {
            return "";
        } else {
            str3 = "{url}/common/common2";
        }
        return str3.replace("{url}", c);
    }

    /* renamed from: a */
    private byte[] m8447a(C3377br brVar) {
        String str;
        String str2;
        try {
            JSONObject a = brVar.mo8454a();
            if (a != null) {
                return C3329ac.m8717a(a.toString().getBytes("UTF-8"));
            }
            C3385g.m8413c("DataReportHandler", "uploadEvents is null");
            return new byte[0];
        } catch (UnsupportedEncodingException unused) {
            str = "DataReportHandler";
            str2 = "sendData(): getBytes - Unsupported coding format!!";
            C3385g.m8413c(str, str2);
            return new byte[0];
        } catch (JSONException unused2) {
            str = "DataReportHandler";
            str2 = "uploadEvents to json error";
            C3385g.m8413c(str, str2);
            return new byte[0];
        }
    }

    /* renamed from: b */
    private JSONArray m8445b() {
        JSONArray jSONArray = new JSONArray();
        for (C3376bq bqVar : this.f15937d) {
            try {
                jSONArray.put(bqVar.m8463d());
            } catch (JSONException unused) {
                C3385g.m8415b("DataReportHandler", "handleEvents: json error,Abandon this data");
            }
        }
        return jSONArray;
    }

    /* renamed from: c */
    private void m8444c() {
        if (C3407z.m8337a(AbstractC3328ab.m8724j(), "backup_event", 5242880)) {
            C3385g.m8415b("DataReportHandler", "backup file reach max limited size, discard new event ");
            return;
        }
        JSONArray b = m8445b();
        String a = AbstractC3330ad.m8712a(this.f15934a, this.f15935b, this.f15938e);
        C3385g.m8415b("DataReportHandler", "Update data cached into backup,spKey: " + a);
        C3397q.m8364a(AbstractC3328ab.m8724j(), "backup_event", a, b.toString());
    }

    /* renamed from: d */
    private C3377br m8443d() {
        return C3340am.m8674a(this.f15937d, this.f15934a, this.f15935b, this.f15938e, this.f15936c);
    }

    /* renamed from: a */
    public void m8448a() {
        C3404x xVar;
        AbstractRunnableC3403w wVar;
        String str;
        String str2;
        String a = m8446a(this.f15934a, this.f15935b);
        if (!TextUtils.isEmpty(a) || "preins".equals(this.f15935b)) {
            if (!"_hms_config_tag".equals(this.f15934a) && !"_openness_config_tag".equals(this.f15934a)) {
                m8444c();
            }
            C3377br d = m8443d();
            if (d != null) {
                byte[] a2 = m8447a(d);
                if (a2.length == 0) {
                    str = "DataReportHandler";
                    str2 = "request body is empty";
                } else {
                    wVar = new C3399s(a2, a, this.f15934a, this.f15935b, this.f15938e, this.f15937d);
                    xVar = C3404x.m8343b();
                }
            } else {
                wVar = new C3402v(this.f15937d, this.f15934a, this.f15938e, this.f15935b);
                xVar = C3404x.m8345a();
            }
            xVar.m8344a(wVar);
            return;
        }
        str = "DataReportHandler";
        str2 = "collectUrl is empty";
        C3385g.m8413c(str, str2);
    }
}
