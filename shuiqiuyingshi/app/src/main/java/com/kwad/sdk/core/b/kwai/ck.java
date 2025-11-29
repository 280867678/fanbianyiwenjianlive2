package com.kwad.sdk.core.b.kwai;

import com.kwad.sdk.core.webview.a.a;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class ck implements com.kwad.sdk.core.d<a.C0320a> {
    /* renamed from: a  reason: avoid collision after fix types in other method */
    private static void a2(a.C0320a c0320a, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c0320a.f3517a = jSONObject.optString("SDKVersion");
        if (jSONObject.opt("SDKVersion") == JSONObject.NULL) {
            c0320a.f3517a = "";
        }
        c0320a.f3518b = jSONObject.optInt("SDKVersionCode");
        c0320a.c = jSONObject.optString("tkVersion");
        if (jSONObject.opt("tkVersion") == JSONObject.NULL) {
            c0320a.c = "";
        }
        c0320a.d = jSONObject.optString("sdkApiVersion");
        if (jSONObject.opt("sdkApiVersion") == JSONObject.NULL) {
            c0320a.d = "";
        }
        c0320a.e = jSONObject.optInt("sdkApiVersionCode");
        c0320a.f = jSONObject.optInt("sdkType");
        c0320a.g = jSONObject.optString("appVersion");
        if (jSONObject.opt("appVersion") == JSONObject.NULL) {
            c0320a.g = "";
        }
        c0320a.h = jSONObject.optString("appName");
        if (jSONObject.opt("appName") == JSONObject.NULL) {
            c0320a.h = "";
        }
        c0320a.i = jSONObject.optString("appId");
        if (jSONObject.opt("appId") == JSONObject.NULL) {
            c0320a.i = "";
        }
        c0320a.j = jSONObject.optString("globalId");
        if (jSONObject.opt("globalId") == JSONObject.NULL) {
            c0320a.j = "";
        }
        c0320a.k = jSONObject.optString("eGid");
        if (jSONObject.opt("eGid") == JSONObject.NULL) {
            c0320a.k = "";
        }
        c0320a.l = jSONObject.optString("deviceSig");
        if (jSONObject.opt("deviceSig") == JSONObject.NULL) {
            c0320a.l = "";
        }
        c0320a.m = jSONObject.optString("networkType");
        if (jSONObject.opt("networkType") == JSONObject.NULL) {
            c0320a.m = "";
        }
        c0320a.n = jSONObject.optString("manufacturer");
        if (jSONObject.opt("manufacturer") == JSONObject.NULL) {
            c0320a.n = "";
        }
        c0320a.o = jSONObject.optString("model");
        if (jSONObject.opt("model") == JSONObject.NULL) {
            c0320a.o = "";
        }
        c0320a.p = jSONObject.optString("deviceBrand");
        if (jSONObject.opt("deviceBrand") == JSONObject.NULL) {
            c0320a.p = "";
        }
        c0320a.q = jSONObject.optInt("osType");
        c0320a.r = jSONObject.optString("systemVersion");
        if (jSONObject.opt("systemVersion") == JSONObject.NULL) {
            c0320a.r = "";
        }
        c0320a.s = jSONObject.optInt("osApi");
        c0320a.t = jSONObject.optString("language");
        if (jSONObject.opt("language") == JSONObject.NULL) {
            c0320a.t = "";
        }
        c0320a.u = jSONObject.optString("locale");
        if (jSONObject.opt("locale") == JSONObject.NULL) {
            c0320a.u = "";
        }
        c0320a.v = jSONObject.optString("uuid");
        if (jSONObject.opt("uuid") == JSONObject.NULL) {
            c0320a.v = "";
        }
        c0320a.w = jSONObject.optInt("screenWidth");
        c0320a.x = jSONObject.optInt("screenHeight");
        c0320a.y = jSONObject.optString("imei");
        if (jSONObject.opt("imei") == JSONObject.NULL) {
            c0320a.y = "";
        }
        c0320a.z = jSONObject.optString("oaid");
        if (jSONObject.opt("oaid") == JSONObject.NULL) {
            c0320a.z = "";
        }
        c0320a.A = jSONObject.optString("androidId");
        if (jSONObject.opt("androidId") == JSONObject.NULL) {
            c0320a.A = "";
        }
        c0320a.B = jSONObject.optString("mac");
        if (jSONObject.opt("mac") == JSONObject.NULL) {
            c0320a.B = "";
        }
        c0320a.C = jSONObject.optInt("statusBarHeight");
        c0320a.D = jSONObject.optInt("titleBarHeight");
    }

    /* renamed from: b  reason: avoid collision after fix types in other method */
    private static JSONObject b2(a.C0320a c0320a, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        com.kwad.sdk.utils.r.a(jSONObject, "SDKVersion", c0320a.f3517a);
        com.kwad.sdk.utils.r.a(jSONObject, "SDKVersionCode", c0320a.f3518b);
        com.kwad.sdk.utils.r.a(jSONObject, "tkVersion", c0320a.c);
        com.kwad.sdk.utils.r.a(jSONObject, "sdkApiVersion", c0320a.d);
        com.kwad.sdk.utils.r.a(jSONObject, "sdkApiVersionCode", c0320a.e);
        com.kwad.sdk.utils.r.a(jSONObject, "sdkType", c0320a.f);
        com.kwad.sdk.utils.r.a(jSONObject, "appVersion", c0320a.g);
        com.kwad.sdk.utils.r.a(jSONObject, "appName", c0320a.h);
        com.kwad.sdk.utils.r.a(jSONObject, "appId", c0320a.i);
        com.kwad.sdk.utils.r.a(jSONObject, "globalId", c0320a.j);
        com.kwad.sdk.utils.r.a(jSONObject, "eGid", c0320a.k);
        com.kwad.sdk.utils.r.a(jSONObject, "deviceSig", c0320a.l);
        com.kwad.sdk.utils.r.a(jSONObject, "networkType", c0320a.m);
        com.kwad.sdk.utils.r.a(jSONObject, "manufacturer", c0320a.n);
        com.kwad.sdk.utils.r.a(jSONObject, "model", c0320a.o);
        com.kwad.sdk.utils.r.a(jSONObject, "deviceBrand", c0320a.p);
        com.kwad.sdk.utils.r.a(jSONObject, "osType", c0320a.q);
        com.kwad.sdk.utils.r.a(jSONObject, "systemVersion", c0320a.r);
        com.kwad.sdk.utils.r.a(jSONObject, "osApi", c0320a.s);
        com.kwad.sdk.utils.r.a(jSONObject, "language", c0320a.t);
        com.kwad.sdk.utils.r.a(jSONObject, "locale", c0320a.u);
        com.kwad.sdk.utils.r.a(jSONObject, "uuid", c0320a.v);
        com.kwad.sdk.utils.r.a(jSONObject, "screenWidth", c0320a.w);
        com.kwad.sdk.utils.r.a(jSONObject, "screenHeight", c0320a.x);
        com.kwad.sdk.utils.r.a(jSONObject, "imei", c0320a.y);
        com.kwad.sdk.utils.r.a(jSONObject, "oaid", c0320a.z);
        com.kwad.sdk.utils.r.a(jSONObject, "androidId", c0320a.A);
        com.kwad.sdk.utils.r.a(jSONObject, "mac", c0320a.B);
        com.kwad.sdk.utils.r.a(jSONObject, "statusBarHeight", c0320a.C);
        com.kwad.sdk.utils.r.a(jSONObject, "titleBarHeight", c0320a.D);
        return jSONObject;
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(a.C0320a c0320a, JSONObject jSONObject) {
        a2(c0320a, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(a.C0320a c0320a, JSONObject jSONObject) {
        return b2(c0320a, jSONObject);
    }
}
