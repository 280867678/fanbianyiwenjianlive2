package com.google.android.datatransport.runtime.scheduling.persistence;

import com.google.android.datatransport.runtime.EventInternal;
import com.google.android.datatransport.runtime.TransportContext;

/* loaded from: classes.dex */
public abstract class PersistedEvent {
    /* renamed from: a */
    public static PersistedEvent m30909a(long j, TransportContext transportContext, EventInternal eventInternal) {
        return new AutoValue_PersistedEvent(j, transportContext, eventInternal);
    }

    /* renamed from: a */
    public abstract EventInternal mo30910a();

    /* renamed from: b */
    public abstract long mo30908b();

    /* renamed from: c */
    public abstract TransportContext mo30907c();
}
