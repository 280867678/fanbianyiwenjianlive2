package com.google.android.gms.internal.ads;

import android.location.Location;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.ads.mediation.MediationExtrasReceiver;
import com.google.android.gms.ads.mediation.NetworkExtras;
import com.google.android.gms.ads.mediation.admob.AdMobExtras;
import com.google.android.gms.ads.mediation.customevent.CustomEvent;
import com.google.android.gms.ads.query.AdInfo;
import com.google.android.gms.common.internal.Preconditions;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/* loaded from: classes6.dex */
public final class zzbjf {
    public Date zzg;
    public String zzh;
    public Location zzk;
    public String zzl;
    public String zzm;
    public boolean zzo;
    public AdInfo zzp;
    public String zzq;
    public final HashSet<String> zza = new HashSet<>();
    public final Bundle zzb = new Bundle();
    public final HashMap<Class<? extends NetworkExtras>, NetworkExtras> zzc = new HashMap<>();
    public final HashSet<String> zzd = new HashSet<>();
    public final Bundle zze = new Bundle();
    public final HashSet<String> zzf = new HashSet<>();
    public final List<String> zzi = new ArrayList();
    public int zzj = -1;
    public int zzn = -1;
    public int zzr = 60000;

    public static /* bridge */ /* synthetic */ boolean zzL(zzbjf zzbjfVar) {
        return zzbjfVar.zzo;
    }

    public static /* bridge */ /* synthetic */ int zza(zzbjf zzbjfVar) {
        return zzbjfVar.zzj;
    }

    public static /* bridge */ /* synthetic */ int zzb(zzbjf zzbjfVar) {
        return zzbjfVar.zzr;
    }

    public static /* bridge */ /* synthetic */ int zzc(zzbjf zzbjfVar) {
        return zzbjfVar.zzn;
    }

    public static /* bridge */ /* synthetic */ Location zzd(zzbjf zzbjfVar) {
        return zzbjfVar.zzk;
    }

    public static /* bridge */ /* synthetic */ Bundle zze(zzbjf zzbjfVar) {
        return zzbjfVar.zze;
    }

    public static /* bridge */ /* synthetic */ Bundle zzf(zzbjf zzbjfVar) {
        return zzbjfVar.zzb;
    }

    public static /* bridge */ /* synthetic */ AdInfo zzg(zzbjf zzbjfVar) {
        return zzbjfVar.zzp;
    }

    public static /* bridge */ /* synthetic */ String zzh(zzbjf zzbjfVar) {
        return zzbjfVar.zzq;
    }

    public static /* bridge */ /* synthetic */ String zzi(zzbjf zzbjfVar) {
        return zzbjfVar.zzh;
    }

    public static /* bridge */ /* synthetic */ String zzj(zzbjf zzbjfVar) {
        return zzbjfVar.zzl;
    }

    public static /* bridge */ /* synthetic */ String zzk(zzbjf zzbjfVar) {
        return zzbjfVar.zzm;
    }

    public static /* bridge */ /* synthetic */ Date zzl(zzbjf zzbjfVar) {
        return zzbjfVar.zzg;
    }

    public static /* bridge */ /* synthetic */ HashMap zzm(zzbjf zzbjfVar) {
        return zzbjfVar.zzc;
    }

    public static /* bridge */ /* synthetic */ HashSet zzn(zzbjf zzbjfVar) {
        return zzbjfVar.zzf;
    }

    public static /* bridge */ /* synthetic */ HashSet zzo(zzbjf zzbjfVar) {
        return zzbjfVar.zza;
    }

    public static /* bridge */ /* synthetic */ HashSet zzp(zzbjf zzbjfVar) {
        return zzbjfVar.zzd;
    }

    public static /* bridge */ /* synthetic */ List zzq(zzbjf zzbjfVar) {
        return zzbjfVar.zzi;
    }

    public final void zzA(String str) {
        this.zzq = str;
    }

    @Deprecated
    public final void zzB(Date date) {
        this.zzg = date;
    }

    public final void zzC(String str) {
        this.zzh = str;
    }

    @Deprecated
    public final void zzD(int i) {
        this.zzj = i;
    }

    public final void zzE(int i) {
        this.zzr = i;
    }

    @Deprecated
    public final void zzF(boolean z) {
        this.zzo = z;
    }

    public final void zzG(Location location) {
        this.zzk = location;
    }

    public final void zzH(List<String> list) {
        this.zzi.clear();
        for (String str : list) {
            if (TextUtils.isEmpty(str)) {
                zzciz.zzj("neighboring content URL should not be null or empty");
            } else {
                this.zzi.add(str);
            }
        }
    }

    public final void zzI(String str) {
        this.zzl = str;
    }

    public final void zzJ(String str) {
        this.zzm = str;
    }

    @Deprecated
    public final void zzK(boolean z) {
        this.zzn = z ? 1 : 0;
    }

    public final void zzr(String str) {
        this.zzf.add(str);
    }

    public final void zzs(Class<? extends CustomEvent> cls, Bundle bundle) {
        if (this.zzb.getBundle("com.google.android.gms.ads.mediation.customevent.CustomEventAdapter") == null) {
            this.zzb.putBundle("com.google.android.gms.ads.mediation.customevent.CustomEventAdapter", new Bundle());
        }
        Bundle bundle2 = this.zzb.getBundle("com.google.android.gms.ads.mediation.customevent.CustomEventAdapter");
        Preconditions.checkNotNull(bundle2);
        bundle2.putBundle(cls.getName(), bundle);
    }

    public final void zzt(String str, String str2) {
        this.zze.putString(str, str2);
    }

    public final void zzu(String str) {
        this.zza.add(str);
    }

    public final void zzv(Class<? extends MediationExtrasReceiver> cls, @Nullable Bundle bundle) {
        this.zzb.putBundle(cls.getName(), bundle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Deprecated
    public final void zzw(NetworkExtras networkExtras) {
        if (networkExtras instanceof AdMobExtras) {
            zzv(AdMobAdapter.class, ((AdMobExtras) networkExtras).getExtras());
        } else {
            this.zzc.put(networkExtras.getClass(), networkExtras);
        }
    }

    public final void zzx(String str) {
        this.zzd.add(str);
    }

    public final void zzy(String str) {
        this.zzd.remove("B3EEABB8EE11C2BE770B684D95219ECB");
    }

    public final void zzz(AdInfo adInfo) {
        this.zzp = adInfo;
    }
}
