package tencent.p465o7;

import javax.annotation.CheckForNull;
import tencent.p583s1.outline;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.o7.f6 */
/* loaded from: classes.dex */
public final class C3748f6 extends AbstractC3733e6 {
    private final Object zza;

    public C3748f6(Object obj) {
        this.zza = obj;
    }

    @Override // tencent.p465o7.AbstractC3733e6
    /* renamed from: a */
    public final Object mo6193a() {
        return this.zza;
    }

    @Override // tencent.p465o7.AbstractC3733e6
    /* renamed from: b */
    public final boolean mo6192b() {
        return true;
    }

    public final boolean equals(@CheckForNull Object obj) {
        if (obj instanceof C3748f6) {
            return this.zza.equals(((C3748f6) obj).zza);
        }
        return false;
    }

    public final int hashCode() {
        return this.zza.hashCode() + 1502476572;
    }

    public final String toString() {
        String obj = this.zza.toString();
        return outline.m3652N(new StringBuilder(obj.length() + 13), "Optional.of(", obj, ")");
    }
}
