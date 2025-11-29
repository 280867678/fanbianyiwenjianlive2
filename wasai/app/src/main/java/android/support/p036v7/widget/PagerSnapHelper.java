package android.support.p036v7.widget;

import android.graphics.PointF;
import android.support.p036v7.widget.RecyclerView;
import android.util.DisplayMetrics;
import android.view.View;
import com.zhihu.matisse.filter.Filter;

/* renamed from: android.support.v7.widget.ba */
/* loaded from: classes.dex */
public class PagerSnapHelper extends SnapHelper {

    /* renamed from: b */
    private OrientationHelper f4021b;

    /* renamed from: c */
    private OrientationHelper f4022c;

    @Override // android.support.p036v7.widget.SnapHelper
    /* renamed from: a */
    public int[] mo22054a(RecyclerView.AbstractC0658i iVar, View view) {
        int[] iArr = new int[2];
        if (iVar.canScrollHorizontally()) {
            iArr[0] = m22134a(iVar, view, m22131e(iVar));
        } else {
            iArr[0] = 0;
        }
        if (iVar.canScrollVertically()) {
            iArr[1] = m22134a(iVar, view, m22132d(iVar));
        } else {
            iArr[1] = 0;
        }
        return iArr;
    }

    @Override // android.support.p036v7.widget.SnapHelper
    /* renamed from: a */
    public View mo22056a(RecyclerView.AbstractC0658i iVar) {
        if (iVar.canScrollVertically()) {
            return m22135a(iVar, m22132d(iVar));
        }
        if (iVar.canScrollHorizontally()) {
            return m22135a(iVar, m22131e(iVar));
        }
        return null;
    }

    @Override // android.support.p036v7.widget.SnapHelper
    /* renamed from: a */
    public int mo22055a(RecyclerView.AbstractC0658i iVar, int i, int i2) {
        int position;
        PointF computeScrollVectorForPosition;
        int itemCount = iVar.getItemCount();
        if (itemCount == 0) {
            return -1;
        }
        View view = null;
        if (iVar.canScrollVertically()) {
            view = m22133b(iVar, m22132d(iVar));
        } else if (iVar.canScrollHorizontally()) {
            view = m22133b(iVar, m22131e(iVar));
        }
        if (view == null || (position = iVar.getPosition(view)) == -1) {
            return -1;
        }
        boolean z = false;
        boolean z2 = iVar.canScrollHorizontally() ? i > 0 : i2 > 0;
        if ((iVar instanceof RecyclerView.AbstractC0675t.AbstractC0677b) && (computeScrollVectorForPosition = ((RecyclerView.AbstractC0675t.AbstractC0677b) iVar).computeScrollVectorForPosition(itemCount - 1)) != null && (computeScrollVectorForPosition.x < 0.0f || computeScrollVectorForPosition.y < 0.0f)) {
            z = true;
        }
        return z ? z2 ? position - 1 : position : z2 ? position + 1 : position;
    }

    @Override // android.support.p036v7.widget.SnapHelper
    /* renamed from: b */
    protected LinearSmoothScroller mo22050b(RecyclerView.AbstractC0658i iVar) {
        if (!(iVar instanceof RecyclerView.AbstractC0675t.AbstractC0677b)) {
            return null;
        }
        return new LinearSmoothScroller(this.f4086a.getContext()) { // from class: android.support.v7.widget.ba.1
            @Override // android.support.p036v7.widget.LinearSmoothScroller, android.support.p036v7.widget.RecyclerView.AbstractC0675t
            /* renamed from: a */
            protected void mo3538a(View view, RecyclerView.C0678u uVar, RecyclerView.AbstractC0675t.C0676a aVar) {
                PagerSnapHelper baVar = PagerSnapHelper.this;
                int[] a = baVar.mo22054a(baVar.f4086a.getLayoutManager(), view);
                int i = a[0];
                int i2 = a[1];
                int a2 = m22219a(Math.max(Math.abs(i), Math.abs(i2)));
                if (a2 > 0) {
                    aVar.m22661a(i, i2, a2, this.f3959b);
                }
            }

            @Override // android.support.p036v7.widget.LinearSmoothScroller
            /* renamed from: a */
            protected float mo3539a(DisplayMetrics displayMetrics) {
                return 100.0f / displayMetrics.densityDpi;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.support.p036v7.widget.LinearSmoothScroller
            /* renamed from: b */
            public int mo22130b(int i) {
                return Math.min(100, super.mo22130b(i));
            }
        };
    }

    /* renamed from: a */
    private int m22134a(RecyclerView.AbstractC0658i iVar, View view, OrientationHelper azVar) {
        int i;
        int a = azVar.mo22148a(view) + (azVar.mo22141e(view) / 2);
        if (iVar.getClipToPadding()) {
            i = azVar.mo22146c() + (azVar.mo22140f() / 2);
        } else {
            i = azVar.mo22142e() / 2;
        }
        return a - i;
    }

    /* renamed from: a */
    private View m22135a(RecyclerView.AbstractC0658i iVar, OrientationHelper azVar) {
        int i;
        int childCount = iVar.getChildCount();
        View view = null;
        if (childCount == 0) {
            return null;
        }
        if (iVar.getClipToPadding()) {
            i = azVar.mo22146c() + (azVar.mo22140f() / 2);
        } else {
            i = azVar.mo22142e() / 2;
        }
        int i2 = Filter.MAX;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = iVar.getChildAt(i3);
            int abs = Math.abs((azVar.mo22148a(childAt) + (azVar.mo22141e(childAt) / 2)) - i);
            if (abs < i2) {
                view = childAt;
                i2 = abs;
            }
        }
        return view;
    }

    /* renamed from: b */
    private View m22133b(RecyclerView.AbstractC0658i iVar, OrientationHelper azVar) {
        int childCount = iVar.getChildCount();
        View view = null;
        if (childCount == 0) {
            return null;
        }
        int i = Filter.MAX;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = iVar.getChildAt(i2);
            int a = azVar.mo22148a(childAt);
            if (a < i) {
                view = childAt;
                i = a;
            }
        }
        return view;
    }

    /* renamed from: d */
    private OrientationHelper m22132d(RecyclerView.AbstractC0658i iVar) {
        OrientationHelper azVar = this.f4021b;
        if (azVar == null || azVar.f4017a != iVar) {
            this.f4021b = OrientationHelper.m22150b(iVar);
        }
        return this.f4021b;
    }

    /* renamed from: e */
    private OrientationHelper m22131e(RecyclerView.AbstractC0658i iVar) {
        OrientationHelper azVar = this.f4022c;
        if (azVar == null || azVar.f4017a != iVar) {
            this.f4022c = OrientationHelper.m22153a(iVar);
        }
        return this.f4022c;
    }
}
