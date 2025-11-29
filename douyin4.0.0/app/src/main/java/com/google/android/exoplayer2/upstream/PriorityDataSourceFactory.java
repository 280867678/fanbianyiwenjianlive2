package com.google.android.exoplayer2.upstream;

import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.util.PriorityTaskManager;

/* renamed from: com.google.android.exoplayer2.upstream.u */
/* loaded from: classes.dex */
public final class PriorityDataSourceFactory implements DataSource.AbstractC2848a {

    /* renamed from: a */
    private final DataSource.AbstractC2848a f20325a;

    /* renamed from: b */
    private final PriorityTaskManager f20326b;

    /* renamed from: c */
    private final int f20327c;

    public PriorityDataSourceFactory(DataSource.AbstractC2848a aVar, PriorityTaskManager priorityTaskManager, int i) {
        this.f20325a = aVar;
        this.f20326b = priorityTaskManager;
        this.f20327c = i;
    }

    /* renamed from: b */
    public PriorityDataSource mo23015a() {
        return new PriorityDataSource(this.f20325a.mo23015a(), this.f20326b, this.f20327c);
    }
}
