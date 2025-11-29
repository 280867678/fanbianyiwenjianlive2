package com.google.android.gms.ads.internal.overlay;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.impl.C2141R;
import com.google.android.gms.ads.internal.zzt;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.internal.ads.zzbgo;
import com.google.android.gms.internal.ads.zzbgq;
import com.google.android.gms.internal.ads.zzblj;
import com.google.android.gms.internal.ads.zzcis;
import com.google.android.gms.internal.ads.zzciz;

/* loaded from: classes6.dex */
public final class zzr extends FrameLayout implements View.OnClickListener {
    public final ImageButton zza;
    public final zzaa zzb;

    public zzr(Context context, zzq zzqVar, @Nullable zzaa zzaaVar) {
        super(context);
        this.zzb = zzaaVar;
        setOnClickListener(this);
        this.zza = new ImageButton(context);
        zzc();
        this.zza.setBackgroundColor(0);
        this.zza.setOnClickListener(this);
        ImageButton imageButton = this.zza;
        zzbgo.zzb();
        int zzs = zzcis.zzs(context, zzqVar.zza);
        zzbgo.zzb();
        int zzs2 = zzcis.zzs(context, 0);
        zzbgo.zzb();
        int zzs3 = zzcis.zzs(context, zzqVar.zzb);
        zzbgo.zzb();
        imageButton.setPadding(zzs, zzs2, zzs3, zzcis.zzs(context, zzqVar.zzc));
        this.zza.setContentDescription("Interstitial close button");
        ImageButton imageButton2 = this.zza;
        zzbgo.zzb();
        int zzs4 = zzcis.zzs(context, zzqVar.zzd + zzqVar.zza + zzqVar.zzb);
        zzbgo.zzb();
        addView(imageButton2, new FrameLayout.LayoutParams(zzs4, zzcis.zzs(context, zzqVar.zzd + zzqVar.zzc), 17));
        long longValue = ((Long) zzbgq.zzc().zzb(zzblj.zzaQ)).longValue();
        if (longValue > 0) {
            zzp zzpVar = ((Boolean) zzbgq.zzc().zzb(zzblj.zzaR)).booleanValue() ? new zzp(this) : null;
            this.zza.setAlpha(0.0f);
            this.zza.animate().alpha(1.0f).setDuration(longValue).setListener(zzpVar);
        }
    }

    private final void zzc() {
        String str = (String) zzbgq.zzc().zzb(zzblj.zzaP);
        if (!PlatformVersion.isAtLeastLollipop() || TextUtils.isEmpty(str) || "default".equals(str)) {
            this.zza.setImageResource(17301527);
            return;
        }
        Resources zzd = zzt.zzo().zzd();
        if (zzd != null) {
            Drawable drawable = null;
            try {
                if ("white".equals(str)) {
                    drawable = zzd.getDrawable(C2141R.C2142drawable.admob_close_button_white_circle_black_cross);
                } else if ("black".equals(str)) {
                    drawable = zzd.getDrawable(C2141R.C2142drawable.admob_close_button_black_circle_white_cross);
                }
            } catch (Resources.NotFoundException unused) {
                zzciz.zze("Close button resource not found, falling back to default.");
            }
            if (drawable == null) {
                this.zza.setImageResource(17301527);
                return;
            }
            this.zza.setImageDrawable(drawable);
            this.zza.setScaleType(ImageView.ScaleType.CENTER);
            return;
        }
        this.zza.setImageResource(17301527);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        zzaa zzaaVar = this.zzb;
        if (zzaaVar != null) {
            zzaaVar.zzbR();
        }
    }

    public final void zzb(boolean z) {
        if (z) {
            this.zza.setVisibility(8);
            if (((Long) zzbgq.zzc().zzb(zzblj.zzaQ)).longValue() > 0) {
                this.zza.animate().cancel();
                this.zza.clearAnimation();
                return;
            }
            return;
        }
        this.zza.setVisibility(0);
    }
}
