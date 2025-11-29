package com.google.android.gms.measurement;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.MainThread;
import com.google.android.gms.measurement.internal.r4;
import com.google.android.gms.measurement.internal.w4;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class AppMeasurementInstallReferrerReceiver extends BroadcastReceiver implements w4 {

    /* renamed from: a  reason: collision with root package name */
    private r4 f6406a;

    @Override // com.google.android.gms.measurement.internal.w4
    public final BroadcastReceiver.PendingResult a() {
        return goAsync();
    }

    @Override // com.google.android.gms.measurement.internal.w4
    public final void a(Context context, Intent intent) {
    }

    @Override // android.content.BroadcastReceiver
    @MainThread
    public final void onReceive(Context context, Intent intent) {
        if (this.f6406a == null) {
            this.f6406a = new r4(this);
        }
        this.f6406a.a(context, intent);
    }
}
