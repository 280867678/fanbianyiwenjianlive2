package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.nio.charset.Charset;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.df */
/* loaded from: classes.dex */
public class C3161df extends AbstractC3162dg {
    protected final byte[] zzb;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3161df(byte[] bArr) {
        if (bArr != null) {
            this.zzb = bArr;
            return;
        }
        throw new NullPointerException();
    }

    /* renamed from: b */
    protected int mo18090b() {
        return 0;
    }

    @Override // com.google.android.gms.internal.measurement.zzdu
    public byte zza(int i) {
        return this.zzb[i];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.measurement.zzdu
    /* renamed from: a */
    public byte mo16699a(int i) {
        return this.zzb[i];
    }

    @Override // com.google.android.gms.internal.measurement.zzdu
    public int zza() {
        return this.zzb.length;
    }

    @Override // com.google.android.gms.internal.measurement.zzdu
    public final zzdu zza(int i, int i2) {
        int b = m16692b(0, i2, zza());
        if (b == 0) {
            return zzdu.zza;
        }
        return new C3158dc(this.zzb, mo18090b(), b);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.measurement.zzdu
    /* renamed from: a */
    public final void mo16697a(AbstractC3150cv cvVar) throws IOException {
        cvVar.mo16617a(this.zzb, mo18090b(), zza());
    }

    @Override // com.google.android.gms.internal.measurement.zzdu
    /* renamed from: a */
    protected final String mo16696a(Charset charset) {
        return new String(this.zzb, mo18090b(), zza(), charset);
    }

    @Override // com.google.android.gms.internal.measurement.zzdu
    public final boolean zzc() {
        int b = mo18090b();
        return C3277hc.m17595a(this.zzb, b, zza() + b);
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
        if (!(obj instanceof C3161df)) {
            return obj.equals(this);
        }
        C3161df dfVar = (C3161df) obj;
        int a = m16701a();
        int a2 = dfVar.m16701a();
        if (a == 0 || a2 == 0 || a == a2) {
            return mo18089a(dfVar, 0, zza());
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3162dg
    /* renamed from: a */
    final boolean mo18089a(zzdu zzduVar, int i, int i2) {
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
        } else if (!(zzduVar instanceof C3161df)) {
            return zzduVar.zza(0, i2).equals(zza(0, i2));
        } else {
            C3161df dfVar = (C3161df) zzduVar;
            byte[] bArr = this.zzb;
            byte[] bArr2 = dfVar.zzb;
            int b = mo18090b() + i2;
            int b2 = mo18090b();
            int b3 = dfVar.mo18090b();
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
    protected final int mo16698a(int i, int i2, int i3) {
        return C3195ef.m17961a(i, this.zzb, mo18090b(), i3);
    }
}
