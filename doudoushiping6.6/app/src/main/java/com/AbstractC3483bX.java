package com;

import arm.ci;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: ۖۢۖۢۢۖۢۢۢۢۖۢۖۢۖۢۢۢۖۖۢۖۢۢۢۖۖۖۖۢ */
/* renamed from: com.bX */
/* loaded from: classes6.dex */
public abstract class AbstractC3483bX<T> implements Iterator<T> {

    /* renamed from: a */
    public ci.e<K, V> f10384a;

    /* renamed from: b */
    public ci.e<K, V> f10385b = null;

    /* renamed from: c */
    public int f10386c;

    /* renamed from: d */
    public final /* synthetic */ C3963cd f10387d;

    public AbstractC3483bX(C3963cd cdVar) {
        this.f10387d = cdVar;
        C3963cd cdVar2 = this.f10387d;
        this.f10384a = cdVar2.header.f11642d;
        this.f10386c = cdVar2.modCount;
    }

    /* renamed from: a */
    public final ci.e<K, V> m60330a() {
        ci.e<K, V> eVar = this.f10384a;
        C3963cd cdVar = this.f10387d;
        if (eVar == cdVar.header) {
            throw new NoSuchElementException();
        } else if (cdVar.modCount == this.f10386c) {
            this.f10384a = eVar.f11642d;
            this.f10385b = eVar;
            return eVar;
        } else {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f10384a != this.f10387d.header;
    }

    @Override // java.util.Iterator
    public final void remove() {
        ci.e<K, V> eVar = this.f10385b;
        if (eVar != 0) {
            this.f10387d.removeInternal(eVar, true);
            this.f10385b = null;
            this.f10386c = this.f10387d.modCount;
            return;
        }
        throw new IllegalStateException();
    }
}
