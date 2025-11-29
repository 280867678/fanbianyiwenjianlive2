package com.flurry.sdk;

import android.support.annotation.NonNull;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class gl extends jm {

    /* renamed from: a  reason: collision with root package name */
    public final int f2142a;

    /* renamed from: b  reason: collision with root package name */
    public final String f2143b;

    /* renamed from: c  reason: collision with root package name */
    public final long f2144c;

    /* renamed from: d  reason: collision with root package name */
    public final String f2145d;

    /* renamed from: e  reason: collision with root package name */
    public final String f2146e;

    /* renamed from: f  reason: collision with root package name */
    public final String f2147f;

    /* renamed from: g  reason: collision with root package name */
    public final int f2148g;

    /* renamed from: h  reason: collision with root package name */
    public final int f2149h;

    /* renamed from: i  reason: collision with root package name */
    public final String f2150i;
    public final String j;
    public final Map<String, String> k;
    public final Map<String, String> l;
    public int m;
    public List<v> n;

    public gl(int i2, @NonNull String str, long j, String str2, String str3, String str4, int i3, int i4, Map<String, String> map, Map<String, String> map2, int i5, List<v> list, String str5, String str6) {
        this.f2142a = i2;
        this.f2143b = str;
        this.f2144c = j;
        String str7 = "";
        this.f2145d = str2 == null ? str7 : str2;
        this.f2146e = str3 == null ? str7 : str3;
        this.f2147f = str4 == null ? str7 : str4;
        this.f2148g = i3;
        this.f2149h = i4;
        this.k = map == null ? new HashMap<>() : map;
        this.l = map2 == null ? new HashMap<>() : map2;
        this.m = i5;
        this.n = list == null ? new ArrayList<>() : list;
        this.f2150i = str5 != null ? dz.b(str5) : str7;
        this.j = str6 != null ? str6 : str7;
    }

    @Override // com.flurry.sdk.jm, com.flurry.sdk.jp
    public final JSONObject a() throws JSONException {
        JSONObject a2 = super.a();
        a2.put("fl.error.id", this.f2142a);
        a2.put("fl.error.name", this.f2143b);
        a2.put("fl.error.timestamp", this.f2144c);
        a2.put("fl.error.message", this.f2145d);
        a2.put("fl.error.class", this.f2146e);
        a2.put("fl.error.type", this.f2148g);
        a2.put("fl.crash.report", this.f2147f);
        a2.put("fl.crash.platform", this.f2149h);
        a2.put("fl.error.user.crash.parameter", ea.a(this.l));
        a2.put("fl.error.sdk.crash.parameter", ea.a(this.k));
        a2.put("fl.breadcrumb.version", this.m);
        JSONArray jSONArray = new JSONArray();
        List<v> list = this.n;
        if (list != null) {
            for (v vVar : list) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("fl.breadcrumb.message", vVar.f2354a);
                jSONObject.put("fl.breadcrumb.timestamp", vVar.f2355b);
                jSONArray.put(jSONObject);
            }
        }
        a2.put("fl.breadcrumb", jSONArray);
        a2.put("fl.nativecrash.minidump", this.f2150i);
        a2.put("fl.nativecrash.logcat", this.j);
        return a2;
    }
}
