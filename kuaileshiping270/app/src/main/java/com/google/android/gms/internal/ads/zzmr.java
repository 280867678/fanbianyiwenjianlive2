package com.google.android.gms.internal.ads;

import android.media.AudioTrack;
import android.os.ConditionVariable;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C1080C;
import com.google.android.exoplayer2.util.MimeTypes;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public final class zzmr implements zzlz {
    @Nullable
    public ByteBuffer zzB;
    @Nullable
    public ByteBuffer zzC;
    public byte[] zzD;
    public int zzE;
    public boolean zzG;
    public boolean zzH;
    public boolean zzI;
    public boolean zzJ;
    public long zzM;
    public boolean zzN;
    public boolean zzO;
    public final zzmi zzP;
    public final zzlh[] zzc;
    public zzmq zzh;
    @Nullable
    public zzlw zzk;
    @Nullable
    public zzmh zzl;
    public zzmh zzm;
    @Nullable
    public AudioTrack zzn;
    @Nullable
    public zzmk zzp;
    public long zzs;
    public long zzt;
    public long zzu;
    public boolean zzv;
    public boolean zzw;
    public long zzx;
    public final ConditionVariable zze = new ConditionVariable(true);
    public final zzmd zzf = new zzmd(new zzmn(this, null));
    public final zzmf zza = new zzmf();
    public final zzna zzb = new zzna();
    public final zzlh[] zzd = {new zzms()};
    public float zzy = 1.0f;
    public zzg zzo = zzg.zza;
    public int zzK = 0;
    public zzh zzL = new zzh(0, 0.0f);
    public zzmk zzq = new zzmk(zzbn.zza, false, 0, 0, null);
    public final zzbn zzr = zzbn.zza;
    public int zzF = -1;
    public zzlh[] zzz = new zzlh[0];
    public ByteBuffer[] zzA = new ByteBuffer[0];
    public final ArrayDeque<zzmk> zzg = new ArrayDeque<>();
    public final zzml<zzlv> zzi = new zzml<>(100);
    public final zzml<zzly> zzj = new zzml<>(100);

    public zzmr(@Nullable zzle zzleVar, zzlh[] zzlhVarArr, boolean z) {
        zzmi zzmiVar = new zzmi(zzlhVarArr);
        this.zzP = zzmiVar;
        int i = zzfn.zza;
        ArrayList arrayList = new ArrayList();
        Collections.addAll(arrayList, new zzmw(), this.zza, this.zzb);
        Collections.addAll(arrayList, zzmiVar.zze());
        this.zzc = (zzlh[]) arrayList.toArray(new zzlh[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long zzD() {
        zzmh zzmhVar = this.zzm;
        int i = zzmhVar.zzc;
        return this.zzs / zzmhVar.zzb;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long zzE() {
        zzmh zzmhVar = this.zzm;
        int i = zzmhVar.zzc;
        return this.zzt / zzmhVar.zzd;
    }

    private final zzmk zzF() {
        zzmk zzmkVar = this.zzp;
        return zzmkVar != null ? zzmkVar : !this.zzg.isEmpty() ? this.zzg.getLast() : this.zzq;
    }

    private final void zzG(long j) {
        zzbn zzbnVar;
        boolean z;
        zzls zzlsVar;
        if (zzQ()) {
            zzmi zzmiVar = this.zzP;
            zzbnVar = zzF().zza;
            zzmiVar.zzc(zzbnVar);
        } else {
            zzbnVar = zzbn.zza;
        }
        zzbn zzbnVar2 = zzbnVar;
        if (zzQ()) {
            zzmi zzmiVar2 = this.zzP;
            boolean z2 = zzF().zzb;
            zzmiVar2.zzd(z2);
            z = z2;
        } else {
            z = false;
        }
        this.zzg.add(new zzmk(zzbnVar2, z, Math.max(0L, j), this.zzm.zzb(zzE()), null));
        zzlh[] zzlhVarArr = this.zzm.zzi;
        ArrayList arrayList = new ArrayList();
        for (zzlh zzlhVar : zzlhVarArr) {
            if (zzlhVar.zzg()) {
                arrayList.add(zzlhVar);
            } else {
                zzlhVar.zzc();
            }
        }
        int size = arrayList.size();
        this.zzz = (zzlh[]) arrayList.toArray(new zzlh[size]);
        this.zzA = new ByteBuffer[size];
        zzH();
        zzlw zzlwVar = this.zzk;
        if (zzlwVar != null) {
            zzlsVar = ((zzmu) zzlwVar).zza.zzc;
            zzlsVar.zzs(z);
        }
    }

    private final void zzH() {
        int i = 0;
        while (true) {
            zzlh[] zzlhVarArr = this.zzz;
            if (i < zzlhVarArr.length) {
                zzlh zzlhVar = zzlhVarArr[i];
                zzlhVar.zzc();
                this.zzA[i] = zzlhVar.zzb();
                i++;
            } else {
                return;
            }
        }
    }

    private final void zzI() {
        if (!this.zzH) {
            this.zzH = true;
            this.zzf.zzd(zzE());
            this.zzn.stop();
        }
    }

    private final void zzJ(long j) throws zzly {
        ByteBuffer byteBuffer;
        int length = this.zzz.length;
        int i = length;
        while (i >= 0) {
            if (i > 0) {
                byteBuffer = this.zzA[i - 1];
            } else {
                byteBuffer = this.zzB;
                if (byteBuffer == null) {
                    byteBuffer = zzlh.zza;
                }
            }
            if (i == length) {
                zzM(byteBuffer, j);
            } else {
                zzlh zzlhVar = this.zzz[i];
                if (i > this.zzF) {
                    zzlhVar.zze(byteBuffer);
                }
                ByteBuffer zzb = zzlhVar.zzb();
                this.zzA[i] = zzb;
                if (zzb.hasRemaining()) {
                    i++;
                }
            }
            if (!byteBuffer.hasRemaining()) {
                i--;
            } else {
                return;
            }
        }
    }

    private final void zzK(zzbn zzbnVar, boolean z) {
        zzmk zzF = zzF();
        if (!zzbnVar.equals(zzF.zza) || z != zzF.zzb) {
            zzmk zzmkVar = new zzmk(zzbnVar, z, C1080C.TIME_UNSET, C1080C.TIME_UNSET, null);
            if (zzO()) {
                this.zzp = zzmkVar;
            } else {
                this.zzq = zzmkVar;
            }
        }
    }

    private final void zzL() {
        if (zzO()) {
            if (zzfn.zza >= 21) {
                this.zzn.setVolume(this.zzy);
                return;
            }
            AudioTrack audioTrack = this.zzn;
            float f = this.zzy;
            audioTrack.setStereoVolume(f, f);
        }
    }

    private final void zzM(ByteBuffer byteBuffer, long j) throws zzly {
        int i;
        zzik zzikVar;
        zzik zzikVar2;
        if (byteBuffer.hasRemaining()) {
            ByteBuffer byteBuffer2 = this.zzC;
            boolean z = true;
            if (byteBuffer2 != null) {
                zzdy.zzd(byteBuffer2 == byteBuffer);
            } else {
                this.zzC = byteBuffer;
                if (zzfn.zza < 21) {
                    int remaining = byteBuffer.remaining();
                    byte[] bArr = this.zzD;
                    if (bArr == null || bArr.length < remaining) {
                        this.zzD = new byte[remaining];
                    }
                    int position = byteBuffer.position();
                    byteBuffer.get(this.zzD, 0, remaining);
                    byteBuffer.position(position);
                    this.zzE = 0;
                }
            }
            int remaining2 = byteBuffer.remaining();
            if (zzfn.zza < 21) {
                int zza = this.zzf.zza(this.zzt);
                if (zza > 0) {
                    i = this.zzn.write(this.zzD, this.zzE, Math.min(remaining2, zza));
                    if (i > 0) {
                        this.zzE += i;
                        byteBuffer.position(byteBuffer.position() + i);
                    }
                } else {
                    i = 0;
                }
            } else {
                i = this.zzn.write(byteBuffer, remaining2, 1);
            }
            this.zzM = SystemClock.elapsedRealtime();
            if (i < 0) {
                if ((zzfn.zza < 24 || i != -6) && i != -32) {
                    z = false;
                }
                zzly zzlyVar = new zzly(i, this.zzm.zza, z);
                zzlw zzlwVar = this.zzk;
                if (zzlwVar != null) {
                    zzlwVar.zza(zzlyVar);
                }
                if (!zzlyVar.zza) {
                    this.zzj.zzb(zzlyVar);
                    return;
                }
                throw zzlyVar;
            }
            this.zzj.zza();
            if (zzP(this.zzn) && this.zzI && this.zzk != null && i < remaining2 && !this.zzO) {
                long zzc = this.zzf.zzc(0L);
                zzmu zzmuVar = (zzmu) this.zzk;
                zzikVar = zzmuVar.zza.zzl;
                if (zzikVar != null) {
                    zzikVar2 = zzmuVar.zza.zzl;
                    zzikVar2.zza(zzc);
                }
            }
            int i2 = this.zzm.zzc;
            this.zzt += i;
            if (i == remaining2) {
                this.zzC = null;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0029 -> B:5:0x0009). Please submit an issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final boolean zzN() throws com.google.android.gms.internal.ads.zzly {
        /*
            r9 = this;
            int r0 = r9.zzF
            r1 = -1
            r2 = 1
            r3 = 0
            if (r0 != r1) goto Lb
            r9.zzF = r3
        L9:
            r0 = 1
            goto Lc
        Lb:
            r0 = 0
        Lc:
            int r4 = r9.zzF
            com.google.android.gms.internal.ads.zzlh[] r5 = r9.zzz
            int r6 = r5.length
            r7 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r4 >= r6) goto L2f
            r4 = r5[r4]
            if (r0 == 0) goto L1f
            r4.zzd()
        L1f:
            r9.zzJ(r7)
            boolean r0 = r4.zzh()
            if (r0 != 0) goto L29
            return r3
        L29:
            int r0 = r9.zzF
            int r0 = r0 + r2
            r9.zzF = r0
            goto L9
        L2f:
            java.nio.ByteBuffer r0 = r9.zzC
            if (r0 == 0) goto L3b
            r9.zzM(r0, r7)
            java.nio.ByteBuffer r0 = r9.zzC
            if (r0 == 0) goto L3b
            return r3
        L3b:
            r9.zzF = r1
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzmr.zzN():boolean");
    }

    private final boolean zzO() {
        return this.zzn != null;
    }

    public static boolean zzP(AudioTrack audioTrack) {
        return zzfn.zza >= 29 && audioTrack.isOffloadedPlayback();
    }

    private final boolean zzQ() {
        if (!MimeTypes.AUDIO_RAW.equals(this.zzm.zza.zzm)) {
            return false;
        }
        int i = this.zzm.zza.zzB;
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzlz
    public final int zza(zzab zzabVar) {
        if (!MimeTypes.AUDIO_RAW.equals(zzabVar.zzm)) {
            int i = zzfn.zza;
            return 0;
        } else if (zzfn.zzR(zzabVar.zzB)) {
            return zzabVar.zzB != 2 ? 1 : 2;
        } else {
            int i2 = zzabVar.zzB;
            StringBuilder sb = new StringBuilder(33);
            sb.append("Invalid PCM encoding: ");
            sb.append(i2);
            sb.toString();
            return 0;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzlz
    public final long zzb(boolean z) {
        long j;
        if (!zzO() || this.zzw) {
            return Long.MIN_VALUE;
        }
        long min = Math.min(this.zzf.zzb(z), this.zzm.zzb(zzE()));
        while (!this.zzg.isEmpty() && min >= this.zzg.getFirst().zzd) {
            this.zzq = this.zzg.remove();
        }
        zzmk zzmkVar = this.zzq;
        long j2 = min - zzmkVar.zzd;
        if (zzmkVar.zza.equals(zzbn.zza)) {
            j = this.zzq.zzc + j2;
        } else if (this.zzg.isEmpty()) {
            j = this.zzP.zza(j2) + this.zzq.zzc;
        } else {
            zzmk first = this.zzg.getFirst();
            j = first.zzc - zzfn.zzp(first.zzd - min, this.zzq.zza.zzc);
        }
        return j + this.zzm.zzb(this.zzP.zzb());
    }

    @Override // com.google.android.gms.internal.ads.zzlz
    public final zzbn zzc() {
        return zzF().zza;
    }

    @Override // com.google.android.gms.internal.ads.zzlz
    public final void zzd(zzab zzabVar, int i, @Nullable int[] iArr) throws zzlu {
        if (MimeTypes.AUDIO_RAW.equals(zzabVar.zzm)) {
            zzdy.zzd(zzfn.zzR(zzabVar.zzB));
            int zzm = zzfn.zzm(zzabVar.zzB, zzabVar.zzz);
            int i2 = zzabVar.zzB;
            zzlh[] zzlhVarArr = this.zzc;
            this.zzb.zzq(zzabVar.zzC, zzabVar.zzD);
            if (zzfn.zza < 21 && zzabVar.zzz == 8 && iArr == null) {
                iArr = new int[6];
                for (int i3 = 0; i3 < 6; i3++) {
                    iArr[i3] = i3;
                }
            }
            this.zza.zzo(iArr);
            zzlf zzlfVar = new zzlf(zzabVar.zzA, zzabVar.zzz, zzabVar.zzB);
            for (zzlh zzlhVar : zzlhVarArr) {
                try {
                    zzlf zza = zzlhVar.zza(zzlfVar);
                    if (true == zzlhVar.zzg()) {
                        zzlfVar = zza;
                    }
                } catch (zzlg e) {
                    throw new zzlu(e, zzabVar);
                }
            }
            int i4 = zzlfVar.zzd;
            int i5 = zzlfVar.zzb;
            int zzj = zzfn.zzj(zzlfVar.zzc);
            int zzm2 = zzfn.zzm(i4, zzlfVar.zzc);
            if (i4 == 0) {
                String valueOf = String.valueOf(zzabVar);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 48);
                sb.append("Invalid output encoding (mode=0) for: ");
                sb.append(valueOf);
                throw new zzlu(sb.toString(), zzabVar);
            } else if (zzj != 0) {
                this.zzN = false;
                zzmh zzmhVar = new zzmh(zzabVar, zzm, 0, zzm2, i5, zzj, i4, 0, false, zzlhVarArr);
                if (zzO()) {
                    this.zzl = zzmhVar;
                } else {
                    this.zzm = zzmhVar;
                }
            } else {
                String valueOf2 = String.valueOf(zzabVar);
                StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf2).length() + 54);
                sb2.append("Invalid output channel config (mode=0) for: ");
                sb2.append(valueOf2);
                throw new zzlu(sb2.toString(), zzabVar);
            }
        } else {
            int i6 = zzabVar.zzA;
            int i7 = zzfn.zza;
            String valueOf3 = String.valueOf(zzabVar);
            String.valueOf(valueOf3).length();
            throw new zzlu("Unable to configure passthrough for: ".concat(String.valueOf(valueOf3)), zzabVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzlz
    public final void zze() {
        if (zzO()) {
            this.zzs = 0L;
            this.zzt = 0L;
            this.zzu = 0L;
            this.zzO = false;
            this.zzq = new zzmk(zzF().zza, zzF().zzb, 0L, 0L, null);
            this.zzx = 0L;
            this.zzp = null;
            this.zzg.clear();
            this.zzB = null;
            this.zzC = null;
            this.zzH = false;
            this.zzG = false;
            this.zzF = -1;
            this.zzb.zzp();
            zzH();
            if (this.zzf.zzi()) {
                this.zzn.pause();
            }
            if (zzP(this.zzn)) {
                zzmq zzmqVar = this.zzh;
                if (zzmqVar != null) {
                    zzmqVar.zzb(this.zzn);
                } else {
                    throw null;
                }
            }
            AudioTrack audioTrack = this.zzn;
            this.zzn = null;
            if (zzfn.zza < 21 && !this.zzJ) {
                this.zzK = 0;
            }
            zzmh zzmhVar = this.zzl;
            if (zzmhVar != null) {
                this.zzm = zzmhVar;
                this.zzl = null;
            }
            this.zzf.zze();
            this.zze.close();
            new zzmg(this, "ExoPlayer:AudioTrackReleaseThread", audioTrack).start();
        }
        this.zzj.zza();
        this.zzi.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzlz
    public final void zzf() {
        this.zzv = true;
    }

    @Override // com.google.android.gms.internal.ads.zzlz
    public final void zzg() {
        this.zzI = false;
        if (zzO() && this.zzf.zzl()) {
            this.zzn.pause();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzlz
    public final void zzh() {
        this.zzI = true;
        if (zzO()) {
            this.zzf.zzg();
            this.zzn.play();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzlz
    public final void zzi() throws zzly {
        if (!this.zzG && zzO() && zzN()) {
            zzI();
            this.zzG = true;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzlz
    public final void zzj() {
        zze();
        for (zzlh zzlhVar : this.zzc) {
            zzlhVar.zzf();
        }
        zzlh[] zzlhVarArr = this.zzd;
        int length = zzlhVarArr.length;
        for (int i = 0; i <= 0; i++) {
            zzlhVarArr[i].zzf();
        }
        this.zzI = false;
        this.zzN = false;
    }

    @Override // com.google.android.gms.internal.ads.zzlz
    public final void zzk(zzg zzgVar) {
        if (!this.zzo.equals(zzgVar)) {
            this.zzo = zzgVar;
            zze();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzlz
    public final void zzl(int i) {
        if (this.zzK != i) {
            this.zzK = i;
            this.zzJ = i != 0;
            zze();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzlz
    public final void zzm(zzh zzhVar) {
        if (!this.zzL.equals(zzhVar)) {
            int i = zzhVar.zza;
            float f = zzhVar.zzb;
            if (this.zzn != null) {
                int i2 = this.zzL.zza;
            }
            this.zzL = zzhVar;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzlz
    public final void zzn(zzlw zzlwVar) {
        this.zzk = zzlwVar;
    }

    @Override // com.google.android.gms.internal.ads.zzlz
    public final void zzo(zzbn zzbnVar) {
        zzK(new zzbn(zzfn.zza(zzbnVar.zzc, 0.1f, 8.0f), zzfn.zza(zzbnVar.zzd, 0.1f, 8.0f)), zzF().zzb);
    }

    @Override // com.google.android.gms.internal.ads.zzlz
    public final void zzp(boolean z) {
        zzK(zzF().zza, z);
    }

    @Override // com.google.android.gms.internal.ads.zzlz
    public final void zzq(float f) {
        if (this.zzy != f) {
            this.zzy = f;
            zzL();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzlz
    public final boolean zzr(ByteBuffer byteBuffer, long j, int i) throws zzlv, zzly {
        ByteBuffer byteBuffer2 = this.zzB;
        zzdy.zzd(byteBuffer2 == null || byteBuffer == byteBuffer2);
        if (this.zzl != null) {
            if (!zzN()) {
                return false;
            }
            zzmh zzmhVar = this.zzl;
            zzmh zzmhVar2 = this.zzm;
            int i2 = zzmhVar2.zzc;
            int i3 = zzmhVar.zzc;
            if (zzmhVar2.zzg == zzmhVar.zzg && zzmhVar2.zze == zzmhVar.zze && zzmhVar2.zzf == zzmhVar.zzf && zzmhVar2.zzd == zzmhVar.zzd) {
                this.zzm = zzmhVar;
                this.zzl = null;
                if (zzP(this.zzn)) {
                    this.zzn.setOffloadEndOfStream();
                    AudioTrack audioTrack = this.zzn;
                    zzab zzabVar = this.zzm.zza;
                    audioTrack.setOffloadDelayPadding(zzabVar.zzC, zzabVar.zzD);
                    this.zzO = true;
                }
            } else {
                zzI();
                if (zzs()) {
                    return false;
                }
                zze();
            }
            zzG(j);
        }
        if (!zzO()) {
            try {
                this.zze.block();
                try {
                    zzmh zzmhVar3 = this.zzm;
                    if (zzmhVar3 != null) {
                        AudioTrack zzc = zzmhVar3.zzc(false, this.zzo, this.zzK);
                        this.zzn = zzc;
                        if (zzP(zzc)) {
                            AudioTrack audioTrack2 = this.zzn;
                            if (this.zzh == null) {
                                this.zzh = new zzmq(this);
                            }
                            this.zzh.zza(audioTrack2);
                            AudioTrack audioTrack3 = this.zzn;
                            zzab zzabVar2 = this.zzm.zza;
                            audioTrack3.setOffloadDelayPadding(zzabVar2.zzC, zzabVar2.zzD);
                        }
                        this.zzK = this.zzn.getAudioSessionId();
                        zzmd zzmdVar = this.zzf;
                        AudioTrack audioTrack4 = this.zzn;
                        zzmh zzmhVar4 = this.zzm;
                        int i4 = zzmhVar4.zzc;
                        zzmdVar.zzf(audioTrack4, false, zzmhVar4.zzg, zzmhVar4.zzd, zzmhVar4.zzh);
                        zzL();
                        int i5 = this.zzL.zza;
                        this.zzw = true;
                    } else {
                        throw null;
                    }
                } catch (zzlv e) {
                    zzlw zzlwVar = this.zzk;
                    if (zzlwVar != null) {
                        zzlwVar.zza(e);
                    }
                    throw e;
                }
            } catch (zzlv e2) {
                this.zzi.zzb(e2);
                return false;
            }
        }
        this.zzi.zza();
        if (this.zzw) {
            this.zzx = Math.max(0L, j);
            this.zzv = false;
            this.zzw = false;
            zzG(j);
            if (this.zzI) {
                zzh();
            }
        }
        if (!this.zzf.zzk(zzE())) {
            return false;
        }
        if (this.zzB == null) {
            zzdy.zzd(byteBuffer.order() == ByteOrder.LITTLE_ENDIAN);
            if (!byteBuffer.hasRemaining()) {
                return true;
            }
            int i6 = this.zzm.zzc;
            if (this.zzp != null) {
                if (!zzN()) {
                    return false;
                }
                zzG(j);
                this.zzp = null;
            }
            long zzD = this.zzx + (((zzD() - this.zzb.zzo()) * 1000000) / this.zzm.zza.zzA);
            if (!this.zzv && Math.abs(zzD - j) > 200000) {
                this.zzk.zza(new zzlx(j, zzD));
                this.zzv = true;
            }
            if (this.zzv) {
                if (!zzN()) {
                    return false;
                }
                long j2 = j - zzD;
                this.zzx += j2;
                this.zzv = false;
                zzG(j);
                zzlw zzlwVar2 = this.zzk;
                if (!(zzlwVar2 == null || j2 == 0)) {
                    ((zzmu) zzlwVar2).zza.zzaa();
                }
            }
            int i7 = this.zzm.zzc;
            this.zzs += byteBuffer.remaining();
            this.zzB = byteBuffer;
        }
        zzJ(j);
        if (!this.zzB.hasRemaining()) {
            this.zzB = null;
            return true;
        } else if (!this.zzf.zzj(zzE())) {
            return false;
        } else {
            zze();
            return true;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzlz
    public final boolean zzs() {
        return zzO() && this.zzf.zzh(zzE());
    }

    @Override // com.google.android.gms.internal.ads.zzlz
    public final boolean zzt() {
        return !zzO() || (this.zzG && !zzs());
    }

    @Override // com.google.android.gms.internal.ads.zzlz
    public final boolean zzu(zzab zzabVar) {
        return zza(zzabVar) != 0;
    }
}
