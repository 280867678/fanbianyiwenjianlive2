package com.google.zxing.oned.rss;

/* loaded from: classes2.dex */
public class DataCharacter {

    /* renamed from: a */
    public final int f28356a;

    /* renamed from: b */
    public final int f28357b;

    public final boolean equals(Object obj) {
        if (!(obj instanceof DataCharacter)) {
            return false;
        }
        DataCharacter dataCharacter = (DataCharacter) obj;
        return this.f28356a == dataCharacter.f28356a && this.f28357b == dataCharacter.f28357b;
    }

    public final int hashCode() {
        return this.f28356a ^ this.f28357b;
    }

    public final String toString() {
        return this.f28356a + "(" + this.f28357b + ')';
    }
}
