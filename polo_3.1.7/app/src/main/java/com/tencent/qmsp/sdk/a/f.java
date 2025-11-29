package com.tencent.qmsp.sdk.a;

import com.tencent.qmsp.sdk.b.e;
import com.tencent.qmsp.sdk.f.g;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class f {

    /* renamed from: a  reason: collision with root package name */
    public static String f6406a = "Qp.RPT";

    /* loaded from: classes2.dex */
    public static class a implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ int f6407b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ JSONObject f6408c;

        public a(int i2, JSONObject jSONObject) {
            this.f6407b = i2;
            this.f6408c = jSONObject;
        }

        @Override // java.lang.Runnable
        public void run() {
            f.b(this.f6407b, this.f6408c);
        }
    }

    /* loaded from: classes2.dex */
    public static class b implements e {
        @Override // com.tencent.qmsp.sdk.b.e
        public void a(int i2, JSONObject jSONObject) {
            if (i2 == 161) {
                g.a(f.f6406a, 1, String.format("ret: %d", 161));
            }
        }
    }

    public static void a(String str, int i2) {
        if (str != null && (str instanceof String)) {
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObject2 = new JSONObject();
            JSONObject a2 = d.a(3);
            if (a(a2)) {
                try {
                    jSONObject2.put(e.a(15), a2);
                    jSONObject2.put(e.a(16), new JSONObject().put("log", str));
                    jSONArray.put(jSONObject2);
                    jSONObject.put("arr", jSONArray);
                    g.a(f6406a, 1, jSONObject2.toString());
                    com.tencent.qmsp.sdk.app.b.e().a(new a(i2, jSONObject));
                } catch (JSONException e2) {
                    e2.printStackTrace();
                }
            }
        }
    }

    public static boolean a(JSONObject jSONObject) {
        try {
            jSONObject.put(e.a(12), c.b());
            jSONObject.put(e.a(13), c.e());
            jSONObject.put(e.a(14), c.a());
            return true;
        } catch (JSONException e2) {
            e2.printStackTrace();
            return false;
        }
    }

    public static void b(int i2, JSONObject jSONObject) {
        String appID;
        if (jSONObject != null) {
            String str = f6406a;
            g.a(str, 0, "Rpt: " + jSONObject);
            com.tencent.qmsp.sdk.b.g b2 = com.tencent.qmsp.sdk.b.g.b();
            appID = e.u.d.a.a.a.getAppID();
            b2.a(3, appID, i2, jSONObject, new b());
        }
    }
}
