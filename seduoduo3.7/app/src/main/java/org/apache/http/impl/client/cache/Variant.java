package org.apache.http.impl.client.cache;

import org.apache.http.client.cache.HttpCacheEntry;

/* loaded from: classes3.dex */
public class Variant {

    /* renamed from: a */
    public final String f43598a;

    /* renamed from: b */
    public final String f43599b;

    /* renamed from: c */
    public final HttpCacheEntry f43600c;

    public Variant(String str, String str2, HttpCacheEntry httpCacheEntry) {
        this.f43598a = str;
        this.f43599b = str2;
        this.f43600c = httpCacheEntry;
    }

    /* renamed from: a */
    public String m1139a() {
        return this.f43599b;
    }

    /* renamed from: b */
    public HttpCacheEntry m1138b() {
        return this.f43600c;
    }
}
