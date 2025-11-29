package com.wasai.apk.view.banner;

import android.graphics.PointF;
import android.support.p036v7.widget.LinearSmoothScroller;
import android.support.p036v7.widget.OrientationHelper;
import android.support.p036v7.widget.RecyclerView;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;
import com.zhihu.matisse.filter.Filter;

/* renamed from: com.wasai.apk.view.banner.a */
/* loaded from: classes2.dex */
class BannerSnap extends RecyclerView.AbstractC0665l {

    /* renamed from: b */
    OrientationHelper f23372b;

    /* renamed from: c */
    OrientationHelper f23373c;

    /* renamed from: d */
    Scroller f23374d;

    /* renamed from: e */
    RecyclerView f23375e;

    /* renamed from: f */
    final RecyclerView.AbstractC0667n f23376f = new RecyclerView.AbstractC0667n() { // from class: com.wasai.apk.view.banner.a.1

        /* renamed from: a */
        boolean f23377a = false;

        @Override // android.support.p036v7.widget.RecyclerView.AbstractC0667n
        /* renamed from: a */
        public void mo3541a(RecyclerView recyclerView, int i) {
            super.mo3541a(recyclerView, i);
            if (i == 0 && this.f23377a) {
                this.f23377a = false;
                BannerSnap.this.m3555a();
            }
        }

        @Override // android.support.p036v7.widget.RecyclerView.AbstractC0667n
        /* renamed from: a */
        public void mo3540a(RecyclerView recyclerView, int i, int i2) {
            if (i != 0 || i2 != 0) {
                this.f23377a = true;
            }
        }
    };

    /* renamed from: a */
    protected void mo3548a(View view) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public BannerSnap(RecyclerView recyclerView) {
        this.f23375e = recyclerView;
        this.f23374d = new Scroller(this.f23375e.getContext(), new DecelerateInterpolator());
        this.f23375e.addOnScrollListener(this.f23376f);
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0665l
    /* renamed from: a */
    public boolean mo3554a(int i, int i2) {
        RecyclerView.AbstractC0658i layoutManager = this.f23375e.getLayoutManager();
        if (layoutManager == null || this.f23375e.getAdapter() == null) {
            return false;
        }
        int minFlingVelocity = this.f23375e.getMinFlingVelocity();
        return (Math.abs(i2) > minFlingVelocity || Math.abs(i) > minFlingVelocity) && m3552a(layoutManager, i, i2);
    }

    /* renamed from: a */
    void m3555a() {
        RecyclerView.AbstractC0658i layoutManager;
        View a;
        RecyclerView recyclerView = this.f23375e;
        if (recyclerView != null && (layoutManager = recyclerView.getLayoutManager()) != null && (a = m3553a(layoutManager)) != null) {
            int[] a2 = m3550a(layoutManager, a);
            if (a2[0] == 0 && a2[1] == 0) {
                mo3548a(a);
            } else {
                this.f23375e.smoothScrollBy(a2[0], a2[1]);
            }
        }
    }

    /* renamed from: a */
    private boolean m3552a(RecyclerView.AbstractC0658i iVar, int i, int i2) {
        LinearSmoothScroller b;
        int b2;
        if (!(iVar instanceof RecyclerView.AbstractC0675t.AbstractC0677b) || (b = m3546b(iVar)) == null || (b2 = m3545b(iVar, i, i2)) == -1) {
            return false;
        }
        b.m22671c(b2);
        iVar.startSmoothScroll(b);
        return true;
    }

    /* renamed from: b */
    private int m3545b(RecyclerView.AbstractC0658i iVar, int i, int i2) {
        int position;
        PointF computeScrollVectorForPosition;
        int itemCount = iVar.getItemCount();
        if (itemCount == 0) {
            return -1;
        }
        View view = null;
        if (iVar.canScrollVertically()) {
            view = m3551a(iVar, m3543c(iVar));
        } else if (iVar.canScrollHorizontally()) {
            view = m3551a(iVar, m3542d(iVar));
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

    /* renamed from: a */
    private View m3551a(RecyclerView.AbstractC0658i iVar, OrientationHelper azVar) {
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

    /* renamed from: a */
    private View m3553a(RecyclerView.AbstractC0658i iVar) {
        if (iVar.canScrollVertically()) {
            return m3544b(iVar, m3543c(iVar));
        }
        if (iVar.canScrollHorizontally()) {
            return m3544b(iVar, m3542d(iVar));
        }
        return null;
    }

    /* renamed from: b */
    private View m3544b(RecyclerView.AbstractC0658i iVar, OrientationHelper azVar) {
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
    private LinearSmoothScroller m3546b(RecyclerView.AbstractC0658i iVar) {
        if (!(iVar instanceof RecyclerView.AbstractC0675t.AbstractC0677b)) {
            return null;
        }
        return new LinearSmoothScroller(this.f23375e.getContext()) { // from class: com.wasai.apk.view.banner.a.2
            @Override // android.support.p036v7.widget.LinearSmoothScroller, android.support.p036v7.widget.RecyclerView.AbstractC0675t
            /* renamed from: a */
            protected void mo3538a(View view, RecyclerView.C0678u uVar, RecyclerView.AbstractC0675t.C0676a aVar) {
                BannerSnap aVar2 = BannerSnap.this;
                int[] a = aVar2.m3550a(aVar2.f23375e.getLayoutManager(), view);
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
        };
    }

    /* renamed from: a */
    private int m3549a(RecyclerView.AbstractC0658i iVar, View view, OrientationHelper azVar) {
        int i;
        int a = azVar.mo22148a(view) + (azVar.mo22141e(view) / 2);
        if (iVar.getClipToPadding()) {
            i = azVar.mo22146c() + (azVar.mo22140f() / 2);
        } else {
            i = azVar.mo22142e() / 2;
        }
        return a - i;
    }

    /* renamed from: c */
    private OrientationHelper m3543c(RecyclerView.AbstractC0658i iVar) {
        if (this.f23372b == null) {
            this.f23372b = OrientationHelper.m22150b(iVar);
        }
        return this.f23372b;
    }

    /* renamed from: d */
    private OrientationHelper m3542d(RecyclerView.AbstractC0658i iVar) {
        if (this.f23373c == null) {
            this.f23373c = OrientationHelper.m22153a(iVar);
        }
        return this.f23373c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public int[] m3550a(RecyclerView.AbstractC0658i iVar, View view) {
        int[] iArr = new int[2];
        if (iVar.canScrollHorizontally()) {
            iArr[0] = m3549a(iVar, view, m3542d(iVar));
        } else {
            iArr[0] = 0;
        }
        if (iVar.canScrollVertically()) {
            iArr[1] = m3549a(iVar, view, m3543c(iVar));
        } else {
            iArr[1] = 0;
        }
        return iArr;
    }
}
