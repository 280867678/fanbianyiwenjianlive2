package com.google.zxing.p253d.p254a;

/* renamed from: com.google.zxing.d.a.b */
/* loaded from: classes2.dex */
public class DataCharacter {

    /* renamed from: a */
    private final int f26048a;

    /* renamed from: b */
    private final int f26049b;

    public DataCharacter(int i, int i2) {
        this.f26048a = i;
        this.f26049b = i2;
    }

    /* renamed from: a */
    public final int m15498a() {
        return this.f26048a;
    }

    /* renamed from: b */
    public final int m15497b() {
        return this.f26049b;
    }

    public final String toString() {
        return this.f26048a + "(" + this.f26049b + ')';
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof DataCharacter)) {
            return false;
        }
        DataCharacter bVar = (DataCharacter) obj;
        return this.f26048a == bVar.f26048a && this.f26049b == bVar.f26049b;
    }

    public final int hashCode() {
        return this.f26048a ^ this.f26049b;
    }
}
