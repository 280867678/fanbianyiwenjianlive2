package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import com.google.android.datatransport.runtime.TransportContext;
import com.google.android.datatransport.runtime.backends.BackendResponse;
import com.google.android.datatransport.runtime.synchronization.SynchronizationGuard;

/* loaded from: classes.dex */
public final /* synthetic */ class Uploader$$Lambda$3 implements SynchronizationGuard.CriticalSection {

    /* renamed from: a */
    public final Uploader f13595a;

    /* renamed from: b */
    public final BackendResponse f13596b;

    /* renamed from: c */
    public final Iterable f13597c;

    /* renamed from: d */
    public final TransportContext f13598d;

    /* renamed from: e */
    public final int f13599e;

    public Uploader$$Lambda$3(Uploader uploader, BackendResponse backendResponse, Iterable iterable, TransportContext transportContext, int i) {
        this.f13595a = uploader;
        this.f13596b = backendResponse;
        this.f13597c = iterable;
        this.f13598d = transportContext;
        this.f13599e = i;
    }

    /* renamed from: a */
    public static SynchronizationGuard.CriticalSection m30942a(Uploader uploader, BackendResponse backendResponse, Iterable iterable, TransportContext transportContext, int i) {
        return new Uploader$$Lambda$3(uploader, backendResponse, iterable, transportContext, i);
    }

    @Override // com.google.android.datatransport.runtime.synchronization.SynchronizationGuard.CriticalSection
    public Object execute() {
        return Uploader.m30945a(this.f13595a, this.f13596b, this.f13597c, this.f13598d, this.f13599e);
    }
}
