package com.fm.openinstall.b;

import android.text.TextUtils;
import java.io.Serializable;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class b implements Serializable {
    private Boolean a = null;
    private Boolean b = null;
    private Boolean c = null;
    private Long d = null;
    private String e = "";

    public static b a(String str) {
        b bVar = new b();
        if (TextUtils.isEmpty(str)) {
            return bVar;
        }
        JSONObject jSONObject = new JSONObject(str);
        if (jSONObject.has("wakeupStatsEnabled")) {
            bVar.a(Boolean.valueOf(jSONObject.optBoolean("wakeupStatsEnabled", true)));
        }
        if (jSONObject.has("aliveStatsEnabled")) {
            bVar.c(Boolean.valueOf(jSONObject.optBoolean("aliveStatsEnabled", true)));
        }
        if (jSONObject.has("registerStatsEnabled")) {
            bVar.b(Boolean.valueOf(jSONObject.optBoolean("registerStatsEnabled", true)));
        }
        if (jSONObject.has("eventStatsEnabled")) {
            bVar.c(Boolean.valueOf(jSONObject.optBoolean("eventStatsEnabled", true)));
        }
        if (jSONObject.has("reportPeriod")) {
            bVar.a(Long.valueOf(jSONObject.optLong("reportPeriod")));
        }
        if (jSONObject.has("installId")) {
            bVar.b(jSONObject.optString("installId"));
        }
        return bVar;
    }

    private boolean d(Boolean bool) {
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public Boolean a() {
        return this.a;
    }

    public void a(Boolean bool) {
        this.a = bool;
    }

    public void a(Long l) {
        this.d = l;
    }

    public void b(Boolean bool) {
        this.b = bool;
    }

    public void b(String str) {
        this.e = str;
    }

    public boolean b() {
        return d(this.a);
    }

    public Boolean c() {
        return this.b;
    }

    public void c(Boolean bool) {
        this.c = bool;
    }

    public Boolean d() {
        return this.c;
    }

    public boolean e() {
        return d(this.c);
    }

    public boolean f() {
        return d(this.b);
    }

    public Long g() {
        return this.d;
    }

    public String h() {
        return this.e;
    }

    public String i() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("wakeupStatsEnabled", this.a);
            jSONObject.put("registerStatsEnabled", this.b);
            jSONObject.put("eventStatsEnabled", this.c);
            jSONObject.put("reportPeriod", this.d);
            jSONObject.put("installId", this.e);
        } catch (JSONException unused) {
        }
        return jSONObject.toString();
    }
}
