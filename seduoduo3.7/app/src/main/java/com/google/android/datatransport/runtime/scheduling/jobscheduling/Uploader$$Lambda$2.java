package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import com.google.android.datatransport.runtime.TransportContext;
import com.google.android.datatransport.runtime.synchronization.SynchronizationGuard;

/* loaded from: classes.dex */
public final /* synthetic */ class Uploader$$Lambda$2 implements SynchronizationGuard.CriticalSection {

    /* renamed from: a */
    public final Uploader f13593a;

    /* renamed from: b */
    public final TransportContext f13594b;

    public Uploader$$Lambda$2(Uploader uploader, TransportContext transportContext) {
        this.f13593a = uploader;
        this.f13594b = transportContext;
    }

    /* renamed from: a */
    public static SynchronizationGuard.CriticalSection m30943a(Uploader uploader, TransportContext transportContext) {
        return new Uploader$$Lambda$2(uploader, transportContext);
    }

    @Override // com.google.android.datatransport.runtime.synchronization.SynchronizationGuard.CriticalSection
    public Object execute() {
        Iterable c;
        c = this.f13593a.f13584c.mo30868c(this.f13594b);
        return c;
    }
}
