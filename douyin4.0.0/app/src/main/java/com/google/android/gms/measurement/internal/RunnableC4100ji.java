package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.AbstractC3771lz;

/* compiled from: com.google.android.gms:play-services-measurement-sdk@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.ji */
/* loaded from: classes.dex */
final class RunnableC4100ji implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ AbstractC3771lz f23315a;

    /* renamed from: b */
    private final /* synthetic */ String f23316b;

    /* renamed from: c */
    private final /* synthetic */ String f23317c;

    /* renamed from: d */
    private final /* synthetic */ boolean f23318d;

    /* renamed from: e */
    private final /* synthetic */ AppMeasurementDynamiteService f23319e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC4100ji(AppMeasurementDynamiteService appMeasurementDynamiteService, AbstractC3771lz lzVar, String str, String str2, boolean z) {
        this.f23319e = appMeasurementDynamiteService;
        this.f23315a = lzVar;
        this.f23316b = str;
        this.f23317c = str2;
        this.f23318d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f23319e.f22664a.m18896w().m18686a(this.f23315a, this.f23316b, this.f23317c, this.f23318d);
    }
}
