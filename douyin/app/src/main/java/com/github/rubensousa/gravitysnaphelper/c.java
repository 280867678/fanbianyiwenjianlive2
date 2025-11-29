package com.github.rubensousa.gravitysnaphelper;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.z;
import com.github.rubensousa.gravitysnaphelper.d;

/* compiled from: GravityPagerSnapHelper.java */
/* loaded from: classes.dex */
public class c extends z {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final b f4432a;

    public c(int i) {
        this(i, false, null);
    }

    public void a(boolean z) {
        this.f4432a.a(z);
    }

    @Override // androidx.recyclerview.widget.d0
    public void attachToRecyclerView(@Nullable RecyclerView recyclerView) throws IllegalStateException {
        if (recyclerView == null || ((recyclerView.getLayoutManager() instanceof LinearLayoutManager) && !(recyclerView.getLayoutManager() instanceof GridLayoutManager))) {
            this.f4432a.a(recyclerView);
            super.attachToRecyclerView(recyclerView);
            return;
        }
        throw new IllegalStateException("GravityPagerSnapHelper needs a RecyclerView with a LinearLayoutManager");
    }

    public void b(int i) {
        this.f4432a.b(i);
    }

    @Override // androidx.recyclerview.widget.z, androidx.recyclerview.widget.d0
    @Nullable
    public int[] calculateDistanceToFinalSnap(@NonNull RecyclerView.m mVar, @NonNull View view) {
        return this.f4432a.a(mVar, view);
    }

    @Override // androidx.recyclerview.widget.z, androidx.recyclerview.widget.d0
    @Nullable
    public View findSnapView(RecyclerView.m mVar) {
        return this.f4432a.a(mVar);
    }

    public c(int i, boolean z) {
        this(i, z, null);
    }

    public void a(int i) {
        this.f4432a.a(i);
    }

    public c(int i, boolean z, @Nullable d.a aVar) {
        this.f4432a = new b(i, z, aVar);
    }
}
