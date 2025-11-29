package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.AbstractC3550ed;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.fz */
/* loaded from: classes.dex */
public final class C3605fz implements AbstractC3589fj {

    /* renamed from: a */
    private final AbstractC3591fl f22220a;

    /* renamed from: b */
    private final String f22221b;

    /* renamed from: c */
    private final Object[] f22222c;

    /* renamed from: d */
    private final int f22223d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3605fz(AbstractC3591fl flVar, String str, Object[] objArr) {
        this.f22220a = flVar;
        this.f22221b = str;
        this.f22222c = objArr;
        char charAt = str.charAt(0);
        if (charAt < 55296) {
            this.f22223d = charAt;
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
                this.f22223d = i | (charAt2 << i2);
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public final String m20418d() {
        return this.f22221b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public final Object[] m20417e() {
        return this.f22222c;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3589fj
    /* renamed from: c */
    public final AbstractC3591fl mo20278c() {
        return this.f22220a;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3589fj
    /* renamed from: a */
    public final int mo20280a() {
        return (this.f22223d & 1) == 1 ? AbstractC3550ed.C3555e.f22144h : AbstractC3550ed.C3555e.f22145i;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3589fj
    /* renamed from: b */
    public final boolean mo20279b() {
        return (this.f22223d & 2) == 2;
    }
}
