package com.googlecode.mp4parser.p254f;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* renamed from: com.googlecode.mp4parser.f.i */
/* loaded from: classes4.dex */
public class C7473i<E> extends AbstractList<E> {

    /* renamed from: c */
    private static final AbstractC7475j f24946c = AbstractC7475j.m45117a(C7473i.class);

    /* renamed from: a */
    List<E> f24947a;

    /* renamed from: b */
    Iterator<E> f24948b;

    public C7473i(List<E> list, Iterator<E> it2) {
        this.f24947a = list;
        this.f24948b = it2;
    }

    /* renamed from: a */
    public List<E> m45119a() {
        return this.f24947a;
    }

    /* renamed from: b */
    private void m45118b() {
        f24946c.mo45116a("blowup running");
        while (this.f24948b.hasNext()) {
            this.f24947a.add(this.f24948b.next());
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public E get(int i) {
        if (this.f24947a.size() > i) {
            return this.f24947a.get(i);
        }
        if (this.f24948b.hasNext()) {
            this.f24947a.add(this.f24948b.next());
            return get(i);
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator<E> iterator() {
        return new Iterator<E>() { // from class: com.googlecode.mp4parser.f.i.1

            /* renamed from: a */
            int f24949a = 0;

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f24949a < C7473i.this.f24947a.size() || C7473i.this.f24948b.hasNext();
            }

            @Override // java.util.Iterator
            public E next() {
                if (this.f24949a < C7473i.this.f24947a.size()) {
                    List<E> list = C7473i.this.f24947a;
                    int i = this.f24949a;
                    this.f24949a = i + 1;
                    return list.get(i);
                }
                C7473i.this.f24947a.add(C7473i.this.f24948b.next());
                return (E) next();
            }

            @Override // java.util.Iterator
            public void remove() {
                throw new UnsupportedOperationException();
            }
        };
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        f24946c.mo45116a("potentially expensive size() call");
        m45118b();
        return this.f24947a.size();
    }
}
