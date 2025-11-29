package com.p168a.p169a;

import com.p168a.p169a.p177f.TypeUtils;
import java.io.Serializable;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* renamed from: com.a.a.b */
/* loaded from: classes.dex */
public class JSONArray extends JSON implements Serializable, Cloneable, List<Object>, RandomAccess {

    /* renamed from: h */
    protected transient Object f7389h;

    /* renamed from: i */
    protected transient Type f7390i;

    /* renamed from: j */
    private final List<Object> f7391j;

    public JSONArray() {
        this.f7391j = new ArrayList();
    }

    public JSONArray(List<Object> list) {
        this.f7391j = list;
    }

    public JSONArray(int i) {
        this.f7391j = new ArrayList(i);
    }

    /* renamed from: b */
    public Object m17400b() {
        return this.f7389h;
    }

    /* renamed from: c */
    public void m17396c(Object obj) {
        this.f7389h = obj;
    }

    /* renamed from: c */
    public Type m17398c() {
        return this.f7390i;
    }

    /* renamed from: a */
    public void m17401a(Type type) {
        this.f7390i = type;
    }

    @Override // java.util.List, java.util.Collection
    public int size() {
        return this.f7391j.size();
    }

    @Override // java.util.List, java.util.Collection
    public boolean isEmpty() {
        return this.f7391j.isEmpty();
    }

    @Override // java.util.List, java.util.Collection
    public boolean contains(Object obj) {
        return this.f7391j.contains(obj);
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public Iterator<Object> iterator() {
        return this.f7391j.iterator();
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray() {
        return this.f7391j.toArray();
    }

    @Override // java.util.List, java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        return (T[]) this.f7391j.toArray(tArr);
    }

    @Override // java.util.List, java.util.Collection
    public boolean add(Object obj) {
        return this.f7391j.add(obj);
    }

    @Override // java.util.List, java.util.Collection
    public boolean remove(Object obj) {
        return this.f7391j.remove(obj);
    }

    @Override // java.util.List, java.util.Collection
    public boolean containsAll(Collection<?> collection) {
        return this.f7391j.containsAll(collection);
    }

    @Override // java.util.List, java.util.Collection
    public boolean addAll(Collection<? extends Object> collection) {
        return this.f7391j.addAll(collection);
    }

    @Override // java.util.List
    public boolean addAll(int i, Collection<? extends Object> collection) {
        return this.f7391j.addAll(i, collection);
    }

    @Override // java.util.List, java.util.Collection
    public boolean removeAll(Collection<?> collection) {
        return this.f7391j.removeAll(collection);
    }

    @Override // java.util.List, java.util.Collection
    public boolean retainAll(Collection<?> collection) {
        return this.f7391j.retainAll(collection);
    }

    @Override // java.util.List, java.util.Collection
    public void clear() {
        this.f7391j.clear();
    }

    @Override // java.util.List
    public Object set(int i, Object obj) {
        if (i == -1) {
            this.f7391j.add(obj);
            return null;
        } else if (this.f7391j.size() > i) {
            return this.f7391j.set(i, obj);
        } else {
            for (int size = this.f7391j.size(); size < i; size++) {
                this.f7391j.add(null);
            }
            this.f7391j.add(obj);
            return null;
        }
    }

    @Override // java.util.List
    public void add(int i, Object obj) {
        this.f7391j.add(i, obj);
    }

    @Override // java.util.List
    public Object remove(int i) {
        return this.f7391j.remove(i);
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        return this.f7391j.indexOf(obj);
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        return this.f7391j.lastIndexOf(obj);
    }

    @Override // java.util.List
    public ListIterator<Object> listIterator() {
        return this.f7391j.listIterator();
    }

    @Override // java.util.List
    public ListIterator<Object> listIterator(int i) {
        return this.f7391j.listIterator(i);
    }

    @Override // java.util.List
    public List<Object> subList(int i, int i2) {
        return this.f7391j.subList(i, i2);
    }

    @Override // java.util.List
    public Object get(int i) {
        return this.f7391j.get(i);
    }

    /* renamed from: a */
    public JSONObject m17402a(int i) {
        Object obj = this.f7391j.get(i);
        if (obj instanceof JSONObject) {
            return (JSONObject) obj;
        }
        return (JSONObject) m17435b(obj);
    }

    /* renamed from: b */
    public Integer m17399b(int i) {
        return TypeUtils.m16859m(get(i));
    }

    /* renamed from: c */
    public Long m17397c(int i) {
        return TypeUtils.m16860l(get(i));
    }

    public Object clone() {
        return new JSONArray(new ArrayList(this.f7391j));
    }

    @Override // java.util.List, java.util.Collection
    public boolean equals(Object obj) {
        return this.f7391j.equals(obj);
    }

    @Override // java.util.List, java.util.Collection
    public int hashCode() {
        return this.f7391j.hashCode();
    }
}
