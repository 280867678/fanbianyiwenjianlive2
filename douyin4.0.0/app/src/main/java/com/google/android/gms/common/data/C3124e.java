package com.google.android.gms.common.data;

import com.google.android.gms.common.data.AbstractC3122d;
import java.util.HashSet;
import java.util.Iterator;

/* renamed from: com.google.android.gms.common.data.e */
/* loaded from: classes.dex */
public final class C3124e implements AbstractC3122d, AbstractC3122d.AbstractC3123a {

    /* renamed from: a */
    private HashSet<AbstractC3122d> f21332a = new HashSet<>();

    /* renamed from: b */
    public final boolean m21824b() {
        return !this.f21332a.isEmpty();
    }

    /* renamed from: c */
    public final void m21821c() {
        this.f21332a.clear();
    }

    @Override // com.google.android.gms.common.data.AbstractC3122d.AbstractC3123a
    /* renamed from: a */
    public final void mo21825a(AbstractC3122d dVar) {
        this.f21332a.add(dVar);
    }

    @Override // com.google.android.gms.common.data.AbstractC3122d.AbstractC3123a
    /* renamed from: b */
    public final void mo21822b(AbstractC3122d dVar) {
        this.f21332a.remove(dVar);
    }

    @Override // com.google.android.gms.common.data.AbstractC3122d
    /* renamed from: a */
    public final void mo21828a() {
        Iterator<AbstractC3122d> it = this.f21332a.iterator();
        while (it.hasNext()) {
            it.next().mo21828a();
        }
    }

    @Override // com.google.android.gms.common.data.AbstractC3122d
    /* renamed from: a */
    public final void mo21827a(int i, int i2) {
        Iterator<AbstractC3122d> it = this.f21332a.iterator();
        while (it.hasNext()) {
            it.next().mo21827a(i, i2);
        }
    }

    @Override // com.google.android.gms.common.data.AbstractC3122d
    /* renamed from: b */
    public final void mo21823b(int i, int i2) {
        Iterator<AbstractC3122d> it = this.f21332a.iterator();
        while (it.hasNext()) {
            it.next().mo21823b(i, i2);
        }
    }

    @Override // com.google.android.gms.common.data.AbstractC3122d
    /* renamed from: c */
    public final void mo21820c(int i, int i2) {
        Iterator<AbstractC3122d> it = this.f21332a.iterator();
        while (it.hasNext()) {
            it.next().mo21820c(i, i2);
        }
    }

    @Override // com.google.android.gms.common.data.AbstractC3122d
    /* renamed from: a */
    public final void mo21826a(int i, int i2, int i3) {
        Iterator<AbstractC3122d> it = this.f21332a.iterator();
        while (it.hasNext()) {
            it.next().mo21826a(i, i2, i3);
        }
    }
}
