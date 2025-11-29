package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.dc */
/* loaded from: classes.dex */
final class C3521dc extends C3524df {
    private final int zzc;
    private final int zzd;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3521dc(byte[] bArr, int i, int i2) {
        super(bArr);
        m19277b(i, i + i2, bArr.length);
        this.zzc = i;
        this.zzd = i2;
    }

    @Override // com.google.android.gms.internal.measurement.C3524df, com.google.android.gms.internal.measurement.zzdu
    public final byte zza(int i) {
        int zza = zza();
        if (((zza - (i + 1)) | i) >= 0) {
            return this.zzb[this.zzc + i];
        }
        if (i < 0) {
            StringBuilder sb = new StringBuilder(22);
            sb.append("Index < 0: ");
            sb.append(i);
            throw new ArrayIndexOutOfBoundsException(sb.toString());
        }
        StringBuilder sb2 = new StringBuilder(40);
        sb2.append("Index > length: ");
        sb2.append(i);
        sb2.append(", ");
        sb2.append(zza);
        throw new ArrayIndexOutOfBoundsException(sb2.toString());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.measurement.C3524df, com.google.android.gms.internal.measurement.zzdu
    /* renamed from: a */
    public final byte mo19284a(int i) {
        return this.zzb[this.zzc + i];
    }

    @Override // com.google.android.gms.internal.measurement.C3524df, com.google.android.gms.internal.measurement.zzdu
    public final int zza() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.measurement.C3524df
    /* renamed from: b */
    protected final int mo20675b() {
        return this.zzc;
    }
}
