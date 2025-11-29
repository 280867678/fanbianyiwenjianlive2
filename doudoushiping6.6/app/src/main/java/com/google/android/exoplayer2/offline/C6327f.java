package com.google.android.exoplayer2.offline;

import android.support.annotation.AbstractC0209ag;
import com.google.android.exoplayer2.upstream.AbstractC6780g;
import com.google.android.exoplayer2.upstream.AbstractC6782h;
import com.google.android.exoplayer2.upstream.C6795q;
import com.google.android.exoplayer2.upstream.C6802u;
import com.google.android.exoplayer2.upstream.FileDataSource;
import com.google.android.exoplayer2.upstream.cache.C6755b;
import com.google.android.exoplayer2.upstream.cache.Cache;
import com.google.android.exoplayer2.upstream.cache.CacheDataSink;
import com.google.android.exoplayer2.util.C6808a;
import com.google.android.exoplayer2.util.PriorityTaskManager;

/* renamed from: com.google.android.exoplayer2.offline.f */
/* loaded from: classes4.dex */
public final class C6327f {

    /* renamed from: a */
    private final Cache f19774a;

    /* renamed from: b */
    private final AbstractC6782h.AbstractC6783a f19775b;

    /* renamed from: c */
    private final AbstractC6782h.AbstractC6783a f19776c;

    /* renamed from: d */
    private final AbstractC6780g.AbstractC6781a f19777d;

    /* renamed from: e */
    private final PriorityTaskManager f19778e;

    public C6327f(Cache cache, AbstractC6782h.AbstractC6783a aVar) {
        this(cache, aVar, null, null, null);
    }

    public C6327f(Cache cache, AbstractC6782h.AbstractC6783a aVar, @AbstractC0209ag AbstractC6782h.AbstractC6783a aVar2, @AbstractC0209ag AbstractC6780g.AbstractC6781a aVar3, @AbstractC0209ag PriorityTaskManager priorityTaskManager) {
        C6808a.m47828a(aVar);
        this.f19774a = cache;
        this.f19775b = aVar;
        this.f19776c = aVar2;
        this.f19777d = aVar3;
        this.f19778e = priorityTaskManager;
    }

    /* renamed from: a */
    public Cache m49743a() {
        return this.f19774a;
    }

    /* renamed from: b */
    public PriorityTaskManager m49741b() {
        PriorityTaskManager priorityTaskManager = this.f19778e;
        return priorityTaskManager != null ? priorityTaskManager : new PriorityTaskManager();
    }

    /* renamed from: a */
    public C6755b m49742a(boolean z) {
        AbstractC6782h.AbstractC6783a aVar = this.f19776c;
        AbstractC6782h a = aVar != null ? aVar.mo47852a() : new FileDataSource();
        if (z) {
            return new C6755b(this.f19774a, C6795q.f22436a, a, null, 1, null);
        }
        AbstractC6780g.AbstractC6781a aVar2 = this.f19777d;
        AbstractC6780g a2 = aVar2 != null ? aVar2.mo47909a() : new CacheDataSink(this.f19774a, 2097152L);
        AbstractC6782h a3 = this.f19775b.mo47852a();
        PriorityTaskManager priorityTaskManager = this.f19778e;
        return new C6755b(this.f19774a, priorityTaskManager == null ? a3 : new C6802u(a3, priorityTaskManager, -1000), a, a2, 1, null);
    }
}
