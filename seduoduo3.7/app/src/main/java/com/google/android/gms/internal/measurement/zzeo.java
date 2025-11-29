package com.google.android.gms.internal.measurement;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public abstract class zzeo<T> implements Iterator<T> {

    /* renamed from: a */
    public int f20439a;

    /* renamed from: b */
    public int f20440b;

    /* renamed from: c */
    public int f20441c;

    /* renamed from: d */
    public final /* synthetic */ zzel f20442d;

    public zzeo(zzel zzelVar) {
        int i;
        this.f20442d = zzelVar;
        i = this.f20442d.f20432f;
        this.f20439a = i;
        this.f20440b = this.f20442d.m23865e();
        this.f20441c = -1;
    }

    /* renamed from: a */
    public abstract T mo23859a(int i);

    /* renamed from: b */
    public final void m23858b() {
        int i;
        i = this.f20442d.f20432f;
        if (i != this.f20439a) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f20440b >= 0;
    }

    @Override // java.util.Iterator
    public T next() {
        m23858b();
        if (hasNext()) {
            int i = this.f20440b;
            this.f20441c = i;
            T a = mo23859a(i);
            this.f20440b = this.f20442d.m23881a(this.f20440b);
            return a;
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public void remove() {
        m23858b();
        zzdw.m23891b(this.f20441c >= 0, "no calls to next() since the last call to remove()");
        this.f20439a += 32;
        zzel zzelVar = this.f20442d;
        zzelVar.remove(zzelVar.f20430d[this.f20441c]);
        this.f20440b = zzel.m23873b(this.f20440b, this.f20441c);
        this.f20441c = -1;
    }

    public /* synthetic */ zzeo(zzel zzelVar, zzek zzekVar) {
        this(zzelVar);
    }
}
