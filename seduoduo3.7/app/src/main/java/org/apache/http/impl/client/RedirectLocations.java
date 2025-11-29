package org.apache.http.impl.client;

import java.net.URI;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* loaded from: classes3.dex */
public class RedirectLocations extends AbstractList<Object> {

    /* renamed from: a */
    public final Set<URI> f43394a = new HashSet();

    /* renamed from: b */
    public final List<URI> f43395b = new ArrayList();

    /* renamed from: a */
    public void m1437a(URI uri) {
        this.f43394a.add(uri);
        this.f43395b.add(uri);
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i, Object obj) {
        URI uri = (URI) obj;
        this.f43395b.add(i, uri);
        this.f43394a.add(uri);
    }

    /* renamed from: b */
    public boolean m1436b(URI uri) {
        return this.f43394a.contains(uri);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return this.f43394a.contains(obj);
    }

    @Override // java.util.AbstractList, java.util.List
    public Object set(int i, Object obj) {
        URI uri = (URI) obj;
        URI uri2 = this.f43395b.set(i, uri);
        this.f43394a.remove(uri2);
        this.f43394a.add(uri);
        if (this.f43395b.size() != this.f43394a.size()) {
            this.f43394a.addAll(this.f43395b);
        }
        return uri2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f43395b.size();
    }

    @Override // java.util.AbstractList, java.util.List
    public URI get(int i) {
        return this.f43395b.get(i);
    }

    @Override // java.util.AbstractList, java.util.List
    public URI remove(int i) {
        URI remove = this.f43395b.remove(i);
        this.f43394a.remove(remove);
        if (this.f43395b.size() != this.f43394a.size()) {
            this.f43394a.addAll(this.f43395b);
        }
        return remove;
    }
}
