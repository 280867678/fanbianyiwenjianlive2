package com.google.android.gms.internal.ads;

import android.annotation.TargetApi;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.SystemClock;
import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.exifinterface.media.ExifInterface;
import com.bumptech.glide.disklrucache.StrictLineReader;
import com.google.android.exoplayer2.C1080C;
import com.google.android.exoplayer2.audio.DtsUtil;
import com.google.android.exoplayer2.text.cea.Cea608Decoder;
import com.google.android.exoplayer2.text.pgs.PgsDecoder;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes6.dex */
public abstract class zzoj extends zzfx {
    public static final byte[] zzb = {0, 0, 1, 103, 66, ExifInterface.MARKER_SOF0, 11, ExifInterface.MARKER_SOS, Cea608Decoder.CTRL_ROLL_UP_CAPTIONS_2_ROWS, -112, 0, 0, 1, 104, ExifInterface.MARKER_SOF14, 15, 19, Cea608Decoder.CTRL_RESUME_CAPTION_LOADING, 0, 0, 1, 101, -120, -124, StrictLineReader.f90CR, ExifInterface.MARKER_SOF14, 113, 24, -96, 0, Cea608Decoder.CTRL_END_OF_CAPTION, -65, 28, 49, ExifInterface.MARKER_SOF3, Cea608Decoder.CTRL_ROLL_UP_CAPTIONS_4_ROWS, 93, PgsDecoder.INFLATE_HEADER};
    public float zzA;
    @Nullable
    public ArrayDeque<zzoh> zzB;
    @Nullable
    public zzoi zzC;
    @Nullable
    public zzoh zzD;
    public int zzE;
    public boolean zzF;
    public boolean zzG;
    public boolean zzH;
    public boolean zzI;
    public boolean zzJ;
    public boolean zzK;
    public boolean zzL;
    public boolean zzM;
    public boolean zzN;
    public boolean zzO;
    @Nullable
    public zzoa zzP;
    public long zzQ;
    public int zzR;
    public int zzS;
    @Nullable
    public ByteBuffer zzT;
    public boolean zzU;
    public boolean zzV;
    public boolean zzW;
    public boolean zzX;
    public boolean zzY;
    public boolean zzZ;
    public zzfy zza;
    public int zzaa;
    public int zzab;
    public int zzac;
    public boolean zzad;
    public boolean zzae;
    public boolean zzaf;
    public long zzag;
    public long zzah;
    public boolean zzai;
    public boolean zzaj;
    public boolean zzak;
    public long zzal;
    public long zzam;
    public int zzan;
    @Nullable
    public zznl zzao;
    @Nullable
    public zznl zzap;
    public final zzoe zzc;
    public final zzol zzd;
    public final float zze;
    public final zzda zzf;
    public final zzda zzg;
    public final zzda zzh;
    public final zznz zzi;
    public final zzfj<zzab> zzj;
    public final ArrayList<Long> zzk;
    public final MediaCodec.BufferInfo zzl;
    public final long[] zzm;
    public final long[] zzn;
    public final long[] zzo;
    @Nullable
    public zzab zzp;
    @Nullable
    public zzab zzq;
    @Nullable
    public MediaCrypto zzr;
    public boolean zzs;
    public long zzt;
    public float zzu;
    public float zzv;
    @Nullable
    public zzof zzw;
    @Nullable
    public zzab zzx;
    @Nullable
    public MediaFormat zzy;
    public boolean zzz;

    public zzoj(int i, zzoe zzoeVar, zzol zzolVar, boolean z, float f) {
        super(i);
        this.zzc = zzoeVar;
        if (zzolVar != null) {
            this.zzd = zzolVar;
            this.zze = f;
            this.zzf = new zzda(0, 0);
            this.zzg = new zzda(0, 0);
            this.zzh = new zzda(2, 0);
            this.zzi = new zznz();
            this.zzj = new zzfj<>(10);
            this.zzk = new ArrayList<>();
            this.zzl = new MediaCodec.BufferInfo();
            this.zzu = 1.0f;
            this.zzv = 1.0f;
            this.zzt = C1080C.TIME_UNSET;
            this.zzm = new long[10];
            this.zzn = new long[10];
            this.zzo = new long[10];
            this.zzal = C1080C.TIME_UNSET;
            this.zzam = C1080C.TIME_UNSET;
            this.zzi.zzi(0);
            this.zzi.zzb.order(ByteOrder.nativeOrder());
            this.zzA = -1.0f;
            this.zzE = 0;
            this.zzaa = 0;
            this.zzR = -1;
            this.zzS = -1;
            this.zzQ = C1080C.TIME_UNSET;
            this.zzag = C1080C.TIME_UNSET;
            this.zzah = C1080C.TIME_UNSET;
            this.zzab = 0;
            this.zzac = 0;
            return;
        }
        throw null;
    }

    private final void zzS() {
        this.zzY = false;
        this.zzi.zzb();
        this.zzh.zzb();
        this.zzX = false;
        this.zzW = false;
    }

