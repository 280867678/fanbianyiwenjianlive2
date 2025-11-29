package com.flurry.sdk;

import android.support.annotation.NonNull;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.flurry.sdk.gl */
/* loaded from: classes.dex */
public final class C1303gl extends AbstractC1393jm {

    /* renamed from: a */
    public final int f2956a;

    /* renamed from: b */
    public final String f2957b;

    /* renamed from: c */
    public final long f2958c;

    /* renamed from: d */
    public final String f2959d;

    /* renamed from: e */
    public final String f2960e;

    /* renamed from: f */
    public final String f2961f;

    /* renamed from: g */
    public final int f2962g;

    /* renamed from: h */
    public final int f2963h;

    /* renamed from: i */
    public final String f2964i;

    /* renamed from: j */
    public final String f2965j;

    /* renamed from: k */
    public final Map<String, String> f2966k;

    /* renamed from: l */
    public final Map<String, String> f2967l;

    /* renamed from: m */
    public int f2968m;

    /* renamed from: n */
    public List<C1427v> f2969n;

    public C1303gl(int i, @NonNull String str, long j, String str2, String str3, String str4, int i2, int i3, Map<String, String> map, Map<String, String> map2, int i4, List<C1427v> list, String str5, String str6) {
        this.f2956a = i;
        this.f2957b = str;
        this.f2958c = j;
        String str7 = "";
        this.f2959d = str2 == null ? str7 : str2;
        this.f2960e = str3 == null ? str7 : str3;
        this.f2961f = str4 == null ? str7 : str4;
        this.f2962g = i2;
        this.f2963h = i3;
        this.f2966k = map == null ? new HashMap<>() : map;
        this.f2967l = map2 == null ? new HashMap<>() : map2;
        this.f2968m = i4;
        this.f2969n = list == null ? new ArrayList<>() : list;
        this.f2964i = str5 != null ? C1200dz.m19505b(str5) : str7;
        this.f2965j = str6 != null ? str6 : str7;
    }

    @Override // com.flurry.sdk.AbstractC1393jm, com.flurry.sdk.AbstractC1396jp
    /* renamed from: a */
    public final JSONObject mo19326a() throws JSONException {
        JSONObject a = super.mo19326a();
        a.put("fl.error.id", this.f2956a);
        a.put("fl.error.name", this.f2957b);
        a.put("fl.error.timestamp", this.f2958c);
        a.put("fl.error.message", this.f2959d);
        a.put("fl.error.class", this.f2960e);
        a.put("fl.error.type", this.f2962g);
        a.put("fl.crash.report", this.f2961f);
        a.put("fl.crash.platform", this.f2963h);
        a.put("fl.error.user.crash.parameter", C1203ea.m19500a(this.f2967l));
        a.put("fl.error.sdk.crash.parameter", C1203ea.m19500a(this.f2966k));
        a.put("fl.breadcrumb.version", this.f2968m);
        JSONArray jSONArray = new JSONArray();
        List<C1427v> list = this.f2969n;
        if (list != null) {
            for (C1427v vVar : list) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("fl.breadcrumb.message", vVar.f3222a);
                jSONObject.put("fl.breadcrumb.timestamp", vVar.f3223b);
                jSONArray.put(jSONObject);
            }
        }
        a.put("fl.breadcrumb", jSONArray);
        a.put("fl.nativecrash.minidump", this.f2964i);
        a.put("fl.nativecrash.logcat", this.f2965j);
        return a;
    }
}
