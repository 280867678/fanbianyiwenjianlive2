package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.google.android.datatransport.runtime.TransportContext;
import com.google.android.datatransport.runtime.backends.BackendRegistry;
import com.google.android.datatransport.runtime.backends.BackendRequest;
import com.google.android.datatransport.runtime.backends.BackendResponse;
import com.google.android.datatransport.runtime.backends.TransportBackend;
import com.google.android.datatransport.runtime.logging.Logging;
import com.google.android.datatransport.runtime.scheduling.persistence.EventStore;
import com.google.android.datatransport.runtime.scheduling.persistence.PersistedEvent;
import com.google.android.datatransport.runtime.synchronization.SynchronizationException;
import com.google.android.datatransport.runtime.synchronization.SynchronizationGuard;
import com.google.android.datatransport.runtime.time.Clock;
import com.google.android.datatransport.runtime.time.WallTime;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import javax.inject.Inject;

/* loaded from: classes.dex */
public class Uploader {

    /* renamed from: a */
    public final Context f13582a;

    /* renamed from: b */
    public final BackendRegistry f13583b;

    /* renamed from: c */
    public final EventStore f13584c;

    /* renamed from: d */
    public final WorkScheduler f13585d;

    /* renamed from: e */
    public final Executor f13586e;

    /* renamed from: f */
    public final SynchronizationGuard f13587f;

    /* renamed from: g */
    public final Clock f13588g;

    @Inject
    public Uploader(Context context, BackendRegistry backendRegistry, EventStore eventStore, WorkScheduler workScheduler, Executor executor, SynchronizationGuard synchronizationGuard, @WallTime Clock clock) {
        this.f13582a = context;
        this.f13583b = backendRegistry;
        this.f13584c = eventStore;
        this.f13585d = workScheduler;
        this.f13586e = executor;
        this.f13587f = synchronizationGuard;
        this.f13588g = clock;
    }

    /* renamed from: a */
    public boolean m30951a() {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.f13582a.getSystemService("connectivity")).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    /* renamed from: a */
    public void m30949a(TransportContext transportContext, int i, Runnable runnable) {
        this.f13586e.execute(Uploader$$Lambda$1.m30944a(this, transportContext, i, runnable));
    }

    /* renamed from: a */
    public static /* synthetic */ void m30946a(Uploader uploader, TransportContext transportContext, int i, Runnable runnable) {
        try {
            try {
                SynchronizationGuard synchronizationGuard = uploader.f13587f;
                EventStore eventStore = uploader.f13584c;
                eventStore.getClass();
                synchronizationGuard.mo30830a(Uploader$$Lambda$4.m30941a(eventStore));
                if (!uploader.m30951a()) {
                    uploader.f13587f.mo30830a(Uploader$$Lambda$5.m30940a(uploader, transportContext, i));
                } else {
                    uploader.m30950a(transportContext, i);
                }
            } catch (SynchronizationException unused) {
                uploader.f13585d.mo30932a(transportContext, i + 1);
            }
        } finally {
            runnable.run();
        }
    }

    /* renamed from: a */
    public void m30950a(TransportContext transportContext, int i) {
        BackendResponse backendResponse;
        TransportBackend a = this.f13583b.mo31007a(transportContext.mo31046b());
        Iterable<PersistedEvent> iterable = (Iterable) this.f13587f.mo30830a(Uploader$$Lambda$2.m30943a(this, transportContext));
        if (iterable.iterator().hasNext()) {
            if (a == null) {
                Logging.m30997a("Uploader", "Unknown backend for %s, deleting event batch for it...", transportContext);
                backendResponse = BackendResponse.m31019a();
            } else {
                ArrayList arrayList = new ArrayList();
                for (PersistedEvent persistedEvent : iterable) {
                    arrayList.add(persistedEvent.mo30910a());
                }
                backendResponse = a.mo31000a(BackendRequest.m31025a().mo31021a(arrayList).mo31020a(transportContext.mo31045c()).mo31022a());
            }
            this.f13587f.mo30830a(Uploader$$Lambda$3.m30942a(this, backendResponse, iterable, transportContext, i));
        }
    }

    /* renamed from: a */
    public static /* synthetic */ Object m30945a(Uploader uploader, BackendResponse backendResponse, Iterable iterable, TransportContext transportContext, int i) {
        if (backendResponse.mo31016c() == BackendResponse.Status.TRANSIENT_ERROR) {
            uploader.f13584c.mo30875b(iterable);
            uploader.f13585d.mo30932a(transportContext, i + 1);
            return null;
        }
        uploader.f13584c.mo30887a(iterable);
        if (backendResponse.mo31016c() == BackendResponse.Status.OK) {
            uploader.f13584c.mo30894a(transportContext, uploader.f13588g.mo30823a() + backendResponse.mo31017b());
        }
        if (!uploader.f13584c.mo30877b(transportContext)) {
            return null;
        }
        uploader.f13585d.mo30932a(transportContext, 1);
        return null;
    }
}
