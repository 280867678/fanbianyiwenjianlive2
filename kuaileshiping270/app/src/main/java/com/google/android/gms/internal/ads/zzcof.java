package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.view.Surface;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.util.zze;
import com.google.android.gms.ads.internal.util.zzt;
import com.google.android.gms.common.util.VisibleForTesting;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.concurrent.GuardedBy;

/* loaded from: classes6.dex */
public final class zzcof extends zzcky implements zzdx, zzld {
    public static final /* synthetic */ int zzc = 0;
    public final Context zzd;
    public final zzsp zzf;
    public final zzclg zzg;
    public final WeakReference<zzclh> zzh;
    public final zzrc zzi;
    public zziu zzj;
    public ByteBuffer zzk;
    public boolean zzl;
    public zzckx zzm;
    public int zzn;
    public int zzo;
    public long zzp;
    public final String zzq;
    public final int zzr;
    @GuardedBy("httpDataSourcesLock")
    public final ArrayList<zzdv> zzt;
    public volatile zzcnt zzu;
    public final Object zzs = new Object();
    public final Set<WeakReference<zzcnq>> zzv = new HashSet();
    public final zzcnr zze = new zzcnr();

    /* JADX WARN: Code restructure failed: missing block: B:26:0x00fc, code lost:
        if (((java.lang.Boolean) com.google.android.gms.internal.ads.zzbgq.zzc().zzb(com.google.android.gms.internal.ads.zzblj.zzbr)).booleanValue() == false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0102, code lost:
        if (r5.zzg.zzj == false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0104, code lost:
        r0 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0109, code lost:
        if (r5.zzg.zzi <= 0) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x010b, code lost:
        r8 = new com.google.android.gms.internal.ads.zzcnx(r5, r6, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0111, code lost:
        r8 = new com.google.android.gms.internal.ads.zzcny(r5, r6, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x011a, code lost:
        if (r5.zzg.zzj == false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x011c, code lost:
        r8 = new com.google.android.gms.internal.ads.zzcnw(r5, r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0122, code lost:
        r6 = r5.zzk;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0124, code lost:
        if (r6 == null) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x012a, code lost:
        if (r6.limit() <= 0) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x012c, code lost:
        r6 = new byte[r5.zzk.limit()];
        r5.zzk.get(r6);
        r8 = new com.google.android.gms.internal.ads.zzcnv(r8, r6);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public zzcof(android.content.Context r6, com.google.android.gms.internal.ads.zzclg r7, com.google.android.gms.internal.ads.zzclh r8) {
        /*
            Method dump skipped, instructions count: 348
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzcof.<init>(android.content.Context, com.google.android.gms.internal.ads.zzclg, com.google.android.gms.internal.ads.zzclh):void");
    }

    private final boolean zzU() {
        return this.zzu != null && this.zzu.zzq();
    }

    public final void finalize() {
        zzcky.zza.decrementAndGet();
        if (zze.zzc()) {
            zze.zza("OfficialSimpleExoPlayerAdapter finalize ".concat(toString()));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcky
    public final void zzA(Uri[] uriArr, String str) {
        zzB(uriArr, str, ByteBuffer.allocate(0), false);
    }

    @Override // com.google.android.gms.internal.ads.zzcky
    public final void zzB(Uri[] uriArr, String str, ByteBuffer byteBuffer, boolean z) {
        zzqb zzqbVar;
        if (this.zzj != null) {
            this.zzk = byteBuffer;
            this.zzl = z;
            int length = uriArr.length;
            if (length == 1) {
                zzqbVar = zzR(uriArr[0]);
            } else {
                zzqb[] zzqbVarArr = new zzqb[length];
                for (int i = 0; i < uriArr.length; i++) {
                    zzqbVarArr[i] = zzR(uriArr[i]);
                }
                zzqbVar = new zzqp(false, false, zzqbVarArr);
            }
            this.zzj.zzT(zzqbVar);
            this.zzj.zzQ();
            zzcky.zzb.incrementAndGet();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcky
    public final void zzC() {
        zziu zziuVar = this.zzj;
        if (zziuVar != null) {
            zziuVar.zzS(this);
            this.zzj.zzR();
            this.zzj = null;
            zzcky.zzb.decrementAndGet();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcky
    public final void zzD(long j) {
        zziu zziuVar = this.zzj;
        zziuVar.zzn(zziuVar.zzg(), j);
    }

    @Override // com.google.android.gms.internal.ads.zzcky
    public final void zzE(int i) {
        this.zze.zzk(i);
    }

    @Override // com.google.android.gms.internal.ads.zzcky
    public final void zzF(int i) {
        this.zze.zzl(i);
    }

    @Override // com.google.android.gms.internal.ads.zzcky
    public final void zzG(zzckx zzckxVar) {
        this.zzm = zzckxVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcky
    public final void zzH(int i) {
        this.zze.zzm(i);
    }

    @Override // com.google.android.gms.internal.ads.zzcky
    public final void zzI(int i) {
        this.zze.zzn(i);
    }

    @Override // com.google.android.gms.internal.ads.zzcky
    public final void zzJ(boolean z) {
        this.zzj.zzU(z);
    }

    @Override // com.google.android.gms.internal.ads.zzcky
    public final void zzK(boolean z) {
        if (this.zzj != null) {
            int i = 0;
            while (true) {
                this.zzj.zzs();
                if (i < 2) {
                    zzsp zzspVar = this.zzf;
                    zzsk zzd = zzspVar.zzc().zzd();
                    zzd.zzo(i, !z);
                    zzspVar.zzg(zzd);
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcky
    public final void zzL(int i) {
        for (WeakReference<zzcnq> weakReference : this.zzv) {
            zzcnq zzcnqVar = weakReference.get();
            if (zzcnqVar != null) {
                zzcnqVar.zzm(i);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcky
    public final void zzM(Surface surface, boolean z) {
        zziu zziuVar = this.zzj;
        if (zziuVar != null) {
            zziuVar.zzW(surface);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcky
    public final void zzN(float f, boolean z) {
        zziu zziuVar = this.zzj;
        if (zziuVar != null) {
            zziuVar.zzX(f);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcky
    public final void zzO() {
        this.zzj.zzY(false);
    }

    @Override // com.google.android.gms.internal.ads.zzcky
    public final boolean zzP() {
        return this.zzj != null;
    }

    @Override // com.google.android.gms.internal.ads.zzcky
    public final boolean zzQ() {
        return this.zzj.zzaa();
    }

    @VisibleForTesting
    public final zzqb zzR(Uri uri) {
        zzaf zzafVar = new zzaf();
        zzafVar.zzb(uri);
        zzaz zzc2 = zzafVar.zzc();
        zzrc zzrcVar = this.zzi;
        zzrcVar.zza(this.zzg.zzg);
        return zzrcVar.zzb(zzc2);
    }

    public final /* synthetic */ void zzS(boolean z, long j) {
        zzckx zzckxVar = this.zzm;
        if (zzckxVar != null) {
            zzckxVar.zzi(z, j);
        }
    }

