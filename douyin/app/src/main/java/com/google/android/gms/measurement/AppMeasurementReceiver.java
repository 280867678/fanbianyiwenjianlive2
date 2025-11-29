package com.google.android.gms.measurement;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.MainThread;
import androidx.legacy.content.WakefulBroadcastReceiver;
import com.google.android.gms.measurement.internal.r4;
import com.google.android.gms.measurement.internal.w4;

/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* loaded from: classes.dex */
public final class AppMeasurementReceiver extends WakefulBroadcastReceiver implements w4 {

    /* renamed from: d  reason: collision with root package name */
    private r4 f6407d;

    @Override // com.google.android.gms.measurement.internal.w4
    @MainThread
    public final void a(Context context, Intent intent) {
        WakefulBroadcastReceiver.b(context, intent);
    }

    @Override // android.content.BroadcastReceiver
    @MainThread
    public final void onReceive(Context context, Intent intent) {
        if (this.f6407d == null) {
            this.f6407d = new r4(this);
        }
        this.f6407d.a(context, intent);
    }

    @Override // com.google.android.gms.measurement.internal.w4
    public final BroadcastReceiver.PendingResult a() {
        return goAsync();
    }
}
