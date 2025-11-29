package com.google.android.gms.tagmanager;

import com.google.android.gms.internal.zzdjc;
import com.google.android.gms.internal.zzdjg;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* access modifiers changed from: package-private */
public final class zzfj {
    private final Set<zzdjg> zzkit = new HashSet();
    private final Map<zzdjg, List<zzdjc>> zzkjd = new HashMap();
    private final Map<zzdjg, List<zzdjc>> zzkje = new HashMap();
    private final Map<zzdjg, List<String>> zzkjf = new HashMap();
    private final Map<zzdjg, List<String>> zzkjg = new HashMap();
    private zzdjc zzkjh;

    public final void zza(zzdjg zzdjg) {
        this.zzkit.add(zzdjg);
    }

    public final void zza(zzdjg zzdjg, zzdjc zzdjc) {
        List<zzdjc> list = this.zzkjd.get(zzdjg);
        if (list == null) {
            list = new ArrayList<>();
            this.zzkjd.put(zzdjg, list);
        }
        list.add(zzdjc);
    }

    public final void zza(zzdjg zzdjg, String str) {
        List<String> list = this.zzkjf.get(zzdjg);
        if (list == null) {
            list = new ArrayList<>();
            this.zzkjf.put(zzdjg, list);
        }
        list.add(str);
    }

    public final void zzb(zzdjc zzdjc) {
        this.zzkjh = zzdjc;
    }

    public final void zzb(zzdjg zzdjg, zzdjc zzdjc) {
        List<zzdjc> list = this.zzkje.get(zzdjg);
        if (list == null) {
            list = new ArrayList<>();
            this.zzkje.put(zzdjg, list);
        }
        list.add(zzdjc);
    }

    public final void zzb(zzdjg zzdjg, String str) {
        List<String> list = this.zzkjg.get(zzdjg);
        if (list == null) {
            list = new ArrayList<>();
            this.zzkjg.put(zzdjg, list);
        }
        list.add(str);
    }

    public final Set<zzdjg> zzbfz() {
        return this.zzkit;
    }

    public final Map<zzdjg, List<zzdjc>> zzbga() {
        return this.zzkjd;
    }

    public final Map<zzdjg, List<String>> zzbgb() {
        return this.zzkjf;
    }

    public final Map<zzdjg, List<String>> zzbgc() {
        return this.zzkjg;
    }

    public final Map<zzdjg, List<zzdjc>> zzbgd() {
        return this.zzkje;
    }

    public final zzdjc zzbge() {
        return this.zzkjh;
    }
}
