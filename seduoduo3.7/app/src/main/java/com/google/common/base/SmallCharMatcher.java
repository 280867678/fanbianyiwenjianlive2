package com.google.common.base;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.CharMatcher;

@GwtIncompatible
/* loaded from: classes.dex */
public final class SmallCharMatcher extends CharMatcher.NamedFastMatcher {

    /* renamed from: b */
    public final char[] f24470b;

    /* renamed from: c */
    public final boolean f24471c;

    /* renamed from: d */
    public final long f24472d;

    /* renamed from: b */
    public static int m18993b(int i) {
        return Integer.rotateLeft(i * (-862048943), 15) * 461845907;
    }

    /* renamed from: a */
    public final boolean m18994a(int i) {
        return 1 == ((this.f24472d >> i) & 1);
    }

    @Override // com.google.common.base.CharMatcher
    /* renamed from: d */
    public boolean mo18992d(char c) {
        if (c == 0) {
            return this.f24471c;
        }
        if (!m18994a((int) c)) {
            return false;
        }
        int length = this.f24470b.length - 1;
        int b = m18993b((int) c) & length;
        int i = b;
        do {
            char[] cArr = this.f24470b;
            if (cArr[i] == 0) {
                return false;
            }
            if (cArr[i] == c) {
                return true;
            }
            i = (i + 1) & length;
        } while (i != b);
        return false;
    }
}
