package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.AbstractC3408lz;

/* compiled from: com.google.android.gms:play-services-measurement-sdk@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.gf */
/* loaded from: classes.dex */
final class RunnableC3653gf implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ AbstractC3408lz f21053a;

    /* renamed from: b */
    private final /* synthetic */ zzan f21054b;

    /* renamed from: c */
    private final /* synthetic */ String f21055c;

    /* renamed from: d */
    private final /* synthetic */ AppMeasurementDynamiteService f21056d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3653gf(AppMeasurementDynamiteService appMeasurementDynamiteService, AbstractC3408lz lzVar, zzan zzanVar, String str) {
        this.f21056d = appMeasurementDynamiteService;
        this.f21053a = lzVar;
        this.f21054b = zzanVar;
        this.f21055c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f21056d.f20638a.m16311w().m16103a(this.f21053a, this.f21054b, this.f21055c);
    }
}
