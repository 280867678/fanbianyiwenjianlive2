package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import androidx.annotation.MainThread;
import com.google.android.gms.common.internal.Preconditions;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzft {

    /* renamed from: a */
    public final zzfs f21485a;

    public zzft(zzfs zzfsVar) {
        Preconditions.m24858a(zzfsVar);
        this.f21485a = zzfsVar;
    }

    /* renamed from: a */
    public static boolean m22451a(Context context) {
        ActivityInfo receiverInfo;
        Preconditions.m24858a(context);
        try {
            PackageManager packageManager = context.getPackageManager();
            if (!(packageManager == null || (receiverInfo = packageManager.getReceiverInfo(new ComponentName(context, "com.google.android.gms.measurement.AppMeasurementReceiver"), 0)) == null)) {
                if (receiverInfo.enabled) {
                    return true;
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return false;
    }

    @MainThread
    /* renamed from: a */
    public final void m22450a(Context context, Intent intent) {
        zzex h = zzgb.m22400a(context, null, null).mo22086h();
        if (intent == null) {
            h.m22573v().m22567a("Receiver called with null intent");
            return;
        }
        String action = intent.getAction();
        h.m22590A().m22566a("Local receiver got", action);
        if ("com.google.android.gms.measurement.UPLOAD".equals(action)) {
            Intent className = new Intent().setClassName(context, "com.google.android.gms.measurement.AppMeasurementService");
            className.setAction("com.google.android.gms.measurement.UPLOAD");
            h.m22590A().m22567a("Starting wakeful intent.");
            this.f21485a.mo22452a(context, className);
        } else if ("com.android.vending.INSTALL_REFERRER".equals(action)) {
            h.m22573v().m22567a("Install Referrer Broadcasts are deprecated");
        }
    }
}
