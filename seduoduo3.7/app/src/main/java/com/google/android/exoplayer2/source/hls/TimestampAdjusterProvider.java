package com.google.android.exoplayer2.source.hls;

import android.util.SparseArray;
import com.google.android.exoplayer2.util.TimestampAdjuster;

/* loaded from: classes.dex */
public final class TimestampAdjusterProvider {

    /* renamed from: a */
    public final SparseArray<TimestampAdjuster> f17451a = new SparseArray<>();

    /* renamed from: a */
    public TimestampAdjuster m27468a(int i) {
        TimestampAdjuster timestampAdjuster = this.f17451a.get(i);
        if (timestampAdjuster != null) {
            return timestampAdjuster;
        }
        TimestampAdjuster timestampAdjuster2 = new TimestampAdjuster(Long.MAX_VALUE);
        this.f17451a.put(i, timestampAdjuster2);
        return timestampAdjuster2;
    }

    /* renamed from: a */
    public void m27469a() {
        this.f17451a.clear();
    }
}
