package com.kuaishou.weapon.p0;

import android.content.Context;
import android.text.TextUtils;
import com.kuaishou.weapon.p0.jni.Engine;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.kuaishou.weapon.p0.ʿʿ  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C0168 extends C0146 {

    /* renamed from: ʻ  reason: contains not printable characters */
    public JSONObject f373;

    public C0168(Context context, int i) {
        if (Engine.loadSuccess) {
            try {
                Engine engine = Engine.getInstance(context);
                int intValue = Integer.valueOf(C0102.f75).intValue();
                String m1834 = m1834(context);
                if (TextUtils.isEmpty(m1834)) {
                    return;
                }
                String eopq = engine.eopq(intValue, 0, i, m1834);
                if (TextUtils.isEmpty(eopq)) {
                    return;
                }
                this.f373 = new JSONObject(eopq);
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    private String m1834(Context context) {
        try {
            StringBuilder sb = new StringBuilder();
            C0145 m1703 = C0145.m1703(context);
            sb.append(m1703.m1706(C0145.f222, 1));
            sb.append(m1703.m1706(C0145.f219, 1));
            sb.append(m1703.m1706(C0145.f311, 1));
            sb.append(m1703.m1706(C0145.f221, 1));
            sb.append(m1703.m1706(C0145.f223, 1));
            sb.append(m1703.m1706(C0145.f225, 1));
            sb.append(m1703.m1706(C0145.f220, 1));
            sb.append(m1703.m1706(C0145.f325, 1));
            sb.append(m1703.m1706(C0145.f228, 1));
            sb.append(m1703.m1706(C0145.f226, 1));
            sb.append(m1703.m1706(C0145.f227, 1));
            return sb.toString();
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public JSONArray m1835(String str) {
        JSONObject jSONObject = this.f373;
        if (jSONObject != null) {
            try {
                String string = jSONObject.getString(str);
                if (TextUtils.isEmpty(string) || string.length() <= 3) {
                    return null;
                }
                String replaceAll = string.replaceAll("\\n", "");
                if (!TextUtils.isEmpty(replaceAll)) {
                    string = replaceAll;
                }
                JSONArray jSONArray = new JSONArray(string);
                if (jSONArray.length() <= 1) {
                    return null;
                }
                return jSONArray;
            } catch (Exception unused) {
                return null;
            }
        }
        return null;
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public JSONObject m1836() {
        return this.f373;
    }

    /* renamed from: ʼ  reason: contains not printable characters */
    public JSONObject m1837(String str) {
        JSONObject jSONObject = this.f373;
        if (jSONObject != null) {
            try {
                String string = jSONObject.getString(str);
                if (TextUtils.isEmpty(string) || string.length() <= 2) {
                    return null;
                }
                JSONObject jSONObject2 = new JSONObject(string);
                if (jSONObject2.length() <= 1) {
                    return null;
                }
                return jSONObject2;
            } catch (Exception unused) {
                return null;
            }
        }
        return null;
    }

    /* renamed from: ʽ  reason: contains not printable characters */
    public String m1838(String str) {
        JSONObject jSONObject = this.f373;
        if (jSONObject != null) {
            try {
                return jSONObject.getString(str);
            } catch (Exception unused) {
                return null;
            }
        }
        return null;
    }

    /* renamed from: ʾ  reason: contains not printable characters */
    public String m1839(String str) {
        JSONObject jSONObject = this.f373;
        if (jSONObject != null) {
            try {
                String string = jSONObject.getString(str);
                return !TextUtils.isEmpty(string) ? string.replace("\n", "").replace("\t", " ") : string;
            } catch (Exception unused) {
                return null;
            }
        }
        return null;
    }

    /* renamed from: ʿ  reason: contains not printable characters */
    public String m1840(String str) {
        JSONObject jSONObject = this.f373;
        if (jSONObject != null) {
            try {
                String string = jSONObject.getString(str);
                if (TextUtils.isEmpty(string)) {
                    return null;
                }
                if (string.length() <= 2) {
                    return null;
                }
                return string;
            } catch (Exception unused) {
                return null;
            }
        }
        return null;
    }
}
