package com.google.android.gms.measurement.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.internal.measurement.zzv;
import kotlinx.coroutines.C7025as;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.et */
/* loaded from: classes.dex */
final class RunnableC3976et implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ C3985fb f22906a;

    /* renamed from: b */
    private final /* synthetic */ long f22907b;

    /* renamed from: c */
    private final /* synthetic */ Bundle f22908c;

    /* renamed from: d */
    private final /* synthetic */ Context f22909d;

    /* renamed from: e */
    private final /* synthetic */ C3952dw f22910e;

    /* renamed from: f */
    private final /* synthetic */ BroadcastReceiver.PendingResult f22911f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3976et(C3974er erVar, C3985fb fbVar, long j, Bundle bundle, Context context, C3952dw dwVar, BroadcastReceiver.PendingResult pendingResult) {
        this.f22906a = fbVar;
        this.f22907b = j;
        this.f22908c = bundle;
        this.f22909d = context;
        this.f22910e = dwVar;
        this.f22911f = pendingResult;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long a = this.f22906a.m18911c().f22861h.m18983a();
        long j = this.f22907b;
        if (a > 0 && (j >= a || j <= 0)) {
            j = a - 1;
        }
        if (j > 0) {
            this.f22908c.putLong("click_timestamp", j);
        }
        this.f22908c.putString("_cis", "referrer broadcast");
        C3985fb.m18923a(this.f22909d, (zzv) null).m18906h().m18763a(C7025as.f35422c, "_cmp", this.f22908c);
        this.f22910e.m19016x().m19014a("Install campaign recorded");
        BroadcastReceiver.PendingResult pendingResult = this.f22911f;
        if (pendingResult != null) {
            pendingResult.finish();
        }
    }
}
