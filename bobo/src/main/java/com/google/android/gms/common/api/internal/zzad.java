package com.google.android.gms.common.api.internal;

import android.support.annotation.NonNull;
import android.support.v4.util.ArrayMap;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.AvailabilityException;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import java.util.Collections;
import java.util.Map;

/* access modifiers changed from: package-private */
public final class zzad implements OnCompleteListener<Map<zzh<?>, String>> {
    private /* synthetic */ zzaa zzfqm;
    private zzcu zzfqn;

    zzad(zzaa zzaa, zzcu zzcu) {
        this.zzfqm = zzaa;
        this.zzfqn = zzcu;
    }

    /* access modifiers changed from: package-private */
    public final void cancel() {
        this.zzfqn.zzabi();
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(@NonNull Task<Map<zzh<?>, String>> task) {
        zzcu zzcu;
        Map map;
        this.zzfqm.zzfps.lock();
        try {
            if (!(this.zzfqm.zzfqh)) {
                zzcu = this.zzfqn;
            } else {
                if (task.isSuccessful()) {
                    this.zzfqm.zzfqj = new ArrayMap(this.zzfqm.zzfpz.size());
                    for (zzz zzz : this.zzfqm.zzfpz.values()) {
                        this.zzfqm.zzfqj.put(zzz.zzagn(), ConnectionResult.zzfkr);
                    }
                } else if (task.getException() instanceof AvailabilityException) {
                    AvailabilityException availabilityException = (AvailabilityException) task.getException();
                    if (this.zzfqm.zzfqf) {
                        this.zzfqm.zzfqj = new ArrayMap(this.zzfqm.zzfpz.size());
                        for (zzz zzz2 : this.zzfqm.zzfpz.values()) {
                            zzh zzagn = zzz2.zzagn();
                            ConnectionResult connectionResult = availabilityException.getConnectionResult(zzz2);
                            if (this.zzfqm.zza(zzz2, connectionResult)) {
                                map = this.zzfqm.zzfqj;
                                connectionResult = new ConnectionResult(16);
                            } else {
                                map = this.zzfqm.zzfqj;
                            }
                            map.put(zzagn, connectionResult);
                        }
                    } else {
                        this.zzfqm.zzfqj = availabilityException.zzagj();
                    }
                } else {
                    Log.e("ConnectionlessGAC", "Unexpected availability exception", task.getException());
                    this.zzfqm.zzfqj = Collections.emptyMap();
                }
                if (this.zzfqm.isConnected()) {
                    this.zzfqm.zzfqi.putAll(this.zzfqm.zzfqj);
                    if (this.zzfqm.zzaht() == null) {
                        this.zzfqm.zzahr();
                        this.zzfqm.zzahs();
                        this.zzfqm.zzfqd.signalAll();
                    }
                }
                zzcu = this.zzfqn;
            }
            zzcu.zzabi();
        } finally {
            this.zzfqm.zzfps.unlock();
        }
    }
}
