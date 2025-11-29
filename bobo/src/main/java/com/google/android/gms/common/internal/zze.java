package com.google.android.gms.common.internal;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.IInterface;
import android.support.annotation.BinderThread;
import com.google.android.gms.common.ConnectionResult;

abstract class zze extends zzi<Boolean> {
    private int statusCode;
    private Bundle zzfyz;
    private /* synthetic */ zzd zzfza;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @BinderThread
    protected zze(zzd zzd, int i, Bundle bundle) {
        super(zzd, true);
        this.zzfza = zzd;
        this.statusCode = i;
        this.zzfyz = bundle;
    }

    /* access modifiers changed from: protected */
    public abstract boolean zzakr();

    /* access modifiers changed from: protected */
    public abstract void zzj(ConnectionResult connectionResult);

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    /* access modifiers changed from: protected */
    @Override // com.google.android.gms.common.internal.zzi
    public final /* synthetic */ void zzw(Boolean bool) {
        PendingIntent pendingIntent = null;
        if (bool == null) {
            this.zzfza.zza((zzd) 1, (int) ((IInterface) null));
            return;
        }
        int i = this.statusCode;
        if (i != 0) {
            if (i != 10) {
                this.zzfza.zza((zzd) 1, (int) ((IInterface) null));
                Bundle bundle = this.zzfyz;
                if (bundle != null) {
                    pendingIntent = (PendingIntent) bundle.getParcelable("pendingIntent");
                }
                zzj(new ConnectionResult(this.statusCode, pendingIntent));
                return;
            }
            this.zzfza.zza((zzd) 1, (int) ((IInterface) null));
            throw new IllegalStateException("A fatal developer error has occurred. Check the logs for further information.");
        } else if (!zzakr()) {
            this.zzfza.zza((zzd) 1, (int) ((IInterface) null));
            zzj(new ConnectionResult(8, null));
        }
    }
}
