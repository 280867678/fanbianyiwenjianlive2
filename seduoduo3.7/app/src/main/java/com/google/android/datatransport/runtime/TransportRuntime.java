package com.google.android.datatransport.runtime;

import android.content.Context;
import com.google.android.datatransport.Encoding;
import com.google.android.datatransport.TransportFactory;
import com.google.android.datatransport.TransportScheduleCallback;
import com.google.android.datatransport.runtime.scheduling.Scheduler;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.Uploader;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.WorkInitializer;
import com.google.android.datatransport.runtime.time.Clock;
import com.google.android.datatransport.runtime.time.Monotonic;
import com.google.android.datatransport.runtime.time.WallTime;
import java.util.Collections;
import java.util.Set;
import javax.inject.Inject;
import javax.inject.Singleton;

@Singleton
/* loaded from: classes.dex */
public class TransportRuntime implements TransportInternal {

    /* renamed from: a */
    public static volatile TransportRuntimeComponent f13497a;

    /* renamed from: b */
    public final Clock f13498b;

    /* renamed from: c */
    public final Clock f13499c;

    /* renamed from: d */
    public final Scheduler f13500d;

    /* renamed from: e */
    public final Uploader f13501e;

    @Inject
    public TransportRuntime(@WallTime Clock clock, @Monotonic Clock clock2, Scheduler scheduler, Uploader uploader, WorkInitializer workInitializer) {
        this.f13498b = clock;
        this.f13499c = clock2;
        this.f13500d = scheduler;
        this.f13501e = uploader;
        workInitializer.m30938a();
    }

    /* renamed from: a */
    public static void m31035a(Context context) {
        if (f13497a == null) {
            synchronized (TransportRuntime.class) {
                if (f13497a == null) {
                    f13497a = DaggerTransportRuntimeComponent.m31091c().mo31027a(context).build();
                }
            }
        }
    }

    /* renamed from: b */
    public TransportFactory m31030b(Destination destination) {
        return new TransportFactoryImpl(m31034a(destination), TransportContext.m31048a().mo31041a(destination.getName()).mo31040a(destination.getExtras()).mo31043a(), this);
    }

    /* renamed from: b */
    public Uploader m31031b() {
        return this.f13501e;
    }

    /* renamed from: a */
    public static TransportRuntime m31036a() {
        TransportRuntimeComponent transportRuntimeComponent = f13497a;
        if (transportRuntimeComponent != null) {
            return transportRuntimeComponent.mo31028b();
        }
        throw new IllegalStateException("Not initialized!");
    }

    /* renamed from: a */
    public static Set<Encoding> m31034a(Destination destination) {
        if (destination instanceof EncodedDestination) {
            return Collections.unmodifiableSet(((EncodedDestination) destination).mo31090a());
        }
        return Collections.singleton(Encoding.m31182a("proto"));
    }

    @Override // com.google.android.datatransport.runtime.TransportInternal
    /* renamed from: a */
    public void mo31032a(SendRequest sendRequest, TransportScheduleCallback transportScheduleCallback) {
        this.f13500d.mo30986a(sendRequest.mo31056f().m31047a(sendRequest.mo31059c().mo31178c()), m31033a(sendRequest), transportScheduleCallback);
    }

    /* renamed from: a */
    public final EventInternal m31033a(SendRequest sendRequest) {
        return EventInternal.m31087a().mo31074a(this.f13498b.mo30823a()).mo31065b(this.f13499c.mo30823a()).mo31071a(sendRequest.mo31055g()).mo31073a(new EncodedPayload(sendRequest.mo31060b(), sendRequest.m31058d())).mo31072a(sendRequest.mo31059c().mo31181a()).mo31075a();
    }
}
