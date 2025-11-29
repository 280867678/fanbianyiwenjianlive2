package com.google.android.gms.internal;

/* access modifiers changed from: package-private */
public final /* synthetic */ class zzcul implements zzcuo {
    private final String zzdec;
    private final boolean zzjxh = false;

    zzcul(String str, boolean z) {
        this.zzdec = str;
    }

    @Override // com.google.android.gms.internal.zzcuo
    public final Object zzbct() {
        return Boolean.valueOf(zzdmf.zza(zzcui.zzair.getContentResolver(), this.zzdec, this.zzjxh));
    }
}
