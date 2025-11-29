package com.google.android.exoplayer2.upstream;

import com.google.android.exoplayer2.upstream.AbstractC6782h;
import com.google.android.exoplayer2.util.PriorityTaskManager;

/* renamed from: com.google.android.exoplayer2.upstream.v */
/* loaded from: classes4.dex */
public final class C6803v implements AbstractC6782h.AbstractC6783a {

    /* renamed from: a */
    private final AbstractC6782h.AbstractC6783a f22448a;

    /* renamed from: b */
    private final PriorityTaskManager f22449b;

    /* renamed from: c */
    private final int f22450c;

    public C6803v(AbstractC6782h.AbstractC6783a aVar, PriorityTaskManager priorityTaskManager, int i) {
        this.f22448a = aVar;
        this.f22449b = priorityTaskManager;
        this.f22450c = i;
    }

    /* renamed from: b */
    public C6802u mo47852a() {
        return new C6802u(this.f22448a.mo47852a(), this.f22449b, this.f22450c);
    }
}
