package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes6.dex */
public final class zzahd {
    public static final boolean zza = zzahe.zzb;
    public final List<zzahc> zzb = new ArrayList();
    public boolean zzc = false;

    public final void finalize() throws Throwable {
        if (!this.zzc) {
            zzb("Request on the loose");
            zzahe.zzb("Marker log finalized without finish() - uncaught exit point for request", new Object[0]);
        }
    }

    public final synchronized void zza(String str, long j) {
        if (!this.zzc) {
            this.zzb.add(new zzahc(str, j, SystemClock.elapsedRealtime()));
        } else {
            throw new IllegalStateException("Marker added to finished log");
        }
    }

    public final synchronized void zzb(String str) {
        long j;
        List<zzahc> list;
        this.zzc = true;
        if (this.zzb.size() == 0) {
            j = 0;
        } else {
            j = this.zzb.get(list.size() - 1).zzc - this.zzb.get(0).zzc;
        }
        if (j > 0) {
            long j2 = this.zzb.get(0).zzc;
            zzahe.zza("(%-4d ms) %s", Long.valueOf(j), str);
            for (zzahc zzahcVar : this.zzb) {
                long j3 = zzahcVar.zzc;
                zzahe.zza("(+%-4d) [%2d] %s", Long.valueOf(j3 - j2), Long.valueOf(zzahcVar.zzb), zzahcVar.zza);
                j2 = j3;
            }
        }
    }
}
