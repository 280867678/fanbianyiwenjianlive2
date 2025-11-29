package com.google.android.gms.internal.measurement;

import java.util.NoSuchElementException;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.cx */
/* loaded from: classes.dex */
public final class C3152cx extends AbstractC3154cz {

    /* renamed from: a */
    private int f20045a = 0;

    /* renamed from: b */
    private final int f20046b;

    /* renamed from: c */
    private final /* synthetic */ zzdu f20047c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3152cx(zzdu zzduVar) {
        this.f20047c = zzduVar;
        this.f20046b = this.f20047c.zza();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f20045a < this.f20046b;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3160de
    /* renamed from: a */
    public final byte mo18091a() {
        int i = this.f20045a;
        if (i < this.f20046b) {
            this.f20045a = i + 1;
            return this.f20047c.mo16699a(i);
        }
        throw new NoSuchElementException();
    }
}
