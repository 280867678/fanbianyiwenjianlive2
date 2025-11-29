package com.niming.weipa.widget;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

/* compiled from: SpaceItemDecoration.java */
/* loaded from: classes2.dex */
public class e extends RecyclerView.l {

    /* renamed from: c  reason: collision with root package name */
    private static final String f9384c = "com.niming.weipa.widget.e";

    /* renamed from: a  reason: collision with root package name */
    private int f9385a;

    /* renamed from: b  reason: collision with root package name */
    private int f9386b;

    public e(int i, int i2) {
        this.f9385a = i;
        this.f9386b = i2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.x xVar) {
        super.getItemOffsets(rect, view, recyclerView, xVar);
        rect.top = this.f9385a;
        if (((StaggeredGridLayoutManager.LayoutParams) view.getLayoutParams()).j() % 2 == 0) {
            int i = this.f9385a;
            rect.left = i;
            rect.right = i / 2;
            return;
        }
        int i2 = this.f9385a;
        rect.left = i2 / 2;
        rect.right = i2;
    }
}
