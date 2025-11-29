package com.google.android.exoplayer2.source.hls;

import android.util.SparseArray;
import com.google.android.exoplayer2.util.y;

/* compiled from: TimestampAdjusterProvider.java */
/* loaded from: classes.dex */
public final class o {

    /* renamed from: a  reason: collision with root package name */
    private final SparseArray<y> f5248a = new SparseArray<>();

    public y a(int i) {
        y yVar = this.f5248a.get(i);
        if (yVar != null) {
            return yVar;
        }
        y yVar2 = new y(Long.MAX_VALUE);
        this.f5248a.put(i, yVar2);
        return yVar2;
    }

    public void a() {
        this.f5248a.clear();
    }
}
