package cn.jiguang.p101bg;

import android.text.TextUtils;
import cn.jiguang.p097bc.C1037c;
import java.util.LinkedHashSet;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: cn.jiguang.bg.l */
/* loaded from: classes.dex */
public class C1071l {

    /* renamed from: a */
    LinkedHashSet<C1065g> f5694a;

    /* renamed from: b */
    LinkedHashSet<C1065g> f5695b;

    /* renamed from: c */
    LinkedHashSet<C1065g> f5696c;

    /* renamed from: d */
    LinkedHashSet<C1065g> f5697d;

    /* renamed from: e */
    LinkedHashSet<C1065g> f5698e;

    /* renamed from: f */
    JSONObject f5699f;

    /* renamed from: g */
    transient C1065g f5700g;

    /* renamed from: h */
    boolean f5701h;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C1071l(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                JSONObject jSONObject = new JSONObject(str);
                this.f5694a = m20153a(jSONObject, "ips");
                this.f5695b = m20153a(jSONObject, "ssl_ips");
                this.f5696c = m20153a(jSONObject, "http_report");
                this.f5697d = m20153a(jSONObject, "https_report");
                this.f5698e = m20153a(jSONObject, "sis_ips");
                this.f5701h = jSONObject.optBoolean("data_report");
                this.f5699f = jSONObject.optJSONObject("tcp_report");
                C1037c.m20344c("sis", "get sis=" + jSONObject.toString(2));
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    private LinkedHashSet<C1065g> m20153a(JSONObject jSONObject, String str) {
        LinkedHashSet<C1065g> linkedHashSet = new LinkedHashSet<>();
        try {
            JSONArray optJSONArray = jSONObject.optJSONArray(str);
            if (optJSONArray != null) {
                for (int i = 0; i < optJSONArray.length(); i++) {
                    C1065g a = C1065g.m20194a(optJSONArray.optString(i, null));
                    if (a != null && a.m20195a()) {
                        linkedHashSet.add(a);
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return linkedHashSet;
    }

    /* renamed from: a */
    public boolean m20154a() {
        LinkedHashSet<C1065g> linkedHashSet;
        LinkedHashSet<C1065g> linkedHashSet2 = this.f5694a;
        return (linkedHashSet2 == null || linkedHashSet2.isEmpty()) && ((linkedHashSet = this.f5695b) == null || linkedHashSet.isEmpty());
    }
}
