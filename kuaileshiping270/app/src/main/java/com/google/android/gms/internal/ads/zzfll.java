package com.google.android.gms.internal.ads;

import android.view.View;
import android.view.ViewParent;
import java.util.HashMap;
import java.util.HashSet;

/* loaded from: classes6.dex */
public final class zzfll {
    public final HashMap<View, String> zza = new HashMap<>();
    public final HashMap<View, zzflk> zzb = new HashMap<>();
    public final HashMap<String, View> zzc = new HashMap<>();
    public final HashSet<View> zzd = new HashSet<>();
    public final HashSet<String> zze = new HashSet<>();
    public final HashSet<String> zzf = new HashSet<>();
    public final HashMap<String, String> zzg = new HashMap<>();
    public boolean zzh;

    public final View zza(String str) {
        return this.zzc.get(str);
    }

    public final zzflk zzb(View view) {
        zzflk zzflkVar = this.zzb.get(view);
        if (zzflkVar != null) {
            this.zzb.remove(view);
        }
        return zzflkVar;
    }

    public final String zzc(String str) {
        return this.zzg.get(str);
    }

    public final String zzd(View view) {
        if (this.zza.size() == 0) {
            return null;
        }
        String str = this.zza.get(view);
        if (str != null) {
            this.zza.remove(view);
        }
        return str;
    }

    public final HashSet<String> zze() {
        return this.zzf;
    }

    public final HashSet<String> zzf() {
        return this.zze;
    }

    public final void zzg() {
        this.zza.clear();
        this.zzb.clear();
        this.zzc.clear();
        this.zzd.clear();
        this.zze.clear();
        this.zzf.clear();
        this.zzg.clear();
        this.zzh = false;
    }

    public final void zzh() {
        this.zzh = true;
    }

    public final void zzi() {
        zzfkp zza = zzfkp.zza();
        if (zza != null) {
            for (zzfke zzfkeVar : zza.zzb()) {
                View zzf = zzfkeVar.zzf();
                if (zzfkeVar.zzj()) {
                    String zzh = zzfkeVar.zzh();
                    if (zzf != null) {
                        String str = null;
                        if (!zzf.hasWindowFocus()) {
                            str = "noWindowFocus";
                        } else {
                            HashSet hashSet = new HashSet();
                            View view = zzf;
                            while (true) {
                                if (view == null) {
                                    this.zzd.addAll(hashSet);
                                    break;
                                }
                                String zzb = zzflj.zzb(view);
                                if (zzb != null) {
                                    str = zzb;
                                    break;
                                }
                                hashSet.add(view);
                                ViewParent parent = view.getParent();
                                view = parent instanceof View ? (View) parent : null;
                            }
                        }
                        if (str == null) {
                            this.zze.add(zzh);
                            this.zza.put(zzf, zzh);
                            for (zzfks zzfksVar : zzfkeVar.zzi()) {
                                View view2 = zzfksVar.zzb().get();
                                if (view2 != null) {
                                    zzflk zzflkVar = this.zzb.get(view2);
                                    if (zzflkVar != null) {
                                        zzflkVar.zzc(zzfkeVar.zzh());
                                    } else {
                                        this.zzb.put(view2, new zzflk(zzfksVar, zzfkeVar.zzh()));
                                    }
                                }
                            }
                        } else {
                            this.zzf.add(zzh);
                            this.zzc.put(zzh, zzf);
                            this.zzg.put(zzh, str);
                        }
                    } else {
                        this.zzf.add(zzh);
                        this.zzg.put(zzh, "noAdView");
                    }
                }
            }
        }
    }

    public final int zzj(View view) {
        if (this.zzd.contains(view)) {
            return 1;
        }
        return this.zzh ? 2 : 3;
    }
}
