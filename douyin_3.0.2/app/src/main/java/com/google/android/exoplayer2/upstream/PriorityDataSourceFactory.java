package com.google.android.exoplayer2.upstream;

import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.util.PriorityTaskManager;

/* renamed from: com.google.android.exoplayer2.upstream.u */
/* loaded from: classes.dex */
public final class PriorityDataSourceFactory implements DataSource.AbstractC2486a {

    /* renamed from: a */
    private final DataSource.AbstractC2486a f18299a;

    /* renamed from: b */
    private final PriorityTaskManager f18300b;

    /* renamed from: c */
    private final int f18301c;

    public PriorityDataSourceFactory(DataSource.AbstractC2486a aVar, PriorityTaskManager priorityTaskManager, int i) {
        this.f18299a = aVar;
        this.f18300b = priorityTaskManager;
        this.f18301c = i;
    }

    /* renamed from: b */
    public PriorityDataSource mo20430a() {
        return new PriorityDataSource(this.f18299a.mo20430a(), this.f18300b, this.f18301c);
    }
}
