package com.amap.api.p213a.p214a;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.amap.api.a.a.ik */
/* loaded from: classes.dex */
public final class SoFileItem {

    /* renamed from: a */
    String f10189a;

    /* renamed from: b */
    boolean f10190b;

    /* renamed from: c */
    private String f10191c;

    /* renamed from: d */
    private String f10192d;

    /* renamed from: e */
    private String f10193e;

    /* renamed from: f */
    private String f10194f;

    /* renamed from: g */
    private String f10195g;

    /* renamed from: h */
    private String f10196h;

    public SoFileItem() {
    }

    private SoFileItem(String str, String str2, String str3, String str4, String str5, String str6, boolean z, String str7) {
        this.f10191c = str;
        this.f10192d = str2;
        this.f10193e = str3;
        this.f10194f = str4;
        this.f10195g = str5;
        this.f10189a = str6;
        this.f10190b = z;
        this.f10196h = str7;
    }

    /* renamed from: a */
    public final String m14553a() {
        return this.f10191c;
    }

    /* renamed from: b */
    public final String m14547b() {
        return this.f10192d;
    }

    /* renamed from: a */
    public final void m14550a(String str) {
        this.f10192d = str;
    }

    /* renamed from: c */
    public final String m14545c() {
        return this.f10193e;
    }

    /* renamed from: d */
    public final String m14543d() {
        return this.f10194f;
    }

    /* renamed from: e */
    public final String m14541e() {
        return this.f10195g;
    }

    /* renamed from: f */
    public final String m14540f() {
        return this.f10196h;
    }

    /* renamed from: b */
    public final void m14546b(String str) {
        this.f10191c = str;
    }

    /* renamed from: a */
    public static SoFileItem m14549a(String str, SoInfoEntity imVar) {
        if (TextUtils.isEmpty(str)) {
            return new SoFileItem();
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            return new SoFileItem("", "", jSONObject.optString("sdk", ""), jSONObject.optString("sdkv", ""), jSONObject.optString("sdkdynamicv", ""), jSONObject.optString("md5", ""), imVar.f10203e, jSONObject.optString("so_file_name", ""));
        } catch (Throwable th) {
            FileProvider.m14588d("SoFile#fromJson json ex " + th);
            return new SoFileItem();
        }
    }

    /* renamed from: d */
    private static SoFileItem m14542d(String str) {
        if (TextUtils.isEmpty(str)) {
            return new SoFileItem();
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            return new SoFileItem(jSONObject.optString("sk", ""), jSONObject.optString("mk", ""), jSONObject.optString("ak", ""), jSONObject.optString("bk", ""), jSONObject.optString("ik", ""), jSONObject.optString("ek", ""), jSONObject.optBoolean("lk", false), jSONObject.optString("nk", ""));
        } catch (Throwable th) {
            FileProvider.m14588d("SoFile#fromJson json ex " + th);
            return new SoFileItem();
        }
    }

    /* renamed from: c */
    public static List<SoFileItem> m14544c(String str) {
        if (TextUtils.isEmpty(str)) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i = 0; i < jSONArray.length(); i++) {
                arrayList.add(m14542d(jSONArray.getString(i)));
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return arrayList;
    }

    /* renamed from: a */
    private static String m14552a(SoFileItem ikVar) {
        if (ikVar == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("mk", ikVar.f10192d);
            jSONObject.put("ak", ikVar.f10193e);
            jSONObject.put("bk", ikVar.f10194f);
            jSONObject.put("ik", ikVar.f10195g);
            jSONObject.put("ek", ikVar.f10189a);
            jSONObject.put("lk", ikVar.f10190b);
            jSONObject.put("nk", ikVar.f10196h);
            jSONObject.put("sk", ikVar.f10191c);
        } catch (JSONException unused) {
        }
        return jSONObject.toString();
    }

    /* renamed from: a */
    public static String m14548a(List<SoFileItem> list) {
        if (list == null) {
            return "";
        }
        JSONArray jSONArray = new JSONArray();
        for (int i = 0; i < list.size(); i++) {
            try {
                jSONArray.put(i, m14552a(list.get(i)));
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        return jSONArray.toString();
    }

    /* renamed from: g */
    public final boolean m14539g() {
        return !TextUtils.isEmpty(this.f10193e) && !TextUtils.isEmpty(this.f10194f) && !TextUtils.isEmpty(this.f10195g);
    }

    /* renamed from: a */
    public static boolean m14551a(SoFileItem ikVar, SoFileItem ikVar2) {
        return ikVar2 != null && ikVar != null && ikVar.f10193e.equals(ikVar2.f10193e) && ikVar.f10194f.equals(ikVar2.f10194f) && ikVar.f10195g.equals(ikVar2.f10195g) && ikVar.f10196h.equals(ikVar2.f10196h);
    }
}
