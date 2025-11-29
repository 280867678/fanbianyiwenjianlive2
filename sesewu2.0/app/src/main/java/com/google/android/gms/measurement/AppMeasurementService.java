package com.google.android.gms.measurement;

import android.app.Service;
import android.app.job.JobParameters;
import android.content.Intent;
import android.os.IBinder;
import android.os.PowerManager;
import android.util.Log;
import android.util.SparseArray;
import java.util.Objects;
import tencent.p021a1.WakefulBroadcastReceiver;
import tencent.p558r7.AbstractC4846g9;
import tencent.p558r7.BinderC4783b6;
import tencent.p558r7.C4858h9;
import tencent.p558r7.C4859ha;
import tencent.p558r7.C4866i5;
import tencent.p558r7.C5068z3;
import tencent.p558r7.RunnableC4834f9;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* loaded from: classes.dex */
public final class AppMeasurementService extends Service implements AbstractC4846g9 {

    /* renamed from: a */
    public C4858h9 f1934a;

    @Override // tencent.p558r7.AbstractC4846g9
    /* renamed from: a */
    public final void mo4236a(Intent intent) {
        SparseArray<PowerManager.WakeLock> sparseArray = WakefulBroadcastReceiver.f5291a;
        int intExtra = intent.getIntExtra("androidx.contentpager.content.wakelockid", 0);
        if (intExtra != 0) {
            SparseArray<PowerManager.WakeLock> sparseArray2 = WakefulBroadcastReceiver.f5291a;
            synchronized (sparseArray2) {
                PowerManager.WakeLock wakeLock = sparseArray2.get(intExtra);
                if (wakeLock != null) {
                    wakeLock.release();
                    sparseArray2.remove(intExtra);
                } else {
                    Log.w("WakefulBroadcastReceiv.", "No active wake lock id #" + intExtra);
                }
            }
        }
    }

    @Override // tencent.p558r7.AbstractC4846g9
    /* renamed from: b */
    public final boolean mo4235b(int i) {
        return stopSelfResult(i);
    }

    @Override // tencent.p558r7.AbstractC4846g9
    /* renamed from: c */
    public final void mo4234c(JobParameters jobParameters, boolean z) {
        throw new UnsupportedOperationException();
    }

    /* renamed from: d */
    public final C4858h9 m11901d() {
        if (this.f1934a == null) {
            this.f1934a = new C4858h9(this);
        }
        return this.f1934a;
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        C4858h9 d = m11901d();
        Objects.requireNonNull(d);
        if (intent == null) {
            d.m4230c().f19578f.m3909a("onBind called with null intent");
            return null;
        }
        String action = intent.getAction();
        if ("com.google.android.gms.measurement.START".equals(action)) {
            return new BinderC4783b6(C4859ha.m4215O(d.f18897a));
        }
        d.m4230c().f19581i.m3908b("onBind received unknown action", action);
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        C4866i5.m4157u(m11901d().f18897a, null, null).mo4174d().f19586n.m3909a("Local AppMeasurementService is starting up");
    }

    @Override // android.app.Service
    public void onDestroy() {
        C4866i5.m4157u(m11901d().f18897a, null, null).mo4174d().f19586n.m3909a("Local AppMeasurementService is shutting down");
        super.onDestroy();
    }

    @Override // android.app.Service
    public void onRebind(Intent intent) {
        m11901d().m4232a(intent);
    }

    @Override // android.app.Service
    public int onStartCommand(final Intent intent, int i, final int i2) {
        final C4858h9 d = m11901d();
        final C5068z3 d2 = C4866i5.m4157u(d.f18897a, null, null).mo4174d();
        if (intent == null) {
            d2.f19581i.m3909a("AppMeasurementService started with null intent");
            return 2;
        }
        String action = intent.getAction();
        d2.f19586n.m3907c("Local AppMeasurementService called. startId, action", Integer.valueOf(i2), action);
        if (!"com.google.android.gms.measurement.UPLOAD".equals(action)) {
            return 2;
        }
        Runnable d9Var = new Runnable() { // from class: tencent.r7.d9
            @Override // java.lang.Runnable
            public final void run() {
                C4858h9 h9Var = C4858h9.this;
                int i3 = i2;
                C5068z3 z3Var = d2;
                Intent intent2 = intent;
                if (((AbstractC4846g9) h9Var.f18897a).mo4235b(i3)) {
                    z3Var.f19586n.m3908b("Local AppMeasurementService processed last upload request. StartId", Integer.valueOf(i3));
                    h9Var.m4230c().f19586n.m3909a("Completed wakeful intent.");
                    ((AbstractC4846g9) h9Var.f18897a).mo4236a(intent2);
                }
            }
        };
        C4859ha O = C4859ha.m4215O(d.f18897a);
        O.mo4177a().m4262r(new RunnableC4834f9(O, d9Var));
        return 2;
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        m11901d().m4231b(intent);
        return true;
    }
}
