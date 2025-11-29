package cd;

import android.content.ComponentName;
import java.math.BigDecimal;
import rxc.internal.operators.CryptoBox;

/* renamed from: cd.̗̖̗̗̙̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
public final class C22728 {
    public final long time;
    public final float weight;

    /* renamed from: ̗̙̗̗̖̖̗  reason: not valid java name and contains not printable characters */
    public final ComponentName f68815;

    public C22728(String str, long j, float f) {
        this(ComponentName.unflattenFromString(str), j, f);
    }

    public C22728(ComponentName componentName, long j, float f) {
        this.f68815 = componentName;
        this.time = j;
        this.weight = f;
    }

    public int hashCode() {
        ComponentName componentName = this.f68815;
        int hashCode = componentName == null ? 0 : componentName.hashCode();
        long j = this.time;
        return ((((hashCode + 31) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + Float.floatToIntBits(this.weight);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C22728 r8 = (C22728) obj;
        ComponentName componentName = this.f68815;
        if (componentName == null) {
            if (r8.f68815 != null) {
                return false;
            }
        } else if (!componentName.equals(r8.f68815)) {
            return false;
        }
        return this.time == r8.time && Float.floatToIntBits(this.weight) == Float.floatToIntBits(r8.weight);
    }

    public String toString() {
        return CryptoBox.decrypt("BDBAA606328A389B") + CryptoBox.decrypt("1D3C6C16AEEAE78A724FDC8F6B6C60DA") + this.f68815 + CryptoBox.decrypt("C009A5AC969F8663") + this.time + CryptoBox.decrypt("B37577C5186A27416076BD9C5B704848") + new BigDecimal(this.weight) + CryptoBox.decrypt("AFC4242028B84ED7");
    }
}
