package cn.jpush.android.p163v;

import cn.jpush.android.helper.Logger;
import org.json.JSONObject;

/* renamed from: cn.jpush.android.v.d */
/* loaded from: classes.dex */
public class C1509d {

    /* renamed from: a */
    public String f7262a;

    /* renamed from: b */
    public String f7263b;

    /* renamed from: c */
    public long f7264c;

    /* renamed from: a */
    public static C1509d m17687a(String str, String str2, long j) {
        C1509d dVar = new C1509d();
        dVar.f7262a = str;
        dVar.f7263b = str2;
        dVar.f7264c = j;
        return dVar;
    }

    /* renamed from: a */
    public static C1509d m17686a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            C1509d dVar = new C1509d();
            dVar.f7262a = jSONObject.getString("tpl_id");
            dVar.f7263b = jSONObject.getString("tpl_file_name");
            dVar.f7264c = jSONObject.getLong("tpl_recent_use_time");
            return dVar;
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public JSONObject m17688a() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("tpl_id", this.f7262a);
            jSONObject.put("tpl_file_name", this.f7263b);
            jSONObject.put("tpl_recent_use_time", this.f7264c);
            return jSONObject;
        } catch (Throwable th) {
            Logger.m18388w("InAppTemplate", "in-app template to json failed. " + th.getMessage());
            return null;
        }
    }
}
