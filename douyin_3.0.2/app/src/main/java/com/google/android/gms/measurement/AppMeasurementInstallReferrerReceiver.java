package com.google.android.gms.measurement;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.MainThread;
import com.google.android.gms.measurement.internal.AbstractC3616ew;
import com.google.android.gms.measurement.internal.C3611er;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class AppMeasurementInstallReferrerReceiver extends BroadcastReceiver implements AbstractC3616ew {

    /* renamed from: a */
    private C3611er f20618a;

    @Override // com.google.android.gms.measurement.internal.AbstractC3616ew
    /* renamed from: a */
    public final void mo16365a(Context context, Intent intent) {
    }

    @Override // android.content.BroadcastReceiver
    @MainThread
    public final void onReceive(Context context, Intent intent) {
        if (this.f20618a == null) {
            this.f20618a = new C3611er(this);
        }
        this.f20618a.m16383a(context, intent);
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3616ew
    /* renamed from: a */
    public final BroadcastReceiver.PendingResult mo16366a() {
        return goAsync();
    }
}
