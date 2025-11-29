package com.google.android.gms.tagmanager;

import android.content.Context;
import com.google.android.gms.internal.zzbh;
import com.google.android.gms.internal.zzbq;
import com.google.android.gms.internal.zzbs;
import com.google.android.gms.internal.zzdja;
import com.google.android.gms.internal.zzdjc;
import com.google.android.gms.internal.zzdje;
import com.google.android.gms.internal.zzdjg;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* access modifiers changed from: package-private */
public final class zzfc {
    private static final zzea<zzbs> zzkil = new zzea<>(zzgk.zzbgs(), true);
    private final DataLayer zzkde;
    private final zzdje zzkim;
    private final zzbo zzkin;
    private final Map<String, zzbr> zzkio;
    private final Map<String, zzbr> zzkip;
    private final Map<String, zzbr> zzkiq;
    private final zzp<zzdjc, zzea<zzbs>> zzkir;
    private final zzp<String, zzfi> zzkis;
    private final Set<zzdjg> zzkit;
    private final Map<String, zzfj> zzkiu;
    private volatile String zzkiv;
    private int zzkiw;

    public zzfc(Context context, zzdje zzdje, DataLayer dataLayer, zzan zzan, zzan zzan2, zzbo zzbo) {
        if (zzdje != null) {
            this.zzkim = zzdje;
            this.zzkit = new HashSet(zzdje.zzbii());
            this.zzkde = dataLayer;
            this.zzkin = zzbo;
            zzfd zzfd = new zzfd(this);
            new zzq();
            this.zzkir = zzq.zza(1048576, zzfd);
            zzfe zzfe = new zzfe(this);
            new zzq();
            this.zzkis = zzq.zza(1048576, zzfe);
            this.zzkio = new HashMap();
            zzb(new zzm(context));
            zzb(new zzam(zzan2));
            zzb(new zzaz(dataLayer));
            zzb(new zzgl(context, dataLayer));
            this.zzkip = new HashMap();
            zzc(new zzak());
            zzc(new zzbl());
            zzc(new zzbm());
            zzc(new zzbt());
            zzc(new zzbu());
            zzc(new zzdf());
            zzc(new zzdg());
            zzc(new zzem());
            zzc(new zzfz());
            this.zzkiq = new HashMap();
            zza(new zze(context));
            zza(new zzf(context));
            zza(new zzh(context));
            zza(new zzi(context));
            zza(new zzj(context));
            zza(new zzk(context));
            zza(new zzl(context));
            zza(new zzt());
            zza(new zzaj(this.zzkim.getVersion()));
            zza(new zzam(zzan));
            zza(new zzas(dataLayer));
            zza(new zzbc(context));
            zza(new zzbd());
            zza(new zzbk());
            zza(new zzbp(this));
            zza(new zzbv());
            zza(new zzbw());
            zza(new zzcw(context));
            zza(new zzcy());
            zza(new zzde());
            zza(new zzdl());
            zza(new zzdn(context));
            zza(new zzeb());
            zza(new zzef());
            zza(new zzej());
            zza(new zzel());
            zza(new zzen(context));
            zza(new zzfk());
            zza(new zzfl());
            zza(new zzgf());
            zza(new zzgm());
            this.zzkiu = new HashMap();
            for (zzdjg zzdjg : this.zzkit) {
                for (int i = 0; i < zzdjg.zzbjg().size(); i++) {
                    zzdjc zzdjc = zzdjg.zzbjg().get(i);
                    zzfj zzg = zzg(this.zzkiu, zza(zzdjc));
                    zzg.zza(zzdjg);
                    zzg.zza(zzdjg, zzdjc);
                    zzg.zza(zzdjg, "Unknown");
                }
                for (int i2 = 0; i2 < zzdjg.zzbjh().size(); i2++) {
                    zzdjc zzdjc2 = zzdjg.zzbjh().get(i2);
                    zzfj zzg2 = zzg(this.zzkiu, zza(zzdjc2));
                    zzg2.zza(zzdjg);
                    zzg2.zzb(zzdjg, zzdjc2);
                    zzg2.zzb(zzdjg, "Unknown");
                }
            }
            for (Map.Entry<String, List<zzdjc>> entry : this.zzkim.zzbje().entrySet()) {
                for (zzdjc zzdjc3 : entry.getValue()) {
                    if (!zzgk.zzf(zzdjc3.zzbik().get(zzbh.NOT_DEFAULT_MACRO.toString())).booleanValue()) {
                        zzg(this.zzkiu, entry.getKey()).zzb(zzdjc3);
                    }
                }
            }
            return;
        }
        throw new NullPointerException("resource cannot be null");
    }

