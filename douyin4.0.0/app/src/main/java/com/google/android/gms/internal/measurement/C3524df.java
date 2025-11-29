package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.nio.charset.Charset;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.df */
/* loaded from: classes.dex */
public class C3524df extends AbstractC3525dg {
    protected final byte[] zzb;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3524df(byte[] bArr) {
        if (bArr != null) {
            this.zzb = bArr;
            return;
        }
        throw new NullPointerException();
    }

    /* renamed from: b */
    protected int mo20675b() {
        return 0;
    }

    @Override // com.google.android.gms.internal.measurement.zzdu
    public byte zza(int i) {
        return this.zzb[i];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.measurement.zzdu
    /* renamed from: a */
    public byte mo19284a(int i) {
        return this.zzb[i];
    }

    @Override // com.google.android.gms.internal.measurement.zzdu
    public int zza() {
        return this.zzb.length;
    }

    @Override // com.google.android.gms.internal.measurement.zzdu
    public final zzdu zza(int i, int i2) {
        int b = m19277b(0, i2, zza());
        if (b == 0) {
            return zzdu.zza;
        }
        return new C3521dc(this.zzb, mo20675b(), b);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.measurement.zzdu
    /* renamed from: a */
    public final void mo19282a(AbstractC3513cv cvVar) throws IOException {
        cvVar.mo19202a(this.zzb, mo20675b(), zza());
    }

    @Override // com.google.android.gms.internal.measurement.zzdu
    /* renamed from: a */
    protected final String mo19281a(Charset charset) {
        return new String(this.zzb, mo20675b(), zza(), charset);
    }

    @Override // com.google.android.gms.internal.measurement.zzdu
    public final boolean zzc() {
        int b = mo20675b();
        return C3640hc.m20180a(this.zzb, b, zza() + b);
    }

    @Override // com.google.android.gms.internal.measurement.zzdu
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzdu) || zza() != ((zzdu) obj).zza()) {
            return false;
        }
        if (zza() == 0) {
            return true;
        }
        if (!(obj instanceof C3524df)) {
            return obj.equals(this);
        }
        C3524df dfVar = (C3524df) obj;
        int a = m19286a();
        int a2 = dfVar.m19286a();
        if (a == 0 || a2 == 0 || a == a2) {
            return mo20674a(dfVar, 0, zza());
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3525dg
    /* renamed from: a */
    final boolean mo20674a(zzdu zzduVar, int i, int i2) {
        if (i2 > zzduVar.zza()) {
            int zza = zza();
            StringBuilder sb = new StringBuilder(40);
            sb.append("Length too large: ");
            sb.append(i2);
            sb.append(zza);
            throw new IllegalArgumentException(sb.toString());
        } else if (i2 > zzduVar.zza()) {
            int zza2 = zzduVar.zza();
            StringBuilder sb2 = new StringBuilder(59);
            sb2.append("Ran off end of other: 0, ");
            sb2.append(i2);
            sb2.append(", ");
            sb2.append(zza2);
            throw new IllegalArgumentException(sb2.toString());
        } else if (!(zzduVar instanceof C3524df)) {
            return zzduVar.zza(0, i2).equals(zza(0, i2));
        } else {
            C3524df dfVar = (C3524df) zzduVar;
            byte[] bArr = this.zzb;
            byte[] bArr2 = dfVar.zzb;
            int b = mo20675b() + i2;
            int b2 = mo20675b();
            int b3 = dfVar.mo20675b();
            while (b2 < b) {
                if (bArr[b2] != bArr2[b3]) {
                    return false;
                }
                b2++;
                b3++;
            }
            return true;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzdu
    /* renamed from: a */
    protected final int mo19283a(int i, int i2, int i3) {
        return C3558ef.m20546a(i, this.zzb, mo20675b(), i3);
    }
}
