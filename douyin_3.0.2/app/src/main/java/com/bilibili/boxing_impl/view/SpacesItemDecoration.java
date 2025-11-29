package com.bilibili.boxing_impl.view;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

/* renamed from: com.bilibili.boxing_impl.view.a */
/* loaded from: classes.dex */
public class SpacesItemDecoration extends RecyclerView.AbstractC0810f {

    /* renamed from: a */
    private int f10697a;

    /* renamed from: b */
    private int f10698b;

    /* renamed from: c */
    private int f10699c;

    /* renamed from: d */
    private int f10700d;

    /* renamed from: e */
    private int f10701e;

    public SpacesItemDecoration(int i) {
        this(i, 1);
    }

    public SpacesItemDecoration(int i, int i2) {
        this.f10701e = -1;
        this.f10697a = i;
        this.f10698b = i2;
        this.f10699c = i / i2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0810f
    /* renamed from: a */
    public void mo6142a(Rect rect, View view, final RecyclerView recyclerView, RecyclerView.C0829r rVar) {
        int i;
        int i2;
        int i3;
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
        int i4 = rVar.m32613i();
        int h = layoutParams.m32849h();
        int i5 = 0;
        if (layoutParams instanceof GridLayoutManager.LayoutParams) {
            GridLayoutManager.LayoutParams layoutParams2 = (GridLayoutManager.LayoutParams) layoutParams;
            int b = layoutParams2.m33099b();
            int a = layoutParams2.m33100a();
            if ((h == 0 || this.f10701e != i4) && (i3 = this.f10698b) > 1) {
                for (int i6 = i4 - i3; i6 < i4; i6++) {
                    i5 = ((GridLayoutManager) recyclerView.getLayoutManager()).m33106b().mo33097a(i6, this.f10698b) == 0 ? 1 : i5 + 1;
                }
                this.f10700d = i5;
                if (this.f10701e != i4) {
                    this.f10701e = i4;
                    if (h != 0) {
                        recyclerView.post(new Runnable() { // from class: com.bilibili.boxing_impl.view.a.1
                            @Override // java.lang.Runnable
                            public void run() {
                                recyclerView.m33017A();
                            }
                        });
                    }
                }
            }
            i5 = a;
            i = b;
        } else if (layoutParams instanceof StaggeredGridLayoutManager.LayoutParams) {
            StaggeredGridLayoutManager.LayoutParams layoutParams3 = (StaggeredGridLayoutManager.LayoutParams) layoutParams;
            i = layoutParams3.m32476a() ? this.f10698b : 1;
            i5 = layoutParams3.m32474b();
        } else {
            i = 1;
        }
        if (i >= 1 && i5 >= 0 && i <= (i2 = this.f10698b)) {
            int i7 = this.f10697a;
            int i8 = this.f10699c;
            rect.left = i7 - (i8 * i5);
            rect.right = i8 + (((i5 + i) - 1) * i8);
            if (i2 == 1 && h == i4 - 1) {
                rect.bottom = i7;
            } else if (h >= i4 - this.f10700d && h < i4) {
                rect.bottom = this.f10697a;
            }
            rect.top = this.f10697a;
        }
    }
}
