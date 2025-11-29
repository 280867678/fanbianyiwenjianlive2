package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.util.SlidingPercentile;
import java.util.Comparator;

/* compiled from: lambda */
/* renamed from: com.google.android.exoplayer2.util.zm */
/* loaded from: classes6.dex */
public final /* synthetic */ class C2116zm implements Comparator {
    public static final /* synthetic */ C2116zm OooO0Oo = new C2116zm();

    private /* synthetic */ C2116zm() {
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int compare;
        compare = Float.compare(((SlidingPercentile.Sample) obj).value, ((SlidingPercentile.Sample) obj2).value);
        return compare;
    }
}
