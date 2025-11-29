package com.google.android.gms.common.internal;

import android.content.Intent;
import com.google.android.gms.common.api.internal.zzcf;

/* access modifiers changed from: package-private */
public final class zzy extends zzv {
    private /* synthetic */ Intent val$intent;
    private /* synthetic */ int val$requestCode;
    private /* synthetic */ zzcf zzfzm;

    zzy(Intent intent, zzcf zzcf, int i) {
        this.val$intent = intent;
        this.zzfzm = zzcf;
        this.val$requestCode = i;
    }

    @Override // com.google.android.gms.common.internal.zzv
    public final void zzale() {
        Intent intent = this.val$intent;
        if (intent != null) {
            this.zzfzm.startActivityForResult(intent, this.val$requestCode);
        }
    }
}
