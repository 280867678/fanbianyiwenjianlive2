package com.beloo.widget.chipslayoutmanager.cache;

import android.graphics.Rect;
import android.os.Parcelable;
import android.util.Log;
import android.util.Pair;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Iterator;
import java.util.List;
import java.util.NavigableSet;
import java.util.TreeSet;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.beloo.widget.chipslayoutmanager.cache.c */
/* loaded from: classes.dex */
public class ViewCacheStorage implements IViewCacheStorage {

    /* renamed from: a */
    private static final String f10370a = "c";

    /* renamed from: b */
    private static final int f10371b = 1000;

    /* renamed from: c */
    private RecyclerView.AbstractC0811g f10372c;

    /* renamed from: d */
    private NavigableSet<Integer> f10373d = new TreeSet();

    /* renamed from: e */
    private NavigableSet<Integer> f10374e = new TreeSet();

    /* renamed from: f */
    private int f10375f = 1000;

    /* renamed from: g */
    private boolean f10376g = true;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ViewCacheStorage(RecyclerView.AbstractC0811g gVar) {
        this.f10372c = gVar;
    }

    /* renamed from: g */
    public void m28149g(int i) {
        this.f10375f = i;
    }

    @Override // com.beloo.widget.chipslayoutmanager.cache.IViewCacheStorage
    /* renamed from: a */
    public boolean mo28164a() {
        return this.f10376g;
    }

    @Override // com.beloo.widget.chipslayoutmanager.cache.IViewCacheStorage
    /* renamed from: c */
    public int mo28156c(int i) {
        Integer floor = this.f10373d.floor(Integer.valueOf(i));
        if (floor == null) {
            floor = Integer.valueOf(i);
        }
        return floor.intValue();
    }

    @Override // com.beloo.widget.chipslayoutmanager.cache.IViewCacheStorage
    /* renamed from: a */
    public boolean mo28163a(int i) {
        return this.f10374e.contains(Integer.valueOf(i));
    }

    @Override // com.beloo.widget.chipslayoutmanager.cache.IViewCacheStorage
    /* renamed from: b */
    public boolean mo28158b(int i) {
        return this.f10373d.contains(Integer.valueOf(i));
    }

    @Override // com.beloo.widget.chipslayoutmanager.cache.IViewCacheStorage
    /* renamed from: a */
    public void mo28160a(boolean z) {
        if (this.f10376g != z) {
            Log.i(f10370a, z ? "caching enabled" : "caching disabled");
            this.f10376g = z;
        }
    }

    /* renamed from: f */
    private void m28151f() {
        if (this.f10373d.size() > this.f10375f) {
            NavigableSet<Integer> navigableSet = this.f10373d;
            navigableSet.remove(navigableSet.first());
        }
        if (this.f10374e.size() > this.f10375f) {
            NavigableSet<Integer> navigableSet2 = this.f10374e;
            navigableSet2.remove(navigableSet2.first());
        }
    }

    @Override // com.beloo.widget.chipslayoutmanager.cache.IViewCacheStorage
    /* renamed from: a */
    public void mo28161a(List<Pair<Rect, View>> list) {
        if (this.f10376g && !list.isEmpty()) {
            int e = this.f10372c.m32746e((View) list.get(0).second);
            int e2 = this.f10372c.m32746e((View) list.get(list.size() - 1).second);
            m28151f();
            this.f10373d.add(Integer.valueOf(e));
            this.f10374e.add(Integer.valueOf(e2));
        }
    }

    @Override // com.beloo.widget.chipslayoutmanager.cache.IViewCacheStorage
    /* renamed from: d */
    public boolean mo28154d(int i) {
        return (this.f10373d.ceiling(Integer.valueOf(i)) == null && this.f10374e.ceiling(Integer.valueOf(i)) == null) ? false : true;
    }

    @Override // com.beloo.widget.chipslayoutmanager.cache.IViewCacheStorage
    /* renamed from: b */
    public void mo28159b() {
        this.f10373d.clear();
        this.f10374e.clear();
    }

    @Override // com.beloo.widget.chipslayoutmanager.cache.IViewCacheStorage
    /* renamed from: e */
    public void mo28152e(int i) {
        if (!mo28155d()) {
            String str = f10370a;
            Log.d(str, "cache purged to position " + i);
            Iterator<Integer> it = this.f10373d.headSet(Integer.valueOf(i)).iterator();
            while (it.hasNext()) {
                it.next();
                it.remove();
            }
            Iterator<Integer> it2 = this.f10374e.headSet(Integer.valueOf(i)).iterator();
            while (it2.hasNext()) {
                it2.next();
                it2.remove();
            }
        }
    }

    @Override // com.beloo.widget.chipslayoutmanager.cache.IViewCacheStorage
    /* renamed from: c */
    public Integer mo28157c() {
        if (mo28155d()) {
            return null;
        }
        return this.f10374e.last();
    }

    @Override // com.beloo.widget.chipslayoutmanager.cache.IViewCacheStorage
    /* renamed from: d */
    public boolean mo28155d() {
        return this.f10374e.isEmpty();
    }

    @Override // com.beloo.widget.chipslayoutmanager.cache.IViewCacheStorage
    /* renamed from: f */
    public void mo28150f(int i) {
        if (!mo28155d()) {
            Iterator<Integer> it = this.f10373d.tailSet(Integer.valueOf(i), true).iterator();
            while (it.hasNext()) {
                it.next();
                it.remove();
            }
            Integer lower = this.f10373d.lower(Integer.valueOf(i));
            if (lower != null) {
                i = lower.intValue();
            }
            Iterator<Integer> it2 = this.f10374e.tailSet(Integer.valueOf(i), true).iterator();
            while (it2.hasNext()) {
                it2.next();
                it2.remove();
            }
        }
    }

    @Override // com.beloo.widget.chipslayoutmanager.cache.IViewCacheStorage
    /* renamed from: e */
    public Parcelable mo28153e() {
        return new CacheParcelableContainer(this.f10373d, this.f10374e);
    }

    @Override // com.beloo.widget.chipslayoutmanager.cache.IViewCacheStorage
    /* renamed from: a */
    public void mo28162a(@Nullable Parcelable parcelable) {
        if (parcelable != null) {
            if (parcelable instanceof CacheParcelableContainer) {
                CacheParcelableContainer cacheParcelableContainer = (CacheParcelableContainer) parcelable;
                this.f10373d = cacheParcelableContainer.m28169a();
                this.f10374e = cacheParcelableContainer.m28168b();
                return;
            }
            throw new IllegalStateException("wrong parcelable passed");
        }
    }
}
