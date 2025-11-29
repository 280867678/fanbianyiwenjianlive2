package com.amap.api.p213a.p214a;

import android.text.TextUtils;
import com.autonavi.amap.mapcore.Inner_3dMap_location;
import com.tencent.open.SocialConstants;
import org.json.JSONObject;

/* renamed from: com.amap.api.a.a.kn */
/* loaded from: classes.dex */
public final class MapLocationModel extends Inner_3dMap_location {

    /* renamed from: d */
    private int f10435d;

    /* renamed from: b */
    private String f10433b = null;

    /* renamed from: c */
    private String f10434c = "";

    /* renamed from: e */
    private String f10436e = "";

    /* renamed from: f */
    private String f10437f = "new";

    /* renamed from: g */
    private JSONObject f10438g = null;

    /* renamed from: h */
    private String f10439h = "";

    /* renamed from: a */
    boolean f10432a = true;

    /* renamed from: i */
    private String f10440i = "";

    /* renamed from: j */
    private long f10441j = 0;

    /* renamed from: k */
    private String f10442k = null;

    public MapLocationModel(String str) {
        super(str);
    }

    /* renamed from: a */
    public final String m14277a() {
        return this.f10433b;
    }

    /* renamed from: a */
    public final void m14276a(String str) {
        this.f10433b = str;
    }

    /* renamed from: b */
    public final String m14275b() {
        return this.f10434c;
    }

    /* renamed from: b */
    public final void m14274b(String str) {
        this.f10434c = str;
    }

    /* renamed from: c */
    public final int m14273c() {
        return this.f10435d;
    }

    /* renamed from: c */
    public final void m14272c(String str) {
        int i;
        if (!TextUtils.isEmpty(str)) {
            if (getProvider().equals("gps")) {
                this.f10435d = 0;
                return;
            } else if (str.equals("0")) {
                this.f10435d = 0;
                return;
            } else if (str.equals("1")) {
                i = 1;
                this.f10435d = i;
            }
        }
        i = -1;
        this.f10435d = i;
    }

    /* renamed from: d */
    public final String m14271d() {
        return this.f10436e;
    }

    /* renamed from: d */
    public final void m14270d(String str) {
        this.f10436e = str;
    }

    /* renamed from: e */
    public final JSONObject m14269e() {
        return this.f10438g;
    }

    /* renamed from: e */
    public final void m14268e(String str) {
        this.desc = str;
    }

    @Override // com.autonavi.amap.mapcore.Inner_3dMap_location
    public final void setFloor(String str) {
        if (!TextUtils.isEmpty(str)) {
            str = str.replace("F", "");
            try {
                Integer.parseInt(str);
            } catch (Throwable th) {
                str = null;
                C2184lb.m14130a(th, "MapLocationModel", "setFloor");
            }
        }
        this.floor = str;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.autonavi.amap.mapcore.Inner_3dMap_location
    public final JSONObject toJson(int i) {
        try {
            JSONObject json = super.toJson(i);
            switch (i) {
                case 1:
                    json.put("retype", this.f10436e);
                    json.put("cens", this.f10440i);
                    json.put("poiid", this.buildingId);
                    json.put("floor", this.floor);
                    json.put("coord", this.f10435d);
                    json.put("mcell", this.f10439h);
                    json.put(SocialConstants.PARAM_APP_DESC, this.desc);
                    json.put("address", getAddress());
                    if (this.f10438g != null && C2187le.m14100a(json, "offpct")) {
                        json.put("offpct", this.f10438g.getString("offpct"));
                        break;
                    }
                    break;
                case 2:
                case 3:
                    break;
                default:
                    return json;
            }
            json.put("type", this.f10437f);
            json.put("isReversegeo", this.f10432a);
            return json;
        } catch (Throwable th) {
            C2184lb.m14130a(th, "MapLocationModel", "toStr");
            return null;
        }
    }

    @Override // com.autonavi.amap.mapcore.Inner_3dMap_location
    public final String toStr(int i) {
        JSONObject jSONObject;
        try {
            jSONObject = super.toJson(i);
            jSONObject.put("nb", this.f10442k);
        } catch (Throwable th) {
            C2184lb.m14130a(th, "MapLocationModel", "toStr part2");
            jSONObject = null;
        }
        if (jSONObject == null) {
            return null;
        }
        return jSONObject.toString();
    }
}
