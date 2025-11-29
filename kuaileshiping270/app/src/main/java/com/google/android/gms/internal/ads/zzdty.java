package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import com.google.android.gms.ads.internal.zzt;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.util.Collections;

/* loaded from: classes6.dex */
public final class zzdty extends zzbub implements ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener, zzbnt {
    public View zza;
    public zzbiz zzb;
    public zzdpx zzc;
    public boolean zzd = false;
    public boolean zze = false;

    public zzdty(zzdpx zzdpxVar, zzdqc zzdqcVar) {
        this.zza = zzdqcVar.zzf();
        this.zzb = zzdqcVar.zzj();
        this.zzc = zzdpxVar;
        if (zzdqcVar.zzr() != null) {
            zzdqcVar.zzr().zzao(this);
        }
    }

    private final void zzg() {
        View view;
        zzdpx zzdpxVar = this.zzc;
        if (zzdpxVar != null && (view = this.zza) != null) {
            zzdpxVar.zzv(view, Collections.emptyMap(), Collections.emptyMap(), zzdpx.zzP(this.zza));
        }
    }

    private final void zzh() {
        View view = this.zza;
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.zza);
            }
        }
    }

    public static final void zzi(zzbuf zzbufVar, int i) {
        try {
            zzbufVar.zze(i);
        } catch (RemoteException e) {
            zzciz.zzl("#007 Could not call remote method.", e);
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        zzg();
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        zzg();
    }

    @Override // com.google.android.gms.internal.ads.zzbuc
    public final zzbiz zzb() throws RemoteException {
        Preconditions.checkMainThread("#008 Must be called on the main UI thread.");
        if (!this.zzd) {
            return this.zzb;
        }
        zzciz.zzg("getVideoController: Instream ad should not be used after destroyed");
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzbuc
    public final zzbof zzc() {
        Preconditions.checkMainThread("#008 Must be called on the main UI thread.");
        if (this.zzd) {
            zzciz.zzg("getVideoController: Instream ad should not be used after destroyed");
            return null;
        }
        zzdpx zzdpxVar = this.zzc;
        if (zzdpxVar == null || zzdpxVar.zza() == null) {
            return null;
        }
        return this.zzc.zza().zza();
    }

    @Override // com.google.android.gms.internal.ads.zzbuc
    public final void zzd() throws RemoteException {
        Preconditions.checkMainThread("#008 Must be called on the main UI thread.");
        zzh();
        zzdpx zzdpxVar = this.zzc;
        if (zzdpxVar != null) {
            zzdpxVar.zzT();
        }
        this.zzc = null;
        this.zza = null;
        this.zzb = null;
        this.zzd = true;
    }

    @Override // com.google.android.gms.internal.ads.zzbuc
    public final void zze(IObjectWrapper iObjectWrapper) throws RemoteException {
        Preconditions.checkMainThread("#008 Must be called on the main UI thread.");
        zzf(iObjectWrapper, new zzdtx(this));
    }

    @Override // com.google.android.gms.internal.ads.zzbuc
    public final void zzf(IObjectWrapper iObjectWrapper, zzbuf zzbufVar) throws RemoteException {
        String str;
        Preconditions.checkMainThread("#008 Must be called on the main UI thread.");
        if (this.zzd) {
            zzciz.zzg("Instream ad can not be shown after destroy().");
            zzi(zzbufVar, 2);
            return;
        }
        View view = this.zza;
        if (view == null || this.zzb == null) {
            String str2 = view == null ? "can not get video view." : "can not get video controller.";
            if (str2.length() != 0) {
                str = "Instream internal error: ".concat(str2);
            } else {
                str = new String("Instream internal error: ");
            }
            zzciz.zzg(str);
            zzi(zzbufVar, 0);
        } else if (this.zze) {
            zzciz.zzg("Instream ad should not be used again.");
            zzi(zzbufVar, 1);
        } else {
            this.zze = true;
            zzh();
            ((ViewGroup) ObjectWrapper.unwrap(iObjectWrapper)).addView(this.zza, new ViewGroup.LayoutParams(-1, -1));
            zzt.zzx();
            zzcjz.zza(this.zza, this);
            zzt.zzx();
            zzcjz.zzb(this.zza, this);
            zzg();
            try {
                zzbufVar.zzf();
            } catch (RemoteException e) {
                zzciz.zzl("#007 Could not call remote method.", e);
            }
        }
    }
}
