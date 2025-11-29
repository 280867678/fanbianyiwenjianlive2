package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.d4;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* loaded from: classes.dex */
public final class z5 implements j5 {

    /* renamed from: a  reason: collision with root package name */
    private final l5 f6383a;

    /* renamed from: b  reason: collision with root package name */
    private final String f6384b;

    /* renamed from: c  reason: collision with root package name */
    private final Object[] f6385c;

    /* renamed from: d  reason: collision with root package name */
    private final int f6386d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public z5(l5 l5Var, String str, Object[] objArr) {
        this.f6383a = l5Var;
        this.f6384b = str;
        this.f6385c = objArr;
        char charAt = str.charAt(0);
        if (charAt < 55296) {
            this.f6386d = charAt;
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
                this.f6386d = i | (charAt2 << i2);
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final String a() {
        return this.f6384b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Object[] b() {
        return this.f6385c;
    }

    @Override // com.google.android.gms.internal.measurement.j5
    public final l5 c() {
        return this.f6383a;
    }

    @Override // com.google.android.gms.internal.measurement.j5
    public final int zza() {
        return (this.f6386d & 1) == 1 ? d4.e.i : d4.e.j;
    }

    @Override // com.google.android.gms.internal.measurement.j5
    public final boolean zzb() {
        return (this.f6386d & 2) == 2;
    }
}
