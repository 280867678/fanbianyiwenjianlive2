package com.kuaishou.weapon.p0;

import android.content.Context;
import android.text.TextUtils;
import com.kuaishou.weapon.p0.jni.Engine;
import java.util.HashSet;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.kuaishou.weapon.p0.ــ  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C0202 {

    /* renamed from: ʻ  reason: contains not printable characters */
    public JSONObject f606;

    /* renamed from: ʼ  reason: contains not printable characters */
    public boolean f607;

    /* renamed from: ʽ  reason: contains not printable characters */
    public boolean f608;

    public C0202(Context context) {
        if (Engine.loadSuccess) {
            try {
                String pqr = Engine.getInstance(context).pqr(Integer.valueOf(C0102.f79).intValue(), 0, 100, "");
                if (TextUtils.isEmpty(pqr)) {
                    return;
                }
                this.f606 = new JSONObject(pqr);
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public Set m2148(int i) {
        HashSet hashSet = new HashSet();
        if (i == 0) {
            hashSet.add("/preas/chi");
        }
        return hashSet;
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public Set m2149(Context context, String str, int i) {
        JSONObject jSONObject = this.f606;
        if (jSONObject != null) {
            try {
                String string = jSONObject.getString(str);
                Set m2148 = m2148(i);
                if (TextUtils.isEmpty(string) || string.length() <= 3) {
                    return null;
                }
                JSONArray jSONArray = new JSONArray(string);
                HashSet hashSet = new HashSet();
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    String replace = jSONArray.getString(i2).replaceAll(" ", "").replace("\n", "").replace("\t", "").replace("\u200b", "");
                    if (replace.startsWith(":")) {
                        replace = replace.substring(1);
                    }
                    String substring = replace.length() > 10 ? replace.substring(0, 10) : replace;
                    String packageName = context.getPackageName();
                    if (!replace.contains(packageName) && !packageName.contains(replace) && !m2148.contains(substring)) {
                        hashSet.add(replace);
                    }
                }
                if (hashSet.size() <= 0) {
                    return null;
                }
                return hashSet;
            } catch (Exception unused) {
                return null;
            }
        }
        return null;
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public JSONArray m2150(String str) {
        JSONObject jSONObject = this.f606;
        if (jSONObject != null) {
            try {
                String string = jSONObject.getString(str);
                if (TextUtils.isEmpty(string) || string.length() <= 3) {
                    return null;
                }
                JSONArray jSONArray = new JSONArray(string);
                HashSet<Object> hashSet = new HashSet();
                for (int i = 0; i < jSONArray.length(); i++) {
                    hashSet.add(jSONArray.getString(i));
                }
                JSONArray jSONArray2 = new JSONArray();
                for (Object obj : hashSet) {
                    jSONArray2.put(obj);
                }
                return jSONArray2;
            } catch (Exception unused) {
                return null;
            }
        }
        return null;
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public boolean m2151() {
        return this.f608;
    }

    /* renamed from: ʼ  reason: contains not printable characters */
    public JSONArray m2152(String str) {
        JSONObject jSONObject = this.f606;
        if (jSONObject != null) {
            try {
                String string = jSONObject.getString(str);
                int i = 0;
                if (TextUtils.equals(str, "46")) {
                    if (TextUtils.isEmpty(string) || string.length() <= 3) {
                        return null;
                    }
                    JSONArray jSONArray = new JSONArray(string);
                    JSONArray jSONArray2 = new JSONArray();
                    while (i < jSONArray.length()) {
                        jSONArray2.put(jSONArray.getString(i).replaceAll(" ", "").replace("\n", "").replace(">", ""));
                        i++;
                    }
                    return jSONArray2;
                } else if (!TextUtils.equals(str, "45")) {
                    return null;
                } else {
                    String m1496 = C0078.m1496("aae31bed33c490b6613a", "0701");
                    String m14962 = C0078.m1496("99e111e83fc4d0a7662b", "0701");
                    if (TextUtils.isEmpty(string) || string.length() <= 3) {
                        return null;
                    }
                    JSONArray jSONArray3 = new JSONArray(string);
                    HashSet hashSet = new HashSet();
                    while (i < jSONArray3.length()) {
                        hashSet.add(jSONArray3.getString(i).replaceAll(" ", "").replace("\n", ""));
                        i++;
                    }
                    JSONArray jSONArray4 = new JSONArray();
                    for (Object obj : hashSet) {
                        jSONArray4.put(obj);
                        String str2 = (String) obj;
                        if (str2.contains(m1496)) {
                            this.f607 = true;
                        }
                        if (str2.contains(m14962)) {
                            this.f608 = true;
                        }
                    }
                    return jSONArray4;
                }
            } catch (Exception unused) {
                return null;
            }
        }
        return null;
    }

    /* renamed from: ʼ  reason: contains not printable characters */
    public boolean m2153() {
        return this.f607;
    }

    /* renamed from: ʽ  reason: contains not printable characters */
    public Set m2154(String str) {
        JSONObject jSONObject = this.f606;
        if (jSONObject != null) {
            try {
                String optString = jSONObject.optString(str, null);
                if (!TextUtils.isEmpty(optString) && optString.length() > 3) {
                    HashSet hashSet = new HashSet();
                    JSONArray jSONArray = new JSONArray(optString);
                    for (int i = 0; i < jSONArray.length(); i++) {
                        hashSet.add(Integer.valueOf(Integer.valueOf((String) jSONArray.get(i), 16).intValue()));
                    }
                    return hashSet;
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    /* renamed from: ʾ  reason: contains not printable characters */
    public String m2155(String str) {
        JSONObject jSONObject = this.f606;
        if (jSONObject != null) {
            try {
                return jSONObject.getString(str);
            } catch (Exception unused) {
                return null;
            }
        }
        return null;
    }
}
