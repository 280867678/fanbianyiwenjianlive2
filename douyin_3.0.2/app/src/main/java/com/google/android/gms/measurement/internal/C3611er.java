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
import com.google.android.gms.common.internal.C2793aa;
import com.google.android.gms.internal.measurement.zzv;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.er */
/* loaded from: classes.dex */
public final class C3611er {

    /* renamed from: a */
    private final AbstractC3616ew f20876a;

    public C3611er(AbstractC3616ew ewVar) {
        C2793aa.m19050a(ewVar);
        this.f20876a = ewVar;
    }

    /* renamed from: a */
    public static boolean m16384a(Context context) {
        ActivityInfo receiverInfo;
        C2793aa.m19050a(context);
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
    public final void m16383a(Context context, Intent intent) {
        C3622fb a = C3622fb.m16338a(context, (zzv) null);
        C3589dw D_ = a.mo15690D_();
        if (intent == null) {
            D_.m16436e().m16429a("Receiver called with null intent");
            return;
        }
        a.mo15693A_();
        String action = intent.getAction();
        D_.m16431x().m16428a("Local receiver got", action);
        if ("com.google.android.gms.measurement.UPLOAD".equals(action)) {
            Intent className = new Intent().setClassName(context, "com.google.android.gms.measurement.AppMeasurementService");
            className.setAction("com.google.android.gms.measurement.UPLOAD");
            D_.m16431x().m16429a("Starting wakeful intent.");
            this.f20876a.mo16365a(context, className);
        } else if ("com.android.vending.INSTALL_REFERRER".equals(action)) {
            try {
                a.mo15689E_().m16361a(new RunnableC3614eu(this, a, D_));
            } catch (Exception e) {
                D_.m16436e().m16428a("Install Referrer Reporter encountered a problem", e);
            }
            BroadcastReceiver.PendingResult a2 = this.f20876a.mo16366a();
            String stringExtra = intent.getStringExtra("referrer");
            if (stringExtra == null) {
                D_.m16431x().m16429a("Install referrer extras are null");
                if (a2 != null) {
                    a2.finish();
                    return;
                }
                return;
            }
            D_.m16433v().m16428a("Install referrer extras are", stringExtra);
            if (!stringExtra.contains("?")) {
                String valueOf = String.valueOf(stringExtra);
                stringExtra = valueOf.length() != 0 ? "?".concat(valueOf) : new String("?");
            }
            Bundle a3 = a.m16320i().m15916a(Uri.parse(stringExtra));
            if (a3 == null) {
                D_.m16431x().m16429a("No campaign defined in install referrer broadcast");
                if (a2 != null) {
                    a2.finish();
                    return;
                }
                return;
            }
            long longExtra = intent.getLongExtra("referrer_timestamp_seconds", 0L) * 1000;
            if (longExtra == 0) {
                D_.m16436e().m16429a("Install referrer is missing timestamp");
            }
            a.mo15689E_().m16361a(new RunnableC3613et(this, a, longExtra, a3, context, D_, a2));
        }
    }
}
