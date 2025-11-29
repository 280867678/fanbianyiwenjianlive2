package com.beloo.widget.chipslayoutmanager;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: com.beloo.widget.chipslayoutmanager.m */
/* loaded from: classes.dex */
public class SpacingItemDecoration extends RecyclerView.AbstractC0810f {

    /* renamed from: a */
    private int f10386a;

    /* renamed from: b */
    private int f10387b;

    public SpacingItemDecoration(int i, int i2) {
        this.f10386a = i;
        this.f10387b = i2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0810f
    /* renamed from: a */
    public void mo6142a(Rect rect, View view, RecyclerView recyclerView, RecyclerView.C0829r rVar) {
        int i = this.f10386a;
        rect.left = i / 2;
        rect.right = i / 2;
        int i2 = this.f10387b;
        rect.top = i2 / 2;
        rect.bottom = i2 / 2;
    }
}
