package cn.jiguang.common.app.entity;

import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: cn.jiguang.common.app.entity.b */
/* loaded from: classes.dex */
public class C1161b {

    /* renamed from: a */
    public String f6019a;

    /* renamed from: b */
    public String f6020b;

    /* renamed from: c */
    public String f6021c;

    /* renamed from: d */
    public int f6022d;

    /* renamed from: e */
    public int f6023e;

    /* renamed from: f */
    public int f6024f;

    /* renamed from: a */
    private static CharSequence m19662a(CharSequence charSequence, int i) {
        return (i < 0 || i >= charSequence.length()) ? charSequence : charSequence.subSequence(0, i);
    }

    /* renamed from: a */
    public JSONObject m19663a(int i) {
        try {
            return new JSONObject().put("name", this.f6019a).put("pkg", m19662a(this.f6020b, i)).put("ver_name", this.f6021c).put("ver_code", this.f6022d).put("install_type", this.f6023e);
        } catch (JSONException unused) {
            return null;
        }
    }

    /* renamed from: b */
    public JSONObject m19661b(int i) {
        try {
            return new JSONObject().put("pkg", m19662a(this.f6020b, i)).put("ver_name", this.f6021c).put("third_sdk", this.f6024f);
        } catch (JSONException unused) {
            return null;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C1161b bVar = (C1161b) obj;
        if (this.f6022d != bVar.f6022d) {
            return false;
        }
        String str = this.f6020b;
        return str != null ? str.equals(bVar.f6020b) : bVar.f6020b == null;
    }
}
