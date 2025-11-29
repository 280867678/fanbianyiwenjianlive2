package com.bumptech.glide.load.engine.c0;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: PreFillQueue.java */
/* loaded from: classes.dex */
final class c {

    /* renamed from: a  reason: collision with root package name */
    private final Map<d, Integer> f3792a;

    /* renamed from: b  reason: collision with root package name */
    private final List<d> f3793b;

    /* renamed from: c  reason: collision with root package name */
    private int f3794c;

    /* renamed from: d  reason: collision with root package name */
    private int f3795d;

    public c(Map<d, Integer> map) {
        this.f3792a = map;
        this.f3793b = new ArrayList(map.keySet());
        for (Integer num : map.values()) {
            this.f3794c += num.intValue();
        }
    }

    public int a() {
        return this.f3794c;
    }

    public boolean b() {
        return this.f3794c == 0;
    }

    public d c() {
        d dVar = this.f3793b.get(this.f3795d);
        Integer num = this.f3792a.get(dVar);
        if (num.intValue() == 1) {
            this.f3792a.remove(dVar);
            this.f3793b.remove(this.f3795d);
        } else {
            this.f3792a.put(dVar, Integer.valueOf(num.intValue() - 1));
        }
        this.f3794c--;
        this.f3795d = this.f3793b.isEmpty() ? 0 : (this.f3795d + 1) % this.f3793b.size();
        return dVar;
    }
}