    private final zzea<zzbs> zza(zzbs zzbs, Set<String> set, zzgn zzgn) {
        if (!zzbs.zzyu) {
            return new zzea<>(zzbs, true);
        }
        int i = zzbs.type;
        if (i == 2) {
            zzbs zzj = zzdja.zzj(zzbs);
            zzj.zzyl = new zzbs[zzbs.zzyl.length];
            for (int i2 = 0; i2 < zzbs.zzyl.length; i2++) {
                zzea<zzbs> zza = zza(zzbs.zzyl[i2], set, zzgn.zzel(i2));
                zzea<zzbs> zzea = zzkil;
                if (zza == zzea) {
                    return zzea;
                }
                zzj.zzyl[i2] = zza.getObject();
            }
            return new zzea<>(zzj, false);
        } else if (i == 3) {
            zzbs zzj2 = zzdja.zzj(zzbs);
            if (zzbs.zzym.length != zzbs.zzyn.length) {
                String valueOf = String.valueOf(zzbs.toString());
                zzdj.e(valueOf.length() != 0 ? "Invalid serving value: ".concat(valueOf) : new String("Invalid serving value: "));
                return zzkil;
            }
            zzj2.zzym = new zzbs[zzbs.zzym.length];
            zzj2.zzyn = new zzbs[zzbs.zzym.length];
            for (int i3 = 0; i3 < zzbs.zzym.length; i3++) {
                zzea<zzbs> zza2 = zza(zzbs.zzym[i3], set, zzgn.zzem(i3));
                zzea<zzbs> zza3 = zza(zzbs.zzyn[i3], set, zzgn.zzen(i3));
                zzea<zzbs> zzea2 = zzkil;
                if (zza2 == zzea2 || zza3 == zzea2) {
                    return zzkil;
                }
                zzj2.zzym[i3] = zza2.getObject();
                zzj2.zzyn[i3] = zza3.getObject();
            }
            return new zzea<>(zzj2, false);
        } else if (i != 4) {
            if (i != 7) {
                int i4 = zzbs.type;
                StringBuilder sb = new StringBuilder(25);
                sb.append("Unknown type: ");
                sb.append(i4);
                zzdj.e(sb.toString());
                return zzkil;
            }
            zzbs zzj3 = zzdja.zzj(zzbs);
            zzj3.zzys = new zzbs[zzbs.zzys.length];
            for (int i5 = 0; i5 < zzbs.zzys.length; i5++) {
                zzea<zzbs> zza4 = zza(zzbs.zzys[i5], set, zzgn.zzeo(i5));
                zzea<zzbs> zzea3 = zzkil;
                if (zza4 == zzea3) {
                    return zzea3;
                }
                zzj3.zzys[i5] = zza4.getObject();
            }
            return new zzea<>(zzj3, false);
        } else if (set.contains(zzbs.zzyo)) {
            String str = zzbs.zzyo;
            String obj = set.toString();
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 79 + String.valueOf(obj).length());
            sb2.append("Macro cycle detected.  Current macro reference: ");
            sb2.append(str);
            sb2.append(".  Previous macro references: ");
            sb2.append(obj);
            sb2.append(".");
            zzdj.e(sb2.toString());
            return zzkil;
        } else {
            set.add(zzbs.zzyo);
            zzea<zzbs> zza5 = zzgo.zza(zza(zzbs.zzyo, set, zzgn.zzbfj()), zzbs.zzyt);
            set.remove(zzbs.zzyo);
            return zza5;
        }
    }

    private final zzea<Boolean> zza(zzdjc zzdjc, Set<String> set, zzeo zzeo) {
        zzea<zzbs> zza = zza(this.zzkip, zzdjc, set, zzeo);
        Boolean zzf = zzgk.zzf(zza.getObject());
        zzgk.zzam(zzf);
        return new zzea<>(zzf, zza.zzbfk());
    }

    private final zzea<Boolean> zza(zzdjg zzdjg, Set<String> set, zzer zzer) {
        Iterator<zzdjc> it2 = zzdjg.zzbin().iterator();
        while (true) {
            boolean z = true;
            while (true) {
                if (it2.hasNext()) {
                    zzea<Boolean> zza = zza(it2.next(), set, zzer.zzbfc());
                    if (zza.getObject().booleanValue()) {
                        zzgk.zzam(false);
                        return new zzea<>(false, zza.zzbfk());
                    } else if (!z || !zza.zzbfk()) {
                        z = false;
                    }
                } else {
                    for (zzdjc zzdjc : zzdjg.zzbim()) {
                        zzea<Boolean> zza2 = zza(zzdjc, set, zzer.zzbfd());
                        if (!zza2.getObject().booleanValue()) {
                            zzgk.zzam(false);
                            return new zzea<>(false, zza2.zzbfk());
                        }
                        z = z && zza2.zzbfk();
                    }
                    zzgk.zzam(true);
                    return new zzea<>(true, z);
                }
            }
        }
    }

    private final zzea<zzbs> zza(String str, Set<String> set, zzdm zzdm) {
        zzdjc zzdjc;
        this.zzkiw++;
        zzfi zzfi = this.zzkis.get(str);
        if (zzfi != null) {
            zza(zzfi.zzbfy(), set);
            this.zzkiw--;
            return zzfi.zzbfx();
        }
        zzfj zzfj = this.zzkiu.get(str);
        if (zzfj == null) {
            String zzbfw = zzbfw();
            StringBuilder sb = new StringBuilder(String.valueOf(zzbfw).length() + 15 + String.valueOf(str).length());
            sb.append(zzbfw);
            sb.append("Invalid macro: ");
            sb.append(str);
            zzdj.e(sb.toString());
            this.zzkiw--;
            return zzkil;
        }
        zzea<Set<zzdjc>> zza = zza(str, zzfj.zzbfz(), zzfj.zzbga(), zzfj.zzbgb(), zzfj.zzbgd(), zzfj.zzbgc(), set, zzdm.zzbek());
        if (zza.getObject().isEmpty()) {
            zzdjc = zzfj.zzbge();
        } else {
            if (zza.getObject().size() > 1) {
                String zzbfw2 = zzbfw();
                StringBuilder sb2 = new StringBuilder(String.valueOf(zzbfw2).length() + 37 + String.valueOf(str).length());
                sb2.append(zzbfw2);
                sb2.append("Multiple macros active for macroName ");
                sb2.append(str);
                zzdj.zzcu(sb2.toString());
            }
            zzdjc = zza.getObject().iterator().next();
        }
        if (zzdjc == null) {
            this.zzkiw--;
            return zzkil;
        }
        zzea<zzbs> zza2 = zza(this.zzkiq, zzdjc, set, zzdm.zzbfb());
        boolean z = zza.zzbfk() && zza2.zzbfk();
        zzea<zzbs> zzea = zzkil;
        if (zza2 != zzea) {
            zzea = new zzea<>(zza2.getObject(), z);
        }
        zzbs zzbfy = zzdjc.zzbfy();
        if (zzea.zzbfk()) {
            this.zzkis.zzf(str, new zzfi(zzea, zzbfy));
        }
        zza(zzbfy, set);
        this.zzkiw--;
        return zzea;
    }

    private final zzea<Set<zzdjc>> zza(String str, Set<zzdjg> set, Map<zzdjg, List<zzdjc>> map, Map<zzdjg, List<String>> map2, Map<zzdjg, List<zzdjc>> map3, Map<zzdjg, List<String>> map4, Set<String> set2, zzfb zzfb) {
        return zza(set, set2, new zzff(this, map, map2, map3, map4), zzfb);
    }

    private final zzea<zzbs> zza(Map<String, zzbr> map, zzdjc zzdjc, Set<String> set, zzeo zzeo) {
        String sb;
        zzbs zzbs = zzdjc.zzbik().get(zzbh.FUNCTION.toString());
        if (zzbs == null) {
            sb = "No function id in properties";
        } else {
            String str = zzbs.zzyp;
            zzbr zzbr = map.get(str);
            if (zzbr == null) {
                sb = String.valueOf(str).concat(" has no backing implementation.");
            } else {
                zzea<zzbs> zzea = this.zzkir.get(zzdjc);
                if (zzea != null) {
                    return zzea;
                }
                HashMap hashMap = new HashMap();
                boolean z = true;
                boolean z2 = true;
                for (Map.Entry<String, zzbs> entry : zzdjc.zzbik().entrySet()) {
                    zzea<zzbs> zza = zza(entry.getValue(), set, zzeo.zzlt(entry.getKey()).zza(entry.getValue()));
                    zzea<zzbs> zzea2 = zzkil;
                    if (zza == zzea2) {
                        return zzea2;
                    }
                    if (zza.zzbfk()) {
                        zzdjc.zza(entry.getKey(), zza.getObject());
                    } else {
                        z2 = false;
                    }
                    hashMap.put(entry.getKey(), zza.getObject());
                }
                if (!zzbr.zzd(hashMap.keySet())) {
                    String valueOf = String.valueOf(zzbr.zzbex());
                    String valueOf2 = String.valueOf(hashMap.keySet());
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 43 + String.valueOf(valueOf).length() + String.valueOf(valueOf2).length());
                    sb2.append("Incorrect keys for function ");
                    sb2.append(str);
                    sb2.append(" required ");
                    sb2.append(valueOf);
                    sb2.append(" had ");
                    sb2.append(valueOf2);
                    sb = sb2.toString();
                } else {
                    if (!z2 || !zzbr.zzbdp()) {
                        z = false;
                    }
                    zzea<zzbs> zzea3 = new zzea<>(zzbr.zzv(hashMap), z);
                    if (z) {
                        this.zzkir.zzf(zzdjc, zzea3);
                    }
                    return zzea3;
                }
            }
        }
        zzdj.e(sb);
        return zzkil;
    }

    private final zzea<Set<zzdjc>> zza(Set<zzdjg> set, Set<String> set2, zzfh zzfh, zzfb zzfb) {
        Set<zzdjc> hashSet = new HashSet<>();
        Set<zzdjc> hashSet2 = new HashSet<>();
        Iterator<zzdjg> it2 = set.iterator();
        while (true) {
            boolean z = true;
            while (true) {
                if (it2.hasNext()) {
                    zzdjg next = it2.next();
                    zzer zzbfi = zzfb.zzbfi();
                    zzea<Boolean> zza = zza(next, set2, zzbfi);
                    if (zza.getObject().booleanValue()) {
                        zzfh.zza(next, hashSet, hashSet2, zzbfi);
                    }
                    if (!z || !zza.zzbfk()) {
                        z = false;
                    }
                } else {
                    hashSet.removeAll(hashSet2);
                    return new zzea<>(hashSet, z);
                }
            }
        }
    }

    private static String zza(zzdjc zzdjc) {
        return zzgk.zzb(zzdjc.zzbik().get(zzbh.INSTANCE_NAME.toString()));
    }

    private final void zza(zzbs zzbs, Set<String> set) {
        zzea<zzbs> zza;
        if (zzbs != null && (zza = zza(zzbs, set, new zzdy())) != zzkil) {
            Object zzg = zzgk.zzg(zza.getObject());
            if (zzg instanceof Map) {
                this.zzkde.push((Map) zzg);
            } else if (zzg instanceof List) {
                for (Object obj : (List) zzg) {
                    if (obj instanceof Map) {
                        this.zzkde.push((Map) obj);
                    } else {
                        zzdj.zzcu("pushAfterEvaluate: value not a Map");
                    }
                }
            } else {
                zzdj.zzcu("pushAfterEvaluate: value not a Map or List");
            }
        }
    }

    private final void zza(zzbr zzbr) {
        zza(this.zzkiq, zzbr);
    }

    private static void zza(Map<String, zzbr> map, zzbr zzbr) {
        if (map.containsKey(zzbr.zzbew())) {
            String valueOf = String.valueOf(zzbr.zzbew());
            throw new IllegalArgumentException(valueOf.length() != 0 ? "Duplicate function type name: ".concat(valueOf) : new String("Duplicate function type name: "));
        } else {
            map.put(zzbr.zzbew(), zzbr);
        }
    }

    private final void zzb(zzbr zzbr) {
        zza(this.zzkio, zzbr);
    }

    private final String zzbfw() {
        if (this.zzkiw <= 1) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(Integer.toString(this.zzkiw));
        for (int i = 2; i < this.zzkiw; i++) {
            sb.append(' ');
        }
        sb.append(": ");
        return sb.toString();
    }

    private final void zzc(zzbr zzbr) {
        zza(this.zzkip, zzbr);
    }

    private static zzfj zzg(Map<String, zzfj> map, String str) {
        zzfj zzfj = map.get(str);
        if (zzfj != null) {
            return zzfj;
        }
        zzfj zzfj2 = new zzfj();
        map.put(str, zzfj2);
        return zzfj2;
    }

    private final synchronized void zzlx(String str) {
        this.zzkiv = str;
    }

    public final synchronized void zzam(List<zzbq> list) {
        for (zzbq zzbq : list) {
            if (zzbq.name != null) {
                if (zzbq.name.startsWith("gaExperiment:")) {
                    zzbq.zza(this.zzkde, zzbq);
                }
            }
            String valueOf = String.valueOf(zzbq);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 22);
            sb.append("Ignored supplemental: ");
            sb.append(valueOf);
            zzdj.v(sb.toString());
        }
    }

    /* access modifiers changed from: package-private */
    public final synchronized String zzbfv() {
        return this.zzkiv;
    }

    public final synchronized void zzld(String str) {
        zzlx(str);
        zzar zzbev = this.zzkin.zzln(str).zzbev();
        for (zzdjc zzdjc : zza(this.zzkit, new HashSet(), new zzfg(this), zzbev.zzbek()).getObject()) {
            zza(this.zzkio, zzdjc, new HashSet(), zzbev.zzbej());
        }
        zzlx(null);
    }

    public final zzea<zzbs> zzlw(String str) {
        this.zzkiw = 0;
        return zza(str, new HashSet(), this.zzkin.zzlm(str).zzbeu());
    }
}
