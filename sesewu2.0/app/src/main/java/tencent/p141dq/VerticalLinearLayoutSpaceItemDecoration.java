package tencent.p141dq;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import tencent.p703vs.C5964j;

/* renamed from: tencent.dq.d */
/* loaded from: classes.dex */
public final class VerticalLinearLayoutSpaceItemDecoration extends RecyclerView.AbstractC0168n {

    /* renamed from: a */
    public final int f8072a;

    /* renamed from: b */
    public final int f8073b;

    /* renamed from: c */
    public final int f8074c;

    public VerticalLinearLayoutSpaceItemDecoration(int i, int i2, int i3) {
        this.f8072a = i;
        this.f8073b = i2;
        this.f8074c = i3;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0168n
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.C0149a0 a0Var) {
        C5964j.m2153e(rect, "outRect");
        C5964j.m2153e(view, "view");
        C5964j.m2153e(recyclerView, "parent");
        C5964j.m2153e(a0Var, "state");
        if (recyclerView.getChildAdapterPosition(view) == 0) {
            rect.top = this.f8073b;
        }
        rect.bottom = this.f8072a;
        int i = this.f8074c;
        rect.left = i;
        rect.right = i;
    }

    public VerticalLinearLayoutSpaceItemDecoration(int i, int i2, int i3, int i4) {
        i2 = (i4 & 2) != 0 ? 0 : i2;
        i3 = (i4 & 4) != 0 ? 0 : i3;
        this.f8072a = i;
        this.f8073b = i2;
        this.f8074c = i3;
    }
}
