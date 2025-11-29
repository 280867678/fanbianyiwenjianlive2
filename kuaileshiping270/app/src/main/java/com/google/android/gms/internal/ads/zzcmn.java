package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.Uri;
import android.view.Surface;
import com.google.android.gms.ads.internal.util.zze;
import com.google.android.gms.ads.internal.util.zzt;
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
public final class zzcmn extends zzcky implements zzawl, zzauj, zzaxv, zzaqd, zzaot {
    public static final /* synthetic */ int zzc = 0;
    public final Context zzd;
    public final zzapl zzf;
    public final zzclg zzi;
    public zzaow zzj;
    public ByteBuffer zzk;
    public boolean zzl;
    public final WeakReference<zzclh> zzm;
    public zzckx zzn;
    public int zzo;
    public int zzp;
    public long zzq;
    public final String zzr;
    public final int zzs;
    @GuardedBy("httpDataSourcesLock")
    public final ArrayList<zzawf> zzu;
    public volatile zzcmc zzv;
    public final Object zzt = new Object();
    public final Set<WeakReference<zzcma>> zzw = new HashSet();
    public final zzcmd zze = new zzcmd();
    public final zzapl zzg = new zzaqs(zzatg.zza, null, true, zzt.zza, this);
    public final zzavn zzh = new zzavj(null);

    public zzcmn(Context context, zzclg zzclgVar, zzclh zzclhVar) {
        this.zzd = context;
        this.zzi = zzclgVar;
        this.zzm = new WeakReference<>(zzclhVar);
        this.zzf = new zzaxk(this.zzd, zzatg.zza, 0L, zzt.zza, this, -1);
        if (zze.zzc()) {
            zze.zza("ForkedExoPlayerAdapter initialize ".concat(toString()));
        }
        zzcky.zza.incrementAndGet();
        int i = 0;
        zzaow zza = zzaox.zza(new zzapl[]{this.zzg, this.zzf}, this.zzh, this.zze);
        this.zzj = zza;
        zza.zze(this);
        this.zzo = 0;
        this.zzq = 0L;
        this.zzp = 0;
        this.zzu = new ArrayList<>();
        this.zzv = null;
        this.zzr = (zzclhVar == null || zzclhVar.zzt() == null) ? "" : zzclhVar.zzt();
        this.zzs = zzclhVar != null ? zzclhVar.zzh() : i;
        if (((Boolean) zzbgq.zzc().zzb(zzblj.zzn)).booleanValue()) {
            this.zzj.zzg();
        }
        if (zzclhVar != null && zzclhVar.zzg() > 0) {
            this.zzj.zzn(zzclhVar.zzg());
        }
        if (zzclhVar != null && zzclhVar.zzf() > 0) {
            this.zzj.zzm(zzclhVar.zzf());
        }
    }

    private final boolean zzY() {
        return this.zzv != null && this.zzv.zzk();
    }

