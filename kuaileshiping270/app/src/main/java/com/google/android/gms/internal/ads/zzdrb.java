package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.RemoteException;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.gms.ads.formats.NativeAd;
import com.google.android.gms.ads.formats.zza;
import com.google.android.gms.ads.internal.util.zzcb;
import com.google.android.gms.ads.internal.util.zze;
import com.google.android.gms.ads.internal.util.zzg;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.util.concurrent.Executor;

/* loaded from: classes6.dex */
public final class zzdrb {
    public final zzg zza;
    public final zzfef zzb;
    public final zzdqh zzc;
    public final zzdqc zzd;
    @Nullable
    public final zzdrm zze;
    @Nullable
    public final zzdru zzf;
    public final Executor zzg;
    public final Executor zzh;
    public final zzbnw zzi;
    public final zzdpz zzj;

    public zzdrb(zzg zzgVar, zzfef zzfefVar, zzdqh zzdqhVar, zzdqc zzdqcVar, @Nullable zzdrm zzdrmVar, @Nullable zzdru zzdruVar, Executor executor, Executor executor2, zzdpz zzdpzVar) {
        this.zza = zzgVar;
        this.zzb = zzfefVar;
        this.zzi = zzfefVar.zzi;
        this.zzc = zzdqhVar;
        this.zzd = zzdqcVar;
        this.zze = zzdrmVar;
        this.zzf = zzdruVar;
        this.zzg = executor;
        this.zzh = executor2;
        this.zzj = zzdpzVar;
    }

    public static void zzg(RelativeLayout.LayoutParams layoutParams, int i) {
        if (i == 0) {
            layoutParams.addRule(10);
            layoutParams.addRule(9);
        } else if (i == 2) {
            layoutParams.addRule(12);
            layoutParams.addRule(11);
        } else if (i != 3) {
            layoutParams.addRule(10);
            layoutParams.addRule(11);
        } else {
            layoutParams.addRule(12);
            layoutParams.addRule(9);
        }
    }

    private final boolean zzh(@NonNull ViewGroup viewGroup, boolean z) {
        View view;
        FrameLayout.LayoutParams layoutParams;
        if (z) {
            view = this.zzd.zzf();
        } else {
            view = this.zzd.zzg();
        }
        if (view == null) {
            return false;
        }
        viewGroup.removeAllViews();
        if (view.getParent() instanceof ViewGroup) {
            ((ViewGroup) view.getParent()).removeView(view);
        }
        if (((Boolean) zzbgq.zzc().zzb(zzblj.zzcv)).booleanValue()) {
            layoutParams = new FrameLayout.LayoutParams(-1, -1, 17);
        } else {
            layoutParams = new FrameLayout.LayoutParams(-2, -2, 17);
        }
        viewGroup.addView(view, layoutParams);
        return true;
    }

    public final /* synthetic */ void zza(ViewGroup viewGroup) {
        boolean z = viewGroup != null;
        if (this.zzd.zzf() == null) {
            return;
        }
        if (this.zzd.zzc() == 2 || this.zzd.zzc() == 1) {
            this.zza.zzE(this.zzb.zzf, String.valueOf(this.zzd.zzc()), z);
        } else if (this.zzd.zzc() == 6) {
            this.zza.zzE(this.zzb.zzf, ExifInterface.GPS_MEASUREMENT_2D, z);
            this.zza.zzE(this.zzb.zzf, "1", z);
        }
    }

