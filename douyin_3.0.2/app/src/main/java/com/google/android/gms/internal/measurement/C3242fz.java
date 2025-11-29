package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.AbstractC3187ed;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.fz */
/* loaded from: classes.dex */
public final class C3242fz implements AbstractC3226fj {

    /* renamed from: a */
    private final AbstractC3228fl f20194a;

    /* renamed from: b */
    private final String f20195b;

    /* renamed from: c */
    private final Object[] f20196c;

    /* renamed from: d */
    private final int f20197d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3242fz(AbstractC3228fl flVar, String str, Object[] objArr) {
        this.f20194a = flVar;
        this.f20195b = str;
        this.f20196c = objArr;
        char charAt = str.charAt(0);
        if (charAt < 55296) {
            this.f20197d = charAt;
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
                this.f20197d = i | (charAt2 << i2);
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public final String m17833d() {
        return this.f20195b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public final Object[] m17832e() {
        return this.f20196c;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3226fj
    /* renamed from: c */
    public final AbstractC3228fl mo17693c() {
        return this.f20194a;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3226fj
    /* renamed from: a */
    public final int mo17695a() {
        return (this.f20197d & 1) == 1 ? AbstractC3187ed.C3192e.f20118h : AbstractC3187ed.C3192e.f20119i;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3226fj
    /* renamed from: b */
    public final boolean mo17694b() {
        return (this.f20197d & 2) == 2;
    }
}
