package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.extractor.ogg.OggPageHeader;
import java.util.Arrays;

/* loaded from: classes6.dex */
public final class zzacv {
    public final zzacw zza = new zzacw();
    public final zzfd zzb = new zzfd(new byte[OggPageHeader.MAX_PAGE_PAYLOAD], 0);
    public int zzc = -1;
    public int zzd;
    public boolean zze;

    private final int zzf(int i) {
        int i2;
        int i3 = 0;
        this.zzd = 0;
        do {
            int i4 = this.zzd;
            int i5 = i + i4;
            zzacw zzacwVar = this.zza;
            if (i5 >= zzacwVar.zzc) {
                break;
            }
            int[] iArr = zzacwVar.zzf;
            this.zzd = i4 + 1;
            i2 = iArr[i5];
            i3 += i2;
        } while (i2 == 255);
        return i3;
    }

    public final zzfd zza() {
        return this.zzb;
    }

    public final zzacw zzb() {
        return this.zza;
    }

    public final void zzc() {
        this.zza.zza();
        this.zzb.zzC(0);
        this.zzc = -1;
        this.zze = false;
    }

    public final void zzd() {
        if (this.zzb.zzH().length != 65025) {
            zzfd zzfdVar = this.zzb;
            zzfdVar.zzD(Arrays.copyOf(zzfdVar.zzH(), Math.max((int) OggPageHeader.MAX_PAGE_PAYLOAD, this.zzb.zzd())), this.zzb.zzd());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x004d, code lost:
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean zze(com.google.android.gms.internal.ads.zzwq r7) throws java.io.IOException {
        /*
            r6 = this;
            boolean r0 = r6.zze
            r1 = 0
            if (r0 != 0) goto L6
            goto Ld
        L6:
            r6.zze = r1
            com.google.android.gms.internal.ads.zzfd r0 = r6.zzb
            r0.zzC(r1)
        Ld:
            boolean r0 = r6.zze
            r2 = 1
            if (r0 != 0) goto L9b
            int r0 = r6.zzc
            if (r0 >= 0) goto L4e
            com.google.android.gms.internal.ads.zzacw r0 = r6.zza
            r3 = -1
            boolean r0 = r0.zzc(r7, r3)
            if (r0 == 0) goto L4d
            com.google.android.gms.internal.ads.zzacw r0 = r6.zza
            boolean r0 = r0.zzb(r7, r2)
            if (r0 != 0) goto L29
            goto L4d
        L29:
            com.google.android.gms.internal.ads.zzacw r0 = r6.zza
            int r3 = r0.zzd
            int r0 = r0.zza
            r0 = r0 & r2
            if (r0 != r2) goto L42
            com.google.android.gms.internal.ads.zzfd r0 = r6.zzb
            int r0 = r0.zzd()
            if (r0 != 0) goto L42
            int r0 = r6.zzf(r1)
            int r3 = r3 + r0
            int r0 = r6.zzd
            goto L43
        L42:
            r0 = 0
        L43:
            boolean r3 = com.google.android.gms.internal.ads.zzwt.zze(r7, r3)
            if (r3 != 0) goto L4a
            return r1
        L4a:
            r6.zzc = r0
            goto L4e
        L4d:
            return r1
        L4e:
            int r0 = r6.zzf(r0)
            int r3 = r6.zzc
            int r4 = r6.zzd
            int r3 = r3 + r4
            if (r0 <= 0) goto L90
            com.google.android.gms.internal.ads.zzfd r4 = r6.zzb
            int r5 = r4.zzd()
            int r5 = r5 + r0
            r4.zzz(r5)
            com.google.android.gms.internal.ads.zzfd r4 = r6.zzb
            byte[] r4 = r4.zzH()
            com.google.android.gms.internal.ads.zzfd r5 = r6.zzb
            int r5 = r5.zzd()
            boolean r4 = com.google.android.gms.internal.ads.zzwt.zzd(r7, r4, r5, r0)
            if (r4 != 0) goto L76
            return r1
        L76:
            com.google.android.gms.internal.ads.zzfd r4 = r6.zzb
            int r5 = r4.zzd()
            int r5 = r5 + r0
            r4.zzE(r5)
            com.google.android.gms.internal.ads.zzacw r0 = r6.zza
            int[] r0 = r0.zzf
            int r4 = r3 + (-1)
            r0 = r0[r4]
            r4 = 255(0xff, float:3.57E-43)
            if (r0 == r4) goto L8d
            goto L8e
        L8d:
            r2 = 0
        L8e:
            r6.zze = r2
        L90:
            com.google.android.gms.internal.ads.zzacw r0 = r6.zza
            int r0 = r0.zzc
            if (r3 != r0) goto L97
            r3 = -1
        L97:
            r6.zzc = r3
            goto Ld
        L9b:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzacv.zze(com.google.android.gms.internal.ads.zzwq):boolean");
    }
}
