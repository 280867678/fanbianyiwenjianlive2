package com.fasterxml.jackson.core.p167e;

/* renamed from: com.fasterxml.jackson.core.e.c */
/* loaded from: classes4.dex */
public abstract class AbstractC4801c {

    /* renamed from: a */
    protected final String f14311a;

    /* renamed from: b */
    protected final int f14312b;

    /* renamed from: a */
    public abstract boolean mo54153a(int i);

    /* renamed from: a */
    public abstract boolean mo54152a(int i, int i2);

    /* renamed from: a */
    public abstract boolean mo54151a(int i, int i2, int i3);

    /* renamed from: a */
    public abstract boolean mo54148a(int[] iArr, int i);

    public boolean equals(Object obj) {
        return obj == this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractC4801c(String str, int i) {
        this.f14311a = str;
        this.f14312b = i;
    }

    /* renamed from: a */
    public String m54155a() {
        return this.f14311a;
    }

    public String toString() {
        return this.f14311a;
    }

    public final int hashCode() {
        return this.f14312b;
    }
}
