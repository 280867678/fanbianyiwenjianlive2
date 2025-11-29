package com.google.android.gms.internal.measurement;

import java.util.NoSuchElementException;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.5.0 */
/* loaded from: classes.dex */
public final class zzgp extends zzgr {

    /* renamed from: a */
    public int f20519a = 0;

    /* renamed from: b */
    public final int f20520b;

    /* renamed from: c */
    public final /* synthetic */ zzgm f20521c;

    public zzgp(zzgm zzgmVar) {
        this.f20521c = zzgmVar;
        this.f20520b = this.f20521c.mo23767b();
    }

    @Override // com.google.android.gms.internal.measurement.zzgv
    /* renamed from: b */
    public final byte mo23774b() {
        int i = this.f20519a;
        if (i < this.f20520b) {
            this.f20519a = i + 1;
            return this.f20521c.mo23766b(i);
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f20519a < this.f20520b;
    }
}
