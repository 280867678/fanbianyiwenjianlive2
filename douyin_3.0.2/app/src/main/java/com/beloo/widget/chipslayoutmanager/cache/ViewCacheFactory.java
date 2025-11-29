package com.beloo.widget.chipslayoutmanager.cache;

import androidx.recyclerview.widget.RecyclerView;

/* renamed from: com.beloo.widget.chipslayoutmanager.cache.b */
/* loaded from: classes.dex */
public class ViewCacheFactory {

    /* renamed from: a */
    private RecyclerView.AbstractC0811g f10369a;

    public ViewCacheFactory(RecyclerView.AbstractC0811g gVar) {
        this.f10369a = gVar;
    }

    /* renamed from: a */
    public IViewCacheStorage m28165a() {
        return new ViewCacheStorage(this.f10369a);
    }
}
