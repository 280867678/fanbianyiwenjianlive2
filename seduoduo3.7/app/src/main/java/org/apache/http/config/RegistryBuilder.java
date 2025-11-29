package org.apache.http.config;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.apache.http.util.Args;

/* loaded from: classes3.dex */
public final class RegistryBuilder<I> {

    /* renamed from: a */
    public final Map<String, I> f42806a = new HashMap();

    /* renamed from: b */
    public static <I> RegistryBuilder<I> m1873b() {
        return new RegistryBuilder<>();
    }

    /* renamed from: a */
    public RegistryBuilder<I> m1874a(String str, I i) {
        Args.m469c(str, "ID");
        Args.m475a(i, "Item");
        this.f42806a.put(str.toLowerCase(Locale.ROOT), i);
        return this;
    }

    public String toString() {
        return this.f42806a.toString();
    }

    /* renamed from: a */
    public Registry<I> m1875a() {
        return new Registry<>(this.f42806a);
    }
}
