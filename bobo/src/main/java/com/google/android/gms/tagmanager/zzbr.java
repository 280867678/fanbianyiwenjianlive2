package com.google.android.gms.tagmanager;

import com.google.android.gms.internal.zzbs;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* access modifiers changed from: package-private */
public abstract class zzbr {
    private final Set<String> zzkfs;
    private final String zzkft;

    public zzbr(String str, String... strArr) {
        this.zzkft = str;
        this.zzkfs = new HashSet(strArr.length);
        for (String str2 : strArr) {
            this.zzkfs.add(str2);
        }
    }

    public abstract boolean zzbdp();

    public String zzbew() {
        return this.zzkft;
    }

    public Set<String> zzbex() {
        return this.zzkfs;
    }

    /* access modifiers changed from: package-private */
    public final boolean zzd(Set<String> set) {
        return set.containsAll(this.zzkfs);
    }

    public abstract zzbs zzv(Map<String, zzbs> map);
}
