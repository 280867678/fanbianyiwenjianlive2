package com.bilibili.boxing_impl.view;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

/* renamed from: com.bilibili.boxing_impl.view.a */
/* loaded from: classes.dex */
public class SpacesItemDecoration extends RecyclerView.AbstractC0937e {

    /* renamed from: a */
    private int f12215a;

    /* renamed from: b */
    private int f12216b;

    /* renamed from: c */
    private int f12217c;

    /* renamed from: d */
    private int f12218d;

    /* renamed from: e */
    private int f12219e;

    public SpacesItemDecoration(int i) {
        this(i, 1);
    }

    public SpacesItemDecoration(int i, int i2) {
        this.f12219e = -1;
        this.f12215a = i;
        this.f12216b = i2;
        this.f12217c = i / i2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0937e
    public void getItemOffsets(Rect rect, View view, final RecyclerView recyclerView, RecyclerView.C0956q qVar) {
        int i;
        int i2;
        int i3;
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
        int h = qVar.m36629h();
        int h2 = layoutParams.m36728h();
        int i4 = 0;
        if (layoutParams instanceof GridLayoutManager.LayoutParams) {
            GridLayoutManager.LayoutParams layoutParams2 = (GridLayoutManager.LayoutParams) layoutParams;
            int b = layoutParams2.m36793b();
            int a = layoutParams2.m36794a();
            if ((h2 == 0 || this.f12219e != h) && (i3 = this.f12216b) > 1) {
                for (int i5 = h - i3; i5 < h; i5++) {
                    i4 = ((GridLayoutManager) recyclerView.getLayoutManager()).m36817a().mo36791a(i5, this.f12216b) == 0 ? 1 : i4 + 1;
                }
                this.f12218d = i4;
                if (this.f12219e != h) {
                    this.f12219e = h;
                    if (h2 != 0) {
                        recyclerView.post(new Runnable() { // from class: com.bilibili.boxing_impl.view.a.1
                            @Override // java.lang.Runnable
                            public void run() {
                                recyclerView.invalidateItemDecorations();
                            }
                        });
                    }
                }
            }
            i4 = a;
            i = b;
        } else if (layoutParams instanceof StaggeredGridLayoutManager.LayoutParams) {
            StaggeredGridLayoutManager.LayoutParams layoutParams3 = (StaggeredGridLayoutManager.LayoutParams) layoutParams;
            i = layoutParams3.m36550a() ? this.f12216b : 1;
            i4 = layoutParams3.m36548b();
        } else {
            i = 1;
        }
        if (i >= 1 && i4 >= 0 && i <= (i2 = this.f12216b)) {
            int i6 = this.f12215a;
            int i7 = this.f12217c;
            rect.left = i6 - (i7 * i4);
            rect.right = i7 + (((i4 + i) - 1) * i7);
            if (i2 == 1 && h2 == h - 1) {
                rect.bottom = i6;
            } else if (h2 >= h - this.f12218d && h2 < h) {
                rect.bottom = this.f12215a;
            }
            rect.top = this.f12215a;
        }
    }
}
