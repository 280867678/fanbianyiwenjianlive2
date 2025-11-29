package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.nio.charset.Charset;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.5.0 */
/* loaded from: classes.dex */
public class zzgw extends zzgx {

    /* renamed from: e */
    public final byte[] f20526e;

    public zzgw(byte[] bArr) {
        if (bArr != null) {
            this.f20526e = bArr;
            return;
        }
        throw new NullPointerException();
    }

    @Override // com.google.android.gms.internal.measurement.zzgm
    /* renamed from: a */
    public byte mo23773a(int i) {
        return this.f20526e[i];
    }

    @Override // com.google.android.gms.internal.measurement.zzgm
    /* renamed from: b */
    public byte mo23766b(int i) {
        return this.f20526e[i];
    }

    @Override // com.google.android.gms.internal.measurement.zzgm
    /* renamed from: e */
    public final boolean mo23765e() {
        int i = mo23764i();
        return zzkw.m23166a(this.f20526e, i, mo23767b() + i);
    }

    @Override // com.google.android.gms.internal.measurement.zzgm
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzgm) || mo23767b() != ((zzgm) obj).mo23767b()) {
            return false;
        }
        if (mo23767b() == 0) {
            return true;
        }
        if (!(obj instanceof zzgw)) {
            return obj.equals(this);
        }
        zzgw zzgwVar = (zzgw) obj;
        int h = m23778h();
        int h2 = zzgwVar.m23778h();
        if (h == 0 || h2 == 0 || h == h2) {
            return m23770a(zzgwVar, 0, mo23767b());
        }
        return false;
    }

    /* renamed from: i */
    public int mo23764i() {
        return 0;
    }

    @Override // com.google.android.gms.internal.measurement.zzgm
    /* renamed from: a */
    public final zzgm mo23772a(int i, int i2) {
        int b = zzgm.m23780b(0, i2, mo23767b());
        if (b == 0) {
            return zzgm.f20515a;
        }
        return new zzgt(this.f20526e, mo23764i(), b);
    }

    @Override // com.google.android.gms.internal.measurement.zzgm
    /* renamed from: b */
    public int mo23767b() {
        return this.f20526e.length;
    }

    @Override // com.google.android.gms.internal.measurement.zzgm
    /* renamed from: a */
    public final void mo23769a(zzgn zzgnVar) throws IOException {
        zzgnVar.mo23639a(this.f20526e, mo23764i(), mo23767b());
    }

    @Override // com.google.android.gms.internal.measurement.zzgm
    /* renamed from: a */
    public final String mo23768a(Charset charset) {
        return new String(this.f20526e, mo23764i(), mo23767b(), charset);
    }

    /* renamed from: a */
    public final boolean m23770a(zzgm zzgmVar, int i, int i2) {
        if (i2 > zzgmVar.mo23767b()) {
            int b = mo23767b();
            StringBuilder sb = new StringBuilder(40);
            sb.append("Length too large: ");
            sb.append(i2);
            sb.append(b);
            throw new IllegalArgumentException(sb.toString());
        } else if (i2 > zzgmVar.mo23767b()) {
            int b2 = zzgmVar.mo23767b();
            StringBuilder sb2 = new StringBuilder(59);
            sb2.append("Ran off end of other: 0, ");
            sb2.append(i2);
            sb2.append(", ");
            sb2.append(b2);
            throw new IllegalArgumentException(sb2.toString());
        } else if (!(zzgmVar instanceof zzgw)) {
            return zzgmVar.mo23772a(0, i2).equals(mo23772a(0, i2));
        } else {
            zzgw zzgwVar = (zzgw) zzgmVar;
            byte[] bArr = this.f20526e;
            byte[] bArr2 = zzgwVar.f20526e;
            int i3 = mo23764i() + i2;
            int i4 = mo23764i();
            int i5 = zzgwVar.mo23764i();
            while (i4 < i3) {
                if (bArr[i4] != bArr2[i5]) {
                    return false;
                }
                i4++;
                i5++;
            }
            return true;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzgm
    /* renamed from: a */
    public final int mo23771a(int i, int i2, int i3) {
        return zzhx.m23546a(i, this.f20526e, mo23764i(), i3);
    }
}
