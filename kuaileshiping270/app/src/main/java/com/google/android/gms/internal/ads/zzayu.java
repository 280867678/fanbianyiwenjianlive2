package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import androidx.annotation.Nullable;
import javax.annotation.ParametersAreNonnullByDefault;
import javax.annotation.concurrent.GuardedBy;

@ParametersAreNonnullByDefault
/* loaded from: classes6.dex */
public final class zzayu {
    public final Object zza = new Object();
    @GuardedBy("activityTrackerLock")
    public zzays zzb = null;
    @GuardedBy("activityTrackerLock")
    public boolean zzc = false;

    @Nullable
    public final Activity zza() {
        synchronized (this.zza) {
            zzays zzaysVar = this.zzb;
            if (zzaysVar == null) {
                return null;
            }
            return zzaysVar.zza();
        }
    }

    @Nullable
    public final Context zzb() {
        synchronized (this.zza) {
            zzays zzaysVar = this.zzb;
            if (zzaysVar == null) {
                return null;
            }
            return zzaysVar.zzb();
        }
    }

    public final void zzc(zzayt zzaytVar) {
        synchronized (this.zza) {
            if (this.zzb == null) {
                this.zzb = new zzays();
            }
            this.zzb.zzf(zzaytVar);
        }
    }

    public final void zzd(Context context) {
        synchronized (this.zza) {
            if (!this.zzc) {
                Context applicationContext = context.getApplicationContext();
                if (applicationContext == null) {
                    applicationContext = context;
                }
                Application application = applicationContext instanceof Application ? (Application) applicationContext : null;
                if (application == null) {
                    zzciz.zzj("Can not cast Context to Application");
                    return;
                }
                if (this.zzb == null) {
                    this.zzb = new zzays();
                }
                this.zzb.zzg(application, context);
                this.zzc = true;
            }
        }
    }

    public final void zze(zzayt zzaytVar) {
        synchronized (this.zza) {
            zzays zzaysVar = this.zzb;
            if (zzaysVar != null) {
                zzaysVar.zzh(zzaytVar);
            }
        }
    }
}
