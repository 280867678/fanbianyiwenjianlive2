package com.google.android.gms.measurement;

import android.content.Context;
import android.content.Intent;
import androidx.annotation.MainThread;
import androidx.legacy.content.WakefulBroadcastReceiver;
import com.google.android.gms.measurement.internal.zzfs;
import com.google.android.gms.measurement.internal.zzft;

/* compiled from: com.google.android.gms:play-services-measurement@@17.5.0 */
/* loaded from: classes.dex */
public final class AppMeasurementReceiver extends WakefulBroadcastReceiver implements zzfs {

    /* renamed from: c */
    public zzft f21049c;

    @Override // com.google.android.gms.measurement.internal.zzfs
    @MainThread
    /* renamed from: a */
    public final void mo22452a(Context context, Intent intent) {
        WakefulBroadcastReceiver.m38267b(context, intent);
    }

    @Override // android.content.BroadcastReceiver
    @MainThread
    public final void onReceive(Context context, Intent intent) {
        if (this.f21049c == null) {
            this.f21049c = new zzft(this);
        }
        this.f21049c.m22450a(context, intent);
    }
}
