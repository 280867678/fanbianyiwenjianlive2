package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import androidx.collection.SimpleArrayMap;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class zzdqn {
    public static final zzdqn zza = new zzdqn(new zzdql());
    @Nullable
    public final zzbpj zzb;
    @Nullable
    public final zzbpg zzc;
    @Nullable
    public final zzbpw zzd;
    @Nullable
    public final zzbpt zze;
    @Nullable
    public final zzbui zzf;
    public final SimpleArrayMap<String, zzbpp> zzg;
    public final SimpleArrayMap<String, zzbpm> zzh;

    public zzdqn(zzdql zzdqlVar) {
        this.zzb = zzdqlVar.zza;
        this.zzc = zzdqlVar.zzb;
        this.zzd = zzdqlVar.zzc;
        this.zzg = new SimpleArrayMap<>(zzdqlVar.zzf);
        this.zzh = new SimpleArrayMap<>(zzdqlVar.zzg);
        this.zze = zzdqlVar.zzd;
        this.zzf = zzdqlVar.zze;
    }

    @Nullable
    public final zzbpg zza() {
        return this.zzc;
    }

    @Nullable
    public final zzbpj zzb() {
        return this.zzb;
    }

    @Nullable
    public final zzbpm zzc(String str) {
        return this.zzh.get(str);
    }

    @Nullable
    public final zzbpp zzd(String str) {
        return this.zzg.get(str);
    }

    @Nullable
    public final zzbpt zze() {
        return this.zze;
    }

    @Nullable
    public final zzbpw zzf() {
        return this.zzd;
    }

    @Nullable
    public final zzbui zzg() {
        return this.zzf;
    }

    public final ArrayList<String> zzh() {
        ArrayList<String> arrayList = new ArrayList<>(this.zzg.size());
        for (int i = 0; i < this.zzg.size(); i++) {
            arrayList.add(this.zzg.keyAt(i));
        }
        return arrayList;
    }

    public final ArrayList<String> zzi() {
        ArrayList<String> arrayList = new ArrayList<>();
        if (this.zzd != null) {
            arrayList.add(Integer.toString(6));
        }
        if (this.zzb != null) {
            arrayList.add(Integer.toString(1));
        }
        if (this.zzc != null) {
            arrayList.add(Integer.toString(2));
        }
        if (this.zzg.size() > 0) {
            arrayList.add(Integer.toString(3));
        }
        if (this.zzf != null) {
            arrayList.add(Integer.toString(7));
        }
        return arrayList;
    }
}
