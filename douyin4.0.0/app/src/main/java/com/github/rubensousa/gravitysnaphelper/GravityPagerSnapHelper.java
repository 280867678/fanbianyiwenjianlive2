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

    /* renamed from: a */
    private final GravityDelegate f15056a;

    public GravityPagerSnapHelper(int i) {
        this(i, false, null);
    }

    public GravityPagerSnapHelper(int i, boolean z) {
        this(i, z, null);
    }

    public GravityPagerSnapHelper(int i, boolean z, @Nullable GravitySnapHelper.AbstractC2422a aVar) {
        this.f15056a = new GravityDelegate(i, z, aVar);
    }

    @Override // androidx.recyclerview.widget.SnapHelper
    public void attachToRecyclerView(@Nullable RecyclerView recyclerView) throws IllegalStateException {
        if (recyclerView == null || ((recyclerView.getLayoutManager() instanceof LinearLayoutManager) && !(recyclerView.getLayoutManager() instanceof GridLayoutManager))) {
            this.f15056a.m26408a(recyclerView);
            super.attachToRecyclerView(recyclerView);
            return;
        }
        throw new IllegalStateException("GravityPagerSnapHelper needs a RecyclerView with a LinearLayoutManager");
    }

    @Override // androidx.recyclerview.widget.PagerSnapHelper, androidx.recyclerview.widget.SnapHelper
    @Nullable
    public int[] calculateDistanceToFinalSnap(@NonNull RecyclerView.AbstractC0938f fVar, @NonNull View view) {
        return this.f15056a.m26409a(fVar, view);
    }

    @Override // androidx.recyclerview.widget.PagerSnapHelper, androidx.recyclerview.widget.SnapHelper
    @Nullable
    public View findSnapView(RecyclerView.AbstractC0938f fVar) {
        return this.f15056a.m26410a(fVar);
    }

    /* renamed from: a */
    public void m26397a(boolean z) {
        this.f15056a.m26405a(z);
    }

    /* renamed from: a */
    public void m26398a(int i) {
        this.f15056a.m26415a(i);
    }

    /* renamed from: b */
    public void m26396b(int i) {
        this.f15056a.m26404b(i);
    }
}
