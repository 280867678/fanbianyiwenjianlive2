package com.amazonaws.services.p092s3.model;

import com.alipay.sdk.util.C2794j;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.amazonaws.services.s3.model.TagSet */
/* loaded from: classes2.dex */
public class TagSet {

    /* renamed from: a */
    private Map<String, String> f8847a = new HashMap(1);

    public TagSet() {
    }

    public TagSet(Map<String, String> map) {
        this.f8847a.putAll(map);
    }

    /* renamed from: a */
    public String m62409a(String str) {
        return this.f8847a.get(str);
    }

    /* renamed from: a */
    public void m62408a(String str, String str2) {
        this.f8847a.put(str, str2);
    }

    /* renamed from: a */
    public Map<String, String> m62410a() {
        return this.f8847a;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("{");
        stringBuffer.append("Tags: " + m62410a());
        stringBuffer.append(C2794j.f5766d);
        return stringBuffer.toString();
    }
}
