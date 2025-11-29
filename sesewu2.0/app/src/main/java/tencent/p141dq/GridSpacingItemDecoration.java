package tencent.p141dq;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import java.util.Objects;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* renamed from: tencent.dq.c */
/* loaded from: classes.dex */
public final class GridSpacingItemDecoration extends RecyclerView.AbstractC0168n {

    /* renamed from: a */
    public final int f8065a;

    /* renamed from: b */
    public final boolean f8066b;

    /* renamed from: c */
    public final int f8067c;

    /* renamed from: d */
    public final int f8068d;

    /* compiled from: GridSpacingItemDecoration.kt */
    /* renamed from: tencent.dq.c$a */
    /* loaded from: classes.dex */
    public static final class C1666a {

        /* renamed from: a */
        public final int f8069a;

        /* renamed from: b */
        public final int f8070b;

        /* renamed from: c */
        public final int f8071c;

        public C1666a(int i, int i2, int i3) {
            this.f8069a = i;
            this.f8070b = i2;
            this.f8071c = i3;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C1666a)) {
                return false;
            }
            C1666a aVar = (C1666a) obj;
            return this.f8069a == aVar.f8069a && this.f8070b == aVar.f8070b && this.f8071c == aVar.f8071c;
        }

        public int hashCode() {
            return Integer.hashCode(this.f8071c) + outline.m3637b(this.f8070b, Integer.hashCode(this.f8069a) * 31, 31);
        }

        public String toString() {
            StringBuilder T = outline.m3646T("GridItemData(spanCount=");
            T.append(this.f8069a);
            T.append(", spanIndex=");
            T.append(this.f8070b);
            T.append(", spanSize=");
            return outline.m3658H(T, this.f8071c, ')');
        }
    }

    public GridSpacingItemDecoration(int i, boolean z, int i2, int i3) {
        this.f8065a = i;
        this.f8066b = z;
        this.f8067c = i2;
        this.f8068d = i3;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0168n
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.C0149a0 a0Var) {
        C1666a aVar;
        C5964j.m2153e(rect, "outRect");
        C5964j.m2153e(view, "view");
        C5964j.m2153e(recyclerView, "parent");
        C5964j.m2153e(a0Var, "state");
        RecyclerView.AbstractC0169o layoutManager = recyclerView.getLayoutManager();
        boolean z = true;
        if (layoutManager instanceof GridLayoutManager) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            Objects.requireNonNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager.LayoutParams");
            GridLayoutManager.C0141b bVar = (GridLayoutManager.C0141b) layoutParams;
            aVar = new C1666a(((GridLayoutManager) layoutManager).f975b, bVar.f982e, bVar.f983f);
        } else if (layoutManager instanceof StaggeredGridLayoutManager) {
            StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager;
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            Objects.requireNonNull(layoutParams2, "null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams");
            StaggeredGridLayoutManager.C0191c cVar = (StaggeredGridLayoutManager.C0191c) layoutParams2;
            aVar = new C1666a(staggeredGridLayoutManager.f1067a, cVar.m12173d(), cVar.f1098f ? staggeredGridLayoutManager.f1067a : 1);
        } else {
            throw new UnsupportedOperationException("Bad layout params");
        }
        int i = aVar.f8069a;
        int i2 = aVar.f8070b;
        int i3 = aVar.f8071c;
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        if (this.f8066b) {
            z = false;
            if (childAdapterPosition < 0 || childAdapterPosition >= i) {
            }
            if (z) {
                rect.top = this.f8067c;
            }
        }
        float f = this.f8065a;
        float f2 = i;
        rect.left = (int) (((i - i2) / f2) * f);
        rect.right = (int) (((i2 + i3) / f2) * f);
        rect.bottom = this.f8068d;
    }

    public GridSpacingItemDecoration(int i, boolean z, int i2, int i3, int i4) {
        z = (i4 & 2) != 0 ? true : z;
        i2 = (i4 & 4) != 0 ? i : i2;
        i3 = (i4 & 8) != 0 ? i : i3;
        this.f8065a = i;
        this.f8066b = z;
        this.f8067c = i2;
        this.f8068d = i3;
    }
}
