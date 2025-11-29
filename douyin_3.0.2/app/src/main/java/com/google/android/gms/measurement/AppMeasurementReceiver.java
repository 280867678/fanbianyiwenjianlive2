package com.google.android.gms.measurement;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.MainThread;
import androidx.legacy.content.WakefulBroadcastReceiver;
import com.google.android.gms.measurement.internal.AbstractC3616ew;
import com.google.android.gms.measurement.internal.C3611er;

/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* loaded from: classes.dex */
public final class AppMeasurementReceiver extends WakefulBroadcastReceiver implements AbstractC3616ew {

    /* renamed from: a */
    private C3611er f20620a;

    @Override // android.content.BroadcastReceiver
    @MainThread
    public final void onReceive(Context context, Intent intent) {
        if (this.f20620a == null) {
            this.f20620a = new C3611er(this);
        }
        this.f20620a.m16383a(context, intent);
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3616ew
    @MainThread
    /* renamed from: a */
    public final void mo16365a(Context context, Intent intent) {
        m33520a_(context, intent);
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3616ew
    /* renamed from: a */
    public final BroadcastReceiver.PendingResult mo16366a() {
        return goAsync();
    }
}
