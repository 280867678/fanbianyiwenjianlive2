package com.google.android.gms.internal.ads;

import android.view.View;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.regex.Pattern;

/* loaded from: classes6.dex */
public final class zzfke extends zzfka {
    public static final Pattern zza = Pattern.compile("^[a-zA-Z0-9 ]+$");
    public final zzfkc zzb;
    public final zzfkb zzc;
    public zzflz zze;
    public zzflc zzf;
    public final List<zzfks> zzd = new ArrayList();
    public boolean zzg = false;
    public boolean zzh = false;
    public final String zzi = UUID.randomUUID().toString();

    public zzfke(zzfkb zzfkbVar, zzfkc zzfkcVar) {
        this.zzc = zzfkbVar;
        this.zzb = zzfkcVar;
        zzk(null);
        if (zzfkcVar.zzd() == zzfkd.HTML || zzfkcVar.zzd() == zzfkd.JAVASCRIPT) {
            this.zzf = new zzfld(zzfkcVar.zza());
        } else {
            this.zzf = new zzflf(zzfkcVar.zzi(), null);
        }
        this.zzf.zzj();
        zzfkp.zza().zzd(this);
        zzfkv.zza().zzd(this.zzf.zza(), zzfkbVar.zzb());
    }

    private final void zzk(View view) {
        this.zze = new zzflz(view);
    }

    @Override // com.google.android.gms.internal.ads.zzfka
    public final void zzb(View view, zzfkg zzfkgVar, @Nullable String str) {
        zzfks zzfksVar;
        if (this.zzh) {
            return;
        }
        if (zza.matcher("Ad overlay").matches()) {
            Iterator<zzfks> it = this.zzd.iterator();
            while (true) {
                if (!it.hasNext()) {
                    zzfksVar = null;
                    break;
                }
                zzfksVar = it.next();
                if (zzfksVar.zzb().get() == view) {
                    break;
                }
            }
            if (zzfksVar == null) {
                this.zzd.add(new zzfks(view, zzfkgVar, "Ad overlay"));
                return;
            }
            return;
        }
        throw new IllegalArgumentException("FriendlyObstruction has improperly formatted detailed reason");
    }

    @Override // com.google.android.gms.internal.ads.zzfka
    public final void zzc() {
        if (!this.zzh) {
            this.zze.clear();
            if (!this.zzh) {
                this.zzd.clear();
            }
            this.zzh = true;
            zzfkv.zza().zzc(this.zzf.zza());
            zzfkp.zza().zze(this);
            this.zzf.zzc();
            this.zzf = null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzfka
    public final void zzd(View view) {
        if (!this.zzh && zzf() != view) {
            zzk(view);
            this.zzf.zzb();
            Collection<zzfke> zzc = zzfkp.zza().zzc();
            if (zzc != null && zzc.size() > 0) {
                for (zzfke zzfkeVar : zzc) {
                    if (zzfkeVar != this && zzfkeVar.zzf() == view) {
                        zzfkeVar.zze.clear();
                    }
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzfka
    public final void zze() {
        if (!this.zzg) {
            this.zzg = true;
            zzfkp.zza().zzf(this);
            this.zzf.zzh(zzfkw.zzb().zza());
            this.zzf.zzf(this, this.zzb);
        }
    }

    public final View zzf() {
        return this.zze.get();
    }

    public final zzflc zzg() {
        return this.zzf;
    }

    public final String zzh() {
        return this.zzi;
    }

    public final List<zzfks> zzi() {
        return this.zzd;
    }

    public final boolean zzj() {
        return this.zzg && !this.zzh;
    }
}
