package com.google.android.gms.internal.ads;

import android.graphics.SurfaceTexture;
import android.view.SurfaceHolder;
import android.view.TextureView;
import androidx.annotation.Nullable;
import java.util.Iterator;

/* loaded from: classes6.dex */
public final class zzir implements SurfaceHolder.Callback, TextureView.SurfaceTextureListener, zzvp, zzlt, zzrv, zzpb, zzfv, zzfr, zziw, zzbs, zzgh {
    public final /* synthetic */ zziu zza;

    public /* synthetic */ zzir(zziu zziuVar, zziq zziqVar) {
        this.zza = zziuVar;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        zziu.zzL(this.zza, surfaceTexture);
        zziu.zzI(this.zza, i, i2);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        zziu.zzM(this.zza, null);
        zziu.zzI(this.zza, 0, 0);
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        zziu.zzI(this.zza, i, i2);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        zziu.zzI(this.zza, i2, i3);
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        zziu.zzI(this.zza, 0, 0);
    }

    @Override // com.google.android.gms.internal.ads.zzlt
    public final void zzA(long j) {
        zziu.zzy(this.zza).zzA(j);
    }

    @Override // com.google.android.gms.internal.ads.zzlt
    public final void zzB(Exception exc) {
        zziu.zzy(this.zza).zzB(exc);
    }

    @Override // com.google.android.gms.internal.ads.zzlt
    public final void zzC(int i, long j, long j2) {
        zziu.zzy(this.zza).zzC(i, j, j2);
    }

    @Override // com.google.android.gms.internal.ads.zzvp
    public final void zzD(int i, long j) {
        zziu.zzy(this.zza).zzD(i, j);
    }

    @Override // com.google.android.gms.internal.ads.zzvp
    public final void zzE(Object obj, long j) {
        zziu.zzy(this.zza).zzE(obj, j);
        if (zziu.zzz(this.zza) == obj) {
            Iterator it = zziu.zzA(this.zza).iterator();
            while (it.hasNext()) {
                ((zzbt) it.next()).zzbj();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzvp
    public final void zzF(Exception exc) {
        zziu.zzy(this.zza).zzF(exc);
    }

    @Override // com.google.android.gms.internal.ads.zzvp
    public final void zzG(String str, long j, long j2) {
        zziu.zzy(this.zza).zzG(str, j, j2);
    }

    @Override // com.google.android.gms.internal.ads.zzvp
    public final void zzH(String str) {
        zziu.zzy(this.zza).zzH(str);
    }

    @Override // com.google.android.gms.internal.ads.zzvp
    public final void zzI(zzfy zzfyVar) {
        zziu.zzy(this.zza).zzI(zzfyVar);
        zziu.zzG(this.zza, null);
        zziu.zzF(this.zza, null);
    }

    @Override // com.google.android.gms.internal.ads.zzvp
    public final void zzJ(zzfy zzfyVar) {
        zziu.zzF(this.zza, zzfyVar);
        zziu.zzy(this.zza).zzJ(zzfyVar);
    }

    @Override // com.google.android.gms.internal.ads.zzvp
    public final void zzK(long j, int i) {
        zziu.zzy(this.zza).zzK(j, i);
    }

    @Override // com.google.android.gms.internal.ads.zzvp
    public final void zzL(zzab zzabVar, @Nullable zzfz zzfzVar) {
        zziu.zzG(this.zza, zzabVar);
        zziu.zzy(this.zza).zzL(zzabVar, zzfzVar);
    }

    @Override // com.google.android.gms.internal.ads.zzbs
    public final /* synthetic */ void zza(zzbr zzbrVar) {
    }

    @Override // com.google.android.gms.internal.ads.zzbs
    public final void zzb(boolean z) {
    }

    @Override // com.google.android.gms.internal.ads.zzbs
    public final /* synthetic */ void zzbh(zzaz zzazVar, int i) {
    }

    @Override // com.google.android.gms.internal.ads.zzbs
    public final /* synthetic */ void zzbi(zzbe zzbeVar) {
    }

    @Override // com.google.android.gms.internal.ads.zzbs
    public final /* synthetic */ void zzc(boolean z) {
    }

    @Override // com.google.android.gms.internal.ads.zzbs
    public final void zzf(boolean z, int i) {
        zziu.zzO(this.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzbs
    public final /* synthetic */ void zzg(zzbn zzbnVar) {
    }

    @Override // com.google.android.gms.internal.ads.zzbs
    public final void zzh(int i) {
        zziu.zzO(this.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzbs
    public final /* synthetic */ void zzi(int i) {
    }

    @Override // com.google.android.gms.internal.ads.zzbs
    public final /* synthetic */ void zzj(zzbl zzblVar) {
    }

    @Override // com.google.android.gms.internal.ads.zzbs
    public final /* synthetic */ void zzk(boolean z, int i) {
    }

    @Override // com.google.android.gms.internal.ads.zzbs
    public final /* synthetic */ void zzl(zzbv zzbvVar, zzbv zzbvVar2, int i) {
    }

    @Override // com.google.android.gms.internal.ads.zzbs
    public final /* synthetic */ void zzm() {
    }

    @Override // com.google.android.gms.internal.ads.zzbs
    public final /* synthetic */ void zzn(zzcd zzcdVar, int i) {
    }

    @Override // com.google.android.gms.internal.ads.zzbs
    public final /* synthetic */ void zzo(zzch zzchVar, zzci zzciVar) {
    }

    @Override // com.google.android.gms.internal.ads.zzbs
    public final /* synthetic */ void zzp(zzcr zzcrVar) {
    }

    @Override // com.google.android.gms.internal.ads.zzgh
    public final /* synthetic */ void zzq(boolean z) {
    }

    @Override // com.google.android.gms.internal.ads.zzgh
    public final void zzr(boolean z) {
        zziu.zzO(this.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzlt
    public final void zzs(Exception exc) {
        zziu.zzy(this.zza).zzs(exc);
    }

    @Override // com.google.android.gms.internal.ads.zzlt
    public final void zzt(boolean z) {
        if (zziu.zzZ(this.zza) != z) {
            zziu.zzE(this.zza, z);
            zziu.zzJ(this.zza);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzlt
    public final void zzu(String str, long j, long j2) {
        zziu.zzy(this.zza).zzu(str, j, j2);
    }

    @Override // com.google.android.gms.internal.ads.zzvp
    public final void zzv(zzct zzctVar) {
        zziu.zzH(this.zza, zzctVar);
        zziu.zzy(this.zza).zzv(zzctVar);
        Iterator it = zziu.zzA(this.zza).iterator();
        while (it.hasNext()) {
            ((zzbt) it.next()).zzv(zzctVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzlt
    public final void zzw(String str) {
        zziu.zzy(this.zza).zzw(str);
    }

    @Override // com.google.android.gms.internal.ads.zzlt
    public final void zzx(zzfy zzfyVar) {
        zziu.zzy(this.zza).zzx(zzfyVar);
        zziu.zzC(this.zza, null);
        zziu.zzB(this.zza, null);
    }

    @Override // com.google.android.gms.internal.ads.zzlt
    public final void zzy(zzfy zzfyVar) {
        zziu.zzB(this.zza, zzfyVar);
        zziu.zzy(this.zza).zzy(zzfyVar);
    }

    @Override // com.google.android.gms.internal.ads.zzlt
    public final void zzz(zzab zzabVar, @Nullable zzfz zzfzVar) {
        zziu.zzC(this.zza, zzabVar);
        zziu.zzy(this.zza).zzz(zzabVar, zzfzVar);
    }
}
