package com.slzhibo.library.p018ui.view.widget.matisse.internal.p021ui.widget;

import android.graphics.Rect;
import android.support.p004v7.widget.RecyclerView;
import android.view.View;

/* renamed from: com.slzhibo.library.ui.view.widget.matisse.internal.ui.widget.MediaGridInset */
/* loaded from: classes2.dex */
public class MediaGridInset extends RecyclerView.ItemDecoration {

    /* renamed from: a */
    public int f8968a;

    /* renamed from: b */
    public int f8969b;

    /* renamed from: c */
    public boolean f8970c;

    public MediaGridInset(int i, int i2, boolean z) {
        this.f8968a = i;
        this.f8969b = i2;
        this.f8970c = z;
    }

    @Override // android.support.p004v7.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        int i = this.f8968a;
        int i2 = childAdapterPosition % i;
        if (this.f8970c) {
            int i3 = this.f8969b;
            rect.left = i3 - ((i2 * i3) / i);
            rect.right = ((i2 + 1) * i3) / i;
            if (childAdapterPosition < i) {
                rect.top = i3;
            }
            rect.bottom = this.f8969b;
            return;
        }
        int i4 = this.f8969b;
        rect.left = (i2 * i4) / i;
        rect.right = i4 - (((i2 + 1) * i4) / i);
        if (childAdapterPosition >= i) {
            rect.top = i4;
        }
    }
}
