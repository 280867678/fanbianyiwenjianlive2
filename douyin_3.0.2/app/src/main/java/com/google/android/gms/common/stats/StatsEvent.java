package com.google.android.gms.common.stats;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

@KeepForSdk
/* loaded from: classes.dex */
public abstract class StatsEvent extends AbstractSafeParcelable implements ReflectedParcelable {

    @KeepForSdk
    /* renamed from: com.google.android.gms.common.stats.StatsEvent$a */
    /* loaded from: classes.dex */
    public interface AbstractC2932a {
        @KeepForSdk

        /* renamed from: a */
        public static final int f19701a = 7;
        @KeepForSdk

        /* renamed from: b */
        public static final int f19702b = 8;
    }

    /* renamed from: a */
    public abstract long mo18540a();

    /* renamed from: b */
    public abstract int mo18539b();

    /* renamed from: c */
    public abstract long mo18538c();

    /* renamed from: d */
    public abstract String mo18537d();

    public String toString() {
        long a = mo18540a();
        int b = mo18539b();
        long c = mo18538c();
        String d = mo18537d();
        StringBuilder sb = new StringBuilder(String.valueOf(d).length() + 53);
        sb.append(a);
        sb.append("\t");
        sb.append(b);
        sb.append("\t");
        sb.append(c);
        sb.append(d);
        return sb.toString();
    }
}
