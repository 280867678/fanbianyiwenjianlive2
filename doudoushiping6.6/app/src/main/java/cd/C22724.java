package cd;

import android.content.pm.ResolveInfo;
import java.math.BigDecimal;
import rxc.internal.operators.CryptoBox;

/* renamed from: cd.̗̖̗̗̗̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
public final class C22724 implements Comparable<C22724> {
    public final ResolveInfo resolveInfo;
    public float weight;

    public C22724(ResolveInfo resolveInfo) {
        this.resolveInfo = resolveInfo;
    }

    public int hashCode() {
        return Float.floatToIntBits(this.weight) + 31;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && Float.floatToIntBits(this.weight) == Float.floatToIntBits(((C22724) obj).weight);
    }

    /* renamed from: ̗ */
    public int compareTo(C22724 r2) {
        return Float.floatToIntBits(r2.weight) - Float.floatToIntBits(this.weight);
    }

    public String toString() {
        return CryptoBox.decrypt("BDBAA606328A389B") + CryptoBox.decrypt("A957E0517B2CF51CF393A950A80B267F") + this.resolveInfo.toString() + CryptoBox.decrypt("B37577C5186A27416076BD9C5B704848") + new BigDecimal(this.weight) + CryptoBox.decrypt("AFC4242028B84ED7");
    }
}
