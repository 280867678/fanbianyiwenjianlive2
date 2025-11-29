package com;

import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;

/* compiled from: ۖۢۖۖۖۖۢۖۢۢۖۖۢۖۖۖۢۖۖۖۖۖۖۢۖۢۖۖۖۖ */
/* renamed from: com.hE */
/* loaded from: classes6.dex */
public final class C7553hE implements Iterator<Map.Entry<K, V>>, Map.Entry<K, V> {

    /* renamed from: a */
    public int f25267a;

    /* renamed from: d */
    public final /* synthetic */ AbstractC4551eE f25270d;

    /* renamed from: c */
    public boolean f25269c = false;

    /* renamed from: b */
    public int f25268b = -1;

    public C7553hE(AbstractC4551eE eEVar) {
        this.f25270d = eEVar;
        this.f25267a = eEVar.m55427c() - 1;
    }

    @Override // java.util.Map.Entry
    public boolean equals(Object obj) {
        if (!this.f25269c) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        } else if (!(obj instanceof Map.Entry)) {
            return false;
        } else {
            Map.Entry entry = (Map.Entry) obj;
            return C5194gY.m52368a(entry.getKey(), this.f25270d.m55437a(this.f25268b, 0)) && C5194gY.m52368a(entry.getValue(), this.f25270d.m55437a(this.f25268b, 1));
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object, K] */
    @Override // java.util.Map.Entry
    public K getKey() {
        if (this.f25269c) {
            return this.f25270d.m55437a(this.f25268b, 0);
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [V, java.lang.Object] */
    @Override // java.util.Map.Entry
    public V getValue() {
        if (this.f25269c) {
            return this.f25270d.m55437a(this.f25268b, 1);
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f25268b < this.f25267a;
    }

    @Override // java.util.Map.Entry
    public int hashCode() {
        if (this.f25269c) {
            int i = 0;
            Object a = this.f25270d.m55437a(this.f25268b, 0);
            Object a2 = this.f25270d.m55437a(this.f25268b, 1);
            int hashCode = a == null ? 0 : a.hashCode();
            if (a2 != null) {
                i = a2.hashCode();
            }
            return hashCode ^ i;
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    @Override // java.util.Iterator
    public Object next() {
        if (hasNext()) {
            this.f25268b++;
            this.f25269c = true;
            return this;
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public void remove() {
        if (this.f25269c) {
            this.f25270d.m55438a(this.f25268b);
            this.f25268b--;
            this.f25267a--;
            this.f25269c = false;
            return;
        }
        throw new IllegalStateException();
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [V, java.lang.Object] */
    @Override // java.util.Map.Entry
    public V setValue(V v) {
        if (this.f25269c) {
            return this.f25270d.m55436a(this.f25268b, (int) v);
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    public String toString() {
        return getKey() + "=" + getValue();
    }
}
