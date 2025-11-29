package com.xiaomi.push;

import java.util.HashMap;
import java.util.Map;

/* renamed from: com.xiaomi.push.ak */
/* loaded from: classes3.dex */
public class C16788ak {

    /* renamed from: a */
    public int f52748a;

    /* renamed from: b */
    public Map<String, String> f52749b = new HashMap();

    /* renamed from: c */
    public String f52750c;

    /* renamed from: a */
    public String m21414a() {
        return this.f52750c;
    }

    public String toString() {
        return String.format("resCode = %1$d, headers = %2$s, response = %3$s", Integer.valueOf(this.f52748a), this.f52749b.toString(), this.f52750c);
    }
}
