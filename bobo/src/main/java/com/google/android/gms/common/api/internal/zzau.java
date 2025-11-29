package com.google.android.gms.common.api.internal;

import android.support.annotation.WorkerThread;
import com.google.android.gms.common.api.Api;
import java.util.ArrayList;

/* access modifiers changed from: package-private */
public final class zzau extends zzay {
    private /* synthetic */ zzao zzfrl;
    private final ArrayList<Api.zze> zzfrr;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public zzau(zzao zzao, ArrayList<Api.zze> arrayList) {
        super(zzao, null);
        this.zzfrl = zzao;
        this.zzfrr = arrayList;
    }

    @Override // com.google.android.gms.common.api.internal.zzay
    @WorkerThread
    public final void zzaib() {
        this.zzfrl.zzfqv.zzfpi.zzfsc = this.zzfrl.zzaih();
        ArrayList<Api.zze> arrayList = this.zzfrr;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Api.zze zze = arrayList.get(i);
            i++;
            zze.zza(this.zzfrl.zzfrh, this.zzfrl.zzfqv.zzfpi.zzfsc);
        }
    }
}
