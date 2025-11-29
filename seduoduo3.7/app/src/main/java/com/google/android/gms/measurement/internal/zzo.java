package com.google.android.gms.measurement.internal;

import java.util.Map;
import java.util.Set;

/* compiled from: com.google.android.gms:play-services-measurement@@17.5.0 */
/* loaded from: classes.dex */
public final class zzo extends zzkm {

    /* renamed from: d */
    public String f21991d;

    /* renamed from: e */
    public Set<Integer> f21992e;

    /* renamed from: f */
    public Map<Integer, zzq> f21993f;

    /* renamed from: g */
    public Long f21994g;

    /* renamed from: h */
    public Long f21995h;

    public zzo(zzkp zzkpVar) {
        super(zzkpVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x02d0 A[SYNTHETIC] */
    @androidx.annotation.WorkerThread
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List<com.google.android.gms.internal.measurement.zzcd.zza> m21954a(java.lang.String r47, java.util.List<com.google.android.gms.internal.measurement.zzcd.zzc> r48, java.util.List<com.google.android.gms.internal.measurement.zzcd.zzk> r49, java.lang.Long r50, java.lang.Long r51) {
        /*
            Method dump skipped, instructions count: 1777
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzo.m21954a(java.lang.String, java.util.List, java.util.List, java.lang.Long, java.lang.Long):java.util.List");
    }

    @Override // com.google.android.gms.measurement.internal.zzkm
    /* renamed from: u */
    public final boolean mo21953u() {
        return false;
    }

    /* renamed from: a */
    public final zzq m21956a(int i) {
        if (this.f21993f.containsKey(Integer.valueOf(i))) {
            return this.f21993f.get(Integer.valueOf(i));
        }
        zzq zzqVar = new zzq(this, this.f21991d, null);
        this.f21993f.put(Integer.valueOf(i), zzqVar);
        return zzqVar;
    }

    /* renamed from: a */
    public final boolean m21955a(int i, int i2) {
        if (this.f21993f.get(Integer.valueOf(i)) == null) {
            return false;
        }
        return zzq.m21946a(this.f21993f.get(Integer.valueOf(i))).get(i2);
    }
}
