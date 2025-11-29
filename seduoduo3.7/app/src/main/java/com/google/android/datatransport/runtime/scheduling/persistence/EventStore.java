package com.google.android.datatransport.runtime.scheduling.persistence;

import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.google.android.datatransport.runtime.EventInternal;
import com.google.android.datatransport.runtime.TransportContext;
import java.io.Closeable;

@WorkerThread
/* loaded from: classes.dex */
public interface EventStore extends Closeable {
    /* renamed from: P */
    int mo30906P();

    /* renamed from: Q */
    Iterable<TransportContext> mo30905Q();

    /* renamed from: a */
    long mo30895a(TransportContext transportContext);

    @Nullable
    /* renamed from: a */
    PersistedEvent mo30893a(TransportContext transportContext, EventInternal eventInternal);

    /* renamed from: a */
    void mo30894a(TransportContext transportContext, long j);

    /* renamed from: a */
    void mo30887a(Iterable<PersistedEvent> iterable);

    /* renamed from: b */
    void mo30875b(Iterable<PersistedEvent> iterable);

    /* renamed from: b */
    boolean mo30877b(TransportContext transportContext);

    /* renamed from: c */
    Iterable<PersistedEvent> mo30868c(TransportContext transportContext);
}
