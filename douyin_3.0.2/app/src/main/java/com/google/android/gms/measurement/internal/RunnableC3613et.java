package com.google.android.gms.measurement.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.internal.measurement.zzv;
import kotlinx.coroutines.Debug;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.et */
/* loaded from: classes.dex */
final class RunnableC3613et implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ C3622fb f20880a;

    /* renamed from: b */
    private final /* synthetic */ long f20881b;

    /* renamed from: c */
    private final /* synthetic */ Bundle f20882c;

    /* renamed from: d */
    private final /* synthetic */ Context f20883d;

    /* renamed from: e */
    private final /* synthetic */ C3589dw f20884e;

    /* renamed from: f */
    private final /* synthetic */ BroadcastReceiver.PendingResult f20885f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3613et(C3611er erVar, C3622fb fbVar, long j, Bundle bundle, Context context, C3589dw dwVar, BroadcastReceiver.PendingResult pendingResult) {
        this.f20880a = fbVar;
        this.f20881b = j;
        this.f20882c = bundle;
        this.f20883d = context;
        this.f20884e = dwVar;
        this.f20885f = pendingResult;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long a = this.f20880a.m16326c().f20835h.m16398a();
        long j = this.f20881b;
        if (a > 0 && (j >= a || j <= 0)) {
            j = a - 1;
        }
        if (j > 0) {
            this.f20882c.putLong("click_timestamp", j);
        }
        this.f20882c.putString("_cis", "referrer broadcast");
        C3622fb.m16338a(this.f20883d, (zzv) null).m16321h().m16178a(Debug.f31904c, "_cmp", this.f20882c);
        this.f20884e.m16431x().m16429a("Install campaign recorded");
        BroadcastReceiver.PendingResult pendingResult = this.f20885f;
        if (pendingResult != null) {
            pendingResult.finish();
        }
    }
}
