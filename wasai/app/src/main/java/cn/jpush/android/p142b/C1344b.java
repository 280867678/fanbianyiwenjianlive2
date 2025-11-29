package cn.jpush.android.p142b;

import android.content.Context;
import android.text.TextUtils;
import cn.jpush.android.helper.JCoreHelper;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.p144d.C1356d;
import java.io.Serializable;
import org.json.JSONObject;

/* renamed from: cn.jpush.android.b.b */
/* loaded from: classes.dex */
public class C1344b implements Serializable {
    private static final long serialVersionUID = 2310616383854860780L;

    /* renamed from: a */
    public String f6577a;

    /* renamed from: b */
    public long f6578b;

    /* renamed from: c */
    public String f6579c;

    /* renamed from: d */
    public boolean f6580d;

    /* renamed from: e */
    public long f6581e;

    /* renamed from: f */
    public double f6582f = 200.0d;

    /* renamed from: g */
    public double f6583g = 200.0d;

    /* renamed from: h */
    public String f6584h;

    /* renamed from: i */
    public int f6585i;

    /* renamed from: j */
    public String f6586j;

    /* renamed from: k */
    public String f6587k;

    /* renamed from: l */
    public int f6588l;

    /* renamed from: m */
    public int f6589m;

    /* renamed from: n */
    public int f6590n;

    /* renamed from: o */
    public long f6591o;

    /* renamed from: p */
    public String f6592p;

    /* renamed from: q */
    public int f6593q;

    /* renamed from: r */
    public String f6594r;

    /* renamed from: s */
    public int f6595s;

    /* renamed from: t */
    public C1356d f6596t;

