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

    /* renamed from: c */
    private final GravityDelegate f13031c;

    /* compiled from: GravitySnapHelper.java */
    /* renamed from: com.github.rubensousa.gravitysnaphelper.d$a */
    /* loaded from: classes.dex */
    public interface AbstractC2060a {
        /* renamed from: a */
        void mo7965a(int i);
    }

    public GravitySnapHelper(int i) {
        this(i, false, null);
    }

    public GravitySnapHelper(int i, boolean z) {
        this(i, z, null);
    }

    public GravitySnapHelper(int i, boolean z, @Nullable AbstractC2060a aVar) {
        this.f13031c = new GravityDelegate(i, z, aVar);
    }

    @Override // androidx.recyclerview.widget.SnapHelper
    /* renamed from: a */
    public void mo23810a(@Nullable RecyclerView recyclerView) throws IllegalStateException {
        this.f13031c.m23825a(recyclerView);
        super.mo23810a(recyclerView);
    }

    @Override // androidx.recyclerview.widget.LinearSnapHelper, androidx.recyclerview.widget.SnapHelper
    /* renamed from: a */
    public int[] mo6193a(@NonNull RecyclerView.AbstractC0811g gVar, @NonNull View view) {
        return this.f13031c.m23826a(gVar, view);
    }

    @Override // androidx.recyclerview.widget.LinearSnapHelper, androidx.recyclerview.widget.SnapHelper
    /* renamed from: a */
    public View mo23811a(RecyclerView.AbstractC0811g gVar) {
        return this.f13031c.m23827a(gVar);
    }

    /* renamed from: a */
    public void m23809a(boolean z) {
        this.f13031c.m23822a(z);
    }

    /* renamed from: a */
    public void m23812a(int i) {
        this.f13031c.m23832a(i);
    }

    /* renamed from: b */
    public void m23808b(int i) {
        this.f13031c.m23821b(i);
    }
}
