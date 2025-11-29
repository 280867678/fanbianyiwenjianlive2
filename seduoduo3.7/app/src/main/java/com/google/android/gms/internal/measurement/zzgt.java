package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.5.0 */
/* loaded from: classes.dex */
public final class zzgt extends zzgw {

    /* renamed from: f */
    public final int f20522f;

    /* renamed from: g */
    public final int f20523g;

    public zzgt(byte[] bArr, int i, int i2) {
        super(bArr);
        zzgm.m23780b(i, i + i2, bArr.length);
        this.f20522f = i;
        this.f20523g = i2;
    }

    @Override // com.google.android.gms.internal.measurement.zzgw, com.google.android.gms.internal.measurement.zzgm
    /* renamed from: a */
    public final byte mo23773a(int i) {
        int b = mo23767b();
        if (((b - (i + 1)) | i) >= 0) {
            return this.f20526e[this.f20522f + i];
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
        sb2.append(b);
        throw new ArrayIndexOutOfBoundsException(sb2.toString());
    }

    @Override // com.google.android.gms.internal.measurement.zzgw, com.google.android.gms.internal.measurement.zzgm
    /* renamed from: b */
    public final byte mo23766b(int i) {
        return this.f20526e[this.f20522f + i];
    }

    @Override // com.google.android.gms.internal.measurement.zzgw
    /* renamed from: i */
    public final int mo23764i() {
        return this.f20522f;
    }

    @Override // com.google.android.gms.internal.measurement.zzgw, com.google.android.gms.internal.measurement.zzgm
    /* renamed from: b */
    public final int mo23767b() {
        return this.f20523g;
    }
}
