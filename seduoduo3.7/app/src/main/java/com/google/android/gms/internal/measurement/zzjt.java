package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzhv;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.5.0 */
/* loaded from: classes.dex */
public final class zzjt implements zzje {

    /* renamed from: a */
    public final zzjg f20744a;

    /* renamed from: b */
    public final String f20745b;

    /* renamed from: c */
    public final Object[] f20746c;

    /* renamed from: d */
    public final int f20747d;

    public zzjt(zzjg zzjgVar, String str, Object[] objArr) {
        this.f20744a = zzjgVar;
        this.f20745b = str;
        this.f20746c = objArr;
        char charAt = str.charAt(0);
        if (charAt < 55296) {
            this.f20747d = charAt;
            return;
        }
        int i = charAt & 8191;
        int i2 = 13;
        int i3 = 1;
        while (true) {
            i3++;
            char charAt2 = str.charAt(i3);
            if (charAt2 >= 55296) {
                i |= (charAt2 & 8191) << i2;
                i2 += 13;
            } else {
                this.f20747d = i | (charAt2 << i2);
                return;
            }
        }
    }

    /* renamed from: a */
    public final String m23406a() {
        return this.f20745b;
    }

    @Override // com.google.android.gms.internal.measurement.zzje
    /* renamed from: b */
    public final int mo23266b() {
        return (this.f20747d & 1) == 1 ? zzhv.zze.f20657i : zzhv.zze.f20658j;
    }

    /* renamed from: c */
    public final Object[] m23405c() {
        return this.f20746c;
    }

    @Override // com.google.android.gms.internal.measurement.zzje
    /* renamed from: l */
    public final boolean mo23265l() {
        return (this.f20747d & 2) == 2;
    }

    @Override // com.google.android.gms.internal.measurement.zzje
    /* renamed from: m */
    public final zzjg mo23264m() {
        return this.f20744a;
    }
}
