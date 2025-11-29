package com.google.android.gms.measurement.internal;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import androidx.annotation.MainThread;
import com.google.android.gms.common.internal.a0;
import com.google.android.gms.internal.measurement.zzv;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class r4 {

    /* renamed from: a  reason: collision with root package name */
    private final w4 f6621a;

    public r4(w4 w4Var) {
        a0.a(w4Var);
        this.f6621a = w4Var;
    }

    public static boolean a(Context context) {
        ActivityInfo receiverInfo;
        a0.a(context);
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
    public final void a(Context context, Intent intent) {
        b5 a2 = b5.a(context, (zzv) null);
        w3 b2 = a2.b();
        if (intent == null) {
            b2.x().a("Receiver called with null intent");
            return;
        }
        a2.q();
        String action = intent.getAction();
        b2.C().a("Local receiver got", action);
        if ("com.google.android.gms.measurement.UPLOAD".equals(action)) {
            Intent className = new Intent().setClassName(context, "com.google.android.gms.measurement.AppMeasurementService");
            className.setAction("com.google.android.gms.measurement.UPLOAD");
            b2.C().a("Starting wakeful intent.");
            this.f6621a.a(context, className);
        } else if ("com.android.vending.INSTALL_REFERRER".equals(action)) {
            try {
                a2.a().a(new u4(this, a2, b2));
            } catch (Exception e) {
                b2.x().a("Install Referrer Reporter encountered a problem", e);
            }
            BroadcastReceiver.PendingResult a3 = this.f6621a.a();
            String stringExtra = intent.getStringExtra("referrer");
            if (stringExtra == null) {
                b2.C().a("Install referrer extras are null");
                if (a3 != null) {
                    a3.finish();
                    return;
                }
                return;
            }
            b2.A().a("Install referrer extras are", stringExtra);
            if (!stringExtra.contains("?")) {
                String valueOf = String.valueOf(stringExtra);
                stringExtra = valueOf.length() != 0 ? "?".concat(valueOf) : new String("?");
            }
            Bundle a4 = a2.v().a(Uri.parse(stringExtra));
            if (a4 == null) {
                b2.C().a("No campaign defined in install referrer broadcast");
                if (a3 != null) {
                    a3.finish();
                    return;
                }
                return;
            }
            long longExtra = intent.getLongExtra("referrer_timestamp_seconds", 0L) * 1000;
            if (longExtra == 0) {
                b2.x().a("Install referrer is missing timestamp");
            }
            a2.a().a(new t4(this, a2, longExtra, a4, context, b2, a3));
        }
    }
}
