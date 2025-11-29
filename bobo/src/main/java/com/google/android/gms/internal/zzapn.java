package com.google.android.gms.internal;

import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.analytics.zzh;
import com.slzhibo.library.analytics.AopConstants;
import java.util.HashMap;
import java.util.UUID;

public final class zzapn extends zzh<zzapn> {
    private String zzaqi;
    private int zzdsb;
    private int zzdsc;
    private String zzdsd;
    private String zzdse;
    private boolean zzdsf;
    private boolean zzdsg;

    public zzapn() {
        this(false);
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    private zzapn(boolean z) {
        this(false, r1);
        UUID randomUUID = UUID.randomUUID();
        int leastSignificantBits = (int) (randomUUID.getLeastSignificantBits() & 2147483647L);
        if (leastSignificantBits == 0 && (leastSignificantBits = (int) (randomUUID.getMostSignificantBits() & 2147483647L)) == 0) {
            Log.e("GAv4", "UUID.randomUUID() returned 0.");
            leastSignificantBits = Integer.MAX_VALUE;
        }
    }

    private zzapn(boolean z, int i) {
        if (i != 0) {
            this.zzdsb = i;
            this.zzdsg = false;
            return;
        }
        throw new IllegalArgumentException("Given Integer is zero");
    }

    public final String toString() {
        HashMap hashMap = new HashMap();
        hashMap.put(AopConstants.SCREEN_NAME, this.zzaqi);
        hashMap.put("interstitial", Boolean.valueOf(this.zzdsf));
        hashMap.put("automatic", Boolean.valueOf(this.zzdsg));
        hashMap.put("screenId", Integer.valueOf(this.zzdsb));
        hashMap.put("referrerScreenId", Integer.valueOf(this.zzdsc));
        hashMap.put("referrerScreenName", this.zzdsd);
        hashMap.put("referrerUri", this.zzdse);
        return zzl(hashMap);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.google.android.gms.analytics.zzh] */
    @Override // com.google.android.gms.analytics.zzh
    public final /* synthetic */ void zzb(zzapn zzapn) {
        zzapn zzapn2 = zzapn;
        if (!TextUtils.isEmpty(this.zzaqi)) {
            zzapn2.zzaqi = this.zzaqi;
        }
        int i = this.zzdsb;
        if (i != 0) {
            zzapn2.zzdsb = i;
        }
        int i2 = this.zzdsc;
        if (i2 != 0) {
            zzapn2.zzdsc = i2;
        }
        if (!TextUtils.isEmpty(this.zzdsd)) {
            zzapn2.zzdsd = this.zzdsd;
        }
        if (!TextUtils.isEmpty(this.zzdse)) {
            String str = this.zzdse;
            if (TextUtils.isEmpty(str)) {
                str = null;
            }
            zzapn2.zzdse = str;
        }
        boolean z = this.zzdsf;
        if (z) {
            zzapn2.zzdsf = z;
        }
        boolean z2 = this.zzdsg;
        if (z2) {
            zzapn2.zzdsg = z2;
        }
    }

    public final String zzwf() {
        return this.zzaqi;
    }

    public final int zzwg() {
        return this.zzdsb;
    }

    public final String zzwh() {
        return this.zzdse;
    }
}
