package com.zhihu.matisse.internal.p456ui.widget;

import android.graphics.Rect;
import android.support.p022v7.widget.RecyclerView;
import android.view.View;

/* renamed from: com.zhihu.matisse.internal.ui.widget.MediaGridInset */
/* loaded from: classes5.dex */
public class MediaGridInset extends RecyclerView.ItemDecoration {

    /* renamed from: a */
    private int f55440a;

    /* renamed from: b */
    private int f55441b;

    /* renamed from: c */
    private boolean f55442c;

    public MediaGridInset(int i, int i2, boolean z) {
        this.f55440a = i;
        this.f55441b = i2;
        this.f55442c = z;
    }

    @Override // android.support.p022v7.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        int i = this.f55440a;
        int i2 = childAdapterPosition % i;
        if (this.f55442c) {
            int i3 = this.f55441b;
            rect.left = i3 - ((i2 * i3) / i);
            rect.right = ((i2 + 1) * i3) / i;
            if (childAdapterPosition < i) {
                rect.top = i3;
            }
            rect.bottom = this.f55441b;
            return;
        }
        int i4 = this.f55441b;
        rect.left = (i2 * i4) / i;
        rect.right = i4 - (((i2 + 1) * i4) / i);
        if (childAdapterPosition >= i) {
            rect.top = i4;
        }
    }
}
