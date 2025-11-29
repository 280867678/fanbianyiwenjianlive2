package tencent.p095cc;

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

/* renamed from: tencent.cc.b */
/* loaded from: classes.dex */
public final class CommonVideoGridSpacingItemDecoration extends RecyclerView.AbstractC0168n {

    /* renamed from: a */
    public final int f6792a;

    /* renamed from: b */
    public final boolean f6793b;

    /* renamed from: c */
    public final int f6794c;

    /* renamed from: d */
    public final int f6795d;

    /* compiled from: CommonVideoGridSpacingItemDecoration.kt */
    /* renamed from: tencent.cc.b$a */
    /* loaded from: classes.dex */
    public static final class C1343a {

        /* renamed from: a */
        public final int f6796a;

        /* renamed from: b */
        public final int f6797b;

        /* renamed from: c */
        public final int f6798c;

        public C1343a(int i, int i2, int i3) {
            this.f6796a = i;
            this.f6797b = i2;
            this.f6798c = i3;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C1343a)) {
                return false;
            }
            C1343a aVar = (C1343a) obj;
            return this.f6796a == aVar.f6796a && this.f6797b == aVar.f6797b && this.f6798c == aVar.f6798c;
        }

        public int hashCode() {
            return Integer.hashCode(this.f6798c) + outline.m3637b(this.f6797b, Integer.hashCode(this.f6796a) * 31, 31);
        }

        public String toString() {
            StringBuilder T = outline.m3646T("GridItemData(spanCount=");
            T.append(this.f6796a);
            T.append(", spanIndex=");
            T.append(this.f6797b);
            T.append(", spanSize=");
            return outline.m3658H(T, this.f6798c, ')');
        }
    }

    public CommonVideoGridSpacingItemDecoration(int i, boolean z, int i2, int i3) {
        this.f6792a = i;
        this.f6793b = z;
        this.f6794c = i2;
        this.f6795d = i3;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0168n
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.C0149a0 a0Var) {
        C1343a aVar;
        C5964j.m2153e(rect, "outRect");
        C5964j.m2153e(view, "view");
        C5964j.m2153e(recyclerView, "parent");
        C5964j.m2153e(a0Var, "state");
        RecyclerView.AbstractC0169o layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            Objects.requireNonNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager.LayoutParams");
            GridLayoutManager.C0141b bVar = (GridLayoutManager.C0141b) layoutParams;
            aVar = new C1343a(((GridLayoutManager) layoutManager).f975b, bVar.f982e, bVar.f983f);
        } else if (layoutManager instanceof StaggeredGridLayoutManager) {
            StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager;
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            Objects.requireNonNull(layoutParams2, "null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams");
            StaggeredGridLayoutManager.C0191c cVar = (StaggeredGridLayoutManager.C0191c) layoutParams2;
            aVar = new C1343a(staggeredGridLayoutManager.f1067a, cVar.m12173d(), cVar.f1098f ? staggeredGridLayoutManager.f1067a : 1);
        } else {
            throw new UnsupportedOperationException("Bad layout params");
        }
        int i = aVar.f6796a;
        int i2 = aVar.f6797b;
        int i3 = aVar.f6798c;
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        StringBuilder sb = new StringBuilder();
        sb.append(childAdapterPosition);
        sb.append(' ');
        sb.append(i);
        sb.append(' ');
        sb.append(i2);
        sb.append(' ');
        sb.append(i3);
        Log.d("CommonVideoGridSpacingItemDecoration", sb.toString());
        if (this.f6793b && childAdapterPosition < i) {
            if (childAdapterPosition == 0) {
                rect.top = this.f6794c;
            } else if (i2 != 0) {
                rect.top = this.f6794c;
            }
        }
        float f = this.f6792a;
        float f2 = i;
        rect.left = (int) (((i - i2) / f2) * f);
        rect.right = (int) (((i2 + i3) / f2) * f);
        rect.bottom = this.f6795d;
    }
}
