package com.google.android.exoplayer2.source.hls;

import android.util.SparseArray;
import com.google.android.exoplayer2.util.TimestampAdjuster;

/* renamed from: com.google.android.exoplayer2.source.hls.o */
/* loaded from: classes.dex */
public final class TimestampAdjusterProvider {

    /* renamed from: a */
    private final SparseArray<TimestampAdjuster> f16428a = new SparseArray<>();

    /* renamed from: a */
    public TimestampAdjuster m21711a(int i) {
        TimestampAdjuster yVar = this.f16428a.get(i);
        if (yVar != null) {
            return yVar;
        }
        TimestampAdjuster yVar2 = new TimestampAdjuster(Long.MAX_VALUE);
        this.f16428a.put(i, yVar2);
        return yVar2;
    }

    /* renamed from: a */
    public void m21712a() {
        this.f16428a.clear();
    }
}
