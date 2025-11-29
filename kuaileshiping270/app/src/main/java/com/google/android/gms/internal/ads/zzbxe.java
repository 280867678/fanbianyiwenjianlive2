package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import com.google.ads.mediation.AdUrlAdapter;
import com.google.ads.mediation.MediationAdapter;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.ads.mediation.Adapter;
import com.google.android.gms.ads.mediation.NetworkExtras;
import com.google.android.gms.ads.mediation.customevent.CustomEvent;
import com.google.android.gms.ads.mediation.customevent.CustomEventAdapter;
import com.google.android.gms.ads.mediation.customevent.CustomEventExtras;
import com.google.android.gms.ads.mediation.rtb.RtbAdapter;
import java.util.Map;

/* loaded from: classes6.dex */
public final class zzbxe extends zzbxg {
    public static final zzbzs zza = new zzbzs();
    public Map<Class<? extends NetworkExtras>, NetworkExtras> zzb;

    @Override // com.google.android.gms.internal.ads.zzbxh
    public final zzbxk zzb(String str) throws RemoteException {
        zzbxk zzbxkVar;
        try {
            try {
                Class<?> cls = Class.forName(str, false, zzbxe.class.getClassLoader());
                if (MediationAdapter.class.isAssignableFrom(cls)) {
                    MediationAdapter mediationAdapter = (MediationAdapter) cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                    return new zzbyl(mediationAdapter, (com.google.ads.mediation.NetworkExtras) this.zzb.get(mediationAdapter.getAdditionalParametersType()));
                } else if (com.google.android.gms.ads.mediation.MediationAdapter.class.isAssignableFrom(cls)) {
                    return new zzbyg((com.google.android.gms.ads.mediation.MediationAdapter) cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]));
                } else {
                    if (Adapter.class.isAssignableFrom(cls)) {
                        return new zzbyg((Adapter) cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]));
                    }
                    StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 64);
                    sb.append("Could not instantiate mediation adapter: ");
                    sb.append(str);
                    sb.append(" (not a valid adapter).");
                    zzciz.zzj(sb.toString());
                    throw new RemoteException();
                }
            } catch (Throwable th) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 43);
                sb2.append("Could not instantiate mediation adapter: ");
                sb2.append(str);
                sb2.append(". ");
                zzciz.zzk(sb2.toString(), th);
                throw new RemoteException();
            }
        } catch (Throwable unused) {
            zzciz.zze("Reflection failed, retrying using direct instantiation");
            if ("com.google.ads.mediation.admob.AdMobAdapter".equals(str)) {
                zzbxkVar = new zzbyg(new AdMobAdapter());
            } else if ("com.google.ads.mediation.AdUrlAdapter".equals(str)) {
                zzbxkVar = new zzbyg(new AdUrlAdapter());
            } else if ("com.google.android.gms.ads.mediation.customevent.CustomEventAdapter".equals(str)) {
                zzbxkVar = new zzbyg(new CustomEventAdapter());
            } else {
                if ("com.google.ads.mediation.customevent.CustomEventAdapter".equals(str)) {
                    com.google.ads.mediation.customevent.CustomEventAdapter customEventAdapter = new com.google.ads.mediation.customevent.CustomEventAdapter();
                    zzbxkVar = new zzbyl(customEventAdapter, (CustomEventExtras) this.zzb.get(customEventAdapter.getAdditionalParametersType()));
                }
                throw new RemoteException();
            }
            return zzbxkVar;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbxh
    public final zzbzo zzc(String str) throws RemoteException {
        return new zzbzz((RtbAdapter) Class.forName(str, false, zzbzs.class.getClassLoader()).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]));
    }

    public final void zzd(Map<Class<? extends NetworkExtras>, NetworkExtras> map) {
        this.zzb = map;
    }

    @Override // com.google.android.gms.internal.ads.zzbxh
    public final boolean zze(String str) throws RemoteException {
        try {
            return Adapter.class.isAssignableFrom(Class.forName(str, false, zzbxe.class.getClassLoader()));
        } catch (Throwable unused) {
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 104);
            sb.append("Could not load custom event implementation class as Adapter: ");
            sb.append(str);
            sb.append(", assuming old custom event implementation.");
            zzciz.zzj(sb.toString());
            return false;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbxh
    public final boolean zzf(String str) throws RemoteException {
        try {
            return CustomEvent.class.isAssignableFrom(Class.forName(str, false, zzbxe.class.getClassLoader()));
        } catch (Throwable unused) {
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 88);
            sb.append("Could not load custom event implementation class: ");
            sb.append(str);
            sb.append(", trying Adapter implementation class.");
            zzciz.zzj(sb.toString());
            return false;
        }
    }
}
