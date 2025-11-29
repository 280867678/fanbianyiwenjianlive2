package com.niming.weipa.widget;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.niming.baseadapter.BaseAdapter;

/* renamed from: com.niming.weipa.widget.f */
/* loaded from: classes2.dex */
public class SpaceViewItemLine extends RecyclerView.AbstractC0937e {

    /* renamed from: a */
    private int f33097a;

    /* renamed from: b */
    private boolean f33098b = true;

    /* renamed from: c */
    private boolean f33099c = true;

    /* renamed from: d */
    private boolean f33100d = false;

    public SpaceViewItemLine(int i) {
        this.f33097a = i;
    }

    /* renamed from: a */
    public void m6066a(boolean z) {
        this.f33098b = z;
    }

    /* renamed from: b */
    public void m6065b(boolean z) {
        this.f33099c = z;
    }

    /* renamed from: c */
    public void m6064c(boolean z) {
        this.f33100d = z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0937e
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.C0956q qVar) {
        boolean z;
        int i;
        int i2;
        int i3;
        int i4;
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        int i5 = 0;
        if (recyclerView.getAdapter() instanceof BaseAdapter) {
            boolean hasHeaderView = ((BaseAdapter) recyclerView.getAdapter()).hasHeaderView();
            z = ((BaseAdapter) recyclerView.getAdapter()).hasFooterView();
            i = hasHeaderView;
        } else {
            i = 0;
            z = false;
        }
        RecyclerView.AbstractC0938f layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof StaggeredGridLayoutManager) {
            StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager;
            i3 = staggeredGridLayoutManager.m36558m();
            i4 = staggeredGridLayoutManager.m36577d();
            i2 = ((StaggeredGridLayoutManager.LayoutParams) view.getLayoutParams()).m36548b();
        } else if (layoutManager instanceof GridLayoutManager) {
            GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
            i3 = gridLayoutManager.getOrientation();
            i4 = gridLayoutManager.m36804b();
            i2 = ((GridLayoutManager.LayoutParams) view.getLayoutParams()).m36794a();
        } else if (layoutManager instanceof LinearLayoutManager) {
            i3 = ((LinearLayoutManager) layoutManager).getOrientation();
            i2 = 0;
            i4 = 1;
        } else {
            i2 = 0;
            i4 = 0;
            i3 = 0;
        }
        if (childAdapterPosition >= i) {
            int itemCount = recyclerView.getAdapter().getItemCount();
            int i6 = z ? 1 : 0;
            int i7 = z ? 1 : 0;
            if (childAdapterPosition < itemCount - i6) {
                int i8 = -1;
                if (i3 == 1) {
                    int width = recyclerView.getWidth();
                    int i9 = this.f33097a;
                    if (this.f33098b) {
                        i8 = 1;
                    }
                    float f = width - (i9 * (i8 + i4));
                    float f2 = i4;
                    float f3 = f / f2;
                    float width2 = recyclerView.getWidth() / f2;
                    if (this.f33098b) {
                        i5 = this.f33097a;
                    }
                    float f4 = i2;
                    rect.left = (int) ((i5 + ((this.f33097a + f3) * f4)) - (f4 * width2));
                    rect.right = (int) ((width2 - rect.left) - f3);
                    if (childAdapterPosition - i < i4 && this.f33099c) {
                        rect.top = this.f33097a;
                    }
                    rect.bottom = this.f33097a;
                    return;
                }
                int height = recyclerView.getHeight();
                int i10 = this.f33097a;
                if (this.f33098b) {
                    i8 = 1;
                }
                float f5 = height - (i10 * (i8 + i4));
                float f6 = i4;
                float f7 = f5 / f6;
                float height2 = recyclerView.getHeight() / f6;
                if (this.f33098b) {
                    i5 = this.f33097a;
                }
                float f8 = i2;
                rect.bottom = (int) ((i5 + ((this.f33097a + f7) * f8)) - (f8 * height2));
                rect.top = (int) ((height2 - rect.bottom) - f7);
                int i11 = i == 1 ? 1 : 0;
                int i12 = i == 1 ? 1 : 0;
                if (childAdapterPosition - i11 < i4 && this.f33099c) {
                    rect.left = this.f33097a;
                }
                rect.right = this.f33097a;
                return;
            }
        }
        if (!this.f33100d) {
            return;
        }
        if (i3 == 1) {
            int i13 = this.f33098b ? this.f33097a : 0;
            rect.left = i13;
            rect.right = i13;
            if (this.f33099c) {
                i5 = this.f33097a;
            }
            rect.top = i5;
            return;
        }
        int i14 = this.f33098b ? this.f33097a : 0;
        rect.bottom = i14;
        rect.top = i14;
        if (this.f33099c) {
            i5 = this.f33097a;
        }
        rect.left = i5;
    }
}
