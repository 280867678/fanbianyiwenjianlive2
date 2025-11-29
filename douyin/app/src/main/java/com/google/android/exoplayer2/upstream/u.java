package com.google.android.exoplayer2.upstream;

import com.google.android.exoplayer2.upstream.h;
import com.google.android.exoplayer2.util.PriorityTaskManager;

/* compiled from: PriorityDataSourceFactory.java */
/* loaded from: classes.dex */
public final class u implements h.a {

    /* renamed from: a  reason: collision with root package name */
    private final h.a f5603a;

    /* renamed from: b  reason: collision with root package name */
    private final PriorityTaskManager f5604b;

    /* renamed from: c  reason: collision with root package name */
    private final int f5605c;

    public u(h.a aVar, PriorityTaskManager priorityTaskManager, int i) {
        this.f5603a = aVar;
        this.f5604b = priorityTaskManager;
        this.f5605c = i;
    }

    @Override // com.google.android.exoplayer2.upstream.h.a
    public t b() {
        return new t(this.f5603a.b(), this.f5604b, this.f5605c);
    }
}
