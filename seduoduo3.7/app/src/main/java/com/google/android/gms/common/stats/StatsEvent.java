package com.google.android.gms.common.stats;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

@KeepForSdk
/* loaded from: classes.dex */
public abstract class StatsEvent extends AbstractSafeParcelable implements ReflectedParcelable {

    @KeepForSdk
    /* loaded from: classes.dex */
    public interface Types {
    }

    /* renamed from: a */
    public abstract int mo24771a();

    /* renamed from: e */
    public abstract long mo24770e();

    /* renamed from: h */
    public abstract long mo24769h();

    /* renamed from: i */
    public abstract String mo24768i();

    public String toString() {
        long e = mo24770e();
        int a = mo24771a();
        long h = mo24769h();
        String i = mo24768i();
        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 53);
        sb.append(e);
        sb.append("\t");
        sb.append(a);
        sb.append("\t");
        sb.append(h);
        sb.append(i);
        return sb.toString();
    }
}
