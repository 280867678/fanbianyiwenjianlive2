package com.google.android.gms.internal;

import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.zzm;

final class zzbem extends zzm<Status, zzbeo> {
    private final zzbeh zzfkf;

    zzbem(zzbeh zzbeh, GoogleApiClient googleApiClient) {
        super(zzbdy.API, googleApiClient);
        this.zzfkf = zzbeh;
    }

    @Override // com.google.android.gms.common.api.internal.zzm, com.google.android.gms.common.api.internal.zzn
    public final /* bridge */ /* synthetic */ void setResult(Object obj) {
        super.setResult((Result) ((Status) obj));
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.google.android.gms.common.api.Api$zzb] */
    /* access modifiers changed from: protected */
    @Override // com.google.android.gms.common.api.internal.zzm
    public final /* synthetic */ void zza(zzbeo zzbeo) throws RemoteException {
        zzbeo zzbeo2 = zzbeo;
        zzben zzben = new zzben(this);
        try {
            zzbeh zzbeh = this.zzfkf;
            if (zzbeh.zzfjk != null && zzbeh.zzfjr.zzpqs.length == 0) {
                zzbeh.zzfjr.zzpqs = zzbeh.zzfjk.zzafv();
            }
            if (zzbeh.zzfke != null && zzbeh.zzfjr.zzpqz.length == 0) {
                zzbeh.zzfjr.zzpqz = zzbeh.zzfke.zzafv();
            }
            zzbeh.zzfjy = zzfjs.zzc(zzbeh.zzfjr);
            ((zzbes) zzbeo2.zzakn()).zza(zzben, this.zzfkf);
        } catch (RuntimeException e) {
            Log.e("ClearcutLoggerApiImpl", "derived ClearcutLogger.MessageProducer ", e);
            zzu(new Status(10, "MessageProducer"));
        }
    }

    /* access modifiers changed from: protected */
    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* synthetic */ Result zzb(Status status) {
        return status;
    }
}
