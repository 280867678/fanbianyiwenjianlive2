package com.google.zxing;

/* loaded from: classes2.dex */
public final class Dimension {

    /* renamed from: a */
    public final int f27985a;

    /* renamed from: b */
    public final int f27986b;

    public boolean equals(Object obj) {
        if (!(obj instanceof Dimension)) {
            return false;
        }
        Dimension dimension = (Dimension) obj;
        return this.f27985a == dimension.f27985a && this.f27986b == dimension.f27986b;
    }

    public int hashCode() {
        return (this.f27985a * 32713) + this.f27986b;
    }

    public String toString() {
        return this.f27985a + "x" + this.f27986b;
    }
}
