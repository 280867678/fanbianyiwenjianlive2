package com.google.android.gms.measurement;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.MainThread;
import androidx.legacy.content.WakefulBroadcastReceiver;
import com.google.android.gms.measurement.internal.AbstractC3979ew;
import com.google.android.gms.measurement.internal.C3974er;

/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* loaded from: classes.dex */
public final class AppMeasurementReceiver extends WakefulBroadcastReceiver implements AbstractC3979ew {

    /* renamed from: a */
    private C3974er f22646a;

    @Override // android.content.BroadcastReceiver
    @MainThread
    public final void onReceive(Context context, Intent intent) {
        if (this.f22646a == null) {
            this.f22646a = new C3974er(this);
        }
        this.f22646a.m18968a(context, intent);
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3979ew
    @MainThread
    /* renamed from: a */
    public final void mo18950a(Context context, Intent intent) {
        m37201a_(context, intent);
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3979ew
    /* renamed from: a */
    public final BroadcastReceiver.PendingResult mo18951a() {
        return goAsync();
    }
}
