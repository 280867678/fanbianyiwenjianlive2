package org.apache.http.impl.client;

import org.apache.http.config.Lookup;
import org.apache.http.config.RegistryBuilder;
import org.apache.http.conn.util.PublicSuffixMatcher;
import org.apache.http.cookie.CookieSpecProvider;
import org.apache.http.impl.cookie.DefaultCookieSpecProvider;
import org.apache.http.impl.cookie.IgnoreSpecProvider;
import org.apache.http.impl.cookie.NetscapeDraftSpecProvider;
import org.apache.http.impl.cookie.RFC6265CookieSpecProvider;

/* loaded from: classes3.dex */
public final class CookieSpecRegistries {
    /* renamed from: a */
    public static Lookup<CookieSpecProvider> m1499a(PublicSuffixMatcher publicSuffixMatcher) {
        return m1498b(publicSuffixMatcher).m1875a();
    }

    /* renamed from: b */
    public static RegistryBuilder<CookieSpecProvider> m1498b(PublicSuffixMatcher publicSuffixMatcher) {
        DefaultCookieSpecProvider defaultCookieSpecProvider = new DefaultCookieSpecProvider(publicSuffixMatcher);
        RFC6265CookieSpecProvider rFC6265CookieSpecProvider = new RFC6265CookieSpecProvider(RFC6265CookieSpecProvider.CompatibilityLevel.RELAXED, publicSuffixMatcher);
        return RegistryBuilder.m1873b().m1874a("default", defaultCookieSpecProvider).m1874a("best-match", defaultCookieSpecProvider).m1874a("compatibility", defaultCookieSpecProvider).m1874a("standard", rFC6265CookieSpecProvider).m1874a("standard-strict", new RFC6265CookieSpecProvider(RFC6265CookieSpecProvider.CompatibilityLevel.STRICT, publicSuffixMatcher)).m1874a("netscape", new NetscapeDraftSpecProvider()).m1874a("ignoreCookies", new IgnoreSpecProvider());
    }
}
