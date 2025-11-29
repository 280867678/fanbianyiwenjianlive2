package tencent.p141dq;

import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import java.util.Objects;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* renamed from: tencent.dq.e */
/* loaded from: classes.dex */
public final class VideoRecommendListItemDecoration extends RecyclerView.AbstractC0168n {

    /* renamed from: a */
    public final int f8075a;

    /* renamed from: b */
    public final int f8076b;

    /* renamed from: c */
    public final int f8077c;

    /* renamed from: d */
    public final int f8078d;

    /* compiled from: VideoRecommendListItemDecoration.kt */
    /* renamed from: tencent.dq.e$a */
    /* loaded from: classes.dex */
    public static final class C1667a {

        /* renamed from: a */
        public final int f8079a;

        /* renamed from: b */
        public final int f8080b;

        /* renamed from: c */
        public final int f8081c;

        public C1667a(int i, int i2, int i3) {
            this.f8079a = i;
            this.f8080b = i2;
            this.f8081c = i3;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C1667a)) {
                return false;
            }
            C1667a aVar = (C1667a) obj;
            return this.f8079a == aVar.f8079a && this.f8080b == aVar.f8080b && this.f8081c == aVar.f8081c;
        }

        public int hashCode() {
            return Integer.hashCode(this.f8081c) + outline.m3637b(this.f8080b, Integer.hashCode(this.f8079a) * 31, 31);
        }

        public String toString() {
            StringBuilder T = outline.m3646T("GridItemData(spanCount=");
            T.append(this.f8079a);
            T.append(", spanIndex=");
            T.append(this.f8080b);
            T.append(", spanSize=");
            return outline.m3658H(T, this.f8081c, ')');
        }
    }

    public VideoRecommendListItemDecoration(int i, int i2, int i3, int i4) {
        this.f8075a = i;
        this.f8076b = i2;
        this.f8077c = i3;
        this.f8078d = i4;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0168n
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.C0149a0 a0Var) {
        C1667a aVar;
        C5964j.m2153e(rect, "outRect");
        C5964j.m2153e(view, "view");
        C5964j.m2153e(recyclerView, "parent");
        C5964j.m2153e(a0Var, "state");
        RecyclerView.AbstractC0169o layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            Objects.requireNonNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager.LayoutParams");
            GridLayoutManager.C0141b bVar = (GridLayoutManager.C0141b) layoutParams;
            aVar = new C1667a(((GridLayoutManager) layoutManager).f975b, bVar.f982e, bVar.f983f);
        } else if (layoutManager instanceof StaggeredGridLayoutManager) {
            StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager;
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            Objects.requireNonNull(layoutParams2, "null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams");
            StaggeredGridLayoutManager.C0191c cVar = (StaggeredGridLayoutManager.C0191c) layoutParams2;
            aVar = new C1667a(staggeredGridLayoutManager.f1067a, cVar.m12173d(), cVar.f1098f ? staggeredGridLayoutManager.f1067a : 1);
        } else {
            throw new UnsupportedOperationException("Bad layout params");
        }
        int i = aVar.f8079a;
        int i2 = aVar.f8080b;
        int i3 = aVar.f8081c;
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        StringBuilder sb = new StringBuilder();
        sb.append(childAdapterPosition);
        sb.append(' ');
        sb.append(i);
        sb.append(' ');
        sb.append(i2);
        sb.append(' ');
        sb.append(i3);
        Log.d("GridSpacingItemDecoration", sb.toString());
        if (i3 == i) {
            rect.top = this.f8075a;
            int i4 = this.f8076b / 2;
            rect.left = i4;
            rect.right = i4;
            return;
        }
        rect.top = this.f8077c;
        if (i2 == 1) {
            int i5 = this.f8078d;
            rect.left = i5;
            rect.right = i5 / 2;
            return;
        }
        int i6 = this.f8078d;
        rect.right = i6;
        rect.left = i6 / 2;
    }
}
