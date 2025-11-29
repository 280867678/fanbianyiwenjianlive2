package com.google.android.exoplayer2;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.a;

/* compiled from: SeekParameters.java */
/* loaded from: classes.dex */
public final class y {

    /* renamed from: c  reason: collision with root package name */
    public static final y f5722c = new y(0, 0);

    /* renamed from: d  reason: collision with root package name */
    public static final y f5723d = new y(Long.MAX_VALUE, Long.MAX_VALUE);
    public static final y e = new y(Long.MAX_VALUE, 0);
    public static final y f = new y(0, Long.MAX_VALUE);
    public static final y g = f5722c;

    /* renamed from: a  reason: collision with root package name */
    public final long f5724a;

    /* renamed from: b  reason: collision with root package name */
    public final long f5725b;

    public y(long j, long j2) {
        boolean z = true;
        a.a(j >= 0);
        a.a(j2 < 0 ? false : z);
        this.f5724a = j;
        this.f5725b = j2;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || y.class != obj.getClass()) {
            return false;
        }
        y yVar = (y) obj;
        return this.f5724a == yVar.f5724a && this.f5725b == yVar.f5725b;
    }

    public int hashCode() {
        return (((int) this.f5724a) * 31) + ((int) this.f5725b);
    }
}
