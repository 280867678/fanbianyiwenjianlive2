package com.google.android.gms.common.api.internal;

import android.os.Looper;
import androidx.annotation.NonNull;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.internal.BaseGmsClient;
import com.google.android.gms.common.internal.Preconditions;
import java.lang.ref.WeakReference;
import java.util.concurrent.locks.Lock;

/* loaded from: classes6.dex */
public final class zaai implements BaseGmsClient.ConnectionProgressReportCallbacks {
    public final WeakReference<zaar> zaa;
    public final Api<?> zab;
    public final boolean zac;

    public zaai(zaar zaarVar, Api<?> api, boolean z) {
        this.zaa = new WeakReference<>(zaarVar);
        this.zab = api;
        this.zac = z;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.ConnectionProgressReportCallbacks
    public final void onReportServiceBinding(@NonNull ConnectionResult connectionResult) {
        zabd zabdVar;
        Lock lock;
        Lock lock2;
        boolean zaI;
        boolean zaz;
        Lock lock3;
        zaar zaarVar = this.zaa.get();
        if (zaarVar != null) {
            Looper myLooper = Looper.myLooper();
            zabdVar = zaarVar.zaa;
            Preconditions.checkState(myLooper == zabdVar.zag.getLooper(), "onReportServiceBinding must be called on the GoogleApiClient handler thread");
            lock = zaarVar.zab;
            lock.lock();
            try {
                zaI = zaarVar.zaI(0);
                if (!zaI) {
                    lock3 = zaarVar.zab;
                } else {
                    if (!connectionResult.isSuccess()) {
                        zaarVar.zaC(connectionResult, this.zab, this.zac);
                    }
                    zaz = zaarVar.zaz();
                    if (zaz) {
                        zaarVar.zaA();
                    }
                    lock3 = zaarVar.zab;
                }
                lock3.unlock();
            } catch (Throwable th) {
                lock2 = zaarVar.zab;
                lock2.unlock();
                throw th;
            }
        }
    }
}
