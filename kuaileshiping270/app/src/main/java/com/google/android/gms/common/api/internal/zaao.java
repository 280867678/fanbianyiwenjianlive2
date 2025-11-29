package com.google.android.gms.common.api.internal;

import androidx.annotation.BinderThread;
import com.google.android.gms.signin.internal.zac;
import com.google.android.gms.signin.internal.zak;
import java.lang.ref.WeakReference;

/* loaded from: classes6.dex */
public final class zaao extends zac {
    public final WeakReference<zaar> zaa;

    public zaao(zaar zaarVar) {
        this.zaa = new WeakReference<>(zaarVar);
    }

    @Override // com.google.android.gms.signin.internal.zac, com.google.android.gms.signin.internal.zae
    @BinderThread
    public final void zab(zak zakVar) {
        zabd zabdVar;
        zaar zaarVar = this.zaa.get();
        if (zaarVar != null) {
            zabdVar = zaarVar.zaa;
            zabdVar.zar(new zaan(this, zaarVar, zaarVar, zakVar));
        }
    }
}
