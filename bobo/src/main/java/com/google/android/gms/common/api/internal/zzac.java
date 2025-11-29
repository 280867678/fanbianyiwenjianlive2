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
public final class zzac implements OnCompleteListener<Map<zzh<?>, String>> {
    private /* synthetic */ zzaa zzfqm;

    private zzac(zzaa zzaa) {
        this.zzfqm = zzaa;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(@NonNull Task<Map<zzh<?>, String>> task) {
        zzaa zzaa;
        ConnectionResult connectionResult;
        Map map;
        this.zzfqm.zzfps.lock();
        try {
            if (this.zzfqm.zzfqh) {
                if (task.isSuccessful()) {
                    this.zzfqm.zzfqi = new ArrayMap(this.zzfqm.zzfpy.size());
                    for (zzz zzz : this.zzfqm.zzfpy.values()) {
                        this.zzfqm.zzfqi.put(zzz.zzagn(), ConnectionResult.zzfkr);
                    }
                } else {
                    if (task.getException() instanceof AvailabilityException) {
                        AvailabilityException availabilityException = (AvailabilityException) task.getException();
                        if (this.zzfqm.zzfqf) {
                            this.zzfqm.zzfqi = new ArrayMap(this.zzfqm.zzfpy.size());
                            for (zzz zzz2 : this.zzfqm.zzfpy.values()) {
                                zzh zzagn = zzz2.zzagn();
                                ConnectionResult connectionResult2 = availabilityException.getConnectionResult(zzz2);
                                if (this.zzfqm.zza(zzz2, connectionResult2)) {
                                    map = this.zzfqm.zzfqi;
                                    connectionResult2 = new ConnectionResult(16);
                                } else {
                                    map = this.zzfqm.zzfqi;
                                }
                                map.put(zzagn, connectionResult2);
                            }
                        } else {
                            this.zzfqm.zzfqi = availabilityException.zzagj();
                        }
                        zzaa = this.zzfqm;
                        connectionResult = this.zzfqm.zzaht();
                    } else {
                        Log.e("ConnectionlessGAC", "Unexpected availability exception", task.getException());
                        this.zzfqm.zzfqi = Collections.emptyMap();
                        zzaa = this.zzfqm;
                        connectionResult = new ConnectionResult(8);
                    }
                    zzaa.zzfql = connectionResult;
                }
                if (this.zzfqm.zzfqj != null) {
                    this.zzfqm.zzfqi.putAll(this.zzfqm.zzfqj);
                    this.zzfqm.zzfql = this.zzfqm.zzaht();
                }
                if (this.zzfqm.zzfql == null) {
                    this.zzfqm.zzahr();
                    this.zzfqm.zzahs();
                } else {
                    this.zzfqm.zzfqh = false;
                    this.zzfqm.zzfqb.zzc(this.zzfqm.zzfql);
                }
                this.zzfqm.zzfqd.signalAll();
            }
        } finally {
            this.zzfqm.zzfps.unlock();
        }
    }
}
