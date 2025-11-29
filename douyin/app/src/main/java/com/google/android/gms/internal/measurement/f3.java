package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.nio.charset.Charset;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* loaded from: classes.dex */
public class f3 extends g3 {
    protected final byte[] zzb;

    /* JADX INFO: Access modifiers changed from: package-private */
    public f3(byte[] bArr) {
        if (bArr != null) {
            this.zzb = bArr;
            return;
        }
        throw new NullPointerException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.measurement.zzdu
    public final void a(v2 v2Var) throws IOException {
        v2Var.a(this.zzb, b(), zza());
    }

    protected int b() {
        return 0;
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
        if (!(obj instanceof f3)) {
            return obj.equals(this);
        }
        f3 f3Var = (f3) obj;
        int a2 = a();
        int a3 = f3Var.a();
        if (a2 == 0 || a3 == 0 || a2 == a3) {
            return a(f3Var, 0, zza());
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.measurement.zzdu
    public byte h(int i) {
        return this.zzb[i];
    }

    @Override // com.google.android.gms.internal.measurement.zzdu
    public byte zza(int i) {
        return this.zzb[i];
    }

    @Override // com.google.android.gms.internal.measurement.zzdu
    public final boolean zzc() {
        int b2 = b();
        return c7.a(this.zzb, b2, zza() + b2);
    }

    @Override // com.google.android.gms.internal.measurement.zzdu
    protected final String a(Charset charset) {
        return new String(this.zzb, b(), zza(), charset);
    }

    @Override // com.google.android.gms.internal.measurement.zzdu
    public int zza() {
        return this.zzb.length;
    }

    @Override // com.google.android.gms.internal.measurement.g3
    final boolean a(zzdu zzduVar, int i, int i2) {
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
        } else if (!(zzduVar instanceof f3)) {
            return zzduVar.zza(0, i2).equals(zza(0, i2));
        } else {
            f3 f3Var = (f3) zzduVar;
            byte[] bArr = this.zzb;
            byte[] bArr2 = f3Var.zzb;
            int b2 = b() + i2;
            int b3 = b();
            int b4 = f3Var.b();
            while (b3 < b2) {
                if (bArr[b3] != bArr2[b4]) {
                    return false;
                }
                b3++;
                b4++;
            }
            return true;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzdu
    public final zzdu zza(int i, int i2) {
        int b2 = zzdu.b(0, i2, zza());
        if (b2 == 0) {
            return zzdu.zza;
        }
        return new c3(this.zzb, b(), b2);
    }

    @Override // com.google.android.gms.internal.measurement.zzdu
    protected final int a(int i, int i2, int i3) {
        return f4.a(i, this.zzb, b(), i3);
    }
}
