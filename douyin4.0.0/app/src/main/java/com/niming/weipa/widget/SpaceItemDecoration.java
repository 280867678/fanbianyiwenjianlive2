package com.niming.weipa.widget;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

/* renamed from: com.niming.weipa.widget.e */
/* loaded from: classes2.dex */
public class SpaceItemDecoration extends RecyclerView.AbstractC0937e {

    /* renamed from: a */
    private static final String f33094a = "com.niming.weipa.widget.e";

    /* renamed from: b */
    private int f33095b;

    /* renamed from: c */
    private int f33096c;

    public SpaceItemDecoration(int i, int i2) {
        this.f33095b = i;
        this.f33096c = i2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0937e
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.C0956q qVar) {
        super.getItemOffsets(rect, view, recyclerView, qVar);
        rect.top = this.f33095b;
        if (((StaggeredGridLayoutManager.LayoutParams) view.getLayoutParams()).m36548b() % 2 == 0) {
            int i = this.f33095b;
            rect.left = i;
            rect.right = i / 2;
            return;
        }
        int i2 = this.f33095b;
        rect.left = i2 / 2;
        rect.right = i2;
    }
}
