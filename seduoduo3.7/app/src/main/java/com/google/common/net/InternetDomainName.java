package com.google.common.net;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtCompatible;
import com.google.common.base.CharMatcher;
import com.google.common.base.Joiner;
import com.google.common.base.Splitter;

@Beta
@GwtCompatible
/* loaded from: classes2.dex */
public final class InternetDomainName {

    /* renamed from: a */
    public static final CharMatcher f26096a = CharMatcher.m19124a(".。．｡");

    /* renamed from: b */
    public static final Splitter f26097b = Splitter.m18990a('.');

    /* renamed from: c */
    public static final Joiner f26098c = Joiner.m19078a('.');

    /* renamed from: d */
    public static final CharMatcher f26099d = CharMatcher.m19124a("-_");

    /* renamed from: e */
    public static final CharMatcher f26100e = CharMatcher.m19118d().mo19108b(f26099d);

    /* renamed from: f */
    public final String f26101f;

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof InternetDomainName) {
            return this.f26101f.equals(((InternetDomainName) obj).f26101f);
        }
        return false;
    }

    public int hashCode() {
        return this.f26101f.hashCode();
    }

    public String toString() {
        return this.f26101f;
    }
}
