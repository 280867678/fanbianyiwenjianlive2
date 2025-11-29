package com.github.anzewei.parallaxbacklayout;

import java.util.LinkedHashMap;
import java.util.LinkedList;

/* compiled from: LinkedStack.java */
/* loaded from: classes.dex */
public class b<K, V> {

    /* renamed from: a  reason: collision with root package name */
    private LinkedList<K> f4410a = new LinkedList<>();

    /* renamed from: b  reason: collision with root package name */
    private LinkedHashMap<K, V> f4411b = new LinkedHashMap<>();

    public void a(K k, V v) {
        this.f4410a.add(k);
        this.f4411b.put(k, v);
    }

    public V b(K k) {
        return this.f4411b.get(k);
    }

    public void c(K k) {
        this.f4410a.remove(k);
        this.f4411b.remove(k);
    }

    public K a(K k) {
        int indexOf = this.f4410a.indexOf(k);
        if (indexOf < 1) {
            return null;
        }
        return this.f4410a.get(indexOf - 1);
    }

    public K a(int i) {
        return this.f4410a.get(i);
    }

    public int a() {
        return this.f4410a.size();
    }
}
