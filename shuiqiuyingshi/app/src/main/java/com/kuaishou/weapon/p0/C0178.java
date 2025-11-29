package com.kuaishou.weapon.p0;

import android.content.Context;
import android.text.TextUtils;
import com.kuaishou.weapon.p0.jni.Engine;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.kuaishou.weapon.p0.ˊˊ  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C0178 {

    /* renamed from: ʻ  reason: contains not printable characters */
    public JSONObject f473;

    public C0178(Context context, int i) {
        if (Engine.loadSuccess) {
            try {
                String pqr = Engine.getInstance(context).pqr(Integer.valueOf(C0102.f75).intValue(), 2, i < 10 ? 10 : i, "");
                if (TextUtils.isEmpty(pqr)) {
                    return;
                }
                this.f473 = new JSONObject(pqr);
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public Set m1885(Set set) {
        if (set != null) {
            try {
                if (set.size() > 0) {
                    HashSet hashSet = new HashSet();
                    Iterator it = set.iterator();
                    while (it.hasNext()) {
                        String str = (String) it.next();
                        if (!m1889(set, str)) {
                            hashSet.add(str);
                        }
                    }
                    return hashSet;
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public JSONArray m1886(String str) {
        JSONObject jSONObject = this.f473;
        if (jSONObject != null) {
            try {
                String string = jSONObject.getString(str);
                if (TextUtils.isEmpty(string) || string.length() <= 2) {
                    return null;
                }
                JSONArray jSONArray = new JSONArray(string);
                HashSet hashSet = new HashSet();
                for (int i = 0; i < jSONArray.length(); i++) {
                    hashSet.add((String) jSONArray.get(i));
                }
                Set m1885 = m1885(hashSet);
                if (m1885 != null && m1885.size() > 0) {
                    return new JSONArray((Collection) m1885);
                }
                return null;
            } catch (Exception unused) {
                return null;
            }
        }
        return null;
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public JSONObject m1887(String str, boolean z) {
        if (this.f473 != null) {
            try {
                String m1890 = m1890(str);
                if (!TextUtils.isEmpty(m1890) && m1890.length() > 3) {
                    JSONObject jSONObject = new JSONObject(m1890);
                    if (!z) {
                        return jSONObject;
                    }
                    Iterator<String> keys = jSONObject.keys();
                    boolean z2 = false;
                    while (keys.hasNext()) {
                        if (jSONObject.getInt(keys.next()) == 1) {
                            z2 = true;
                        }
                    }
                    if (!z2) {
                        return null;
                    }
                    return jSONObject;
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public JSONObject m1888(JSONObject jSONObject) {
        try {
            String m1496 = C0078.m1496("da4c6c97b9", "0702");
            String m14962 = C0078.m1496("da4c709eb15f", "0702");
            JSONArray optJSONArray = jSONObject.optJSONArray(m1496);
            JSONArray optJSONArray2 = jSONObject.optJSONArray(m14962);
            JSONObject jSONObject2 = new JSONObject();
            if (optJSONArray != null && optJSONArray.length() == 3) {
                jSONObject2.put("0", optJSONArray.get(2));
            }
            if (optJSONArray2 != null && optJSONArray2.length() == 3) {
                jSONObject2.put("1", optJSONArray2.get(2));
            }
            if (jSONObject2.length() <= 0) {
                return null;
            }
            return jSONObject2;
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public boolean m1889(Set set, String str) {
        try {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                String str2 = (String) it.next();
                if (!str2.equals(str) && str2.contains(str)) {
                    return true;
                }
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: ʼ  reason: contains not printable characters */
    public String m1890(String str) {
        JSONObject jSONObject = this.f473;
        if (jSONObject != null) {
            try {
                return jSONObject.getString(str);
            } catch (Exception unused) {
                return null;
            }
        }
        return null;
    }

    /* renamed from: ʽ  reason: contains not printable characters */
    public JSONObject m1891(String str) {
        if (this.f473 != null) {
            try {
                String m1890 = m1890(str);
                if (!TextUtils.isEmpty(m1890) && m1890.length() > 3) {
                    return new JSONObject(m1890);
                }
                return null;
            } catch (Exception unused) {
                return null;
            }
        }
        return null;
    }

    /* renamed from: ʾ  reason: contains not printable characters */
    public JSONObject m1892(String str) {
        if (this.f473 != null) {
            try {
                String m1890 = m1890(str);
                if (!TextUtils.isEmpty(m1890) && m1890.length() > 3) {
                    return m1888(new JSONObject(m1890));
                }
                return null;
            } catch (Exception unused) {
                return null;
            }
        }
        return null;
    }
}
