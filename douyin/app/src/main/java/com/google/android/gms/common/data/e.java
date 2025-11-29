package com.google.android.gms.common.data;

import com.google.android.gms.common.data.d;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class e implements d, d.a {

    /* renamed from: a  reason: collision with root package name */
    private HashSet<d> f5938a = new HashSet<>();

    @Override // com.google.android.gms.common.data.d.a
    public final void a(d dVar) {
        this.f5938a.remove(dVar);
    }

    public final void b() {
        this.f5938a.clear();
    }

    public final boolean c() {
        return !this.f5938a.isEmpty();
    }

    @Override // com.google.android.gms.common.data.d
    public final void a() {
        Iterator<d> it = this.f5938a.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
    }

    @Override // com.google.android.gms.common.data.d.a
    public final void b(d dVar) {
        this.f5938a.add(dVar);
    }

    @Override // com.google.android.gms.common.data.d
    public final void c(int i, int i2) {
        Iterator<d> it = this.f5938a.iterator();
        while (it.hasNext()) {
            it.next().c(i, i2);
        }
    }

    @Override // com.google.android.gms.common.data.d
    public final void b(int i, int i2) {
        Iterator<d> it = this.f5938a.iterator();
        while (it.hasNext()) {
            it.next().b(i, i2);
        }
    }

    @Override // com.google.android.gms.common.data.d
    public final void a(int i, int i2) {
        Iterator<d> it = this.f5938a.iterator();
        while (it.hasNext()) {
            it.next().a(i, i2);
        }
    }

    @Override // com.google.android.gms.common.data.d
    public final void a(int i, int i2, int i3) {
        Iterator<d> it = this.f5938a.iterator();
        while (it.hasNext()) {
            it.next().a(i, i2, i3);
        }
    }
}
