package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.AbstractC3771lz;

/* compiled from: com.google.android.gms:play-services-measurement-sdk@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.gf */
/* loaded from: classes.dex */
final class RunnableC4016gf implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ AbstractC3771lz f23079a;

    /* renamed from: b */
    private final /* synthetic */ zzan f23080b;

    /* renamed from: c */
    private final /* synthetic */ String f23081c;

    /* renamed from: d */
    private final /* synthetic */ AppMeasurementDynamiteService f23082d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC4016gf(AppMeasurementDynamiteService appMeasurementDynamiteService, AbstractC3771lz lzVar, zzan zzanVar, String str) {
        this.f23082d = appMeasurementDynamiteService;
        this.f23079a = lzVar;
        this.f23080b = zzanVar;
        this.f23081c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f23082d.f22664a.m18896w().m18688a(this.f23079a, this.f23080b, this.f23081c);
    }
}
