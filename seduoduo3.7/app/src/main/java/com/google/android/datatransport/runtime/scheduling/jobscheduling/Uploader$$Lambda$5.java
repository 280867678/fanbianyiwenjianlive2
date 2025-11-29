package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import com.google.android.datatransport.runtime.TransportContext;
import com.google.android.datatransport.runtime.synchronization.SynchronizationGuard;

/* loaded from: classes.dex */
public final /* synthetic */ class Uploader$$Lambda$5 implements SynchronizationGuard.CriticalSection {

    /* renamed from: a */
    public final Uploader f13601a;

    /* renamed from: b */
    public final TransportContext f13602b;

    /* renamed from: c */
    public final int f13603c;

    public Uploader$$Lambda$5(Uploader uploader, TransportContext transportContext, int i) {
        this.f13601a = uploader;
        this.f13602b = transportContext;
        this.f13603c = i;
    }

    /* renamed from: a */
    public static SynchronizationGuard.CriticalSection m30940a(Uploader uploader, TransportContext transportContext, int i) {
        return new Uploader$$Lambda$5(uploader, transportContext, i);
    }

    @Override // com.google.android.datatransport.runtime.synchronization.SynchronizationGuard.CriticalSection
    public Object execute() {
        return this.f13601a.f13585d.mo30932a(this.f13602b, this.f13603c + 1);
    }
}
