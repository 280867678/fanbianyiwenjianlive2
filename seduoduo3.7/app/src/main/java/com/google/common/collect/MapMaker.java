package com.google.common.collect;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.Ascii;
import com.google.common.base.Equivalence;
import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import com.google.common.collect.MapMakerInternalMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* loaded from: classes2.dex */
public final class MapMaker {

    /* renamed from: a */
    public boolean f25223a;

    /* renamed from: b */
    public int f25224b = -1;

    /* renamed from: c */
    public int f25225c = -1;

    /* renamed from: d */
    public MapMakerInternalMap.Strength f25226d;

    /* renamed from: e */
    public MapMakerInternalMap.Strength f25227e;

    /* renamed from: f */
    public Equivalence<Object> f25228f;

    /* loaded from: classes2.dex */
    enum Dummy {
        VALUE
    }

    /* renamed from: a */
    public int m18182a() {
        int i = this.f25225c;
        if (i == -1) {
            return 4;
        }
        return i;
    }

    /* renamed from: b */
    public int m18180b() {
        int i = this.f25224b;
        if (i == -1) {
            return 16;
        }
        return i;
    }

    /* renamed from: c */
    public Equivalence<Object> m18179c() {
        return (Equivalence) MoreObjects.m19061a(this.f25228f, m18178d().mo18123c());
    }

    /* renamed from: d */
    public MapMakerInternalMap.Strength m18178d() {
        return (MapMakerInternalMap.Strength) MoreObjects.m19061a(this.f25226d, MapMakerInternalMap.Strength.STRONG);
    }

    /* renamed from: e */
    public MapMakerInternalMap.Strength m18177e() {
        return (MapMakerInternalMap.Strength) MoreObjects.m19061a(this.f25227e, MapMakerInternalMap.Strength.STRONG);
    }

    /* renamed from: f */
    public <K, V> ConcurrentMap<K, V> m18176f() {
        if (!this.f25223a) {
            return new ConcurrentHashMap(m18180b(), 0.75f, m18182a());
        }
        return MapMakerInternalMap.m18172a(this);
    }

    @GwtIncompatible
    /* renamed from: g */
    public MapMaker m18175g() {
        return m18181a(MapMakerInternalMap.Strength.WEAK);
    }

    public String toString() {
        MoreObjects.ToStringHelper a = MoreObjects.m19062a(this);
        int i = this.f25224b;
        if (i != -1) {
            a.m19057a("initialCapacity", i);
        }
        int i2 = this.f25225c;
        if (i2 != -1) {
            a.m19057a("concurrencyLevel", i2);
        }
        MapMakerInternalMap.Strength strength = this.f25226d;
        if (strength != null) {
            a.m19055a("keyStrength", Ascii.m19140a(strength.toString()));
        }
        MapMakerInternalMap.Strength strength2 = this.f25227e;
        if (strength2 != null) {
            a.m19055a("valueStrength", Ascii.m19140a(strength2.toString()));
        }
        if (this.f25228f != null) {
            a.m19054b("keyEquivalence");
        }
        return a.toString();
    }

    /* renamed from: a */
    public MapMaker m18181a(MapMakerInternalMap.Strength strength) {
        Preconditions.m19016b(this.f25226d == null, "Key strength was already set to %s", this.f25226d);
        Preconditions.m19035a(strength);
        this.f25226d = strength;
        if (strength != MapMakerInternalMap.Strength.STRONG) {
            this.f25223a = true;
        }
        return this;
    }
}
