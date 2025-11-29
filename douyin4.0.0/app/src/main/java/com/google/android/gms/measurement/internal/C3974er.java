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
import com.google.android.gms.common.internal.C3156aa;
import com.google.android.gms.internal.measurement.zzv;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.er */
/* loaded from: classes.dex */
public final class C3974er {

    /* renamed from: a */
    private final AbstractC3979ew f22902a;

    public C3974er(AbstractC3979ew ewVar) {
        C3156aa.m21635a(ewVar);
        this.f22902a = ewVar;
    }

    /* renamed from: a */
    public static boolean m18969a(Context context) {
        ActivityInfo receiverInfo;
        C3156aa.m21635a(context);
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
    public final void m18968a(Context context, Intent intent) {
        C3985fb a = C3985fb.m18923a(context, (zzv) null);
        C3952dw C_ = a.mo18276C_();
        if (intent == null) {
            C_.m19021e().m19014a("Receiver called with null intent");
            return;
        }
        a.mo18247z_();
        String action = intent.getAction();
        C_.m19016x().m19013a("Local receiver got", action);
        if ("com.google.android.gms.measurement.UPLOAD".equals(action)) {
            Intent className = new Intent().setClassName(context, "com.google.android.gms.measurement.AppMeasurementService");
            className.setAction("com.google.android.gms.measurement.UPLOAD");
            C_.m19016x().m19014a("Starting wakeful intent.");
            this.f22902a.mo18950a(context, className);
        } else if ("com.android.vending.INSTALL_REFERRER".equals(action)) {
            try {
                a.mo18275D_().m18946a(new RunnableC3977eu(this, a, C_));
            } catch (Exception e) {
                C_.m19021e().m19013a("Install Referrer Reporter encountered a problem", e);
            }
            BroadcastReceiver.PendingResult a2 = this.f22902a.mo18951a();
            String stringExtra = intent.getStringExtra("referrer");
            if (stringExtra == null) {
                C_.m19016x().m19014a("Install referrer extras are null");
                if (a2 != null) {
                    a2.finish();
                    return;
                }
                return;
            }
            C_.m19018v().m19013a("Install referrer extras are", stringExtra);
            if (!stringExtra.contains("?")) {
                String valueOf = String.valueOf(stringExtra);
                stringExtra = valueOf.length() != 0 ? "?".concat(valueOf) : new String("?");
            }
            Bundle a3 = a.m18905i().m18501a(Uri.parse(stringExtra));
            if (a3 == null) {
                C_.m19016x().m19014a("No campaign defined in install referrer broadcast");
                if (a2 != null) {
                    a2.finish();
                    return;
                }
                return;
            }
            long longExtra = intent.getLongExtra("referrer_timestamp_seconds", 0L) * 1000;
            if (longExtra == 0) {
                C_.m19021e().m19014a("Install referrer is missing timestamp");
            }
            a.mo18275D_().m18946a(new RunnableC3976et(this, a, longExtra, a3, context, C_, a2));
        }
    }
}
