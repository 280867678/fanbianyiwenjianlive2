package com.xiaomi.push;

import java.util.HashMap;
import java.util.Map;

/* renamed from: com.xiaomi.push.be */
/* loaded from: classes2.dex */
public class C6335be {

    /* renamed from: a */
    public int f24087a;

    /* renamed from: a */
    public String f24088a;

    /* renamed from: a */
    public Map<String, String> f24089a = new HashMap();

    /* renamed from: a */
    public String m2581a() {
        return this.f24088a;
    }

    public String toString() {
        return String.format("resCode = %1$d, headers = %2$s, response = %3$s", Integer.valueOf(this.f24087a), this.f24089a.toString(), this.f24088a);
    }
}
