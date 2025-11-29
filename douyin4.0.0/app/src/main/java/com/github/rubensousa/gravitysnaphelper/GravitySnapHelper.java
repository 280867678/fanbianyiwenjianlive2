package com.github.rubensousa.gravitysnaphelper;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearSnapHelper;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: com.github.rubensousa.gravitysnaphelper.d */
/* loaded from: classes.dex */
public class GravitySnapHelper extends LinearSnapHelper {
    @NonNull

    /* renamed from: a */
    private final GravityDelegate f15057a;

    /* compiled from: GravitySnapHelper.java */
    /* renamed from: com.github.rubensousa.gravitysnaphelper.d$a */
    /* loaded from: classes.dex */
    public interface AbstractC2422a {
        /* renamed from: a */
        void mo8910a(int i);
    }

    public GravitySnapHelper(int i) {
        this(i, false, null);
    }

    public GravitySnapHelper(int i, boolean z) {
        this(i, z, null);
    }

    public GravitySnapHelper(int i, boolean z, @Nullable AbstractC2422a aVar) {
        this.f15057a = new GravityDelegate(i, z, aVar);
    }

    @Override // androidx.recyclerview.widget.SnapHelper
    public void attachToRecyclerView(@Nullable RecyclerView recyclerView) throws IllegalStateException {
        this.f15057a.m26408a(recyclerView);
        super.attachToRecyclerView(recyclerView);
    }

    @Override // androidx.recyclerview.widget.LinearSnapHelper, androidx.recyclerview.widget.SnapHelper
    public int[] calculateDistanceToFinalSnap(@NonNull RecyclerView.AbstractC0938f fVar, @NonNull View view) {
        return this.f15057a.m26409a(fVar, view);
    }

    @Override // androidx.recyclerview.widget.LinearSnapHelper, androidx.recyclerview.widget.SnapHelper
    public View findSnapView(RecyclerView.AbstractC0938f fVar) {
        return this.f15057a.m26410a(fVar);
    }

    /* renamed from: a */
    public void m26394a(boolean z) {
        this.f15057a.m26405a(z);
    }

    /* renamed from: a */
    public void m26395a(int i) {
        this.f15057a.m26415a(i);
    }

    /* renamed from: b */
    public void m26393b(int i) {
        this.f15057a.m26404b(i);
    }
}
