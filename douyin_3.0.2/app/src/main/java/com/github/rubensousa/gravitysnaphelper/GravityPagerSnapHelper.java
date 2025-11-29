package com.github.rubensousa.gravitysnaphelper;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.github.rubensousa.gravitysnaphelper.GravitySnapHelper;

/* renamed from: com.github.rubensousa.gravitysnaphelper.c */
/* loaded from: classes.dex */
public class GravityPagerSnapHelper extends PagerSnapHelper {
    @NonNull

    /* renamed from: c */
    private final GravityDelegate f13030c;

    public GravityPagerSnapHelper(int i) {
        this(i, false, null);
    }

    public GravityPagerSnapHelper(int i, boolean z) {
        this(i, z, null);
    }

    public GravityPagerSnapHelper(int i, boolean z, @Nullable GravitySnapHelper.AbstractC2060a aVar) {
        this.f13030c = new GravityDelegate(i, z, aVar);
    }

    @Override // androidx.recyclerview.widget.SnapHelper
    /* renamed from: a */
    public void mo23810a(@Nullable RecyclerView recyclerView) throws IllegalStateException {
        if (recyclerView == null || ((recyclerView.getLayoutManager() instanceof LinearLayoutManager) && !(recyclerView.getLayoutManager() instanceof GridLayoutManager))) {
            this.f13030c.m23825a(recyclerView);
            super.mo23810a(recyclerView);
            return;
        }
        throw new IllegalStateException("GravityPagerSnapHelper needs a RecyclerView with a LinearLayoutManager");
    }

    @Override // androidx.recyclerview.widget.PagerSnapHelper, androidx.recyclerview.widget.SnapHelper
    @Nullable
    /* renamed from: a */
    public int[] mo6193a(@NonNull RecyclerView.AbstractC0811g gVar, @NonNull View view) {
        return this.f13030c.m23826a(gVar, view);
    }

    @Override // androidx.recyclerview.widget.PagerSnapHelper, androidx.recyclerview.widget.SnapHelper
    @Nullable
    /* renamed from: a */
    public View mo23811a(RecyclerView.AbstractC0811g gVar) {
        return this.f13030c.m23827a(gVar);
    }

    /* renamed from: a */
    public void m23814a(boolean z) {
        this.f13030c.m23822a(z);
    }

    /* renamed from: a */
    public void m23815a(int i) {
        this.f13030c.m23832a(i);
    }

    /* renamed from: b */
    public void m23813b(int i) {
        this.f13030c.m23821b(i);
    }
}
