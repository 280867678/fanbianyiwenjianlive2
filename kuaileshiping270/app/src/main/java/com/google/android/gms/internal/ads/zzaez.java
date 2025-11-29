package com.google.android.gms.internal.ads;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import com.google.android.exoplayer2.C1080C;
import com.google.android.exoplayer2.extractor.p029ts.TsExtractor;
import java.util.Collections;
import java.util.List;

/* loaded from: classes6.dex */
public final class zzaez implements zzwp {
    public static final zzww zza = zzaew.zza;
    public final List<zzfk> zzb;
    public final zzfd zzc;
    public final SparseIntArray zzd;
    public final zzafc zze;
    public final SparseArray<zzafe> zzf;
    public final SparseBooleanArray zzg;
    public final SparseBooleanArray zzh;
    public final zzaev zzi;
    public zzaeu zzj;
    public zzws zzk;
    public int zzl;
    public boolean zzm;
    public boolean zzn;
    public boolean zzo;
    public int zzp;
    public int zzq;

    public zzaez() {
        this(0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:83:0x01ae, code lost:
        if (r2 == false) goto L84;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v26 */
    @Override // com.google.android.gms.internal.ads.zzwp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int zza(com.google.android.gms.internal.ads.zzwq r19, com.google.android.gms.internal.ads.zzxm r20) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 451
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzaez.zza(com.google.android.gms.internal.ads.zzwq, com.google.android.gms.internal.ads.zzxm):int");
    }

    @Override // com.google.android.gms.internal.ads.zzwp
    public final void zzb(zzws zzwsVar) {
        this.zzk = zzwsVar;
    }

    @Override // com.google.android.gms.internal.ads.zzwp
    public final void zzc(long j, long j2) {
        zzaeu zzaeuVar;
        int size = this.zzb.size();
        for (int i = 0; i < size; i++) {
            zzfk zzfkVar = this.zzb.get(i);
            if (zzfkVar.zze() != C1080C.TIME_UNSET) {
                long zzc = zzfkVar.zzc();
                if (zzc != C1080C.TIME_UNSET) {
                    if (zzc != 0) {
                        if (zzc == j2) {
                        }
                    }
                }
            }
            zzfkVar.zzf(j2);
        }
        if (!(j2 == 0 || (zzaeuVar = this.zzj) == null)) {
            zzaeuVar.zzd(j2);
        }
        this.zzc.zzC(0);
        this.zzd.clear();
        for (int i2 = 0; i2 < this.zzf.size(); i2++) {
            this.zzf.valueAt(i2).zzc();
        }
        this.zzp = 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0020, code lost:
        r2 = r2 + 1;
     */
    @Override // com.google.android.gms.internal.ads.zzwp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean zzd(com.google.android.gms.internal.ads.zzwq r7) throws java.io.IOException {
        /*
            r6 = this;
            com.google.android.gms.internal.ads.zzfd r0 = r6.zzc
            byte[] r0 = r0.zzH()
            com.google.android.gms.internal.ads.zzwk r7 = (com.google.android.gms.internal.ads.zzwk) r7
            r1 = 0
            r2 = 940(0x3ac, float:1.317E-42)
            r7.zzm(r0, r1, r2, r1)
            r2 = 0
        Lf:
            r3 = 188(0xbc, float:2.63E-43)
            if (r2 >= r3) goto L2b
            r3 = 0
        L14:
            r4 = 5
            if (r3 >= r4) goto L26
            int r4 = r3 * 188
            int r4 = r4 + r2
            r4 = r0[r4]
            r5 = 71
            if (r4 == r5) goto L23
            int r2 = r2 + 1
            goto Lf
        L23:
            int r3 = r3 + 1
            goto L14
        L26:
            r7.zzo(r2, r1)
            r7 = 1
            return r7
        L2b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzaez.zzd(com.google.android.gms.internal.ads.zzwq):boolean");
    }

    public zzaez(int i) {
        this(1, 0, 112800);
    }

    public zzaez(int i, int i2, int i3) {
        zzfk zzfkVar = new zzfk(0L);
        this.zze = new zzado(0);
        this.zzb = Collections.singletonList(zzfkVar);
        this.zzc = new zzfd(new byte[TsExtractor.BUFFER_SIZE], 0);
        this.zzg = new SparseBooleanArray();
        this.zzh = new SparseBooleanArray();
        this.zzf = new SparseArray<>();
        this.zzd = new SparseIntArray();
        this.zzi = new zzaev(112800);
        this.zzk = zzws.zza;
        this.zzq = -1;
        this.zzg.clear();
        this.zzf.clear();
        SparseArray sparseArray = new SparseArray();
        int size = sparseArray.size();
        for (int i4 = 0; i4 < size; i4++) {
            this.zzf.put(sparseArray.keyAt(i4), (zzafe) sparseArray.valueAt(i4));
        }
        this.zzf.put(0, new zzaer(new zzaex(this)));
    }
}