    public final /* synthetic */ void zzb(zzdrw zzdrwVar) {
        ViewGroup viewGroup;
        View view;
        final ViewGroup viewGroup2;
        zzbof zza;
        Drawable drawable;
        IObjectWrapper iObjectWrapper = null;
        if (this.zzc.zze() || this.zzc.zzd()) {
            String[] strArr = {NativeAd.ASSET_ADCHOICES_CONTAINER_VIEW, "3011"};
            for (int i = 0; i < 2; i++) {
                View zzg = zzdrwVar.zzg(strArr[i]);
                if (zzg != null && (zzg instanceof ViewGroup)) {
                    viewGroup = (ViewGroup) zzg;
                    break;
                }
            }
        }
        viewGroup = null;
        Context context = zzdrwVar.zzf().getContext();
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        if (this.zzd.zze() != null) {
            view = this.zzd.zze();
            zzbnw zzbnwVar = this.zzi;
            if (zzbnwVar != null && viewGroup == null) {
                zzg(layoutParams, zzbnwVar.zze);
                view.setLayoutParams(layoutParams);
            }
        } else if (!(this.zzd.zzl() instanceof zzbnr)) {
            view = null;
        } else {
            zzbnr zzbnrVar = (zzbnr) this.zzd.zzl();
            if (viewGroup == null) {
                zzg(layoutParams, zzbnrVar.zzc());
            }
            View zzbnsVar = new zzbns(context, zzbnrVar, layoutParams);
            zzbnsVar.setContentDescription((CharSequence) zzbgq.zzc().zzb(zzblj.zzct));
            view = zzbnsVar;
        }
        if (view != null) {
            if (view.getParent() instanceof ViewGroup) {
                ((ViewGroup) view.getParent()).removeView(view);
            }
            if (viewGroup != null) {
                viewGroup.removeAllViews();
                viewGroup.addView(view);
            } else {
                zza zzaVar = new zza(zzdrwVar.zzf().getContext());
                zzaVar.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                zzaVar.addView(view);
                FrameLayout zzh = zzdrwVar.zzh();
                if (zzh != null) {
                    zzh.addView(zzaVar);
                }
            }
            zzdrwVar.zzq(zzdrwVar.zzk(), view, true);
        }
        zzfss<String> zzfssVar = zzdqx.zza;
        int size = zzfssVar.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                viewGroup2 = null;
                break;
            }
            View zzg2 = zzdrwVar.zzg(zzfssVar.get(i2));
            i2++;
            if (zzg2 instanceof ViewGroup) {
                viewGroup2 = (ViewGroup) zzg2;
                break;
            }
        }
        this.zzh.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzdqy
            @Override // java.lang.Runnable
            public final void run() {
                zzdrb.this.zza(viewGroup2);
            }
        });
        if (viewGroup2 != null) {
            if (zzh(viewGroup2, true)) {
                if (this.zzd.zzr() != null) {
                    this.zzd.zzr().zzaq(new zzdra(zzdrwVar, viewGroup2));
                }
            } else if (!((Boolean) zzbgq.zzc().zzb(zzblj.zzgZ)).booleanValue() || !zzh(viewGroup2, false)) {
                viewGroup2.removeAllViews();
                View zzf = zzdrwVar.zzf();
                Context context2 = zzf != null ? zzf.getContext() : null;
                if (context2 != null && (zza = this.zzj.zza()) != null) {
                    try {
                        IObjectWrapper zzi = zza.zzi();
                        if (!(zzi == null || (drawable = (Drawable) ObjectWrapper.unwrap(zzi)) == null)) {
                            ImageView imageView = new ImageView(context2);
                            imageView.setImageDrawable(drawable);
                            if (zzdrwVar != null) {
                                iObjectWrapper = zzdrwVar.zzj();
                            }
                            if (iObjectWrapper != null) {
                                if (((Boolean) zzbgq.zzc().zzb(zzblj.zzeD)).booleanValue()) {
                                    imageView.setScaleType((ImageView.ScaleType) ObjectWrapper.unwrap(iObjectWrapper));
                                    imageView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                                    viewGroup2.addView(imageView);
                                }
                            }
                            imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                            imageView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                            viewGroup2.addView(imageView);
                        }
                    } catch (RemoteException unused) {
                        zzciz.zzj("Could not get main image drawable");
                    }
                }
            } else if (this.zzd.zzp() != null) {
                this.zzd.zzp().zzaq(new zzdra(zzdrwVar, viewGroup2));
            }
        }
    }

    public final void zzc(@Nullable zzdrw zzdrwVar) {
        if (zzdrwVar != null && this.zze != null && zzdrwVar.zzh() != null && this.zzc.zzf()) {
            try {
                zzdrwVar.zzh().addView(this.zze.zza());
            } catch (zzcpa e) {
                zze.zzb("web view can not be obtained", e);
            }
        }
    }

    public final void zzd(@Nullable zzdrw zzdrwVar) {
        if (zzdrwVar != null) {
            Context context = zzdrwVar.zzf().getContext();
            if (zzcb.zzh(context, this.zzc.zza)) {
                if (!(context instanceof Activity)) {
                    zzciz.zze("Activity context is needed for policy validator.");
                } else if (this.zzf != null && zzdrwVar.zzh() != null) {
                    try {
                        WindowManager windowManager = (WindowManager) context.getSystemService("window");
                        windowManager.addView(this.zzf.zza(zzdrwVar.zzh(), windowManager), zzcb.zzb());
                    } catch (zzcpa e) {
                        zze.zzb("web view can not be obtained", e);
                    }
                }
            }
        }
    }

    public final void zze(final zzdrw zzdrwVar) {
        this.zzg.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzdqz
            @Override // java.lang.Runnable
            public final void run() {
                zzdrb.this.zzb(zzdrwVar);
            }
        });
    }

    public final boolean zzf(@NonNull ViewGroup viewGroup) {
        return zzh(viewGroup, true);
    }
}
