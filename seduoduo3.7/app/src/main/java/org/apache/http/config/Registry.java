package org.apache.http.config;

import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes3.dex */
public final class Registry<I> implements Lookup<I> {

    /* renamed from: a */
    public final Map<String, I> f42805a;

    public Registry(Map<String, I> map) {
        this.f42805a = new ConcurrentHashMap(map);
    }

    @Override // org.apache.http.config.Lookup
    public I lookup(String str) {
        if (str == null) {
            return null;
        }
        return this.f42805a.get(str.toLowerCase(Locale.ROOT));
    }

    public String toString() {
        return this.f42805a.toString();
    }
}
