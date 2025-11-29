package com.google.thirdparty.publicsuffix;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtCompatible;

@Beta
@GwtCompatible
/* loaded from: classes2.dex */
public enum PublicSuffixType {
    PRIVATE(':', ','),
    REGISTRY('!', '?');
    

    /* renamed from: d */
    public final char f27947d;

    /* renamed from: e */
    public final char f27948e;

    PublicSuffixType(char c, char c2) {
        this.f27947d = c;
        this.f27948e = c2;
    }

    /* renamed from: a */
    public static PublicSuffixType m15159a(char c) {
        PublicSuffixType[] values;
        for (PublicSuffixType publicSuffixType : values()) {
            if (publicSuffixType.m15158c() == c || publicSuffixType.m15157d() == c) {
                return publicSuffixType;
            }
        }
        throw new IllegalArgumentException("No enum corresponding to given code: " + c);
    }

    /* renamed from: c */
    public char m15158c() {
        return this.f27947d;
    }

    /* renamed from: d */
    public char m15157d() {
        return this.f27948e;
    }
}
