package com.google.android.gms.internal;

import android.content.SharedPreferences;
import android.util.Pair;
import com.google.android.gms.common.internal.zzbq;
import java.util.UUID;

public final class zzasb {
    private final String mName;
    private final long zzdyr;
    private /* synthetic */ zzarz zzdys;

    private zzasb(zzarz zzarz, String str, long j) {
        this.zzdys = zzarz;
        zzbq.zzgm(str);
        zzbq.checkArgument(j > 0);
        this.mName = str;
        this.zzdyr = j;
    }

    private final void zzaac() {
        long currentTimeMillis = this.zzdys.zzws().currentTimeMillis();
        SharedPreferences.Editor edit = this.zzdys.zzdyn.edit();
        edit.remove(zzaag());
        edit.remove(zzaah());
        edit.putLong(zzaaf(), currentTimeMillis);
        edit.commit();
    }

    private final long zzaae() {
        return this.zzdys.zzdyn.getLong(zzaaf(), 0);
    }

    private final String zzaaf() {
        return String.valueOf(this.mName).concat(":start");
    }

    private final String zzaag() {
        return String.valueOf(this.mName).concat(":count");
    }

    private final String zzaah() {
        return String.valueOf(this.mName).concat(":value");
    }

    public final Pair<String, Long> zzaad() {
        long zzaae = zzaae();
        long abs = zzaae == 0 ? 0 : Math.abs(zzaae - this.zzdys.zzws().currentTimeMillis());
        long j = this.zzdyr;
        if (abs < j) {
            return null;
        }
        if (abs > (j << 1)) {
            zzaac();
            return null;
        }
        String string = this.zzdys.zzdyn.getString(zzaah(), null);
        long j2 = this.zzdys.zzdyn.getLong(zzaag(), 0);
        zzaac();
        if (string == null || j2 <= 0) {
            return null;
        }
        return new Pair<>(string, Long.valueOf(j2));
    }

    public final void zzeg(String str) {
        if (zzaae() == 0) {
            zzaac();
        }
        if (str == null) {
            str = "";
        }
        synchronized (this) {
            long j = this.zzdys.zzdyn.getLong(zzaag(), 0);
            if (j <= 0) {
                SharedPreferences.Editor edit = this.zzdys.zzdyn.edit();
                edit.putString(zzaah(), str);
                edit.putLong(zzaag(), 1);
                edit.apply();
                return;
            }
            long j2 = j + 1;
            boolean z = (UUID.randomUUID().getLeastSignificantBits() & Long.MAX_VALUE) < Long.MAX_VALUE / j2;
            SharedPreferences.Editor edit2 = this.zzdys.zzdyn.edit();
            if (z) {
                edit2.putString(zzaah(), str);
            }
            edit2.putLong(zzaag(), j2);
            edit2.apply();
        }
    }
}
