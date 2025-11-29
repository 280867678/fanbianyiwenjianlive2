package com.vivo.push.p423f;

import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;

/* renamed from: com.vivo.push.f.c */
/* loaded from: classes2.dex */
public class UnvarnishedMessage {

    /* renamed from: a */
    private int f19181a;

    /* renamed from: b */
    private String f19182b;

    /* renamed from: c */
    private String f19183c;

    /* renamed from: d */
    private Map<String, String> f19184d;

    /* renamed from: a */
    public String m5240a() {
        return this.f19182b;
    }

    /* renamed from: b */
    public int m5239b() {
        return this.f19181a;
    }

    /* renamed from: c */
    public String m5238c() {
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(this.f19181a);
        jSONArray.put(this.f19182b);
        jSONArray.put(this.f19183c);
        Object obj = this.f19184d;
        if (obj == null) {
            obj = new HashMap();
        }
        jSONArray.put(obj);
        return jSONArray.toString();
    }
}
