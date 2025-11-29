package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;

/* renamed from: androidx.recyclerview.widget.p */
/* loaded from: classes.dex */
public class C0750p extends AbstractC0756t {

    /* renamed from: d */
    private AbstractC0747o f3849d;

    /* renamed from: e */
    private AbstractC0747o f3850e;

    /* renamed from: androidx.recyclerview.widget.p$a */
    /* loaded from: classes.dex */
    class C0751a extends C0743l {
        C0751a(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.C0743l, androidx.recyclerview.widget.RecyclerView.AbstractC0686z
        /* renamed from: o */
        protected void mo4270o(View view, RecyclerView.C0652a0 c0652a0, RecyclerView.AbstractC0686z.C0687a c0687a) {
            C0750p c0750p = C0750p.this;
            int[] mo4548c = c0750p.mo4548c(c0750p.f3857a.getLayoutManager(), view);
            int i = mo4548c[0];
            int i2 = mo4548c[1];
            int mo4526w = mo4526w(Math.max(Math.abs(i), Math.abs(i2)));
            if (mo4526w > 0) {
                c0687a.mo4277d(i, i2, mo4526w, this.f3838j);
            }
        }

        @Override // androidx.recyclerview.widget.C0743l
        /* renamed from: v */
        protected float mo4525v(DisplayMetrics displayMetrics) {
            return 100.0f / displayMetrics.densityDpi;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.recyclerview.widget.C0743l
        /* renamed from: x */
        public int mo4527x(int i) {
            return Math.min(100, super.mo4527x(i));
        }
    }

    /* renamed from: k */
    private int m4358k(View view, AbstractC0747o abstractC0747o) {
        return (abstractC0747o.mo4535g(view) + (abstractC0747o.mo4533e(view) / 2)) - (abstractC0747o.mo4541m() + (abstractC0747o.mo4542n() / 2));
    }

    /* renamed from: l */
    private View m4359l(RecyclerView.LayoutManager layoutManager, AbstractC0747o abstractC0747o) {
        int mo3956U = layoutManager.mo3956U();
        View view = null;
        if (mo3956U == 0) {
            return null;
        }
        int mo4541m = abstractC0747o.mo4541m() + (abstractC0747o.mo4542n() / 2);
        int i = SubsamplingScaleImageView.TILE_SIZE_AUTO;
        for (int i2 = 0; i2 < mo3956U; i2++) {
            View mo3955T = layoutManager.mo3955T(i2);
            int abs = Math.abs((abstractC0747o.mo4535g(mo3955T) + (abstractC0747o.mo4533e(mo3955T) / 2)) - mo4541m);
            if (abs < i) {
                view = mo3955T;
                i = abs;
            }
        }
        return view;
    }

    /* renamed from: m */
    private AbstractC0747o m4360m(RecyclerView.LayoutManager layoutManager) {
        AbstractC0747o abstractC0747o = this.f3850e;
        if (abstractC0747o == null || abstractC0747o.f3846a != layoutManager) {
            this.f3850e = AbstractC0747o.m4311a(layoutManager);
        }
        return this.f3850e;
    }

    /* renamed from: n */
    private AbstractC0747o m4361n(RecyclerView.LayoutManager layoutManager) {
        if (layoutManager.mo3722w()) {
            return m4362o(layoutManager);
        }
        if (!layoutManager.mo3721v()) {
            return null;
        }
        return m4360m(layoutManager);
    }

    /* renamed from: o */
    private AbstractC0747o m4362o(RecyclerView.LayoutManager layoutManager) {
        AbstractC0747o abstractC0747o = this.f3849d;
        if (abstractC0747o == null || abstractC0747o.f3846a != layoutManager) {
            this.f3849d = AbstractC0747o.m4313c(layoutManager);
        }
        return this.f3849d;
    }

    /* renamed from: p */
    private boolean m4363p(RecyclerView.LayoutManager layoutManager, int i, int i2) {
        return layoutManager.mo3721v() ? i > 0 : i2 > 0;
    }

    /* renamed from: q */
    private boolean m4364q(RecyclerView.LayoutManager layoutManager) {
        PointF mo3704a;
        int mo3983j0 = layoutManager.mo3983j0();
        if (!(layoutManager instanceof RecyclerView.AbstractC0686z.AbstractC0688b) || (mo3704a = ((RecyclerView.AbstractC0686z.AbstractC0688b) layoutManager).mo3704a(mo3983j0 - 1)) == null) {
            return false;
        }
        return mo3704a.x < 0.0f || mo3704a.y < 0.0f;
    }

    @Override // androidx.recyclerview.widget.AbstractC0756t
    /* renamed from: c */
    public int[] mo4548c(RecyclerView.LayoutManager layoutManager, View view) {
        int[] iArr = new int[2];
        if (layoutManager.mo3721v()) {
            iArr[0] = m4358k(view, m4360m(layoutManager));
        } else {
            iArr[0] = 0;
        }
        if (layoutManager.mo3722w()) {
            iArr[1] = m4358k(view, m4362o(layoutManager));
        } else {
            iArr[1] = 0;
        }
        return iArr;
    }

    @Override // androidx.recyclerview.widget.AbstractC0756t
    /* renamed from: d */
    protected RecyclerView.AbstractC0686z mo4549d(RecyclerView.LayoutManager layoutManager) {
        if (!(layoutManager instanceof RecyclerView.AbstractC0686z.AbstractC0688b)) {
            return null;
        }
        return new C0751a(this.f3857a.getContext());
    }

    @Override // androidx.recyclerview.widget.AbstractC0756t
    /* renamed from: f */
    public View mo4550f(RecyclerView.LayoutManager layoutManager) {
        AbstractC0747o m4360m;
        if (layoutManager.mo3722w()) {
            m4360m = m4362o(layoutManager);
        } else if (!layoutManager.mo3721v()) {
            return null;
        } else {
            m4360m = m4360m(layoutManager);
        }
        return m4359l(layoutManager, m4360m);
    }

    @Override // androidx.recyclerview.widget.AbstractC0756t
    /* renamed from: g */
    public int mo4551g(RecyclerView.LayoutManager layoutManager, int i, int i2) {
        AbstractC0747o m4361n;
        int mo3983j0 = layoutManager.mo3983j0();
        if (mo3983j0 == 0 || (m4361n = m4361n(layoutManager)) == null) {
            return -1;
        }
        int i3 = Integer.MIN_VALUE;
        int i4 = SubsamplingScaleImageView.TILE_SIZE_AUTO;
        int mo3956U = layoutManager.mo3956U();
        View view = null;
        View view2 = null;
        for (int i5 = 0; i5 < mo3956U; i5++) {
            View mo3955T = layoutManager.mo3955T(i5);
            if (mo3955T != null) {
                int m4358k = m4358k(mo3955T, m4361n);
                if (m4358k <= 0 && m4358k > i3) {
                    view2 = mo3955T;
                    i3 = m4358k;
                }
                if (m4358k >= 0 && m4358k < i4) {
                    view = mo3955T;
                    i4 = m4358k;
                }
            }
        }
        boolean m4363p = m4363p(layoutManager, i, i2);
        if (m4363p && view != null) {
            return layoutManager.mo3994o0(view);
        }
        if (!m4363p && view2 != null) {
            return layoutManager.mo3994o0(view2);
        }
        if (m4363p) {
            view = view2;
        }
        if (view == null) {
            return -1;
        }
        int mo3994o0 = layoutManager.mo3994o0(view) + (m4364q(layoutManager) == m4363p ? -1 : 1);
        if (mo3994o0 >= 0 && mo3994o0 < mo3983j0) {
            return mo3994o0;
        }
        return -1;
    }
}
