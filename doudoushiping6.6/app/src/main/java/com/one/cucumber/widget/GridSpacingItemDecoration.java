package com.one.cucumber.widget;

import android.graphics.Rect;
import android.support.p022v7.widget.RecyclerView;
import android.view.View;

/* loaded from: classes4.dex */
public class GridSpacingItemDecoration extends RecyclerView.ItemDecoration {

    /* renamed from: a */
    private int f37330a;

    /* renamed from: b */
    private int f37331b;

    /* renamed from: c */
    private boolean f37332c;

    public GridSpacingItemDecoration(int i, int i2, boolean z) {
        this.f37330a = i;
        this.f37331b = i2;
        this.f37332c = z;
    }

    @Override // android.support.p022v7.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        int i = this.f37330a;
        int i2 = childAdapterPosition % i;
        if (this.f37332c) {
            int i3 = this.f37331b;
            rect.left = i3 - ((i2 * i3) / i);
            rect.right = ((i2 + 1) * i3) / i;
            if (childAdapterPosition < i) {
                rect.top = i3;
            }
            rect.bottom = this.f37331b;
            return;
        }
        int i4 = this.f37331b;
        rect.left = (i2 * i4) / i;
        rect.right = i4 - (((i2 + 1) * i4) / i);
        if (childAdapterPosition >= i) {
            rect.top = i4;
        }
    }
}
