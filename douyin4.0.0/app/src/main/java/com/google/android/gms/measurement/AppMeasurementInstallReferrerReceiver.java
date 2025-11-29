package com.google.android.gms.measurement;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.MainThread;
import com.google.android.gms.measurement.internal.AbstractC3979ew;
import com.google.android.gms.measurement.internal.C3974er;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class AppMeasurementInstallReferrerReceiver extends BroadcastReceiver implements AbstractC3979ew {

    /* renamed from: a */
    private C3974er f22644a;

    @Override // com.google.android.gms.measurement.internal.AbstractC3979ew
    /* renamed from: a */
    public final void mo18950a(Context context, Intent intent) {
    }

    @Override // android.content.BroadcastReceiver
    @MainThread
    public final void onReceive(Context context, Intent intent) {
        if (this.f22644a == null) {
            this.f22644a = new C3974er(this);
        }
        this.f22644a.m18968a(context, intent);
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3979ew
    /* renamed from: a */
    public final BroadcastReceiver.PendingResult mo18951a() {
        return goAsync();
    }
}