    public final /* synthetic */ zzil[] zzT(Handler handler, zzvp zzvpVar, zzlt zzltVar, zzrv zzrvVar, zzpb zzpbVar) {
        return new zzil[]{new zzmv(this.zzd, zzoe.zza, zzol.zzb, false, handler, zzltVar, new zzmr(null, new zzlh[0], false)), new zzuv(this.zzd, zzoe.zza, zzol.zzb, 0L, false, handler, zzvpVar, -1)};
    }

    @Override // com.google.android.gms.internal.ads.zzdx
    public final void zza(zzdi zzdiVar, zzdm zzdmVar, boolean z, int i) {
        this.zzn += i;
    }

    @Override // com.google.android.gms.internal.ads.zzdx
    public final void zzb(zzdi zzdiVar, zzdm zzdmVar, boolean z) {
    }

    @Override // com.google.android.gms.internal.ads.zzdx
    public final void zzc(zzdi zzdiVar, zzdm zzdmVar, boolean z) {
    }

    @Override // com.google.android.gms.internal.ads.zzdx
    public final void zzd(zzdi zzdiVar, zzdm zzdmVar, boolean z) {
        if (zzdiVar instanceof zzdv) {
            synchronized (this.zzs) {
                this.zzt.add((zzdv) zzdiVar);
            }
        } else if (zzdiVar instanceof zzcnt) {
            this.zzu = (zzcnt) zzdiVar;
            final zzclh zzclhVar = this.zzh.get();
            if (((Boolean) zzbgq.zzc().zzb(zzblj.zzbr)).booleanValue() && zzclhVar != null && this.zzu.zzn()) {
                final HashMap hashMap = new HashMap();
                hashMap.put("gcacheHit", String.valueOf(this.zzu.zzp()));
                hashMap.put("gcacheDownloaded", String.valueOf(this.zzu.zzo()));
                zzt.zza.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcoe
                    @Override // java.lang.Runnable
                    public final void run() {
                        zzclh zzclhVar2 = zzclh.this;
                        Map<String, ?> map = hashMap;
                        int i = zzcof.zzc;
                        zzclhVar2.zzd("onGcacheInfoEvent", map);
                    }
                });
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzld
    public final void zze(zzlc zzlcVar, zzab zzabVar, @Nullable zzfz zzfzVar) {
        zzclh zzclhVar = this.zzh.get();
        if (((Boolean) zzbgq.zzc().zzb(zzblj.zzbr)).booleanValue() && zzclhVar != null && zzabVar != null) {
            HashMap hashMap = new HashMap();
            hashMap.put("audioMime", zzabVar.zzl);
            hashMap.put("audioSampleMime", zzabVar.zzm);
            hashMap.put("audioCodec", zzabVar.zzj);
            zzclhVar.zzd("onMetadataEvent", hashMap);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzld
    public final void zzf(zzlc zzlcVar, int i, long j) {
        this.zzo += i;
    }

    @Override // com.google.android.gms.internal.ads.zzld
    public final void zzg(zzlc zzlcVar, zzpr zzprVar, zzpw zzpwVar, IOException iOException, boolean z) {
        zzckx zzckxVar = this.zzm;
        if (zzckxVar == null) {
            return;
        }
        if (this.zzg.zzl) {
            zzckxVar.zzl("onLoadException", iOException);
        } else {
            zzckxVar.zzk("onLoadError", iOException);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzld
    public final void zzh(zzlc zzlcVar, int i) {
        zzckx zzckxVar = this.zzm;
        if (zzckxVar != null) {
            zzckxVar.zzm(i);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzld
    public final void zzi(zzlc zzlcVar, zzbl zzblVar) {
        zzckx zzckxVar = this.zzm;
        if (zzckxVar != null) {
            zzckxVar.zzk("onPlayerError", zzblVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzld
    public final void zzj(zzlc zzlcVar, Object obj, long j) {
        zzckx zzckxVar = this.zzm;
        if (zzckxVar != null) {
            zzckxVar.zzv();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzld
    public final void zzk(zzlc zzlcVar, zzab zzabVar, @Nullable zzfz zzfzVar) {
        zzclh zzclhVar = this.zzh.get();
        if (((Boolean) zzbgq.zzc().zzb(zzblj.zzbr)).booleanValue() && zzclhVar != null && zzabVar != null) {
            HashMap hashMap = new HashMap();
            hashMap.put("frameRate", String.valueOf(zzabVar.zzt));
            hashMap.put("bitRate", String.valueOf(zzabVar.zzi));
            int i = zzabVar.zzr;
            int i2 = zzabVar.zzs;
            StringBuilder sb = new StringBuilder(23);
            sb.append(i);
            sb.append("x");
            sb.append(i2);
            hashMap.put("resolution", sb.toString());
            hashMap.put("videoMime", zzabVar.zzl);
            hashMap.put("videoSampleMime", zzabVar.zzm);
            hashMap.put("videoCodec", zzabVar.zzj);
            zzclhVar.zzd("onMetadataEvent", hashMap);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzld
    public final void zzl(zzlc zzlcVar, zzct zzctVar) {
        zzckx zzckxVar = this.zzm;
        if (zzckxVar != null) {
            zzckxVar.zzC(zzctVar.zzc, zzctVar.zzd);
        }
    }

    public final /* synthetic */ zzdi zzm(String str, boolean z) {
        zzcof zzcofVar = true != z ? null : this;
        zzclg zzclgVar = this.zzg;
        zzcnq zzcnqVar = new zzcnq(str, zzcofVar, zzclgVar.zzd, zzclgVar.zzf, zzclgVar.zzi);
        this.zzv.add(new WeakReference<>(zzcnqVar));
        return zzcnqVar;
    }

    public final /* synthetic */ zzdi zzn(String str, boolean z) {
        zzdn zzdnVar = new zzdn();
        zzdnVar.zzf(str);
        zzdnVar.zze(true != z ? null : this);
        zzdnVar.zzc(this.zzg.zzd);
        zzdnVar.zzd(this.zzg.zzf);
        zzdnVar.zzb(true);
        return zzdnVar.zza();
    }

    public final /* synthetic */ zzdi zzo(zzdh zzdhVar) {
        return new zzcnt(this.zzd, zzdhVar.zza(), this.zzq, this.zzr, this, new zzcod(this), null);
    }

    @Override // com.google.android.gms.internal.ads.zzcky
    public final int zzp() {
        return this.zzo;
    }

    @Override // com.google.android.gms.internal.ads.zzcky
    public final int zzr() {
        return this.zzj.zzr();
    }

    @Override // com.google.android.gms.internal.ads.zzcky
    public final long zzt() {
        return this.zzj.zzt();
    }

    @Override // com.google.android.gms.internal.ads.zzcky
    public final long zzu() {
        return this.zzn;
    }

    @Override // com.google.android.gms.internal.ads.zzcky
    public final long zzv() {
        if (zzU() && this.zzu.zzp()) {
            return Math.min(this.zzn, this.zzu.zzk());
        }
        return 0L;
    }

    @Override // com.google.android.gms.internal.ads.zzcky
    public final long zzw() {
        return this.zzj.zzk();
    }

    @Override // com.google.android.gms.internal.ads.zzcky
    public final long zzx() {
        return this.zzj.zzu();
    }

    @Override // com.google.android.gms.internal.ads.zzcky
    public final long zzy() {
        if (!zzU()) {
            return this.zzn;
        }
        return 0L;
    }

    @Override // com.google.android.gms.internal.ads.zzcky
    public final long zzz() {
        if (zzU()) {
            return this.zzu.zzl();
        }
        synchronized (this.zzs) {
            while (!this.zzt.isEmpty()) {
                long j = this.zzp;
                Map<String, List<String>> zza = this.zzt.remove(0).zza();
                long j2 = 0;
                if (zza != null) {
                    Iterator<Map.Entry<String, List<String>>> it = zza.entrySet().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Map.Entry<String, List<String>> next = it.next();
                        if (next != null) {
                            try {
                                if (!(next.getKey() == null || !zzfpn.zzc("content-length", next.getKey()) || next.getValue() == null || next.getValue().get(0) == null)) {
                                    j2 = Long.parseLong(next.getValue().get(0));
                                    break;
                                }
                            } catch (NumberFormatException unused) {
                                continue;
                            }
                        }
                    }
                }
                this.zzp = j + j2;
            }
        }
        return this.zzp;
    }
}
