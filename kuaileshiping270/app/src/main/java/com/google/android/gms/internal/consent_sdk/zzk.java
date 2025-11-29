package com.google.android.gms.internal.consent_sdk;

import com.google.android.ump.FormError;

/* loaded from: classes6.dex */
public final class zzk extends Exception {
    public final int zza;

    public zzk(int i, String str) {
        super(str);
        this.zza = i;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return super.getMessage();
    }

    public final FormError zza() {
        if (getCause() == null) {
            getMessage();
        } else {
            getMessage();
            getCause();
        }
        return new FormError(this.zza, getMessage());
    }

    public zzk(int i, String str, Throwable th) {
        super(str, th);
        this.zza = i;
    }
}
