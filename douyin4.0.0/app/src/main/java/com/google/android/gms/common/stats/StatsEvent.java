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
    public interface AbstractC3295a {
        @KeepForSdk

        /* renamed from: a */
        public static final int f21727a = 7;
        @KeepForSdk

        /* renamed from: b */
        public static final int f21728b = 8;
    }

    /* renamed from: a */
    public abstract long mo21125a();

    /* renamed from: b */
    public abstract int mo21124b();

    /* renamed from: c */
    public abstract long mo21123c();

    /* renamed from: d */
    public abstract String mo21122d();

    public String toString() {
        long a = mo21125a();
        int b = mo21124b();
        long c = mo21123c();
        String d = mo21122d();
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
