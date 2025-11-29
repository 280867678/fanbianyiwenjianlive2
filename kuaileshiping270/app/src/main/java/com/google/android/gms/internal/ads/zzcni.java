package com.google.android.gms.internal.ads;

import java.io.File;
import java.text.DecimalFormat;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes6.dex */
public final class zzcni extends zzcnf {
    public static final /* synthetic */ int zzd = 0;
    public static final Set<String> zze = Collections.synchronizedSet(new HashSet());
    public static final DecimalFormat zzf = new DecimalFormat("#,###");
    public File zzg;
    public boolean zzh;

    public zzcni(zzclh zzclhVar) {
        super(zzclhVar);
        File cacheDir = this.zza.getCacheDir();
        if (cacheDir == null) {
            zzciz.zzj("Context.getCacheDir() returned null");
            return;
        }
        File file = new File(cacheDir, "admobVideoStreams");
        this.zzg = file;
        if (!file.isDirectory() && !this.zzg.mkdirs()) {
            String valueOf = String.valueOf(this.zzg.getAbsolutePath());
            zzciz.zzj(valueOf.length() != 0 ? "Could not create preload cache directory at ".concat(valueOf) : new String("Could not create preload cache directory at "));
            this.zzg = null;
        } else if (!this.zzg.setReadable(true, false) || !this.zzg.setExecutable(true, false)) {
            String valueOf2 = String.valueOf(this.zzg.getAbsolutePath());
            zzciz.zzj(valueOf2.length() != 0 ? "Could not set cache file permissions at ".concat(valueOf2) : new String("Could not set cache file permissions at "));
            this.zzg = null;
        }
    }

    private final File zzi(File file) {
        return new File(this.zzg, String.valueOf(file.getName()).concat(".done"));
    }

    @Override // com.google.android.gms.internal.ads.zzcnf
    public final void zzb() {
        this.zzh = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x02b5, code lost:
        r1 = java.lang.String.valueOf(java.lang.Integer.toString(r13));
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x02c3, code lost:
        if (r1.length() == 0) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x02c5, code lost:
        r11 = "File too big for full file cache. Size: ".concat(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x02d0, code lost:
        r11 = new java.lang.String("File too big for full file cache. Size: ");
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x02d8, code lost:
        throw new java.io.IOException("stream cache file size limit exceeded");
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x02d9, code lost:
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x02dc, code lost:
        r2 = r11;
        r1 = r14;
        r11 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x02e1, code lost:
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x02e4, code lost:
        r11 = r4;
        r1 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x0376, code lost:
        r11 = r4;
        r1 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x037c, code lost:
        r15 = "downloadTimeout";
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x037e, code lost:
        r0 = java.lang.Long.toString(r10);
        r2 = new java.lang.StringBuilder(java.lang.String.valueOf(r0).length() + 29);
        r2.append("Timeout exceeded. Limit: ");
        r2.append(r0);
        r2.append(" sec");
        r2 = r2.toString();
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x03a9, code lost:
        throw new java.io.IOException("stream cache time limit exceeded");
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x03ac, code lost:
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x03c5, code lost:
        r26 = r4;
        r24 = r14;
        r21 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x03cb, code lost:
        r26.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x03d3, code lost:
        if (com.google.android.gms.internal.ads.zzciz.zzm(3) == false) goto L150;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x03d5, code lost:
        r1 = com.google.android.gms.internal.ads.zzcni.zzf.format(r13);
        r3 = new java.lang.StringBuilder((java.lang.String.valueOf(r1).length() + 22) + java.lang.String.valueOf(r30).length());
        r3.append("Preloaded ");
        r3.append(r1);
        r3.append(" bytes from ");
        r3.append(r30);
        com.google.android.gms.internal.ads.zzciz.zze(r3.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x040b, code lost:
        r12.setReadable(true, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x0414, code lost:
        if (r0.isFile() == false) goto L200;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x0416, code lost:
        r0.setLastModified(java.lang.System.currentTimeMillis());
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x041e, code lost:
        r0.createNewFile();
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x02b3, code lost:
        r15 = "sizeExceeded";
     */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0457  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0469  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x048d  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x04b6  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x04cc  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x04d1  */
    @Override // com.google.android.gms.internal.ads.zzcnf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean zzq(final java.lang.String r30) {
        /*
            Method dump skipped, instructions count: 1265
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzcni.zzq(java.lang.String):boolean");
    }
}
