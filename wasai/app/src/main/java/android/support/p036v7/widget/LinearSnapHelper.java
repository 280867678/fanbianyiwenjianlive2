package android.support.p036v7.widget;

import android.graphics.PointF;
import android.support.p036v7.widget.RecyclerView;
import android.view.View;
import com.zhihu.matisse.filter.Filter;

/* renamed from: android.support.v7.widget.au */
/* loaded from: classes.dex */
public class LinearSnapHelper extends SnapHelper {

    /* renamed from: b */
    private OrientationHelper f3964b;

    /* renamed from: c */
    private OrientationHelper f3965c;

    @Override // android.support.p036v7.widget.SnapHelper
    /* renamed from: a */
    public int[] mo22054a(RecyclerView.AbstractC0658i iVar, View view) {
        int[] iArr = new int[2];
        if (iVar.canScrollHorizontally()) {
            iArr[0] = m22207a(iVar, view, m22204e(iVar));
        } else {
            iArr[0] = 0;
        }
        if (iVar.canScrollVertically()) {
            iArr[1] = m22207a(iVar, view, m22205d(iVar));
        } else {
            iArr[1] = 0;
        }
        return iArr;
    }

    @Override // android.support.p036v7.widget.SnapHelper
    /* renamed from: a */
    public int mo22055a(RecyclerView.AbstractC0658i iVar, int i, int i2) {
        int itemCount;
        View a;
        int position;
        int i3;
        PointF computeScrollVectorForPosition;
        int i4;
        if (!(iVar instanceof RecyclerView.AbstractC0675t.AbstractC0677b) || (itemCount = iVar.getItemCount()) == 0 || (a = mo22056a(iVar)) == null || (position = iVar.getPosition(a)) == -1 || (computeScrollVectorForPosition = ((RecyclerView.AbstractC0675t.AbstractC0677b) iVar).computeScrollVectorForPosition(itemCount - 1)) == null) {
            return -1;
        }
        if (iVar.canScrollHorizontally()) {
            i4 = m22208a(iVar, m22204e(iVar), i, 0);
            if (computeScrollVectorForPosition.x < 0.0f) {
                i4 = -i4;
            }
        } else {
            i4 = 0;
        }
        if (iVar.canScrollVertically()) {
            i4 = m22208a(iVar, m22205d(iVar), 0, i2);
            if (computeScrollVectorForPosition.y < 0.0f) {
                i4 = -i4;
            }
        } else {
            i4 = 0;
        }
        if (iVar.canScrollVertically()) {
        }
        if (i4 == 0) {
            return -1;
        }
        int i5 = position + i4;
        if (i5 < 0) {
            i5 = 0;
        }
        return i5 >= itemCount ? i3 : i5;
    }

    @Override // android.support.p036v7.widget.SnapHelper
    /* renamed from: a */
    public View mo22056a(RecyclerView.AbstractC0658i iVar) {
        if (iVar.canScrollVertically()) {
            return m22209a(iVar, m22205d(iVar));
        }
        if (iVar.canScrollHorizontally()) {
            return m22209a(iVar, m22204e(iVar));
        }
        return null;
    }

    /* renamed from: a */
    private int m22207a(RecyclerView.AbstractC0658i iVar, View view, OrientationHelper azVar) {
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
    private int m22208a(RecyclerView.AbstractC0658i iVar, OrientationHelper azVar, int i, int i2) {
        int[] b = m22051b(i, i2);
        float b2 = m22206b(iVar, azVar);
        if (b2 <= 0.0f) {
            return 0;
        }
        return Math.round((Math.abs(b[0]) > Math.abs(b[1]) ? b[0] : b[1]) / b2);
    }

    /* renamed from: a */
    private View m22209a(RecyclerView.AbstractC0658i iVar, OrientationHelper azVar) {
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
    private float m22206b(RecyclerView.AbstractC0658i iVar, OrientationHelper azVar) {
        int childCount = iVar.getChildCount();
        if (childCount == 0) {
            return 1.0f;
        }
        View view = null;
        View view2 = null;
        int i = Filter.MAX;
        int i2 = Integer.MIN_VALUE;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = iVar.getChildAt(i3);
            int position = iVar.getPosition(childAt);
            if (position != -1) {
                if (position < i) {
                    view = childAt;
                    i = position;
                }
                if (position > i2) {
                    view2 = childAt;
                    i2 = position;
                }
            }
        }
        if (view == null || view2 == null) {
            return 1.0f;
        }
        int max = Math.max(azVar.mo22147b(view), azVar.mo22147b(view2)) - Math.min(azVar.mo22148a(view), azVar.mo22148a(view2));
        if (max == 0) {
            return 1.0f;
        }
        return (max * 1.0f) / ((i2 - i) + 1);
    }

    /* renamed from: d */
    private OrientationHelper m22205d(RecyclerView.AbstractC0658i iVar) {
        OrientationHelper azVar = this.f3964b;
        if (azVar == null || azVar.f4017a != iVar) {
            this.f3964b = OrientationHelper.m22150b(iVar);
        }
        return this.f3964b;
    }

    /* renamed from: e */
    private OrientationHelper m22204e(RecyclerView.AbstractC0658i iVar) {
        OrientationHelper azVar = this.f3965c;
        if (azVar == null || azVar.f4017a != iVar) {
            this.f3965c = OrientationHelper.m22153a(iVar);
        }
        return this.f3965c;
    }
}
