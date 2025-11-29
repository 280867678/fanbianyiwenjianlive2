package cn.jiguang.p101bg;

import android.text.TextUtils;
import cn.jpush.android.api.JThirdPlatFormInterface;
import java.util.LinkedList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: cn.jiguang.bg.m */
/* loaded from: classes.dex */
public class C1072m {

    /* renamed from: a */
    public String f5702a;

    /* renamed from: b */
    public int f5703b;

    /* renamed from: c */
    public C1065g f5704c;

    /* renamed from: d */
    public long f5705d;

    /* renamed from: e */
    public long f5706e;

    /* renamed from: f */
    public long f5707f;

    /* renamed from: g */
    public int f5708g;

    /* renamed from: h */
    public double f5709h;

    /* renamed from: i */
    public double f5710i;

    /* renamed from: j */
    public long f5711j;

    /* renamed from: k */
    public int f5712k;

    /* renamed from: a */
    public static C1072m m20149a(JSONObject jSONObject) {
        if (!(jSONObject == null || jSONObject.length() == 0)) {
            try {
                C1072m mVar = new C1072m();
                mVar.f5702a = jSONObject.optString("appkey");
                mVar.f5703b = jSONObject.getInt("type");
                mVar.f5704c = C1065g.m20194a(jSONObject.getString("addr"));
                mVar.f5706e = jSONObject.getLong("rtime");
                mVar.f5707f = jSONObject.getLong("interval");
                mVar.f5708g = jSONObject.getInt("net");
                mVar.f5712k = jSONObject.getInt(JThirdPlatFormInterface.KEY_CODE);
                mVar.f5705d = jSONObject.optLong("uid");
                mVar.f5709h = jSONObject.optDouble("lat");
                mVar.f5710i = jSONObject.optDouble("lng");
                mVar.f5711j = jSONObject.optLong("ltime");
                return mVar;
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    /* renamed from: a */
    public static LinkedList<C1072m> m20150a(String str) {
        LinkedList<C1072m> linkedList = new LinkedList<>();
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONArray jSONArray = new JSONArray(str);
                for (int i = 0; i < jSONArray.length(); i++) {
                    linkedList.add(m20149a(jSONArray.getJSONObject(i)));
                }
            } catch (JSONException unused) {
            }
        }
        return linkedList;
    }

    /* renamed from: a */
    private static boolean m20151a(double d, double d2) {
        return d > -90.0d && d < 90.0d && d2 > -180.0d && d2 < 180.0d;
    }

    /* renamed from: a */
    public JSONObject m20152a() {
        JSONObject jSONObject = new JSONObject();
        try {
            if (!TextUtils.isEmpty(this.f5702a)) {
                jSONObject.put("appkey", this.f5702a);
            }
            jSONObject.put("type", this.f5703b);
            jSONObject.put("addr", this.f5704c.toString());
            jSONObject.put("rtime", this.f5706e);
            jSONObject.put("interval", this.f5707f);
            jSONObject.put("net", this.f5708g);
            jSONObject.put(JThirdPlatFormInterface.KEY_CODE, this.f5712k);
            if (this.f5705d != 0) {
                jSONObject.put("uid", this.f5705d);
            }
            if (m20151a(this.f5709h, this.f5710i)) {
                jSONObject.put("lat", this.f5709h);
                jSONObject.put("lng", this.f5710i);
                jSONObject.put("ltime", this.f5711j);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject;
    }
}
