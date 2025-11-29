package com.google.android.datatransport.runtime.scheduling;

import com.google.android.datatransport.runtime.EventInternal;
import com.google.android.datatransport.runtime.TransportContext;
import com.google.android.datatransport.runtime.synchronization.SynchronizationGuard;

/* loaded from: classes.dex */
public final /* synthetic */ class DefaultScheduler$$Lambda$2 implements SynchronizationGuard.CriticalSection {

    /* renamed from: a */
    public final DefaultScheduler f13544a;

    /* renamed from: b */
    public final TransportContext f13545b;

    /* renamed from: c */
    public final EventInternal f13546c;

    public DefaultScheduler$$Lambda$2(DefaultScheduler defaultScheduler, TransportContext transportContext, EventInternal eventInternal) {
        this.f13544a = defaultScheduler;
        this.f13545b = transportContext;
        this.f13546c = eventInternal;
    }

    /* renamed from: a */
    public static SynchronizationGuard.CriticalSection m30988a(DefaultScheduler defaultScheduler, TransportContext transportContext, EventInternal eventInternal) {
        return new DefaultScheduler$$Lambda$2(defaultScheduler, transportContext, eventInternal);
    }

    @Override // com.google.android.datatransport.runtime.synchronization.SynchronizationGuard.CriticalSection
    public Object execute() {
        return DefaultScheduler.m30990a(this.f13544a, this.f13545b, this.f13546c);
    }
}
