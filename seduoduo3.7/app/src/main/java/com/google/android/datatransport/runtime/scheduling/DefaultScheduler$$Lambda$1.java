package com.google.android.datatransport.runtime.scheduling;

import com.google.android.datatransport.TransportScheduleCallback;
import com.google.android.datatransport.runtime.EventInternal;
import com.google.android.datatransport.runtime.TransportContext;

/* loaded from: classes.dex */
public final /* synthetic */ class DefaultScheduler$$Lambda$1 implements Runnable {

    /* renamed from: a */
    public final DefaultScheduler f13540a;

    /* renamed from: b */
    public final TransportContext f13541b;

    /* renamed from: c */
    public final TransportScheduleCallback f13542c;

    /* renamed from: d */
    public final EventInternal f13543d;

    public DefaultScheduler$$Lambda$1(DefaultScheduler defaultScheduler, TransportContext transportContext, TransportScheduleCallback transportScheduleCallback, EventInternal eventInternal) {
        this.f13540a = defaultScheduler;
        this.f13541b = transportContext;
        this.f13542c = transportScheduleCallback;
        this.f13543d = eventInternal;
    }

    /* renamed from: a */
    public static Runnable m30989a(DefaultScheduler defaultScheduler, TransportContext transportContext, TransportScheduleCallback transportScheduleCallback, EventInternal eventInternal) {
        return new DefaultScheduler$$Lambda$1(defaultScheduler, transportContext, transportScheduleCallback, eventInternal);
    }

    @Override // java.lang.Runnable
    public void run() {
        DefaultScheduler.m30991a(this.f13540a, this.f13541b, this.f13542c, this.f13543d);
    }
}
