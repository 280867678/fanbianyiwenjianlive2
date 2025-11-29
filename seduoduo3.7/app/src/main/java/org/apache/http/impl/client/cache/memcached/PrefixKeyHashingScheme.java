package org.apache.http.impl.client.cache.memcached;

/* loaded from: classes3.dex */
public class PrefixKeyHashingScheme implements KeyHashingScheme {

    /* renamed from: a */
    public final String f43620a;

    /* renamed from: b */
    public final KeyHashingScheme f43621b;

    @Override // org.apache.http.impl.client.cache.memcached.KeyHashingScheme
    /* renamed from: a */
    public String mo1105a(String str) {
        return this.f43620a + this.f43621b.mo1105a(str);
    }
}