    /* renamed from: a */
    public static C1344b m18524a(Context context, JSONObject jSONObject) {
        try {
            if (jSONObject != null) {
                C1344b bVar = new C1344b();
                Logger.m18398d("Geofence", "geofence message:" + jSONObject.toString());
                bVar.f6587k = jSONObject.optString("op");
                bVar.f6577a = jSONObject.optString("geofenceid");
                bVar.f6586j = jSONObject.optString("name");
                bVar.f6578b = jSONObject.optLong("radius");
                bVar.f6579c = jSONObject.optString("status");
                bVar.f6580d = jSONObject.optBoolean("repeat");
                bVar.f6588l = jSONObject.optInt("repeat_week_num");
                bVar.f6589m = jSONObject.optInt("repeat_day_num");
                bVar.f6590n = jSONObject.optInt("repeat_time");
                bVar.f6581e = jSONObject.optLong("expiration");
                bVar.f6585i = jSONObject.optInt("type", 1);
                bVar.f6582f = jSONObject.optDouble("lon", 200.0d);
                bVar.f6583g = jSONObject.optDouble("lat", 200.0d);
                bVar.f6591o = jSONObject.optLong("lastTime");
                bVar.f6592p = jSONObject.optString("lastTimeWeek");
                bVar.f6593q = jSONObject.optInt("weekNum");
                bVar.f6594r = jSONObject.optString("lastTimeDay");
                bVar.f6595s = jSONObject.optInt("dayNum");
                bVar.f6584h = jSONObject.optString("lastGeoStatus");
                String optString = jSONObject.optString("entity");
                if (!TextUtils.isEmpty(optString)) {
                    bVar.f6596t = C1356d.m18421b(optString, context.getPackageName(), JCoreHelper.getAppKey(context), 0L);
                }
                return bVar;
            }
            Logger.m18388w("Geofence", "geofence json is null");
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static C1344b m18522a(JSONObject jSONObject) {
        try {
            if (jSONObject != null) {
                C1344b bVar = new C1344b();
                Logger.m18398d("Geofence", "geofence message:" + jSONObject.toString());
                bVar.f6587k = jSONObject.optString("op");
                bVar.f6577a = jSONObject.optString("geofenceid");
                bVar.f6586j = jSONObject.optString("name");
                bVar.f6578b = jSONObject.optLong("radius");
                bVar.f6579c = jSONObject.optString("status");
                bVar.f6580d = jSONObject.optBoolean("repeat");
                bVar.f6588l = jSONObject.optInt("repeat_week_num");
                bVar.f6589m = jSONObject.optInt("repeat_day_num");
                bVar.f6590n = jSONObject.optInt("repeat_time");
                bVar.f6581e = jSONObject.optLong("expiration");
                bVar.f6585i = jSONObject.optInt("type", 1);
                JSONObject optJSONObject = jSONObject.optJSONObject("center");
                if (optJSONObject != null) {
                    bVar.f6582f = optJSONObject.optDouble("lon", 200.0d);
                    bVar.f6583g = optJSONObject.optDouble("lat", 200.0d);
                }
                return bVar;
            }
            Logger.m18388w("Geofence", "geofence json is null");
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: a */
    public JSONObject m18525a() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("op", this.f6587k);
            jSONObject.put("geofenceid", this.f6577a);
            jSONObject.put("name", this.f6586j);
            jSONObject.put("radius", this.f6578b);
            jSONObject.put("status", this.f6579c);
            jSONObject.put("repeat", this.f6580d);
            jSONObject.put("repeat_week_num", this.f6588l);
            jSONObject.put("repeat_day_num", this.f6589m);
            jSONObject.put("repeat_time", this.f6590n);
            jSONObject.put("expiration", this.f6581e);
            jSONObject.put("type", this.f6585i);
            jSONObject.put("lon", this.f6582f);
            jSONObject.put("lat", this.f6583g);
            jSONObject.put("lastTime", this.f6591o);
            jSONObject.put("lastTimeWeek", this.f6592p);
            jSONObject.put("weekNum", this.f6593q);
            jSONObject.put("lastTimeDay", this.f6594r);
            jSONObject.put("dayNum", this.f6595s);
            jSONObject.put("lastGeoStatus", this.f6584h);
            if (this.f6596t != null) {
                jSONObject.put("entity", this.f6596t.f6716h);
            }
            return jSONObject;
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public void m18523a(C1344b bVar) {
        this.f6584h = bVar.f6584h;
        this.f6591o = bVar.f6591o;
        this.f6592p = bVar.f6592p;
        this.f6594r = bVar.f6594r;
        this.f6593q = bVar.f6593q;
        this.f6595s = bVar.f6595s;
    }

    /* renamed from: b */
    public void m18521b(JSONObject jSONObject) {
        try {
            if (jSONObject.has("name")) {
                this.f6586j = jSONObject.optString("name");
            }
            long optLong = jSONObject.optLong("radius", -1L);
            if (optLong > 0) {
                this.f6578b = optLong;
            }
            if (jSONObject.has("status")) {
                this.f6579c = jSONObject.optString("status");
            }
            if (jSONObject.has("repeat")) {
                this.f6580d = jSONObject.optBoolean("repeat");
                if (this.f6580d) {
                    if (jSONObject.has("repeat_week_num")) {
                        this.f6588l = jSONObject.optInt("repeat_week_num");
                    }
                    if (jSONObject.has("repeat_day_num")) {
                        this.f6589m = jSONObject.optInt("repeat_day_num");
                    }
                    if (jSONObject.has("repeat_time")) {
                        this.f6590n = jSONObject.optInt("repeat_time");
                    }
                }
            }
            if (jSONObject.has("expiration")) {
                this.f6581e = jSONObject.optLong("expiration");
            }
            JSONObject optJSONObject = jSONObject.optJSONObject("center");
            if (optJSONObject != null) {
                double optDouble = optJSONObject.optDouble("lon", 200.0d);
                double optDouble2 = optJSONObject.optDouble("lat", 200.0d);
                if (optDouble < -180.0d || optDouble > 180.0d || optDouble2 < -90.0d || optDouble2 > 90.0d) {
                    Logger.m18388w("Geofence", "update center failed because value invalid, [" + optDouble2 + "," + optDouble + "]");
                    return;
                }
                this.f6582f = optDouble;
                this.f6583g = optDouble2;
            }
        } catch (Throwable unused) {
        }
    }
}
