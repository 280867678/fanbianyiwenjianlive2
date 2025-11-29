package com.google.common.base;

import com.google.common.annotations.GwtIncompatible;
import java.io.Serializable;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@GwtIncompatible
/* loaded from: classes.dex */
public final class JdkPattern extends CommonPattern implements Serializable {

    /* renamed from: a */
    public final Pattern f24433a;

    /* loaded from: classes.dex */
    private static final class JdkMatcher extends CommonMatcher {

        /* renamed from: a */
        public final Matcher f24434a;

        public JdkMatcher(Matcher matcher) {
            Preconditions.m19035a(matcher);
            this.f24434a = matcher;
        }

        @Override // com.google.common.base.CommonMatcher
        /* renamed from: a */
        public boolean mo19082a(int i) {
            return this.f24434a.find(i);
        }

        @Override // com.google.common.base.CommonMatcher
        /* renamed from: b */
        public boolean mo19081b() {
            return this.f24434a.find();
        }

        @Override // com.google.common.base.CommonMatcher
        /* renamed from: c */
        public boolean mo19080c() {
            return this.f24434a.matches();
        }

        @Override // com.google.common.base.CommonMatcher
        /* renamed from: d */
        public int mo19079d() {
            return this.f24434a.start();
        }

        @Override // com.google.common.base.CommonMatcher
        /* renamed from: a */
        public int mo19083a() {
            return this.f24434a.end();
        }
    }

    public JdkPattern(Pattern pattern) {
        Preconditions.m19035a(pattern);
        this.f24433a = pattern;
    }

    @Override // com.google.common.base.CommonPattern
    /* renamed from: a */
    public CommonMatcher mo19086a(CharSequence charSequence) {
        return new JdkMatcher(this.f24433a.matcher(charSequence));
    }

    @Override // com.google.common.base.CommonPattern
    /* renamed from: b */
    public int mo19085b() {
        return this.f24433a.flags();
    }

    @Override // com.google.common.base.CommonPattern
    /* renamed from: c */
    public String mo19084c() {
        return this.f24433a.pattern();
    }

    public String toString() {
        return this.f24433a.toString();
    }
}
