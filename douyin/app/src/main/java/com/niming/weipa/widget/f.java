package com.niming.weipa.widget;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.niming.baseadapter.a;

/* compiled from: SpaceViewItemLine.java */
/* loaded from: classes2.dex */
public class f extends RecyclerView.l {

    /* renamed from: a  reason: collision with root package name */
    private int f9387a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f9388b = true;

    /* renamed from: c  reason: collision with root package name */
    private boolean f9389c = true;

    /* renamed from: d  reason: collision with root package name */
    private boolean f9390d = false;

    public f(int i) {
        this.f9387a = i;
    }

    public void b(boolean z) {
        this.f9388b = z;
    }

    public void c(boolean z) {
        this.f9390d = z;
    }

    public void d(boolean z) {
        this.f9389c = z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.x xVar) {
        boolean z;
        int i;
        int i2;
        int i3;
        int i4;
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        int i5 = 0;
        if (recyclerView.getAdapter() instanceof a) {
            boolean hasHeaderView = ((a) recyclerView.getAdapter()).hasHeaderView();
            z = ((a) recyclerView.getAdapter()).hasFooterView();
            i = hasHeaderView;
        } else {
            i = 0;
            z = false;
        }
        RecyclerView.m layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof StaggeredGridLayoutManager) {
            StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager;
            i3 = staggeredGridLayoutManager.getOrientation();
            i4 = staggeredGridLayoutManager.m();
            i2 = ((StaggeredGridLayoutManager.LayoutParams) view.getLayoutParams()).j();
        } else if (layoutManager instanceof GridLayoutManager) {
            GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
            i3 = gridLayoutManager.getOrientation();
            i4 = gridLayoutManager.f();
            i2 = ((GridLayoutManager.LayoutParams) view.getLayoutParams()).j();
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
                    int i9 = this.f9387a;
                    if (this.f9388b) {
                        i8 = 1;
                    }
                    float f = width - (i9 * (i8 + i4));
                    float f2 = i4;
                    float f3 = f / f2;
                    float width2 = recyclerView.getWidth() / f2;
                    if (this.f9388b) {
                        i5 = this.f9387a;
                    }
                    int i10 = this.f9387a;
                    float f4 = i2;
                    rect.left = (int) ((i5 + ((i10 + f3) * f4)) - (f4 * width2));
                    rect.right = (int) ((width2 - rect.left) - f3);
                    if (childAdapterPosition - i < i4 && this.f9389c) {
                        rect.top = i10;
                    }
                    rect.bottom = this.f9387a;
                    return;
                }
                int height = recyclerView.getHeight();
                int i11 = this.f9387a;
                if (this.f9388b) {
                    i8 = 1;
                }
                float f5 = height - (i11 * (i8 + i4));
                float f6 = i4;
                float f7 = f5 / f6;
                float height2 = recyclerView.getHeight() / f6;
                if (this.f9388b) {
                    i5 = this.f9387a;
                }
                int i12 = this.f9387a;
                float f8 = i2;
                rect.bottom = (int) ((i5 + ((i12 + f7) * f8)) - (f8 * height2));
                rect.top = (int) ((height2 - rect.bottom) - f7);
                int i13 = i == 1 ? 1 : 0;
                int i14 = i == 1 ? 1 : 0;
                if (childAdapterPosition - i13 < i4 && this.f9389c) {
                    rect.left = i12;
                }
                rect.right = this.f9387a;
                return;
            }
        }
        if (!this.f9390d) {
            return;
        }
        if (i3 == 1) {
            int i15 = this.f9388b ? this.f9387a : 0;
            rect.left = i15;
            rect.right = i15;
            if (this.f9389c) {
                i5 = this.f9387a;
            }
            rect.top = i5;
            return;
        }
        int i16 = this.f9388b ? this.f9387a : 0;
        rect.bottom = i16;
        rect.top = i16;
        if (this.f9389c) {
            i5 = this.f9387a;
        }
        rect.left = i5;
    }
}
