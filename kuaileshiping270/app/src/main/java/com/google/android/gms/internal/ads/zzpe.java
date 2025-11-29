package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.io.IOException;

/* loaded from: classes6.dex */
public final class zzpe implements zzqq {
    public final zzww zza;
    @Nullable
    public zzwp zzb;
    @Nullable
    public zzwq zzc;

    public zzpe(zzww zzwwVar) {
        this.zza = zzwwVar;
    }

    @Override // com.google.android.gms.internal.ads.zzqq
    public final int zza(zzxm zzxmVar) throws IOException {
        zzwp zzwpVar = this.zzb;
        if (zzwpVar != null) {
            zzwq zzwqVar = this.zzc;
            if (zzwqVar != null) {
                return zzwpVar.zza(zzwqVar, zzxmVar);
            }
            throw null;
        }
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzqq
    public final long zzb() {
        zzwq zzwqVar = this.zzc;
        if (zzwqVar != null) {
            return zzwqVar.zze();
        }
        return -1L;
    }

    @Override // com.google.android.gms.internal.ads.zzqq
    public final void zzc() {
        zzwp zzwpVar = this.zzb;
        if (zzwpVar instanceof zzabg) {
            ((zzabg) zzwpVar).zze();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0049, code lost:
        if (r6.zze() != r11) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x006c, code lost:
        if (r6.zze() != r11) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x006f, code lost:
        r1 = false;
     */
    @Override // com.google.android.gms.internal.ads.zzqq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void zzd(com.google.android.gms.internal.ads.zzdg r8, android.net.Uri r9, java.util.Map<java.lang.String, java.util.List<java.lang.String>> r10, long r11, long r13, com.google.android.gms.internal.ads.zzws r15) throws java.io.IOException {
        /*
            r7 = this;
            com.google.android.gms.internal.ads.zzwk r6 = new com.google.android.gms.internal.ads.zzwk
            r0 = r6
            r1 = r8
            r2 = r11
            r4 = r13
            r0.<init>(r1, r2, r4)
            r7.zzc = r6
            com.google.android.gms.internal.ads.zzwp r8 = r7.zzb
            if (r8 == 0) goto L10
            return
        L10:
            com.google.android.gms.internal.ads.zzww r8 = r7.zza
            com.google.android.gms.internal.ads.zzwp[] r8 = r8.zzb(r9, r10)
            int r10 = r8.length
            r13 = 0
            r14 = 1
            if (r10 != r14) goto L20
            r8 = r8[r13]
            r7.zzb = r8
            goto L7f
        L20:
            r0 = 0
        L21:
            if (r0 >= r10) goto L7b
            r1 = r8[r0]
            boolean r2 = r1.zzd(r6)     // Catch: java.lang.Throwable -> L4c java.io.EOFException -> L61
            if (r2 == 0) goto L3f
            r7.zzb = r1     // Catch: java.lang.Throwable -> L4c java.io.EOFException -> L61
            if (r1 != 0) goto L37
            long r0 = r6.zze()
            int r10 = (r0 > r11 ? 1 : (r0 == r11 ? 0 : -1))
            if (r10 != 0) goto L38
        L37:
            r13 = 1
        L38:
            com.google.android.gms.internal.ads.zzdy.zzf(r13)
            r6.zzj()
            goto L7b
        L3f:
            com.google.android.gms.internal.ads.zzwp r1 = r7.zzb
            if (r1 != 0) goto L71
            long r1 = r6.zze()
            int r3 = (r1 > r11 ? 1 : (r1 == r11 ? 0 : -1))
            if (r3 != 0) goto L6f
            goto L71
        L4c:
            r8 = move-exception
            com.google.android.gms.internal.ads.zzwp r9 = r7.zzb
            if (r9 != 0) goto L59
            long r9 = r6.zze()
            int r15 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r15 != 0) goto L5a
        L59:
            r13 = 1
        L5a:
            com.google.android.gms.internal.ads.zzdy.zzf(r13)
            r6.zzj()
            throw r8
        L61:
            com.google.android.gms.internal.ads.zzwp r1 = r7.zzb
            if (r1 != 0) goto L71
            long r1 = r6.zze()
            int r3 = (r1 > r11 ? 1 : (r1 == r11 ? 0 : -1))
            if (r3 != 0) goto L6f
            goto L71
        L6f:
            r1 = 0
            goto L72
        L71:
            r1 = 1
        L72:
            com.google.android.gms.internal.ads.zzdy.zzf(r1)
            r6.zzj()
            int r0 = r0 + 1
            goto L21
        L7b:
            com.google.android.gms.internal.ads.zzwp r10 = r7.zzb
            if (r10 == 0) goto L85
        L7f:
            com.google.android.gms.internal.ads.zzwp r8 = r7.zzb
            r8.zzb(r15)
            return
        L85:
            com.google.android.gms.internal.ads.zzru r10 = new com.google.android.gms.internal.ads.zzru
            java.lang.String r8 = com.google.android.gms.internal.ads.zzfn.zzF(r8)
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            int r12 = r8.length()
            int r12 = r12 + 58
            r11.<init>(r12)
            java.lang.String r12 = "None of the available extractors ("
            r11.append(r12)
            r11.append(r8)
            java.lang.String r8 = ") could read the stream."
            r11.append(r8)
            java.lang.String r8 = r11.toString()
            r10.<init>(r8, r9)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzpe.zzd(com.google.android.gms.internal.ads.zzdg, android.net.Uri, java.util.Map, long, long, com.google.android.gms.internal.ads.zzws):void");
    }

    @Override // com.google.android.gms.internal.ads.zzqq
    public final void zze() {
        if (this.zzb != null) {
            this.zzb = null;
        }
        this.zzc = null;
    }

    @Override // com.google.android.gms.internal.ads.zzqq
    public final void zzf(long j, long j2) {
        zzwp zzwpVar = this.zzb;
        if (zzwpVar != null) {
            zzwpVar.zzc(j, j2);
            return;
        }
        throw null;
    }
}
