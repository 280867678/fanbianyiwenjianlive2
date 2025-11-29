package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.AbstractC3771lz;

/* compiled from: com.google.android.gms:play-services-measurement-sdk@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.ih */
/* loaded from: classes.dex */
final class RunnableC4072ih implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ AbstractC3771lz f23253a;

    /* renamed from: b */
    private final /* synthetic */ String f23254b;

    /* renamed from: c */
    private final /* synthetic */ String f23255c;

    /* renamed from: d */
    private final /* synthetic */ AppMeasurementDynamiteService f23256d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC4072ih(AppMeasurementDynamiteService appMeasurementDynamiteService, AbstractC3771lz lzVar, String str, String str2) {
        this.f23256d = appMeasurementDynamiteService;
        this.f23253a = lzVar;
        this.f23254b = str;
        this.f23255c = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f23256d.f22664a.m18896w().m18687a(this.f23253a, this.f23254b, this.f23255c);
    }
}
