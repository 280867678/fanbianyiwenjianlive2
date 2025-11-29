package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.util.SlidingPercentile;
import java.util.Comparator;

/* compiled from: lambda */
/* renamed from: com.google.android.exoplayer2.util.ym */
/* loaded from: classes6.dex */
public final /* synthetic */ class C2080ym implements Comparator {
    public static final /* synthetic */ C2080ym OooO0Oo = new C2080ym();

    private /* synthetic */ C2080ym() {
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return SlidingPercentile.OooO00o((SlidingPercentile.Sample) obj, (SlidingPercentile.Sample) obj2);
    }
}
