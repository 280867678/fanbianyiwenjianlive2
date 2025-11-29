package com.google.zxing.p233d.p234a;

/* renamed from: com.google.zxing.d.a.b */
/* loaded from: classes.dex */
public class DataCharacter {

    /* renamed from: a */
    private final int f24022a;

    /* renamed from: b */
    private final int f24023b;

    public DataCharacter(int i, int i2) {
        this.f24022a = i;
        this.f24023b = i2;
    }

    /* renamed from: a */
    public final int m12913a() {
        return this.f24022a;
    }

    /* renamed from: b */
    public final int m12912b() {
        return this.f24023b;
    }

    public final String toString() {
        return this.f24022a + "(" + this.f24023b + ')';
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof DataCharacter)) {
            return false;
        }
        DataCharacter bVar = (DataCharacter) obj;
        return this.f24022a == bVar.f24022a && this.f24023b == bVar.f24023b;
    }

    public final int hashCode() {
        return this.f24022a ^ this.f24023b;
    }
}
