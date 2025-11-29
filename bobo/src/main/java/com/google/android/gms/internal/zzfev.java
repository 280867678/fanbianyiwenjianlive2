package com.google.android.gms.internal;

final class zzfev extends zzfez {
    private final int zzpfj;
    private final int zzpfk;

    zzfev(byte[] bArr, int i, int i2) {
        super(bArr);
        zzh(i, i + i2, bArr.length);
        this.zzpfj = i;
        this.zzpfk = i2;
    }

    @Override // com.google.android.gms.internal.zzfes, com.google.android.gms.internal.zzfez
    public final int size() {
        return this.zzpfk;
    }

    /* access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.zzfes, com.google.android.gms.internal.zzfez
    public final void zzb(byte[] bArr, int i, int i2, int i3) {
        System.arraycopy(this.zzjng, zzcvq() + i, bArr, i2, i3);
    }

    /* access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.zzfez
    public final int zzcvq() {
        return this.zzpfj;
    }

    @Override // com.google.android.gms.internal.zzfes, com.google.android.gms.internal.zzfez
    public final byte zzkn(int i) {
        zzy(i, size());
        return this.zzjng[this.zzpfj + i];
    }
}
