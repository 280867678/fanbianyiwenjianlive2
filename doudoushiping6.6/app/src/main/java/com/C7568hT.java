package com;

import android.text.TextUtils;
import arm.k7;

/* compiled from: ۢۢۢۢۢۖۖۖۖۖۖۖۢۖۖۖۢۢۖۢۖۖۢۢۢۖۖۢۢۖ */
/* renamed from: com.hT */
/* loaded from: classes6.dex */
public final class C7568hT<T> {

    /* renamed from: e */
    public static final k7.b<Object> f25302e = new C7567hS();

    /* renamed from: a */
    public final T f25303a;

    /* renamed from: b */
    public final k7.b<T> f25304b;

    /* renamed from: c */
    public final String f25305c;

    /* renamed from: d */
    public volatile byte[] f25306d;

    public C7568hT(String str, T t, k7.b<T> bVar) {
        if (!TextUtils.isEmpty(str)) {
            this.f25305c = str;
            this.f25303a = t;
            C11458rl.m33503a(bVar, "Argument must not be null");
            this.f25304b = bVar;
            return;
        }
        throw new IllegalArgumentException("Must not be null or empty");
    }

    /* renamed from: a */
    public static <T> k7<T> m44557a(String str, T t) {
        return new C7568hT(str, t, f25302e);
    }

    public boolean equals(Object obj) {
        if (obj instanceof C7568hT) {
            return this.f25305c.equals(((C7568hT) obj).f25305c);
        }
        return false;
    }

    public int hashCode() {
        return this.f25305c.hashCode();
    }

    public String toString() {
        StringBuilder a = C7565hQ.m44562a("Option{key='");
        a.append(this.f25305c);
        a.append('\'');
        a.append('}');
        return a.toString();
    }
}
