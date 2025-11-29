package com.beloo.widget.chipslayoutmanager;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: com.beloo.widget.chipslayoutmanager.m */
/* loaded from: classes.dex */
public class SpacingItemDecoration extends RecyclerView.AbstractC0937e {

    /* renamed from: a */
    private int f11916a;

    /* renamed from: b */
    private int f11917b;

    public SpacingItemDecoration(int i, int i2) {
        this.f11916a = i;
        this.f11917b = i2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0937e
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.C0956q qVar) {
        int i = this.f11916a;
        rect.left = i / 2;
        rect.right = i / 2;
        int i2 = this.f11917b;
        rect.top = i2 / 2;
        rect.bottom = i2 / 2;
    }
}
