package com.github.rubensousa.gravitysnaphelper;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.r;

/* compiled from: GravitySnapHelper.java */
/* loaded from: classes.dex */
public class d extends r {
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    private final b f4433d;

    /* compiled from: GravitySnapHelper.java */
    /* loaded from: classes.dex */
    public interface a {
        void a(int i);
    }

    public d(int i) {
        this(i, false, null);
    }

    public void a(boolean z) {
        this.f4433d.a(z);
    }

    @Override // androidx.recyclerview.widget.d0
    public void attachToRecyclerView(@Nullable RecyclerView recyclerView) throws IllegalStateException {
        this.f4433d.a(recyclerView);
        super.attachToRecyclerView(recyclerView);
    }

    public void b(int i) {
        this.f4433d.b(i);
    }

    @Override // androidx.recyclerview.widget.r, androidx.recyclerview.widget.d0
    public int[] calculateDistanceToFinalSnap(@NonNull RecyclerView.m mVar, @NonNull View view) {
        return this.f4433d.a(mVar, view);
    }

    @Override // androidx.recyclerview.widget.r, androidx.recyclerview.widget.d0
    public View findSnapView(RecyclerView.m mVar) {
        return this.f4433d.a(mVar);
    }

    public d(int i, boolean z) {
        this(i, z, null);
    }

    public void a(int i) {
        this.f4433d.a(i);
    }

    public d(int i, boolean z, @Nullable a aVar) {
        this.f4433d = new b(i, z, aVar);
    }
}
