package com.kwad.components.core.page.recycle;

import android.view.View;
import androidx.recyclerview.widget.OrientationHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.kwad.sdk.utils.aj;

/* loaded from: classes6.dex */
public final class f {

    /* renamed from: a  reason: collision with root package name */
    final RecyclerView f2726a;

    /* renamed from: b  reason: collision with root package name */
    final RecyclerView.LayoutManager f2727b;

    private f(RecyclerView recyclerView) {
        this.f2726a = recyclerView;
        this.f2727b = recyclerView.getLayoutManager();
    }

    private View a(int i, int i2, boolean z, boolean z2) {
        OrientationHelper createVerticalHelper = this.f2727b.canScrollVertically() ? OrientationHelper.createVerticalHelper(this.f2727b) : OrientationHelper.createHorizontalHelper(this.f2727b);
        int startAfterPadding = createVerticalHelper.getStartAfterPadding();
        int endAfterPadding = createVerticalHelper.getEndAfterPadding();
        int i3 = i2 > i ? 1 : -1;
        while (i != i2) {
            View childAt = this.f2727b.getChildAt(i);
            int decoratedStart = createVerticalHelper.getDecoratedStart(childAt);
            int decoratedEnd = createVerticalHelper.getDecoratedEnd(childAt);
            if (decoratedStart < endAfterPadding && decoratedEnd > startAfterPadding) {
                return childAt;
            }
            i += i3;
        }
        return null;
    }

    public static f a(RecyclerView recyclerView) {
        aj.a(recyclerView);
        return new f(recyclerView);
    }

    public final int a() {
        View a2 = a(0, this.f2727b.getChildCount(), false, true);
        if (a2 == null) {
            return -1;
        }
        return this.f2726a.getChildAdapterPosition(a2);
    }

    public final int b() {
        View a2 = a(this.f2727b.getChildCount() - 1, -1, false, true);
        if (a2 == null) {
            return -1;
        }
        return this.f2726a.getChildAdapterPosition(a2);
    }
}