    public final void finalize() throws Throwable {
        zzcky.zza.decrementAndGet();
        if (zze.zzc()) {
            zze.zza("ForkedExoPlayerAdapter finalize ".concat(toString()));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcky
    public final void zzA(Uri[] uriArr, String str) {
        zzB(uriArr, str, ByteBuffer.allocate(0), false);
    }

    @Override // com.google.android.gms.internal.ads.zzcky
    public final void zzB(Uri[] uriArr, String str, ByteBuffer byteBuffer, boolean z) {
        zzauo zzauoVar;
        if (this.zzj != null) {
            this.zzk = byteBuffer;
            this.zzl = z;
            int length = uriArr.length;
            if (length == 1) {
                zzauoVar = zzR(uriArr[0], str);
            } else {
                zzauo[] zzauoVarArr = new zzauo[length];
                for (int i = 0; i < uriArr.length; i++) {
                    zzauoVarArr[i] = zzR(uriArr[i], str);
                }
                zzauoVar = new zzaus(zzauoVarArr);
            }
            this.zzj.zzh(zzauoVar);
            zzcky.zzb.incrementAndGet();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcky
    public final void zzC() {
        zzaow zzaowVar = this.zzj;
        if (zzaowVar != null) {
            zzaowVar.zzj(this);
            this.zzj.zzi();
            this.zzj = null;
            zzcky.zzb.decrementAndGet();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcky
    public final void zzD(long j) {
        this.zzj.zzk(j);
    }

    @Override // com.google.android.gms.internal.ads.zzcky
    public final void zzE(int i) {
        this.zze.zzf(i);
    }

    @Override // com.google.android.gms.internal.ads.zzcky
    public final void zzF(int i) {
        this.zze.zzg(i);
    }

    @Override // com.google.android.gms.internal.ads.zzcky
    public final void zzG(zzckx zzckxVar) {
        this.zzn = zzckxVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcky
    public final void zzH(int i) {
        this.zze.zzh(i);
    }

    @Override // com.google.android.gms.internal.ads.zzcky
    public final void zzI(int i) {
        this.zze.zzi(i);
    }

    @Override // com.google.android.gms.internal.ads.zzcky
    public final void zzJ(boolean z) {
        this.zzj.zzo(z);
    }

    @Override // com.google.android.gms.internal.ads.zzcky
    public final void zzK(boolean z) {
        if (this.zzj != null) {
            for (int i = 0; i < 2; i++) {
                this.zzh.zze(i, !z);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcky
    public final void zzL(int i) {
        for (WeakReference<zzcma> weakReference : this.zzw) {
            zzcma zzcmaVar = weakReference.get();
            if (zzcmaVar != null) {
                zzcmaVar.zzh(i);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcky
    public final void zzM(Surface surface, boolean z) {
        if (this.zzj != null) {
            zzaov zzaovVar = new zzaov(this.zzf, 1, surface);
            if (z) {
                this.zzj.zzf(zzaovVar);
            } else {
                this.zzj.zzl(zzaovVar);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcky
    public final void zzN(float f, boolean z) {
        if (this.zzj != null) {
            zzaov zzaovVar = new zzaov(this.zzg, 2, Float.valueOf(f));
            if (z) {
                this.zzj.zzf(zzaovVar);
            } else {
                this.zzj.zzl(zzaovVar);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcky
    public final void zzO() {
        this.zzj.zzp();
    }

    @Override // com.google.android.gms.internal.ads.zzcky
    public final boolean zzP() {
        return this.zzj != null;
    }

    @Override // com.google.android.gms.internal.ads.zzcky
    public final boolean zzQ() {
        return this.zzj.zzq();
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0045, code lost:
        if (((java.lang.Boolean) com.google.android.gms.internal.ads.zzbgq.zzc().zzb(com.google.android.gms.internal.ads.zzblj.zzbr)).booleanValue() == false) goto L12;
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x009e  */
    @com.google.android.gms.common.util.VisibleForTesting
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.google.android.gms.internal.ads.zzauo zzR(android.net.Uri r11, final java.lang.String r12) {
        /*
            r10 = this;
            com.google.android.gms.internal.ads.zzauk r9 = new com.google.android.gms.internal.ads.zzauk
            boolean r0 = r10.zzl
            if (r0 == 0) goto L22
            java.nio.ByteBuffer r0 = r10.zzk
            int r0 = r0.limit()
            if (r0 <= 0) goto L22
            java.nio.ByteBuffer r12 = r10.zzk
            int r12 = r12.limit()
            byte[] r12 = new byte[r12]
            java.nio.ByteBuffer r0 = r10.zzk
            r0.get(r12)
            com.google.android.gms.internal.ads.zzcmk r0 = new com.google.android.gms.internal.ads.zzcmk
            r0.<init>()
        L20:
            r2 = r0
            goto L89
        L22:
            com.google.android.gms.internal.ads.zzblb<java.lang.Boolean> r0 = com.google.android.gms.internal.ads.zzblj.zzbw
            com.google.android.gms.internal.ads.zzblh r1 = com.google.android.gms.internal.ads.zzbgq.zzc()
            java.lang.Object r0 = r1.zzb(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r1 = 1
            if (r0 == 0) goto L47
            com.google.android.gms.internal.ads.zzblb<java.lang.Boolean> r0 = com.google.android.gms.internal.ads.zzblj.zzbr
            com.google.android.gms.internal.ads.zzblh r2 = com.google.android.gms.internal.ads.zzbgq.zzc()
            java.lang.Object r0 = r2.zzb(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L4f
        L47:
            com.google.android.gms.internal.ads.zzclg r0 = r10.zzi
            boolean r0 = r0.zzj
            if (r0 != 0) goto L4e
            goto L4f
        L4e:
            r1 = 0
        L4f:
            com.google.android.gms.internal.ads.zzclg r0 = r10.zzi
            int r0 = r0.zzi
            if (r0 <= 0) goto L5b
            com.google.android.gms.internal.ads.zzcmi r0 = new com.google.android.gms.internal.ads.zzcmi
            r0.<init>()
            goto L60
        L5b:
            com.google.android.gms.internal.ads.zzcmj r0 = new com.google.android.gms.internal.ads.zzcmj
            r0.<init>()
        L60:
            com.google.android.gms.internal.ads.zzclg r12 = r10.zzi
            boolean r12 = r12.zzj
            if (r12 == 0) goto L6c
            com.google.android.gms.internal.ads.zzcmh r12 = new com.google.android.gms.internal.ads.zzcmh
            r12.<init>()
            r0 = r12
        L6c:
            java.nio.ByteBuffer r12 = r10.zzk
            if (r12 == 0) goto L20
            int r12 = r12.limit()
            if (r12 <= 0) goto L20
            java.nio.ByteBuffer r12 = r10.zzk
            int r12 = r12.limit()
            byte[] r12 = new byte[r12]
            java.nio.ByteBuffer r1 = r10.zzk
            r1.get(r12)
            com.google.android.gms.internal.ads.zzcmg r1 = new com.google.android.gms.internal.ads.zzcmg
            r1.<init>()
            r2 = r1
        L89:
            com.google.android.gms.internal.ads.zzblb<java.lang.Boolean> r12 = com.google.android.gms.internal.ads.zzblj.zzm
            com.google.android.gms.internal.ads.zzblh r0 = com.google.android.gms.internal.ads.zzbgq.zzc()
            java.lang.Object r12 = r0.zzb(r12)
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r12 = r12.booleanValue()
            if (r12 == 0) goto L9e
            com.google.android.gms.internal.ads.zzcme r12 = com.google.android.gms.internal.ads.zzcme.zza
            goto La0
        L9e:
            com.google.android.gms.internal.ads.zzcmf r12 = com.google.android.gms.internal.ads.zzcmf.zza
        La0:
            r3 = r12
            com.google.android.gms.internal.ads.zzclg r12 = r10.zzi
            int r4 = r12.zzk
            com.google.android.gms.internal.ads.zzfpj r5 = com.google.android.gms.ads.internal.util.zzt.zza
            r7 = 0
            int r8 = r12.zzg
            r0 = r9
            r1 = r11
            r6 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzcmn.zzR(android.net.Uri, java.lang.String):com.google.android.gms.internal.ads.zzauo");
    }

    public final /* synthetic */ zzavw zzS(String str, boolean z) {
        zzcmn zzcmnVar = true != z ? null : this;
        zzclg zzclgVar = this.zzi;
        zzcma zzcmaVar = new zzcma(str, zzcmnVar, zzclgVar.zzd, zzclgVar.zzf, zzclgVar.zzi);
        this.zzw.add(new WeakReference<>(zzcmaVar));
        return zzcmaVar;
    }

    public final /* synthetic */ zzavw zzT(String str, boolean z) {
        zzcmn zzcmnVar = true != z ? null : this;
        zzclg zzclgVar = this.zzi;
        return new zzawa(str, null, zzcmnVar, zzclgVar.zzd, zzclgVar.zzf, true, null);
    }

    public final /* synthetic */ zzavw zzU(zzavv zzavvVar) {
        return new zzcmc(this.zzd, zzavvVar.zza(), this.zzr, this.zzs, this, new zzcml(this), null);
    }

    public final /* synthetic */ void zzV(boolean z, long j) {
        zzckx zzckxVar = this.zzn;
        if (zzckxVar != null) {
            zzckxVar.zzi(z, j);
        }
    }

    public final void zzW(zzavw zzavwVar, int i) {
        this.zzo += i;
    }

    /* renamed from: zzX */
    public final void zzk(zzavw zzavwVar, zzavy zzavyVar) {
        if (zzavwVar instanceof zzawf) {
            synchronized (this.zzt) {
                this.zzu.add((zzawf) zzavwVar);
            }
        } else if (zzavwVar instanceof zzcmc) {
            this.zzv = (zzcmc) zzavwVar;
            final zzclh zzclhVar = this.zzm.get();
            if (((Boolean) zzbgq.zzc().zzb(zzblj.zzbr)).booleanValue() && zzclhVar != null && this.zzv.zzh()) {
                final HashMap hashMap = new HashMap();
                hashMap.put("gcacheHit", String.valueOf(this.zzv.zzj()));
                hashMap.put("gcacheDownloaded", String.valueOf(this.zzv.zzi()));
                zzt.zza.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcmm
                    @Override // java.lang.Runnable
                    public final void run() {
                        zzclh zzclhVar2 = zzclh.this;
                        Map<String, ?> map = hashMap;
                        int i = zzcmn.zzc;
                        zzclhVar2.zzd("onGcacheInfoEvent", map);
                    }
                });
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaot
    public final void zza(boolean z) {
    }

    @Override // com.google.android.gms.internal.ads.zzaot
    public final void zzb(zzapk zzapkVar) {
    }

    @Override // com.google.android.gms.internal.ads.zzaot
    public final void zzc(zzaos zzaosVar) {
        zzckx zzckxVar = this.zzn;
        if (zzckxVar != null) {
            zzckxVar.zzk("onPlayerError", zzaosVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaot
    public final void zzd(boolean z, int i) {
        zzckx zzckxVar = this.zzn;
        if (zzckxVar != null) {
            zzckxVar.zzm(i);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaot
    public final void zze() {
    }

    @Override // com.google.android.gms.internal.ads.zzaot
    public final void zzf(zzapr zzaprVar, Object obj) {
    }

    @Override // com.google.android.gms.internal.ads.zzaot
    public final void zzg(zzavd zzavdVar, zzavp zzavpVar) {
    }

    @Override // com.google.android.gms.internal.ads.zzaqd
    public final void zzh(zzapg zzapgVar) {
        zzclh zzclhVar = this.zzm.get();
        if (((Boolean) zzbgq.zzc().zzb(zzblj.zzbr)).booleanValue() && zzclhVar != null && zzapgVar != null) {
            HashMap hashMap = new HashMap();
            hashMap.put("audioMime", zzapgVar.zze);
            hashMap.put("audioSampleMime", zzapgVar.zzf);
            hashMap.put("audioCodec", zzapgVar.zzc);
            zzclhVar.zzd("onMetadataEvent", hashMap);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzauj
    public final void zzi(IOException iOException) {
        zzckx zzckxVar = this.zzn;
        if (zzckxVar == null) {
            return;
        }
        if (this.zzi.zzl) {
            zzckxVar.zzl("onLoadException", iOException);
        } else {
            zzckxVar.zzk("onLoadError", iOException);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzawl
    public final /* synthetic */ void zzj(Object obj, int i) {
        this.zzo += i;
    }

    @Override // com.google.android.gms.internal.ads.zzaxv
    public final void zzl(int i, long j) {
        this.zzp += i;
    }

    @Override // com.google.android.gms.internal.ads.zzaxv
    public final void zzm(Surface surface) {
        zzckx zzckxVar = this.zzn;
        if (zzckxVar != null) {
            zzckxVar.zzv();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaxv
    public final void zzn(zzapg zzapgVar) {
        zzclh zzclhVar = this.zzm.get();
        if (((Boolean) zzbgq.zzc().zzb(zzblj.zzbr)).booleanValue() && zzclhVar != null && zzapgVar != null) {
            HashMap hashMap = new HashMap();
            hashMap.put("frameRate", String.valueOf(zzapgVar.zzl));
            hashMap.put("bitRate", String.valueOf(zzapgVar.zzb));
            int i = zzapgVar.zzj;
            int i2 = zzapgVar.zzk;
            StringBuilder sb = new StringBuilder(23);
            sb.append(i);
            sb.append("x");
            sb.append(i2);
            hashMap.put("resolution", sb.toString());
            hashMap.put("videoMime", zzapgVar.zze);
            hashMap.put("videoSampleMime", zzapgVar.zzf);
            hashMap.put("videoCodec", zzapgVar.zzc);
            zzclhVar.zzd("onMetadataEvent", hashMap);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaxv
    public final void zzo(int i, int i2, int i3, float f) {
        zzckx zzckxVar = this.zzn;
        if (zzckxVar != null) {
            zzckxVar.zzC(i, i2);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcky
    public final int zzp() {
        return this.zzp;
    }

    @Override // com.google.android.gms.internal.ads.zzcky
    public final int zzr() {
        return this.zzj.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzcky
    public final long zzt() {
        return this.zzj.zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzcky
    public final long zzu() {
        return this.zzo;
    }

    @Override // com.google.android.gms.internal.ads.zzcky
    public final long zzv() {
        if (zzY() && this.zzv.zzj()) {
            return Math.min(this.zzo, this.zzv.zze());
        }
        return 0L;
    }

    @Override // com.google.android.gms.internal.ads.zzcky
    public final long zzw() {
        return this.zzj.zzc();
    }

    @Override // com.google.android.gms.internal.ads.zzcky
    public final long zzx() {
        return this.zzj.zzd();
    }

    @Override // com.google.android.gms.internal.ads.zzcky
    public final long zzy() {
        if (!zzY()) {
            return this.zzo;
        }
        return 0L;
    }

    @Override // com.google.android.gms.internal.ads.zzcky
    public final long zzz() {
        if (zzY()) {
            return this.zzv.zzf();
        }
        synchronized (this.zzt) {
            while (!this.zzu.isEmpty()) {
                long j = this.zzq;
                Map<String, List<String>> zze = this.zzu.remove(0).zze();
                long j2 = 0;
                if (zze != null) {
                    Iterator<Map.Entry<String, List<String>>> it = zze.entrySet().iterator();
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
                this.zzq = j + j2;
            }
        }
        return this.zzq;
    }
}
