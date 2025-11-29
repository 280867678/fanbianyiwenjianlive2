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
    private static final String f11900a = "c";

    /* renamed from: b */
    private static final int f11901b = 1000;

    /* renamed from: c */
    private RecyclerView.AbstractC0938f f11902c;

    /* renamed from: d */
    private NavigableSet<Integer> f11903d = new TreeSet();

    /* renamed from: e */
    private NavigableSet<Integer> f11904e = new TreeSet();

    /* renamed from: f */
    private int f11905f = 1000;

    /* renamed from: g */
    private boolean f11906g = true;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ViewCacheStorage(RecyclerView.AbstractC0938f fVar) {
        this.f11902c = fVar;
    }

    /* renamed from: g */
    public void m31998g(int i) {
        this.f11905f = i;
    }

    @Override // com.beloo.widget.chipslayoutmanager.cache.IViewCacheStorage
    /* renamed from: a */
    public boolean mo32013a() {
        return this.f11906g;
    }

    @Override // com.beloo.widget.chipslayoutmanager.cache.IViewCacheStorage
    /* renamed from: c */
    public int mo32005c(int i) {
        Integer floor = this.f11903d.floor(Integer.valueOf(i));
        if (floor == null) {
            floor = Integer.valueOf(i);
        }
        return floor.intValue();
    }

    @Override // com.beloo.widget.chipslayoutmanager.cache.IViewCacheStorage
    /* renamed from: a */
    public boolean mo32012a(int i) {
        return this.f11904e.contains(Integer.valueOf(i));
    }

    @Override // com.beloo.widget.chipslayoutmanager.cache.IViewCacheStorage
    /* renamed from: b */
    public boolean mo32007b(int i) {
        return this.f11903d.contains(Integer.valueOf(i));
    }

    @Override // com.beloo.widget.chipslayoutmanager.cache.IViewCacheStorage
    /* renamed from: a */
    public void mo32009a(boolean z) {
        if (this.f11906g != z) {
            Log.i(f11900a, z ? "caching enabled" : "caching disabled");
            this.f11906g = z;
        }
    }

    /* renamed from: f */
    private void m32000f() {
        if (this.f11903d.size() > this.f11905f) {
            NavigableSet<Integer> navigableSet = this.f11903d;
            navigableSet.remove(navigableSet.first());
        }
        if (this.f11904e.size() > this.f11905f) {
            NavigableSet<Integer> navigableSet2 = this.f11904e;
            navigableSet2.remove(navigableSet2.first());
        }
    }

    @Override // com.beloo.widget.chipslayoutmanager.cache.IViewCacheStorage
    /* renamed from: a */
    public void mo32010a(List<Pair<Rect, View>> list) {
        if (this.f11906g && !list.isEmpty()) {
            int position = this.f11902c.getPosition((View) list.get(0).second);
            int position2 = this.f11902c.getPosition((View) list.get(list.size() - 1).second);
            m32000f();
            this.f11903d.add(Integer.valueOf(position));
            this.f11904e.add(Integer.valueOf(position2));
        }
    }

    @Override // com.beloo.widget.chipslayoutmanager.cache.IViewCacheStorage
    /* renamed from: d */
    public boolean mo32003d(int i) {
        return (this.f11903d.ceiling(Integer.valueOf(i)) == null && this.f11904e.ceiling(Integer.valueOf(i)) == null) ? false : true;
    }

    @Override // com.beloo.widget.chipslayoutmanager.cache.IViewCacheStorage
    /* renamed from: b */
    public void mo32008b() {
        this.f11903d.clear();
        this.f11904e.clear();
    }

    @Override // com.beloo.widget.chipslayoutmanager.cache.IViewCacheStorage
    /* renamed from: e */
    public void mo32001e(int i) {
        if (!mo32004d()) {
            String str = f11900a;
            Log.d(str, "cache purged to position " + i);
            Iterator<Integer> it = this.f11903d.headSet(Integer.valueOf(i)).iterator();
            while (it.hasNext()) {
                it.next();
                it.remove();
            }
            Iterator<Integer> it2 = this.f11904e.headSet(Integer.valueOf(i)).iterator();
            while (it2.hasNext()) {
                it2.next();
                it2.remove();
            }
        }
    }

    @Override // com.beloo.widget.chipslayoutmanager.cache.IViewCacheStorage
    /* renamed from: c */
    public Integer mo32006c() {
        if (mo32004d()) {
            return null;
        }
        return this.f11904e.last();
    }

    @Override // com.beloo.widget.chipslayoutmanager.cache.IViewCacheStorage
    /* renamed from: d */
    public boolean mo32004d() {
        return this.f11904e.isEmpty();
    }

    @Override // com.beloo.widget.chipslayoutmanager.cache.IViewCacheStorage
    /* renamed from: f */
    public void mo31999f(int i) {
        if (!mo32004d()) {
            Iterator<Integer> it = this.f11903d.tailSet(Integer.valueOf(i), true).iterator();
            while (it.hasNext()) {
                it.next();
                it.remove();
            }
            Integer lower = this.f11903d.lower(Integer.valueOf(i));
            if (lower != null) {
                i = lower.intValue();
            }
            Iterator<Integer> it2 = this.f11904e.tailSet(Integer.valueOf(i), true).iterator();
            while (it2.hasNext()) {
                it2.next();
                it2.remove();
            }
        }
    }

    @Override // com.beloo.widget.chipslayoutmanager.cache.IViewCacheStorage
    /* renamed from: e */
    public Parcelable mo32002e() {
        return new CacheParcelableContainer(this.f11903d, this.f11904e);
    }

    @Override // com.beloo.widget.chipslayoutmanager.cache.IViewCacheStorage
    /* renamed from: a */
    public void mo32011a(@Nullable Parcelable parcelable) {
        if (parcelable != null) {
            if (parcelable instanceof CacheParcelableContainer) {
                CacheParcelableContainer cacheParcelableContainer = (CacheParcelableContainer) parcelable;
                this.f11903d = cacheParcelableContainer.m32018a();
                this.f11904e = cacheParcelableContainer.m32017b();
                return;
            }
            throw new IllegalStateException("wrong parcelable passed");
        }
    }
}
