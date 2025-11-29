package com.beloo.widget.chipslayoutmanager.cache;

import androidx.recyclerview.widget.RecyclerView;

/* renamed from: com.beloo.widget.chipslayoutmanager.cache.b */
/* loaded from: classes.dex */
public class ViewCacheFactory {

    /* renamed from: a */
    private RecyclerView.AbstractC0938f f11899a;

    public ViewCacheFactory(RecyclerView.AbstractC0938f fVar) {
        this.f11899a = fVar;
    }

    /* renamed from: a */
    public IViewCacheStorage m32014a() {
        return new ViewCacheStorage(this.f11899a);
    }
}
