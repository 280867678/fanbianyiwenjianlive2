package com.google.android.exoplayer2.offline;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.upstream.DataSink;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DummyDataSource;
import com.google.android.exoplayer2.upstream.FileDataSource;
import com.google.android.exoplayer2.upstream.PriorityDataSource;
import com.google.android.exoplayer2.upstream.cache.Cache;
import com.google.android.exoplayer2.upstream.cache.CacheDataSink;
import com.google.android.exoplayer2.upstream.cache.CacheDataSource;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.PriorityTaskManager;

/* renamed from: com.google.android.exoplayer2.offline.e */
/* loaded from: classes.dex */
public final class DownloaderConstructorHelper {

    /* renamed from: a */
    private final Cache f15636a;

    /* renamed from: b */
    private final DataSource.AbstractC2486a f15637b;

    /* renamed from: c */
    private final DataSource.AbstractC2486a f15638c;

    /* renamed from: d */
    private final DataSink.AbstractC2485a f15639d;

    /* renamed from: e */
    private final PriorityTaskManager f15640e;

    public DownloaderConstructorHelper(Cache cache, DataSource.AbstractC2486a aVar) {
        this(cache, aVar, null, null, null);
    }

    public DownloaderConstructorHelper(Cache cache, DataSource.AbstractC2486a aVar, @Nullable DataSource.AbstractC2486a aVar2, @Nullable DataSink.AbstractC2485a aVar3, @Nullable PriorityTaskManager priorityTaskManager) {
        Assertions.m20406a(aVar);
        this.f15636a = cache;
        this.f15637b = aVar;
        this.f15638c = aVar2;
        this.f15639d = aVar3;
        this.f15640e = priorityTaskManager;
    }

    /* renamed from: a */
    public Cache m22323a() {
        return this.f15636a;
    }

    /* renamed from: b */
    public PriorityTaskManager m22321b() {
        PriorityTaskManager priorityTaskManager = this.f15640e;
        return priorityTaskManager != null ? priorityTaskManager : new PriorityTaskManager();
    }

    /* renamed from: a */
    public CacheDataSource m22322a(boolean z) {
        DataSource.AbstractC2486a aVar = this.f15638c;
        DataSource a = aVar != null ? aVar.mo20430a() : new FileDataSource();
        if (z) {
            return new CacheDataSource(this.f15636a, DummyDataSource.f18287a, a, null, 1, null);
        }
        DataSink.AbstractC2485a aVar2 = this.f15639d;
        DataSink a2 = aVar2 != null ? aVar2.mo20478a() : new CacheDataSink(this.f15636a, 2097152L);
        DataSource a3 = this.f15637b.mo20430a();
        PriorityTaskManager priorityTaskManager = this.f15640e;
        return new CacheDataSource(this.f15636a, priorityTaskManager == null ? a3 : new PriorityDataSource(a3, priorityTaskManager, -1000), a, a2, 1, null);
    }
}
