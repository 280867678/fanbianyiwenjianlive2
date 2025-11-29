package com.google.android.gms.measurement;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import android.util.SparseArray;
import java.util.Objects;
import tencent.p021a1.WakefulBroadcastReceiver;
import tencent.p558r7.AbstractC4973r4;
import tencent.p558r7.C4866i5;
import tencent.p558r7.C4985s4;
import tencent.p558r7.C5068z3;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* loaded from: classes.dex */
public final class AppMeasurementReceiver extends WakefulBroadcastReceiver implements AbstractC4973r4 {

    /* renamed from: c */
    public C4985s4 f1933c;

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (this.f1933c == null) {
            this.f1933c = new C4985s4(this);
        }
        C4985s4 s4Var = this.f1933c;
        Objects.requireNonNull(s4Var);
        C5068z3 d = C4866i5.m4157u(context, null, null).mo4174d();
        if (intent == null) {
            d.f19581i.m3909a("Receiver called with null intent");
            return;
        }
        String action = intent.getAction();
        d.f19586n.m3908b("Local receiver got", action);
        if ("com.google.android.gms.measurement.UPLOAD".equals(action)) {
            Intent className = new Intent().setClassName(context, "com.google.android.gms.measurement.AppMeasurementService");
            className.setAction("com.google.android.gms.measurement.UPLOAD");
            d.f19586n.m3909a("Starting wakeful intent.");
            Objects.requireNonNull((AppMeasurementReceiver) s4Var.f19382a);
            SparseArray<PowerManager.WakeLock> sparseArray = WakefulBroadcastReceiver.f5291a;
            synchronized (sparseArray) {
                int i = WakefulBroadcastReceiver.f5292b;
                int i2 = i + 1;
                WakefulBroadcastReceiver.f5292b = i2;
                if (i2 <= 0) {
                    WakefulBroadcastReceiver.f5292b = 1;
                }
                className.putExtra("androidx.contentpager.content.wakelockid", i);
                ComponentName startService = context.startService(className);
                if (startService != null) {
                    PowerManager.WakeLock newWakeLock = ((PowerManager) context.getSystemService("power")).newWakeLock(1, "androidx.core:wake:" + startService.flattenToShortString());
                    newWakeLock.setReferenceCounted(false);
                    newWakeLock.acquire(60000L);
                    sparseArray.put(i, newWakeLock);
                }
            }
        } else if ("com.android.vending.INSTALL_REFERRER".equals(action)) {
            d.f19581i.m3909a("Install Referrer Broadcasts are deprecated");
        }
    }
}
