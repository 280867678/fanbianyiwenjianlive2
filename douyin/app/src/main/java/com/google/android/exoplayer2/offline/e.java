package com.google.android.exoplayer2.offline;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.upstream.FileDataSource;
import com.google.android.exoplayer2.upstream.cache.Cache;
import com.google.android.exoplayer2.upstream.cache.CacheDataSink;
import com.google.android.exoplayer2.upstream.cache.CacheDataSource;
import com.google.android.exoplayer2.upstream.g;
import com.google.android.exoplayer2.upstream.h;
import com.google.android.exoplayer2.upstream.p;
import com.google.android.exoplayer2.upstream.t;
import com.google.android.exoplayer2.util.PriorityTaskManager;
import com.google.android.exoplayer2.util.a;

/* compiled from: DownloaderConstructorHelper.java */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: a  reason: collision with root package name */
    private final Cache f5014a;

    /* renamed from: b  reason: collision with root package name */
    private final h.a f5015b;

    /* renamed from: c  reason: collision with root package name */
    private final h.a f5016c;

    /* renamed from: d  reason: collision with root package name */
    private final g.a f5017d;
    private final PriorityTaskManager e;

    public e(Cache cache, h.a aVar) {
        this(cache, aVar, null, null, null);
    }

    public Cache a() {
        return this.f5014a;
    }

    public PriorityTaskManager b() {
        PriorityTaskManager priorityTaskManager = this.e;
        return priorityTaskManager != null ? priorityTaskManager : new PriorityTaskManager();
    }

    public e(Cache cache, h.a aVar, @Nullable h.a aVar2, @Nullable g.a aVar3, @Nullable PriorityTaskManager priorityTaskManager) {
        a.a(aVar);
        this.f5014a = cache;
        this.f5015b = aVar;
        this.f5016c = aVar2;
        this.f5017d = aVar3;
        this.e = priorityTaskManager;
    }

    public CacheDataSource a(boolean z) {
        h.a aVar = this.f5016c;
        h b2 = aVar != null ? aVar.b() : new FileDataSource();
        if (z) {
            return new CacheDataSource(this.f5014a, p.f5593b, b2, null, 1, null);
        }
        g.a aVar2 = this.f5017d;
        g a2 = aVar2 != null ? aVar2.a() : new CacheDataSink(this.f5014a, 2097152L);
        h b3 = this.f5015b.b();
        PriorityTaskManager priorityTaskManager = this.e;
        return new CacheDataSource(this.f5014a, priorityTaskManager == null ? b3 : new t(b3, priorityTaskManager, -1000), b2, a2, 1, null);
    }
}
