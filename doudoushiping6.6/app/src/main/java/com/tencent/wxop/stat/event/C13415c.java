package com.tencent.wxop.stat.event;

import com.xiaomi.mipush.sdk.C16737c;
import java.util.Properties;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.tencent.wxop.stat.event.c */
/* loaded from: classes5.dex */
public class C13415c {

    /* renamed from: a */
    public String f46938a;

    /* renamed from: b */
    public JSONArray f46939b;

    /* renamed from: c */
    public JSONObject f46940c;

    public C13415c() {
        this.f46940c = null;
    }

    public C13415c(String str, String[] strArr, Properties properties) {
        JSONObject jSONObject;
        this.f46940c = null;
        this.f46938a = str;
        if (properties != null) {
            jSONObject = new JSONObject(properties);
        } else if (strArr != null) {
            this.f46939b = new JSONArray();
            for (String str2 : strArr) {
                this.f46939b.put(str2);
            }
            return;
        } else {
            jSONObject = new JSONObject();
        }
        this.f46940c = jSONObject;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (obj instanceof C13415c) {
            return toString().equals(((C13415c) obj).toString());
        }
        return false;
    }

    public int hashCode() {
        return toString().hashCode();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(32);
        sb.append(this.f46938a);
        sb.append(C16737c.f52602r);
        JSONArray jSONArray = this.f46939b;
        if (jSONArray != null) {
            sb.append(jSONArray.toString());
        }
        JSONObject jSONObject = this.f46940c;
        if (jSONObject != null) {
            sb.append(jSONObject.toString());
        }
        return sb.toString();
    }
}
