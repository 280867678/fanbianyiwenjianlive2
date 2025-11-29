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
    private final Cache f17662a;

    /* renamed from: b */
    private final DataSource.AbstractC2848a f17663b;

    /* renamed from: c */
    private final DataSource.AbstractC2848a f17664c;

    /* renamed from: d */
    private final DataSink.AbstractC2847a f17665d;

    /* renamed from: e */
    private final PriorityTaskManager f17666e;

    public DownloaderConstructorHelper(Cache cache, DataSource.AbstractC2848a aVar) {
        this(cache, aVar, null, null, null);
    }

    public DownloaderConstructorHelper(Cache cache, DataSource.AbstractC2848a aVar, @Nullable DataSource.AbstractC2848a aVar2, @Nullable DataSink.AbstractC2847a aVar3, @Nullable PriorityTaskManager priorityTaskManager) {
        Assertions.m22991a(aVar);
        this.f17662a = cache;
        this.f17663b = aVar;
        this.f17664c = aVar2;
        this.f17665d = aVar3;
        this.f17666e = priorityTaskManager;
    }

    /* renamed from: a */
    public Cache m24908a() {
        return this.f17662a;
    }

    /* renamed from: b */
    public PriorityTaskManager m24906b() {
        PriorityTaskManager priorityTaskManager = this.f17666e;
        return priorityTaskManager != null ? priorityTaskManager : new PriorityTaskManager();
    }

    /* renamed from: a */
    public CacheDataSource m24907a(boolean z) {
        DataSource.AbstractC2848a aVar = this.f17664c;
        DataSource a = aVar != null ? aVar.mo23015a() : new FileDataSource();
        if (z) {
            return new CacheDataSource(this.f17662a, DummyDataSource.f20313a, a, null, 1, null);
        }
        DataSink.AbstractC2847a aVar2 = this.f17665d;
        DataSink a2 = aVar2 != null ? aVar2.mo23063a() : new CacheDataSink(this.f17662a, 2097152L);
        DataSource a3 = this.f17663b.mo23015a();
        PriorityTaskManager priorityTaskManager = this.f17666e;
        return new CacheDataSource(this.f17662a, priorityTaskManager == null ? a3 : new PriorityDataSource(a3, priorityTaskManager, -1000), a, a2, 1, null);
    }
}
