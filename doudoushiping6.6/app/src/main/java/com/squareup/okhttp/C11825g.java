package com.squareup.okhttp;

import com.squareup.okhttp.internal.C11892i;

/* renamed from: com.squareup.okhttp.g */
/* loaded from: classes5.dex */
public final class C11825g {

    /* renamed from: a */
    private final String f40149a;

    /* renamed from: b */
    private final String f40150b;

    public C11825g(String str, String str2) {
        this.f40149a = str;
        this.f40150b = str2;
    }

    /* renamed from: a */
    public String m32690a() {
        return this.f40149a;
    }

    /* renamed from: b */
    public String m32689b() {
        return this.f40150b;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C11825g) {
            C11825g gVar = (C11825g) obj;
            if (C11892i.m32363a(this.f40149a, gVar.f40149a) && C11892i.m32363a(this.f40150b, gVar.f40150b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.f40150b;
        int i = 0;
        int hashCode = (899 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f40149a;
        if (str2 != null) {
            i = str2.hashCode();
        }
        return hashCode + i;
    }

    public String toString() {
        return this.f40149a + " realm=\"" + this.f40150b + "\"";
    }
}
