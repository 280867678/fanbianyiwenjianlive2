package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import com.google.android.datatransport.runtime.scheduling.persistence.EventStore;
import com.google.android.datatransport.runtime.synchronization.SynchronizationGuard;

/* loaded from: classes.dex */
public final /* synthetic */ class Uploader$$Lambda$4 implements SynchronizationGuard.CriticalSection {

    /* renamed from: a */
    public final EventStore f13600a;

    public Uploader$$Lambda$4(EventStore eventStore) {
        this.f13600a = eventStore;
    }

    /* renamed from: a */
    public static SynchronizationGuard.CriticalSection m30941a(EventStore eventStore) {
        return new Uploader$$Lambda$4(eventStore);
    }

    @Override // com.google.android.datatransport.runtime.synchronization.SynchronizationGuard.CriticalSection
    public Object execute() {
        return Integer.valueOf(this.f13600a.mo30906P());
    }
}
