package com.google.android.gms.internal.ads;

import androidx.annotation.VisibleForTesting;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@VisibleForTesting
/* loaded from: classes6.dex */
public final class zzahl {
    public long zza;
    public final String zzb;
    public final String zzc;
    public final long zzd;
    public final long zze;
    public final long zzf;
    public final long zzg;
    public final List<zzagk> zzh;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public zzahl(java.lang.String r14, com.google.android.gms.internal.ads.zzagb r15) {
        /*
            r13 = this;
            java.lang.String r2 = r15.zzb
            long r3 = r15.zzc
            long r5 = r15.zzd
            long r7 = r15.zze
            long r9 = r15.zzf
            java.util.List<com.google.android.gms.internal.ads.zzagk> r0 = r15.zzh
            if (r0 == 0) goto L10
        Le:
            r11 = r0
            goto L44
        L10:
            java.util.Map<java.lang.String, java.lang.String> r15 = r15.zzg
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r15.size()
            r0.<init>(r1)
            java.util.Set r15 = r15.entrySet()
            java.util.Iterator r15 = r15.iterator()
        L23:
            boolean r1 = r15.hasNext()
            if (r1 == 0) goto Le
            java.lang.Object r1 = r15.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            com.google.android.gms.internal.ads.zzagk r11 = new com.google.android.gms.internal.ads.zzagk
            java.lang.Object r12 = r1.getKey()
            java.lang.String r12 = (java.lang.String) r12
            java.lang.Object r1 = r1.getValue()
            java.lang.String r1 = (java.lang.String) r1
            r11.<init>(r12, r1)
            r0.add(r11)
            goto L23
        L44:
            r0 = r13
            r1 = r14
            r0.<init>(r1, r2, r3, r5, r7, r9, r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzahl.<init>(java.lang.String, com.google.android.gms.internal.ads.zzagb):void");
    }

    public static zzahl zza(zzahm zzahmVar) throws IOException {
        List list;
        if (zzaho.zze(zzahmVar) == 538247942) {
            String zzh = zzaho.zzh(zzahmVar);
            String zzh2 = zzaho.zzh(zzahmVar);
            long zzf = zzaho.zzf(zzahmVar);
            long zzf2 = zzaho.zzf(zzahmVar);
            long zzf3 = zzaho.zzf(zzahmVar);
            long zzf4 = zzaho.zzf(zzahmVar);
            int zze = zzaho.zze(zzahmVar);
            if (zze >= 0) {
                if (zze == 0) {
                    list = Collections.emptyList();
                } else {
                    list = new ArrayList();
                }
                List list2 = list;
                for (int i = 0; i < zze; i++) {
                    list2.add(new zzagk(zzaho.zzh(zzahmVar).intern(), zzaho.zzh(zzahmVar).intern()));
                }
                return new zzahl(zzh, zzh2, zzf, zzf2, zzf3, zzf4, list2);
            }
            StringBuilder sb = new StringBuilder(31);
            sb.append("readHeaderList size=");
            sb.append(zze);
            throw new IOException(sb.toString());
        }
        throw new IOException();
    }

    public zzahl(String str, String str2, long j, long j2, long j3, long j4, List<zzagk> list) {
        this.zzb = str;
        this.zzc = true == "".equals(str2) ? null : str2;
        this.zzd = j;
        this.zze = j2;
        this.zzf = j3;
        this.zzg = j4;
        this.zzh = list;
    }
}