    private final void zzT() throws zzgg {
        if (this.zzad) {
            this.zzab = 1;
            this.zzac = 3;
            return;
        }
        zzao();
        zzam();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    private final boolean zzaA() throws zzgg {
        zzof zzofVar = this.zzw;
        boolean z = 0;
        if (zzofVar == null || this.zzab == 2 || this.zzai) {
            return false;
        }
        if (this.zzR < 0) {
            int zza = zzofVar.zza();
            this.zzR = zza;
            if (zza < 0) {
                return false;
            }
            this.zzg.zzb = this.zzw.zzf(zza);
            this.zzg.zzb();
        }
        if (this.zzab == 1) {
            if (!this.zzO) {
                this.zzae = true;
                this.zzw.zzj(this.zzR, 0, 0, 0L, 4);
                zzaw();
            }
            this.zzab = 2;
            return false;
        } else if (this.zzM) {
            this.zzM = false;
            this.zzg.zzb.put(zzb);
            this.zzw.zzj(this.zzR, 0, 38, 0L, 0);
            zzaw();
            this.zzad = true;
            return true;
        } else {
            if (this.zzaa == 1) {
                for (int i = 0; i < this.zzx.zzo.size(); i++) {
                    this.zzg.zzb.put(this.zzx.zzo.get(i));
                }
                this.zzaa = 2;
            }
            int position = this.zzg.zzb.position();
            zzhr zzh = zzh();
            try {
                int zzbn = zzbn(zzh, this.zzg, 0);
                if (zzF()) {
                    this.zzah = this.zzag;
                }
                if (zzbn == -3) {
                    return false;
                }
                if (zzbn == -5) {
                    if (this.zzaa == 2) {
                        this.zzg.zzb();
                        this.zzaa = 1;
                    }
                    zzR(zzh);
                    return true;
                } else if (this.zzg.zzg()) {
                    if (this.zzaa == 2) {
                        this.zzg.zzb();
                        this.zzaa = 1;
                    }
                    this.zzai = true;
                    if (!this.zzad) {
                        zzav();
                        return false;
                    }
                    try {
                        if (!this.zzO) {
                            this.zzae = true;
                            this.zzw.zzj(this.zzR, 0, 0, 0L, 4);
                            zzaw();
                        }
                        return false;
                    } catch (MediaCodec.CryptoException e) {
                        throw zzbo(e, this.zzp, false, zzk.zzb(e.getErrorCode()));
                    }
                } else if (this.zzad || this.zzg.zzh()) {
                    boolean zzk = this.zzg.zzk();
                    if (zzk) {
                        this.zzg.zza.zzb(position);
                    }
                    if (this.zzF && !zzk) {
                        ByteBuffer byteBuffer = this.zzg.zzb;
                        byte[] bArr = zzeu.zza;
                        int position2 = byteBuffer.position();
                        int i2 = 0;
                        int i3 = 0;
                        while (true) {
                            int i4 = i2 + 1;
                            if (i4 >= position2) {
                                byteBuffer.clear();
                                break;
                            }
                            int i5 = byteBuffer.get(i2) & 255;
                            if (i3 == 3) {
                                if (i5 == 1) {
                                    if ((byteBuffer.get(i4) & DtsUtil.FIRST_BYTE_14B_BE) == 7) {
                                        ByteBuffer duplicate = byteBuffer.duplicate();
                                        duplicate.position(i2 - 3);
                                        duplicate.limit(position2);
                                        byteBuffer.position(0);
                                        byteBuffer.put(duplicate);
                                        break;
                                    }
                                    i5 = 1;
                                }
                            } else if (i5 == 0) {
                                i3++;
                            }
                            if (i5 != 0) {
                                i3 = 0;
                            }
                            i2 = i4;
                        }
                        if (this.zzg.zzb.position() == 0) {
                            return true;
                        }
                        this.zzF = false;
                    }
                    zzda zzdaVar = this.zzg;
                    long j = zzdaVar.zzd;
                    zzoa zzoaVar = this.zzP;
                    if (zzoaVar != null) {
                        j = zzoaVar.zzb(this.zzp, zzdaVar);
                        this.zzag = Math.max(this.zzag, this.zzP.zza(this.zzp));
                    }
                    long j2 = j;
                    if (this.zzg.zzf()) {
                        this.zzk.add(Long.valueOf(j2));
                    }
                    if (this.zzak) {
                        this.zzj.zzd(j2, this.zzp);
                        this.zzak = false;
                    }
                    this.zzag = Math.max(this.zzag, j2);
                    this.zzg.zzj();
                    if (this.zzg.zze()) {
                        zzal(this.zzg);
                    }
                    zzac(this.zzg);
                    try {
                        if (zzk) {
                            this.zzw.zzk(this.zzR, 0, this.zzg.zza, j2, 0);
                        } else {
                            this.zzw.zzj(this.zzR, 0, this.zzg.zzb.limit(), j2, 0);
                        }
                        zzaw();
                        this.zzad = true;
                        this.zzaa = 0;
                        zzfy zzfyVar = this.zza;
                        z = zzfyVar.zzc + 1;
                        zzfyVar.zzc = z;
                        return true;
                    } catch (MediaCodec.CryptoException e2) {
                        throw zzbo(e2, this.zzp, z, zzk.zzb(e2.getErrorCode()));
                    }
                } else {
                    this.zzg.zzb();
                    if (this.zzaa == 2) {
                        this.zzaa = 1;
                    }
                    return true;
                }
            } catch (zzcz e3) {
                zzW(e3);
                zzaC(0);
                zzaa();
                return true;
            }
        }
    }

    private final boolean zzaB() {
        return this.zzS >= 0;
    }

    private final boolean zzaC(int i) throws zzgg {
        zzhr zzh = zzh();
        this.zzf.zzb();
        int zzbn = zzbn(zzh, this.zzf, i | 4);
        if (zzbn == -5) {
            zzR(zzh);
            return true;
        } else if (zzbn != -4 || !this.zzf.zzg()) {
            return false;
        } else {
            this.zzai = true;
            zzav();
            return false;
        }
    }

    private final boolean zzaD(long j) {
        return this.zzt == C1080C.TIME_UNSET || SystemClock.elapsedRealtime() - j < this.zzt;
    }

    private final boolean zzaE(zzab zzabVar) throws zzgg {
        if (!(zzfn.zza < 23 || this.zzw == null || this.zzac == 3 || zzbm() == 0)) {
            float zzO = zzO(this.zzv, zzabVar, zzI());
            float f = this.zzA;
            if (f == zzO) {
                return true;
            }
            if (zzO == -1.0f) {
                zzT();
                return false;
            } else if (f == -1.0f && zzO <= this.zze) {
                return true;
            } else {
                Bundle bundle = new Bundle();
                bundle.putFloat("operating-rate", zzO);
                this.zzw.zzp(bundle);
                this.zzA = zzO;
            }
        }
        return true;
    }

    private final void zzaa() {
        try {
            this.zzw.zzi();
        } finally {
            zzap();
        }
    }

    public static boolean zzau(zzab zzabVar) {
        return zzabVar.zzF == 0;
    }

    @TargetApi(23)
    private final void zzav() throws zzgg {
        int i = this.zzac;
        if (i == 1) {
            zzaa();
        } else if (i == 2) {
            zzaa();
            zzay();
        } else if (i != 3) {
            this.zzaj = true;
            zzad();
        } else {
            zzao();
            zzam();
        }
    }

    private final void zzaw() {
        this.zzR = -1;
        this.zzg.zzb = null;
    }

    private final void zzax() {
        this.zzS = -1;
        this.zzT = null;
    }

    @RequiresApi(23)
    private final void zzay() throws zzgg {
        try {
            throw null;
        } catch (MediaCryptoException e) {
            throw zzbo(e, this.zzp, false, 6006);
        }
    }

    @TargetApi(23)
    private final boolean zzaz() throws zzgg {
        if (this.zzad) {
            this.zzab = 1;
            if (this.zzG || this.zzI) {
                this.zzac = 3;
                return false;
            }
            this.zzac = 2;
        } else {
            zzay();
        }
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzfx, com.google.android.gms.internal.ads.zzil
    public void zzC(float f, float f2) throws zzgg {
        this.zzu = f;
        this.zzv = f2;
        zzaE(this.zzx);
    }

    /* JADX WARN: Code restructure failed: missing block: B:148:0x0279, code lost:
        if (r15.zzq != null) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0128, code lost:
        com.google.android.gms.internal.ads.zzfl.zzb();
        r1 = r15;
        r19 = 0;
     */
    /* JADX WARN: Removed duplicated region for block: B:174:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x032d A[LOOP:2: B:73:0x013e->B:182:0x032d, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:186:0x033d A[Catch: IllegalStateException -> 0x036e, TryCatch #0 {IllegalStateException -> 0x036e, blocks: (B:175:0x030e, B:177:0x0320, B:179:0x0326, B:184:0x0337, B:186:0x033d, B:188:0x0343, B:195:0x0354), top: B:227:0x0133 }] */
    /* JADX WARN: Removed duplicated region for block: B:207:0x037c  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0388  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0334 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:269:0x032c A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.ads.zzil
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void zzK(long r24, long r26) throws com.google.android.gms.internal.ads.zzgg {
        /*
            Method dump skipped, instructions count: 962
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzoj.zzK(long, long):void");
    }

    @Override // com.google.android.gms.internal.ads.zzil
    public boolean zzL() {
        return this.zzaj;
    }

    @Override // com.google.android.gms.internal.ads.zzil
    public boolean zzM() {
        if (this.zzp != null) {
            if (zzH() || zzaB()) {
                return true;
            }
            if (this.zzQ != C1080C.TIME_UNSET && SystemClock.elapsedRealtime() < this.zzQ) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzim
    public final int zzN(zzab zzabVar) throws zzgg {
        try {
            return zzP(this.zzd, zzabVar);
        } catch (zzos e) {
            throw zzbo(e, zzabVar, false, 4002);
        }
    }

    public float zzO(float f, zzab zzabVar, zzab[] zzabVarArr) {
        throw null;
    }

    public abstract int zzP(zzol zzolVar, zzab zzabVar) throws zzos;

    public zzfz zzQ(zzoh zzohVar, zzab zzabVar, zzab zzabVar2) {
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x005a, code lost:
        if (zzaz() == false) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0086, code lost:
        if (zzaz() == false) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x009a, code lost:
        if (zzaz() == false) goto L52;
     */
    @androidx.annotation.Nullable
    @androidx.annotation.CallSuper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.google.android.gms.internal.ads.zzfz zzR(com.google.android.gms.internal.ads.zzhr r13) throws com.google.android.gms.internal.ads.zzgg {
        /*
            Method dump skipped, instructions count: 264
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzoj.zzR(com.google.android.gms.internal.ads.zzhr):com.google.android.gms.internal.ads.zzfz");
    }

    public abstract zzod zzU(zzoh zzohVar, zzab zzabVar, @Nullable MediaCrypto mediaCrypto, float f);

    public abstract List<zzoh> zzV(zzol zzolVar, zzab zzabVar, boolean z) throws zzos;

    public void zzW(Exception exc) {
        throw null;
    }

    public void zzX(String str, long j, long j2) {
        throw null;
    }

    public void zzY(String str) {
        throw null;
    }

    public void zzZ(zzab zzabVar, @Nullable MediaFormat mediaFormat) throws zzgg {
        throw null;
    }

    public void zzab() {
    }

    public void zzac(zzda zzdaVar) throws zzgg {
        throw null;
    }

    public void zzad() throws zzgg {
    }

    public abstract boolean zzae(long j, long j2, @Nullable zzof zzofVar, @Nullable ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, zzab zzabVar) throws zzgg;

    public boolean zzaf(zzab zzabVar) {
        return false;
    }

    public final float zzag() {
        return this.zzu;
    }

    public final long zzah() {
        return this.zzam;
    }

    @Nullable
    public final zzof zzai() {
        return this.zzw;
    }

    public zzog zzaj(Throwable th, @Nullable zzoh zzohVar) {
        return new zzog(th, zzohVar);
    }

    @Nullable
    public final zzoh zzak() {
        return this.zzD;
    }

    public void zzal(zzda zzdaVar) throws zzgg {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:138:0x026a A[Catch: Exception -> 0x03b5, TryCatch #4 {Exception -> 0x03b5, blocks: (B:45:0x00ba, B:48:0x00c7, B:49:0x00d3, B:53:0x00db, B:56:0x00eb, B:57:0x00f0, B:58:0x00f5, B:60:0x0104, B:62:0x0118, B:63:0x011c, B:64:0x0121, B:65:0x012b, B:67:0x012f, B:69:0x013b, B:70:0x0140, B:71:0x0146, B:72:0x0150, B:73:0x016f, B:76:0x0185, B:78:0x018b, B:80:0x0195, B:82:0x019f, B:84:0x01a9, B:87:0x01b5, B:89:0x01bb, B:91:0x01c3, B:93:0x01cb, B:95:0x01d5, B:97:0x01df, B:99:0x01e9, B:103:0x01f6, B:105:0x0200, B:107:0x0208, B:111:0x0213, B:113:0x021d, B:115:0x0221, B:117:0x0229, B:119:0x0231, B:121:0x0235, B:123:0x023f, B:125:0x0247, B:130:0x0251, B:132:0x0259, B:136:0x0264, B:138:0x026a, B:142:0x0275, B:144:0x0279, B:146:0x0283, B:148:0x028d, B:150:0x0295, B:154:0x029f, B:156:0x02a5, B:160:0x02b0, B:162:0x02b6, B:164:0x02be, B:166:0x02c8, B:168:0x02d2, B:170:0x02dc, B:172:0x02e6, B:174:0x02f0, B:176:0x02fa, B:180:0x0307, B:182:0x030f, B:184:0x0313, B:188:0x031e, B:190:0x0326, B:194:0x0331, B:196:0x0337, B:198:0x033f, B:200:0x0343, B:202:0x034b, B:204:0x0353, B:206:0x035d, B:208:0x0367, B:212:0x036d, B:214:0x037e, B:215:0x0385, B:217:0x038c, B:218:0x0395, B:222:0x03aa, B:226:0x03b1, B:227:0x03b4), top: B:249:0x00ba, outer: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:156:0x02a5 A[Catch: Exception -> 0x03b5, TryCatch #4 {Exception -> 0x03b5, blocks: (B:45:0x00ba, B:48:0x00c7, B:49:0x00d3, B:53:0x00db, B:56:0x00eb, B:57:0x00f0, B:58:0x00f5, B:60:0x0104, B:62:0x0118, B:63:0x011c, B:64:0x0121, B:65:0x012b, B:67:0x012f, B:69:0x013b, B:70:0x0140, B:71:0x0146, B:72:0x0150, B:73:0x016f, B:76:0x0185, B:78:0x018b, B:80:0x0195, B:82:0x019f, B:84:0x01a9, B:87:0x01b5, B:89:0x01bb, B:91:0x01c3, B:93:0x01cb, B:95:0x01d5, B:97:0x01df, B:99:0x01e9, B:103:0x01f6, B:105:0x0200, B:107:0x0208, B:111:0x0213, B:113:0x021d, B:115:0x0221, B:117:0x0229, B:119:0x0231, B:121:0x0235, B:123:0x023f, B:125:0x0247, B:130:0x0251, B:132:0x0259, B:136:0x0264, B:138:0x026a, B:142:0x0275, B:144:0x0279, B:146:0x0283, B:148:0x028d, B:150:0x0295, B:154:0x029f, B:156:0x02a5, B:160:0x02b0, B:162:0x02b6, B:164:0x02be, B:166:0x02c8, B:168:0x02d2, B:170:0x02dc, B:172:0x02e6, B:174:0x02f0, B:176:0x02fa, B:180:0x0307, B:182:0x030f, B:184:0x0313, B:188:0x031e, B:190:0x0326, B:194:0x0331, B:196:0x0337, B:198:0x033f, B:200:0x0343, B:202:0x034b, B:204:0x0353, B:206:0x035d, B:208:0x0367, B:212:0x036d, B:214:0x037e, B:215:0x0385, B:217:0x038c, B:218:0x0395, B:222:0x03aa, B:226:0x03b1, B:227:0x03b4), top: B:249:0x00ba, outer: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:162:0x02b6 A[Catch: Exception -> 0x03b5, TryCatch #4 {Exception -> 0x03b5, blocks: (B:45:0x00ba, B:48:0x00c7, B:49:0x00d3, B:53:0x00db, B:56:0x00eb, B:57:0x00f0, B:58:0x00f5, B:60:0x0104, B:62:0x0118, B:63:0x011c, B:64:0x0121, B:65:0x012b, B:67:0x012f, B:69:0x013b, B:70:0x0140, B:71:0x0146, B:72:0x0150, B:73:0x016f, B:76:0x0185, B:78:0x018b, B:80:0x0195, B:82:0x019f, B:84:0x01a9, B:87:0x01b5, B:89:0x01bb, B:91:0x01c3, B:93:0x01cb, B:95:0x01d5, B:97:0x01df, B:99:0x01e9, B:103:0x01f6, B:105:0x0200, B:107:0x0208, B:111:0x0213, B:113:0x021d, B:115:0x0221, B:117:0x0229, B:119:0x0231, B:121:0x0235, B:123:0x023f, B:125:0x0247, B:130:0x0251, B:132:0x0259, B:136:0x0264, B:138:0x026a, B:142:0x0275, B:144:0x0279, B:146:0x0283, B:148:0x028d, B:150:0x0295, B:154:0x029f, B:156:0x02a5, B:160:0x02b0, B:162:0x02b6, B:164:0x02be, B:166:0x02c8, B:168:0x02d2, B:170:0x02dc, B:172:0x02e6, B:174:0x02f0, B:176:0x02fa, B:180:0x0307, B:182:0x030f, B:184:0x0313, B:188:0x031e, B:190:0x0326, B:194:0x0331, B:196:0x0337, B:198:0x033f, B:200:0x0343, B:202:0x034b, B:204:0x0353, B:206:0x035d, B:208:0x0367, B:212:0x036d, B:214:0x037e, B:215:0x0385, B:217:0x038c, B:218:0x0395, B:222:0x03aa, B:226:0x03b1, B:227:0x03b4), top: B:249:0x00ba, outer: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:182:0x030f A[Catch: Exception -> 0x03b5, TryCatch #4 {Exception -> 0x03b5, blocks: (B:45:0x00ba, B:48:0x00c7, B:49:0x00d3, B:53:0x00db, B:56:0x00eb, B:57:0x00f0, B:58:0x00f5, B:60:0x0104, B:62:0x0118, B:63:0x011c, B:64:0x0121, B:65:0x012b, B:67:0x012f, B:69:0x013b, B:70:0x0140, B:71:0x0146, B:72:0x0150, B:73:0x016f, B:76:0x0185, B:78:0x018b, B:80:0x0195, B:82:0x019f, B:84:0x01a9, B:87:0x01b5, B:89:0x01bb, B:91:0x01c3, B:93:0x01cb, B:95:0x01d5, B:97:0x01df, B:99:0x01e9, B:103:0x01f6, B:105:0x0200, B:107:0x0208, B:111:0x0213, B:113:0x021d, B:115:0x0221, B:117:0x0229, B:119:0x0231, B:121:0x0235, B:123:0x023f, B:125:0x0247, B:130:0x0251, B:132:0x0259, B:136:0x0264, B:138:0x026a, B:142:0x0275, B:144:0x0279, B:146:0x0283, B:148:0x028d, B:150:0x0295, B:154:0x029f, B:156:0x02a5, B:160:0x02b0, B:162:0x02b6, B:164:0x02be, B:166:0x02c8, B:168:0x02d2, B:170:0x02dc, B:172:0x02e6, B:174:0x02f0, B:176:0x02fa, B:180:0x0307, B:182:0x030f, B:184:0x0313, B:188:0x031e, B:190:0x0326, B:194:0x0331, B:196:0x0337, B:198:0x033f, B:200:0x0343, B:202:0x034b, B:204:0x0353, B:206:0x035d, B:208:0x0367, B:212:0x036d, B:214:0x037e, B:215:0x0385, B:217:0x038c, B:218:0x0395, B:222:0x03aa, B:226:0x03b1, B:227:0x03b4), top: B:249:0x00ba, outer: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0326 A[Catch: Exception -> 0x03b5, TryCatch #4 {Exception -> 0x03b5, blocks: (B:45:0x00ba, B:48:0x00c7, B:49:0x00d3, B:53:0x00db, B:56:0x00eb, B:57:0x00f0, B:58:0x00f5, B:60:0x0104, B:62:0x0118, B:63:0x011c, B:64:0x0121, B:65:0x012b, B:67:0x012f, B:69:0x013b, B:70:0x0140, B:71:0x0146, B:72:0x0150, B:73:0x016f, B:76:0x0185, B:78:0x018b, B:80:0x0195, B:82:0x019f, B:84:0x01a9, B:87:0x01b5, B:89:0x01bb, B:91:0x01c3, B:93:0x01cb, B:95:0x01d5, B:97:0x01df, B:99:0x01e9, B:103:0x01f6, B:105:0x0200, B:107:0x0208, B:111:0x0213, B:113:0x021d, B:115:0x0221, B:117:0x0229, B:119:0x0231, B:121:0x0235, B:123:0x023f, B:125:0x0247, B:130:0x0251, B:132:0x0259, B:136:0x0264, B:138:0x026a, B:142:0x0275, B:144:0x0279, B:146:0x0283, B:148:0x028d, B:150:0x0295, B:154:0x029f, B:156:0x02a5, B:160:0x02b0, B:162:0x02b6, B:164:0x02be, B:166:0x02c8, B:168:0x02d2, B:170:0x02dc, B:172:0x02e6, B:174:0x02f0, B:176:0x02fa, B:180:0x0307, B:182:0x030f, B:184:0x0313, B:188:0x031e, B:190:0x0326, B:194:0x0331, B:196:0x0337, B:198:0x033f, B:200:0x0343, B:202:0x034b, B:204:0x0353, B:206:0x035d, B:208:0x0367, B:212:0x036d, B:214:0x037e, B:215:0x0385, B:217:0x038c, B:218:0x0395, B:222:0x03aa, B:226:0x03b1, B:227:0x03b4), top: B:249:0x00ba, outer: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0337 A[Catch: Exception -> 0x03b5, TryCatch #4 {Exception -> 0x03b5, blocks: (B:45:0x00ba, B:48:0x00c7, B:49:0x00d3, B:53:0x00db, B:56:0x00eb, B:57:0x00f0, B:58:0x00f5, B:60:0x0104, B:62:0x0118, B:63:0x011c, B:64:0x0121, B:65:0x012b, B:67:0x012f, B:69:0x013b, B:70:0x0140, B:71:0x0146, B:72:0x0150, B:73:0x016f, B:76:0x0185, B:78:0x018b, B:80:0x0195, B:82:0x019f, B:84:0x01a9, B:87:0x01b5, B:89:0x01bb, B:91:0x01c3, B:93:0x01cb, B:95:0x01d5, B:97:0x01df, B:99:0x01e9, B:103:0x01f6, B:105:0x0200, B:107:0x0208, B:111:0x0213, B:113:0x021d, B:115:0x0221, B:117:0x0229, B:119:0x0231, B:121:0x0235, B:123:0x023f, B:125:0x0247, B:130:0x0251, B:132:0x0259, B:136:0x0264, B:138:0x026a, B:142:0x0275, B:144:0x0279, B:146:0x0283, B:148:0x028d, B:150:0x0295, B:154:0x029f, B:156:0x02a5, B:160:0x02b0, B:162:0x02b6, B:164:0x02be, B:166:0x02c8, B:168:0x02d2, B:170:0x02dc, B:172:0x02e6, B:174:0x02f0, B:176:0x02fa, B:180:0x0307, B:182:0x030f, B:184:0x0313, B:188:0x031e, B:190:0x0326, B:194:0x0331, B:196:0x0337, B:198:0x033f, B:200:0x0343, B:202:0x034b, B:204:0x0353, B:206:0x035d, B:208:0x0367, B:212:0x036d, B:214:0x037e, B:215:0x0385, B:217:0x038c, B:218:0x0395, B:222:0x03aa, B:226:0x03b1, B:227:0x03b4), top: B:249:0x00ba, outer: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:214:0x037e A[Catch: Exception -> 0x03b5, TryCatch #4 {Exception -> 0x03b5, blocks: (B:45:0x00ba, B:48:0x00c7, B:49:0x00d3, B:53:0x00db, B:56:0x00eb, B:57:0x00f0, B:58:0x00f5, B:60:0x0104, B:62:0x0118, B:63:0x011c, B:64:0x0121, B:65:0x012b, B:67:0x012f, B:69:0x013b, B:70:0x0140, B:71:0x0146, B:72:0x0150, B:73:0x016f, B:76:0x0185, B:78:0x018b, B:80:0x0195, B:82:0x019f, B:84:0x01a9, B:87:0x01b5, B:89:0x01bb, B:91:0x01c3, B:93:0x01cb, B:95:0x01d5, B:97:0x01df, B:99:0x01e9, B:103:0x01f6, B:105:0x0200, B:107:0x0208, B:111:0x0213, B:113:0x021d, B:115:0x0221, B:117:0x0229, B:119:0x0231, B:121:0x0235, B:123:0x023f, B:125:0x0247, B:130:0x0251, B:132:0x0259, B:136:0x0264, B:138:0x026a, B:142:0x0275, B:144:0x0279, B:146:0x0283, B:148:0x028d, B:150:0x0295, B:154:0x029f, B:156:0x02a5, B:160:0x02b0, B:162:0x02b6, B:164:0x02be, B:166:0x02c8, B:168:0x02d2, B:170:0x02dc, B:172:0x02e6, B:174:0x02f0, B:176:0x02fa, B:180:0x0307, B:182:0x030f, B:184:0x0313, B:188:0x031e, B:190:0x0326, B:194:0x0331, B:196:0x0337, B:198:0x033f, B:200:0x0343, B:202:0x034b, B:204:0x0353, B:206:0x035d, B:208:0x0367, B:212:0x036d, B:214:0x037e, B:215:0x0385, B:217:0x038c, B:218:0x0395, B:222:0x03aa, B:226:0x03b1, B:227:0x03b4), top: B:249:0x00ba, outer: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:217:0x038c A[Catch: Exception -> 0x03b5, TryCatch #4 {Exception -> 0x03b5, blocks: (B:45:0x00ba, B:48:0x00c7, B:49:0x00d3, B:53:0x00db, B:56:0x00eb, B:57:0x00f0, B:58:0x00f5, B:60:0x0104, B:62:0x0118, B:63:0x011c, B:64:0x0121, B:65:0x012b, B:67:0x012f, B:69:0x013b, B:70:0x0140, B:71:0x0146, B:72:0x0150, B:73:0x016f, B:76:0x0185, B:78:0x018b, B:80:0x0195, B:82:0x019f, B:84:0x01a9, B:87:0x01b5, B:89:0x01bb, B:91:0x01c3, B:93:0x01cb, B:95:0x01d5, B:97:0x01df, B:99:0x01e9, B:103:0x01f6, B:105:0x0200, B:107:0x0208, B:111:0x0213, B:113:0x021d, B:115:0x0221, B:117:0x0229, B:119:0x0231, B:121:0x0235, B:123:0x023f, B:125:0x0247, B:130:0x0251, B:132:0x0259, B:136:0x0264, B:138:0x026a, B:142:0x0275, B:144:0x0279, B:146:0x0283, B:148:0x028d, B:150:0x0295, B:154:0x029f, B:156:0x02a5, B:160:0x02b0, B:162:0x02b6, B:164:0x02be, B:166:0x02c8, B:168:0x02d2, B:170:0x02dc, B:172:0x02e6, B:174:0x02f0, B:176:0x02fa, B:180:0x0307, B:182:0x030f, B:184:0x0313, B:188:0x031e, B:190:0x0326, B:194:0x0331, B:196:0x0337, B:198:0x033f, B:200:0x0343, B:202:0x034b, B:204:0x0353, B:206:0x035d, B:208:0x0367, B:212:0x036d, B:214:0x037e, B:215:0x0385, B:217:0x038c, B:218:0x0395, B:222:0x03aa, B:226:0x03b1, B:227:0x03b4), top: B:249:0x00ba, outer: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:226:0x03b1 A[Catch: Exception -> 0x03b5, TRY_ENTER, TryCatch #4 {Exception -> 0x03b5, blocks: (B:45:0x00ba, B:48:0x00c7, B:49:0x00d3, B:53:0x00db, B:56:0x00eb, B:57:0x00f0, B:58:0x00f5, B:60:0x0104, B:62:0x0118, B:63:0x011c, B:64:0x0121, B:65:0x012b, B:67:0x012f, B:69:0x013b, B:70:0x0140, B:71:0x0146, B:72:0x0150, B:73:0x016f, B:76:0x0185, B:78:0x018b, B:80:0x0195, B:82:0x019f, B:84:0x01a9, B:87:0x01b5, B:89:0x01bb, B:91:0x01c3, B:93:0x01cb, B:95:0x01d5, B:97:0x01df, B:99:0x01e9, B:103:0x01f6, B:105:0x0200, B:107:0x0208, B:111:0x0213, B:113:0x021d, B:115:0x0221, B:117:0x0229, B:119:0x0231, B:121:0x0235, B:123:0x023f, B:125:0x0247, B:130:0x0251, B:132:0x0259, B:136:0x0264, B:138:0x026a, B:142:0x0275, B:144:0x0279, B:146:0x0283, B:148:0x028d, B:150:0x0295, B:154:0x029f, B:156:0x02a5, B:160:0x02b0, B:162:0x02b6, B:164:0x02be, B:166:0x02c8, B:168:0x02d2, B:170:0x02dc, B:172:0x02e6, B:174:0x02f0, B:176:0x02fa, B:180:0x0307, B:182:0x030f, B:184:0x0313, B:188:0x031e, B:190:0x0326, B:194:0x0331, B:196:0x0337, B:198:0x033f, B:200:0x0343, B:202:0x034b, B:204:0x0353, B:206:0x035d, B:208:0x0367, B:212:0x036d, B:214:0x037e, B:215:0x0385, B:217:0x038c, B:218:0x0395, B:222:0x03aa, B:226:0x03b1, B:227:0x03b4), top: B:249:0x00ba, outer: #3 }] */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [com.google.android.gms.internal.ads.zzoz, android.view.Surface, android.media.MediaCrypto] */
    /* JADX WARN: Type inference failed for: r10v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void zzam() throws com.google.android.gms.internal.ads.zzgg {
        /*
            Method dump skipped, instructions count: 1049
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzoj.zzam():void");
    }

    @CallSuper
    public void zzan(long j) {
        while (true) {
            int i = this.zzan;
            if (i != 0 && j >= this.zzo[0]) {
                long[] jArr = this.zzm;
                this.zzal = jArr[0];
                this.zzam = this.zzn[0];
                int i2 = i - 1;
                this.zzan = i2;
                System.arraycopy(jArr, 1, jArr, 0, i2);
                long[] jArr2 = this.zzn;
                System.arraycopy(jArr2, 1, jArr2, 0, this.zzan);
                long[] jArr3 = this.zzo;
                System.arraycopy(jArr3, 1, jArr3, 0, this.zzan);
                zzab();
            } else {
                return;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.android.gms.internal.ads.zznl, com.google.android.gms.internal.ads.zzof, android.media.MediaCrypto] */
    public final void zzao() {
        try {
            zzof zzofVar = this.zzw;
            if (zzofVar != null) {
                zzofVar.zzl();
                this.zza.zzb++;
                zzY(this.zzD.zza);
            }
        } finally {
            this.zzw = null;
            this.zzr = null;
            this.zzao = null;
            zzaq();
        }
    }

    @CallSuper
    public void zzap() {
        zzaw();
        zzax();
        this.zzQ = C1080C.TIME_UNSET;
        this.zzae = false;
        this.zzad = false;
        this.zzM = false;
        this.zzN = false;
        this.zzU = false;
        this.zzV = false;
        this.zzk.clear();
        this.zzag = C1080C.TIME_UNSET;
        this.zzah = C1080C.TIME_UNSET;
        zzoa zzoaVar = this.zzP;
        if (zzoaVar != null) {
            zzoaVar.zzc();
        }
        this.zzab = 0;
        this.zzac = 0;
        this.zzaa = this.zzZ ? 1 : 0;
    }

    @CallSuper
    public final void zzaq() {
        zzap();
        this.zzP = null;
        this.zzB = null;
        this.zzD = null;
        this.zzx = null;
        this.zzy = null;
        this.zzz = false;
        this.zzaf = false;
        this.zzA = -1.0f;
        this.zzE = 0;
        this.zzF = false;
        this.zzG = false;
        this.zzH = false;
        this.zzI = false;
        this.zzJ = false;
        this.zzK = false;
        this.zzL = false;
        this.zzO = false;
        this.zzZ = false;
        this.zzaa = 0;
        this.zzs = false;
    }

    public final boolean zzar() throws zzgg {
        boolean zzas = zzas();
        if (zzas) {
            zzam();
        }
        return zzas;
    }

    public final boolean zzas() {
        if (this.zzw == null) {
            return false;
        }
        if (this.zzac == 3 || this.zzG || ((this.zzH && !this.zzaf) || (this.zzI && this.zzae))) {
            zzao();
            return true;
        }
        zzaa();
        return false;
    }

    public boolean zzat(zzoh zzohVar) {
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzfx, com.google.android.gms.internal.ads.zzim
    public final int zze() {
        return 8;
    }

    @Override // com.google.android.gms.internal.ads.zzfx
    public void zzq() {
        this.zzp = null;
        this.zzal = C1080C.TIME_UNSET;
        this.zzam = C1080C.TIME_UNSET;
        this.zzan = 0;
        zzas();
    }

    @Override // com.google.android.gms.internal.ads.zzfx
    public void zzr(boolean z, boolean z2) throws zzgg {
        this.zza = new zzfy();
    }

    @Override // com.google.android.gms.internal.ads.zzfx
    public void zzs(long j, boolean z) throws zzgg {
        this.zzai = false;
        this.zzaj = false;
        if (this.zzW) {
            this.zzi.zzb();
            this.zzh.zzb();
            this.zzX = false;
        } else {
            zzar();
        }
        if (this.zzj.zza() > 0) {
            this.zzak = true;
        }
        this.zzj.zze();
        int i = this.zzan;
        if (i != 0) {
            int i2 = i - 1;
            this.zzam = this.zzn[i2];
            this.zzal = this.zzm[i2];
            this.zzan = 0;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzfx
    public void zzt() {
        try {
            zzS();
            zzao();
        } finally {
            this.zzap = null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzfx
    public final void zzw(zzab[] zzabVarArr, long j, long j2) throws zzgg {
        boolean z = true;
        if (this.zzam == C1080C.TIME_UNSET) {
            if (this.zzal != C1080C.TIME_UNSET) {
                z = false;
            }
            zzdy.zzf(z);
            this.zzal = j;
            this.zzam = j2;
            return;
        }
        int i = this.zzan;
        if (i == 10) {
            long j3 = this.zzn[9];
            StringBuilder sb = new StringBuilder(65);
            sb.append("Too many stream changes, so dropping offset: ");
            sb.append(j3);
            sb.toString();
        } else {
            this.zzan = i + 1;
        }
        long[] jArr = this.zzm;
        int i2 = this.zzan - 1;
        jArr[i2] = j;
        this.zzn[i2] = j2;
        this.zzo[i2] = this.zzag;
    }
}
