package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.AbstractC3408lz;

/* compiled from: com.google.android.gms:play-services-measurement-sdk@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.ih */
/* loaded from: classes.dex */
final class RunnableC3709ih implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ AbstractC3408lz f21227a;

    /* renamed from: b */
    private final /* synthetic */ String f21228b;

    /* renamed from: c */
    private final /* synthetic */ String f21229c;

    /* renamed from: d */
    private final /* synthetic */ AppMeasurementDynamiteService f21230d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3709ih(AppMeasurementDynamiteService appMeasurementDynamiteService, AbstractC3408lz lzVar, String str, String str2) {
        this.f21230d = appMeasurementDynamiteService;
        this.f21227a = lzVar;
        this.f21228b = str;
        this.f21229c = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f21230d.f20638a.m16311w().m16102a(this.f21227a, this.f21228b, this.f21229c);
    }
}
