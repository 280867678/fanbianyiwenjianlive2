package com.google.android.gms.common.data;

import com.google.android.gms.common.data.AbstractC2759d;
import java.util.HashSet;
import java.util.Iterator;

/* renamed from: com.google.android.gms.common.data.e */
/* loaded from: classes.dex */
public final class C2761e implements AbstractC2759d, AbstractC2759d.AbstractC2760a {

    /* renamed from: a */
    private HashSet<AbstractC2759d> f19306a = new HashSet<>();

    /* renamed from: b */
    public final boolean m19239b() {
        return !this.f19306a.isEmpty();
    }

    /* renamed from: c */
    public final void m19236c() {
        this.f19306a.clear();
    }

    @Override // com.google.android.gms.common.data.AbstractC2759d.AbstractC2760a
    /* renamed from: a */
    public final void mo19240a(AbstractC2759d dVar) {
        this.f19306a.add(dVar);
    }

    @Override // com.google.android.gms.common.data.AbstractC2759d.AbstractC2760a
    /* renamed from: b */
    public final void mo19237b(AbstractC2759d dVar) {
        this.f19306a.remove(dVar);
    }

    @Override // com.google.android.gms.common.data.AbstractC2759d
    /* renamed from: a */
    public final void mo19243a() {
        Iterator<AbstractC2759d> it = this.f19306a.iterator();
        while (it.hasNext()) {
            it.next().mo19243a();
        }
    }

    @Override // com.google.android.gms.common.data.AbstractC2759d
    /* renamed from: a */
    public final void mo19242a(int i, int i2) {
        Iterator<AbstractC2759d> it = this.f19306a.iterator();
        while (it.hasNext()) {
            it.next().mo19242a(i, i2);
        }
    }

    @Override // com.google.android.gms.common.data.AbstractC2759d
    /* renamed from: b */
    public final void mo19238b(int i, int i2) {
        Iterator<AbstractC2759d> it = this.f19306a.iterator();
        while (it.hasNext()) {
            it.next().mo19238b(i, i2);
        }
    }

    @Override // com.google.android.gms.common.data.AbstractC2759d
    /* renamed from: c */
    public final void mo19235c(int i, int i2) {
        Iterator<AbstractC2759d> it = this.f19306a.iterator();
        while (it.hasNext()) {
            it.next().mo19235c(i, i2);
        }
    }

    @Override // com.google.android.gms.common.data.AbstractC2759d
    /* renamed from: a */
    public final void mo19241a(int i, int i2, int i3) {
        Iterator<AbstractC2759d> it = this.f19306a.iterator();
        while (it.hasNext()) {
            it.next().mo19241a(i, i2, i3);
        }
    }
}
