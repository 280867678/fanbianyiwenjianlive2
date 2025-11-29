package com.zhy.p455a.p456a.p457a;

import com.zhy.p455a.p456a.p457a.OkHttpRequestBuilder;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: com.zhy.a.a.a.b */
/* loaded from: classes2.dex */
public abstract class OkHttpRequestBuilder<T extends OkHttpRequestBuilder> {

    /* renamed from: a */
    protected String f26149a;

    /* renamed from: b */
    protected Object f26150b;

    /* renamed from: c */
    protected Map<String, String> f26151c;

    /* renamed from: d */
    protected Map<String, String> f26152d;

    /* renamed from: e */
    protected int f26153e;

    /* renamed from: a */
    public T m380a(String str) {
        this.f26149a = str;
        return this;
    }

    /* renamed from: a */
    public T m381a(Object obj) {
        this.f26150b = obj;
        return this;
    }

    /* renamed from: b */
    public T m379b(String str, String str2) {
        if (this.f26151c == null) {
            this.f26151c = new LinkedHashMap();
        }
        this.f26151c.put(str, str2);
        return this;
    }
}
