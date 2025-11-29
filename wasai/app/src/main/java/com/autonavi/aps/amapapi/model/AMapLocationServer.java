package com.autonavi.aps.amapapi.model;

import android.text.TextUtils;
import com.amap.api.location.AMapLocation;
import com.amap.api.location.AMapLocationClientOption;
import com.p232b.C2607cm;
import com.p232b.C2613cu;
import com.tencent.open.SocialConstants;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class AMapLocationServer extends AMapLocation {

    /* renamed from: i */
    private int f12361i;

    /* renamed from: d */
    protected String f12356d = "";

    /* renamed from: g */
    private String f12359g = null;

    /* renamed from: h */
    private String f12360h = "";

    /* renamed from: j */
    private String f12362j = "";

    /* renamed from: k */
    private String f12363k = "new";

    /* renamed from: l */
    private JSONObject f12364l = null;

    /* renamed from: m */
    private String f12365m = "";

    /* renamed from: e */
    boolean f12357e = true;

    /* renamed from: f */
    String f12358f = String.valueOf(AMapLocationClientOption.GeoLanguage.DEFAULT);

    /* renamed from: n */
    private String f12366n = "";

    /* renamed from: o */
    private long f12367o = 0;

    /* renamed from: p */
    private String f12368p = null;

    public AMapLocationServer(String str) {
        super(str);
    }

    /* renamed from: a */
    public final String m12652a() {
        return this.f12359g;
    }

    /* renamed from: a */
    public final void m12651a(long j) {
        this.f12367o = j;
    }

    /* renamed from: a */
    public final void m12650a(String str) {
        this.f12359g = str;
    }

    /* renamed from: a */
    public final void m12649a(JSONObject jSONObject) {
        this.f12364l = jSONObject;
    }

    /* renamed from: a */
    public final void m12648a(boolean z) {
        this.f12357e = z;
    }

    /* renamed from: b */
    public final String m12647b() {
        return this.f12360h;
    }

    /* renamed from: b */
    public final void m12646b(String str) {
        this.f12360h = str;
    }

    /* renamed from: b */
    public final void m12645b(JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                C2607cm.m12098a(this, jSONObject);
                this.f12363k = jSONObject.optString("type", this.f12363k);
                this.f12362j = jSONObject.optString("retype", this.f12362j);
                String optString = jSONObject.optString("cens", this.f12366n);
                if (!TextUtils.isEmpty(optString)) {
                    String[] split = optString.split("\\*");
                    int length = split.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            break;
                        }
                        String str = split[i];
                        if (!TextUtils.isEmpty(str)) {
                            String[] split2 = str.split(",");
                            setLongitude(C2613cu.m11963f(split2[0]));
                            setLatitude(C2613cu.m11963f(split2[1]));
                            setAccuracy(C2613cu.m11957h(split2[2]));
                            break;
                        }
                        i++;
                    }
                    this.f12366n = optString;
                }
                this.f12356d = jSONObject.optString(SocialConstants.PARAM_APP_DESC, this.f12356d);
                m12643c(jSONObject.optString("coord", String.valueOf(this.f12361i)));
                this.f12365m = jSONObject.optString("mcell", this.f12365m);
                this.f12357e = jSONObject.optBoolean("isReversegeo", this.f12357e);
                this.f12358f = jSONObject.optString("geoLanguage", this.f12358f);
                if (C2613cu.m11992a(jSONObject, "poiid")) {
                    setBuildingId(jSONObject.optString("poiid"));
                }
                if (C2613cu.m11992a(jSONObject, "pid")) {
                    setBuildingId(jSONObject.optString("pid"));
                }
                if (C2613cu.m11992a(jSONObject, "floor")) {
                    setFloor(jSONObject.optString("floor"));
                }
                if (C2613cu.m11992a(jSONObject, "flr")) {
                    setFloor(jSONObject.optString("flr"));
                }
            } catch (Throwable th) {
                C2607cm.m12093a(th, "AmapLoc", "AmapLoc");
            }
        }
    }

    /* renamed from: c */
    public final int m12644c() {
        return this.f12361i;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0027  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m12643c(java.lang.String r2) {
        /*
            r1 = this;
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 != 0) goto L_0x001a
            java.lang.String r0 = "0"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L_0x0010
            r2 = 0
            goto L_0x001b
        L_0x0010:
            java.lang.String r0 = "1"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x001a
            r2 = 1
            goto L_0x001b
        L_0x001a:
            r2 = -1
        L_0x001b:
            r1.f12361i = r2
            int r2 = r1.f12361i
            if (r2 != 0) goto L_0x0027
            java.lang.String r2 = "WGS84"
        L_0x0023:
            super.setCoordType(r2)
            return
        L_0x0027:
            java.lang.String r2 = "GCJ02"
            goto L_0x0023
        */
        throw new UnsupportedOperationException("Method not decompiled: com.autonavi.aps.amapapi.model.AMapLocationServer.m12643c(java.lang.String):void");
    }

    /* renamed from: d */
    public final String m12642d() {
        return this.f12362j;
    }

    /* renamed from: d */
    public final void m12641d(String str) {
        this.f12362j = str;
    }

    /* renamed from: e */
    public final String m12640e() {
        return this.f12363k;
    }

    /* renamed from: e */
    public final void m12639e(String str) {
        this.f12363k = str;
    }

    /* renamed from: f */
    public final JSONObject m12638f() {
        return this.f12364l;
    }

    /* renamed from: f */
    public final void m12637f(String str) {
        this.f12358f = str;
    }

    /* renamed from: g */
    public final String m12636g() {
        return this.f12365m;
    }

    /* renamed from: g */
    public final void m12635g(String str) {
        this.f12356d = str;
    }

    /* renamed from: h */
    public final AMapLocationServer m12634h() {
        String str = this.f12365m;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] split = str.split(",");
        if (split.length != 3) {
            return null;
        }
        AMapLocationServer aMapLocationServer = new AMapLocationServer("");
        aMapLocationServer.setProvider(getProvider());
        aMapLocationServer.setLongitude(C2613cu.m11963f(split[0]));
        aMapLocationServer.setLatitude(C2613cu.m11963f(split[1]));
        aMapLocationServer.setAccuracy(C2613cu.m11960g(split[2]));
        aMapLocationServer.setCityCode(getCityCode());
        aMapLocationServer.setAdCode(getAdCode());
        aMapLocationServer.setCountry(getCountry());
        aMapLocationServer.setProvince(getProvince());
        aMapLocationServer.setCity(getCity());
        aMapLocationServer.setTime(getTime());
        aMapLocationServer.f12363k = this.f12363k;
        aMapLocationServer.m12643c(String.valueOf(this.f12361i));
        if (!C2613cu.m11995a(aMapLocationServer)) {
            return null;
        }
        return aMapLocationServer;
    }

    /* renamed from: h */
    public final void m12633h(String str) {
        this.f12368p = str;
    }

    /* renamed from: i */
    public final boolean m12632i() {
        return this.f12357e;
    }

    /* renamed from: j */
    public final String m12631j() {
        return this.f12358f;
    }

    /* renamed from: k */
    public final long m12630k() {
        return this.f12367o;
    }

    /* renamed from: l */
    public final String m12629l() {
        return this.f12368p;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.amap.api.location.AMapLocation
    public JSONObject toJson(int i) {
        try {
            JSONObject json = super.toJson(i);
            switch (i) {
                case 1:
                    json.put("retype", this.f12362j);
                    json.put("cens", this.f12366n);
                    json.put("coord", this.f12361i);
                    json.put("mcell", this.f12365m);
                    json.put(SocialConstants.PARAM_APP_DESC, this.f12356d);
                    json.put("address", getAddress());
                    if (this.f12364l != null && C2613cu.m11992a(json, "offpct")) {
                        json.put("offpct", this.f12364l.getString("offpct"));
                        break;
                    }
                    break;
                case 2:
                case 3:
                    break;
                default:
                    return json;
            }
            json.put("type", this.f12363k);
            json.put("isReversegeo", this.f12357e);
            json.put("geoLanguage", this.f12358f);
            return json;
        } catch (Throwable th) {
            C2607cm.m12093a(th, "AmapLoc", "toStr");
            return null;
        }
    }

    @Override // com.amap.api.location.AMapLocation
    public String toStr() {
        return toStr(1);
    }

    @Override // com.amap.api.location.AMapLocation
    public String toStr(int i) {
        JSONObject jSONObject;
        try {
            jSONObject = toJson(i);
            jSONObject.put("nb", this.f12368p);
        } catch (Throwable th) {
            C2607cm.m12093a(th, "AMapLocation", "toStr part2");
            jSONObject = null;
        }
        if (jSONObject == null) {
            return null;
        }
        return jSONObject.toString();
    }
}
