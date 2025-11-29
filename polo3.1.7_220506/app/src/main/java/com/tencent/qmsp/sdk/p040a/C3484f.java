package com.tencent.qmsp.sdk.p040a;

import com.tencent.qmsp.sdk.app.C3488b;
import com.tencent.qmsp.sdk.p041b.AbstractC3497e;
import com.tencent.qmsp.sdk.p041b.C3499g;
import com.tencent.qmsp.sdk.p045f.C3569g;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p067e.p452u.p467d.p468a.p469a.AbstractC6080a;

/* renamed from: com.tencent.qmsp.sdk.a.f */
/* loaded from: classes2.dex */
public class C3484f {

    /* renamed from: a */
    public static String f10382a = "Qp.RPT";

    /* renamed from: com.tencent.qmsp.sdk.a.f$a */
    /* loaded from: classes2.dex */
    public static class RunnableC3485a implements Runnable {

        /* renamed from: b */
        public final /* synthetic */ int f10383b;

        /* renamed from: c */
        public final /* synthetic */ JSONObject f10384c;

        public RunnableC3485a(int i, JSONObject jSONObject) {
            this.f10383b = i;
            this.f10384c = jSONObject;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3484f.m12374b(this.f10383b, this.f10384c);
        }
    }

    /* renamed from: com.tencent.qmsp.sdk.a.f$b */
    /* loaded from: classes2.dex */
    public static class C3486b implements AbstractC3497e {
        @Override // com.tencent.qmsp.sdk.p041b.AbstractC3497e
        /* renamed from: a */
        public void mo12146a(int i, JSONObject jSONObject) {
            if (i == 161) {
                C3569g.m12123a(C3484f.f10382a, 1, String.format("ret: %d", 161));
            }
        }
    }

    /* renamed from: a */
    public static void m12376a(String str, int i) {
        if (str != null && (str instanceof String)) {
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObject2 = new JSONObject();
            JSONObject a = C3482d.m12380a(3);
            if (m12375a(a)) {
                try {
                    jSONObject2.put(C3483e.m12379a(15), a);
                    jSONObject2.put(C3483e.m12379a(16), new JSONObject().put("log", str));
                    jSONArray.put(jSONObject2);
                    jSONObject.put("arr", jSONArray);
                    C3569g.m12123a(f10382a, 1, jSONObject2.toString());
                    C3488b.m12362e().m12367a(new RunnableC3485a(i, jSONObject));
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    /* renamed from: a */
    public static boolean m12375a(JSONObject jSONObject) {
        try {
            jSONObject.put(C3483e.m12379a(12), C3481c.m12386b());
            jSONObject.put(C3483e.m12379a(13), C3481c.m12383e());
            jSONObject.put(C3483e.m12379a(14), C3481c.m12389a());
            return true;
        } catch (JSONException e) {
            e.printStackTrace();
            return false;
        }
    }

    /* renamed from: b */
    public static void m12374b(int i, JSONObject jSONObject) {
        String appID;
        if (jSONObject != null) {
            String str = f10382a;
            C3569g.m12123a(str, 0, "Rpt: " + jSONObject);
            C3499g b = C3499g.m12340b();
            appID = AbstractC6080a.getAppID();
            b.m12346a(3, appID, i, jSONObject, new C3486b());
        }
    }
}
