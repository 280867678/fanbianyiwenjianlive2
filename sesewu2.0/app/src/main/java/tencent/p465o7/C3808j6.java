package tencent.p465o7;

import java.io.Serializable;
import java.util.Arrays;
import javax.annotation.CheckForNull;
import tencent.p583s1.outline;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.o7.j6 */
/* loaded from: classes.dex */
public final class C3808j6 implements Serializable, AbstractC3763g6 {
    public final Object zza;

    public C3808j6(Object obj) {
        this.zza = obj;
    }

    @Override // tencent.p465o7.AbstractC3763g6
    /* renamed from: c */
    public final Object mo5443c() {
        return this.zza;
    }

    public final boolean equals(@CheckForNull Object obj) {
        if (!(obj instanceof C3808j6)) {
            return false;
        }
        Object obj2 = this.zza;
        Object obj3 = ((C3808j6) obj).zza;
        return obj2 == obj3 || obj2.equals(obj3);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.zza});
    }

    public final String toString() {
        String obj = this.zza.toString();
        return outline.m3652N(new StringBuilder(obj.length() + 22), "Suppliers.ofInstance(", obj, ")");
    }
}
