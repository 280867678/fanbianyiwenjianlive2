package com.github.anzewei.parallaxbacklayout;

import java.util.LinkedHashMap;
import java.util.LinkedList;

/* renamed from: com.github.anzewei.parallaxbacklayout.b */
/* loaded from: classes.dex */
public class LinkedStack<K, V> {

    /* renamed from: a */
    private LinkedList<K> f14955a = new LinkedList<>();

    /* renamed from: b */
    private LinkedHashMap<K, V> f14956b = new LinkedHashMap<>();

    /* renamed from: a */
    public void m26512a(K k, V v) {
        this.f14955a.add(k);
        this.f14956b.put(k, v);
    }

    /* renamed from: a */
    public void m26513a(K k) {
        this.f14955a.remove(k);
        this.f14956b.remove(k);
    }

    /* renamed from: b */
    public K m26511b(K k) {
        int indexOf = this.f14955a.indexOf(k);
        if (indexOf < 1) {
            return null;
        }
        return this.f14955a.get(indexOf - 1);
    }

    /* renamed from: c */
    public V m26510c(K k) {
        return this.f14956b.get(k);
    }

    /* renamed from: a */
    public K m26514a(int i) {
        return this.f14955a.get(i);
    }

    /* renamed from: a */
    public int m26515a() {
        return this.f14955a.size();
    }
}
