package com.google.android.gms.common.stats;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

@KeepForSdk
/* loaded from: classes.dex */
public abstract class StatsEvent extends AbstractSafeParcelable implements ReflectedParcelable {

    @KeepForSdk
    /* loaded from: classes.dex */
    public interface a {
        @KeepForSdk

        /* renamed from: a  reason: collision with root package name */
        public static final int f6068a = 7;
        @KeepForSdk

        /* renamed from: b  reason: collision with root package name */
        public static final int f6069b = 8;
    }

    public abstract int X();

    public abstract long Y();

    public abstract long Z();

    public abstract String a0();

    public String toString() {
        long Y = Y();
        int X = X();
        long Z = Z();
        String a0 = a0();
        StringBuilder sb = new StringBuilder(String.valueOf(a0).length() + 53);
        sb.append(Y);
        sb.append("\t");
        sb.append(X);
        sb.append("\t");
        sb.append(Z);
        sb.append(a0);
        return sb.toString();
    }
}
