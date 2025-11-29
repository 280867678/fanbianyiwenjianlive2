package com.google.android.exoplayer2.util;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.google.android.exoplayer2.util.id */
/* loaded from: classes6.dex */
public final class C1496id extends AbstractC1358eg {
    public final int OooO;
    public final int OooO0O0;
    public final String OooO0OO;
    public final long OooO0Oo;
    public final String OooO0o;
    public final String OooO0o0;
    public final String OooO0oO;
    public final int OooO0oo;
    public final String OooOO0;
    public final String OooOO0O;
    public final Map<String, String> OooOO0o;
    public int OooOOO;
    public final Map<String, String> OooOOO0;
    public List<C1213ah> OooOOOO;

    public C1496id(int i, @NonNull String str, long j, String str2, String str3, String str4, int i2, int i3, Map<String, String> map, Map<String, String> map2, int i4, List<C1213ah> list, String str5, String str6) {
        this.OooO0O0 = i;
        this.OooO0OO = str;
        this.OooO0Oo = j;
        this.OooO0o0 = str2 == null ? "" : str2;
        this.OooO0o = str3 == null ? "" : str3;
        this.OooO0oO = str4 == null ? "" : str4;
        this.OooO0oo = i2;
        this.OooO = i3;
        this.OooOO0o = map == null ? new HashMap<>() : map;
        this.OooOOO0 = map2 == null ? new HashMap<>() : map2;
        this.OooOOO = i4;
        this.OooOOOO = list == null ? new ArrayList<>() : list;
        this.OooOO0 = str5 != null ? C1780qb.OooO0oo(str5) : "";
        this.OooOO0O = str6 == null ? "" : str6;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1358eg, com.google.android.exoplayer2.util.AbstractC1465hg
    /* renamed from: a */
    public final JSONObject mo939a() throws JSONException {
        JSONObject a = super.mo939a();
        a.put("fl.error.id", this.OooO0O0);
        a.put("fl.error.name", this.OooO0OO);
        a.put("fl.error.timestamp", this.OooO0Oo);
        a.put("fl.error.message", this.OooO0o0);
        a.put("fl.error.class", this.OooO0o);
        a.put("fl.error.type", this.OooO0oo);
        a.put("fl.crash.report", this.OooO0oO);
        a.put("fl.crash.platform", this.OooO);
        a.put("fl.error.user.crash.parameter", C1815rb.OooO00o(this.OooOOO0));
        a.put("fl.error.sdk.crash.parameter", C1815rb.OooO00o(this.OooOO0o));
        a.put("fl.breadcrumb.version", this.OooOOO);
        JSONArray jSONArray = new JSONArray();
        List<C1213ah> list = this.OooOOOO;
        if (list != null) {
            for (C1213ah ahVar : list) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("fl.breadcrumb.message", ahVar.OooO00o);
                jSONObject.put("fl.breadcrumb.timestamp", ahVar.OooO0O0);
                jSONArray.put(jSONObject);
            }
        }
        a.put("fl.breadcrumb", jSONArray);
        a.put("fl.nativecrash.minidump", this.OooOO0);
        a.put("fl.nativecrash.logcat", this.OooOO0O);
        return a;
    }
}
