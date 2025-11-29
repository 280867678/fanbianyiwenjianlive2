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
/* compiled from: ViewCacheStorage.java */
/* loaded from: classes.dex */
public class c implements a {
    private static final String f = "c";
    private static final int g = 1000;

    /* renamed from: a  reason: collision with root package name */
    private RecyclerView.m f3253a;

    /* renamed from: b  reason: collision with root package name */
    private NavigableSet<Integer> f3254b = new TreeSet();

    /* renamed from: c  reason: collision with root package name */
    private NavigableSet<Integer> f3255c = new TreeSet();

    /* renamed from: d  reason: collision with root package name */
    private int f3256d = 1000;
    private boolean e = true;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(RecyclerView.m mVar) {
        this.f3253a = mVar;
    }

    private void f() {
        if (this.f3254b.size() > this.f3256d) {
            NavigableSet<Integer> navigableSet = this.f3254b;
            navigableSet.remove(navigableSet.first());
        }
        if (this.f3255c.size() > this.f3256d) {
            NavigableSet<Integer> navigableSet2 = this.f3255c;
            navigableSet2.remove(navigableSet2.first());
        }
    }

    @Override // com.beloo.widget.chipslayoutmanager.cache.a
    public boolean a(int i) {
        return this.f3255c.contains(Integer.valueOf(i));
    }

    @Override // com.beloo.widget.chipslayoutmanager.cache.a
    public boolean b() {
        return this.e;
    }

    @Override // com.beloo.widget.chipslayoutmanager.cache.a
    public int c(int i) {
        Integer floor = this.f3254b.floor(Integer.valueOf(i));
        if (floor == null) {
            floor = Integer.valueOf(i);
        }
        return floor.intValue();
    }

    @Override // com.beloo.widget.chipslayoutmanager.cache.a
    public boolean d(int i) {
        return this.f3254b.contains(Integer.valueOf(i));
    }

    @Override // com.beloo.widget.chipslayoutmanager.cache.a
    public boolean e(int i) {
        return (this.f3254b.ceiling(Integer.valueOf(i)) == null && this.f3255c.ceiling(Integer.valueOf(i)) == null) ? false : true;
    }

    public void g(int i) {
        this.f3256d = i;
    }

    @Override // com.beloo.widget.chipslayoutmanager.cache.a
    public void a(boolean z) {
        if (this.e != z) {
            Log.i(f, z ? "caching enabled" : "caching disabled");
            this.e = z;
        }
    }

    @Override // com.beloo.widget.chipslayoutmanager.cache.a
    public void b(int i) {
        if (!e()) {
            String str = f;
            Log.d(str, "cache purged to position " + i);
            Iterator<Integer> it = this.f3254b.headSet(Integer.valueOf(i)).iterator();
            while (it.hasNext()) {
                it.next();
                it.remove();
            }
            Iterator<Integer> it2 = this.f3255c.headSet(Integer.valueOf(i)).iterator();
            while (it2.hasNext()) {
                it2.next();
                it2.remove();
            }
        }
    }

    @Override // com.beloo.widget.chipslayoutmanager.cache.a
    public void d() {
        this.f3254b.clear();
        this.f3255c.clear();
    }

    @Override // com.beloo.widget.chipslayoutmanager.cache.a
    public boolean e() {
        return this.f3255c.isEmpty();
    }

    @Override // com.beloo.widget.chipslayoutmanager.cache.a
    public Parcelable c() {
        return new CacheParcelableContainer(this.f3254b, this.f3255c);
    }

    @Override // com.beloo.widget.chipslayoutmanager.cache.a
    public void a(List<Pair<Rect, View>> list) {
        if (this.e && !list.isEmpty()) {
            int position = this.f3253a.getPosition((View) list.get(0).second);
            int position2 = this.f3253a.getPosition((View) list.get(list.size() - 1).second);
            f();
            this.f3254b.add(Integer.valueOf(position));
            this.f3255c.add(Integer.valueOf(position2));
        }
    }

    @Override // com.beloo.widget.chipslayoutmanager.cache.a
    public void f(int i) {
        if (!e()) {
            Iterator<Integer> it = this.f3254b.tailSet(Integer.valueOf(i), true).iterator();
            while (it.hasNext()) {
                it.next();
                it.remove();
            }
            Integer lower = this.f3254b.lower(Integer.valueOf(i));
            if (lower != null) {
                i = lower.intValue();
            }
            Iterator<Integer> it2 = this.f3255c.tailSet(Integer.valueOf(i), true).iterator();
            while (it2.hasNext()) {
                it2.next();
                it2.remove();
            }
        }
    }

    @Override // com.beloo.widget.chipslayoutmanager.cache.a
    public Integer a() {
        if (e()) {
            return null;
        }
        return this.f3255c.last();
    }

    @Override // com.beloo.widget.chipslayoutmanager.cache.a
    public void a(@Nullable Parcelable parcelable) {
        if (parcelable != null) {
            if (parcelable instanceof CacheParcelableContainer) {
                CacheParcelableContainer cacheParcelableContainer = (CacheParcelableContainer) parcelable;
                this.f3254b = cacheParcelableContainer.b();
                this.f3255c = cacheParcelableContainer.a();
                return;
            }
            throw new IllegalStateException("wrong parcelable passed");
        }
    }
}
