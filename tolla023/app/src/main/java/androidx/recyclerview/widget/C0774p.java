package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;

/* renamed from: androidx.recyclerview.widget.p */
/* loaded from: classes.dex */
public class C0774p extends AbstractC0780t {

    /* renamed from: d */
    private AbstractC0771o f3900d;

    /* renamed from: e */
    private AbstractC0771o f3901e;

    /* renamed from: androidx.recyclerview.widget.p$a */
    /* loaded from: classes.dex */
    class C0775a extends C0767l {
        C0775a(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.C0767l, androidx.recyclerview.widget.RecyclerView.AbstractC0703z
        /* renamed from: o */
        protected void mo24129o(View view, RecyclerView.C0669a0 c0669a0, RecyclerView.AbstractC0703z.C0704a c0704a) {
            C0774p c0774p = C0774p.this;
            int[] mo24092c = c0774p.mo24092c(c0774p.f3908a.getLayoutManager(), view);
            int i = mo24092c[0];
            int i2 = mo24092c[1];
            int m24166w = m24166w(Math.max(Math.abs(i), Math.abs(i2)));
            if (m24166w > 0) {
                c0704a.m24489d(i, i2, m24166w, this.f3889j);
            }
        }

        @Override // androidx.recyclerview.widget.C0767l
        /* renamed from: v */
        protected float mo10594v(DisplayMetrics displayMetrics) {
            return 100.0f / displayMetrics.densityDpi;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.recyclerview.widget.C0767l
        /* renamed from: x */
        public int mo24128x(int i) {
            return Math.min(100, super.mo24128x(i));
        }
    }

    /* renamed from: k */
    private int m24136k(View view, AbstractC0771o abstractC0771o) {
        return (abstractC0771o.mo24147g(view) + (abstractC0771o.mo24149e(view) / 2)) - (abstractC0771o.mo24141m() + (abstractC0771o.mo24140n() / 2));
    }

    /* renamed from: l */
    private View m24135l(RecyclerView.LayoutManager layoutManager, AbstractC0771o abstractC0771o) {
        int m24672U = layoutManager.m24672U();
        View view = null;
        if (m24672U == 0) {
            return null;
        }
        int mo24141m = abstractC0771o.mo24141m() + (abstractC0771o.mo24140n() / 2);
        int i = SubsamplingScaleImageView.TILE_SIZE_AUTO;
        for (int i2 = 0; i2 < m24672U; i2++) {
            View m24673T = layoutManager.m24673T(i2);
            int abs = Math.abs((abstractC0771o.mo24147g(m24673T) + (abstractC0771o.mo24149e(m24673T) / 2)) - mo24141m);
            if (abs < i) {
                view = m24673T;
                i = abs;
            }
        }
        return view;
    }

    /* renamed from: m */
    private AbstractC0771o m24134m(RecyclerView.LayoutManager layoutManager) {
        AbstractC0771o abstractC0771o = this.f3901e;
        if (abstractC0771o == null || abstractC0771o.f3897a != layoutManager) {
            this.f3901e = AbstractC0771o.m24155a(layoutManager);
        }
        return this.f3901e;
    }

    /* renamed from: n */
    private AbstractC0771o m24133n(RecyclerView.LayoutManager layoutManager) {
        if (layoutManager.mo5400w()) {
            return m24132o(layoutManager);
        }
        if (!layoutManager.mo5423v()) {
            return null;
        }
        return m24134m(layoutManager);
    }

    /* renamed from: o */
    private AbstractC0771o m24132o(RecyclerView.LayoutManager layoutManager) {
        AbstractC0771o abstractC0771o = this.f3900d;
        if (abstractC0771o == null || abstractC0771o.f3897a != layoutManager) {
            this.f3900d = AbstractC0771o.m24153c(layoutManager);
        }
        return this.f3900d;
    }

    /* renamed from: p */
    private boolean m24131p(RecyclerView.LayoutManager layoutManager, int i, int i2) {
        return layoutManager.mo5423v() ? i > 0 : i2 > 0;
    }

    /* renamed from: q */
    private boolean m24130q(RecyclerView.LayoutManager layoutManager) {
        PointF mo11612a;
        int m24649j0 = layoutManager.m24649j0();
        if (!(layoutManager instanceof RecyclerView.AbstractC0703z.AbstractC0705b) || (mo11612a = ((RecyclerView.AbstractC0703z.AbstractC0705b) layoutManager).mo11612a(m24649j0 - 1)) == null) {
            return false;
        }
        return mo11612a.x < 0.0f || mo11612a.y < 0.0f;
    }

    @Override // androidx.recyclerview.widget.AbstractC0780t
    /* renamed from: c */
    public int[] mo24092c(RecyclerView.LayoutManager layoutManager, View view) {
        int[] iArr = new int[2];
        if (layoutManager.mo5423v()) {
            iArr[0] = m24136k(view, m24134m(layoutManager));
        } else {
            iArr[0] = 0;
        }
        if (layoutManager.mo5400w()) {
            iArr[1] = m24136k(view, m24132o(layoutManager));
        } else {
            iArr[1] = 0;
        }
        return iArr;
    }

    @Override // androidx.recyclerview.widget.AbstractC0780t
    /* renamed from: d */
    protected RecyclerView.AbstractC0703z mo24091d(RecyclerView.LayoutManager layoutManager) {
        if (!(layoutManager instanceof RecyclerView.AbstractC0703z.AbstractC0705b)) {
            return null;
        }
        return new C0775a(this.f3908a.getContext());
    }

    @Override // androidx.recyclerview.widget.AbstractC0780t
    /* renamed from: f */
    public View mo23822f(RecyclerView.LayoutManager layoutManager) {
        AbstractC0771o m24134m;
        if (layoutManager.mo5400w()) {
            m24134m = m24132o(layoutManager);
        } else if (!layoutManager.mo5423v()) {
            return null;
        } else {
            m24134m = m24134m(layoutManager);
        }
        return m24135l(layoutManager, m24134m);
    }

    @Override // androidx.recyclerview.widget.AbstractC0780t
    /* renamed from: g */
    public int mo24089g(RecyclerView.LayoutManager layoutManager, int i, int i2) {
        AbstractC0771o m24133n;
        int m24649j0 = layoutManager.m24649j0();
        if (m24649j0 == 0 || (m24133n = m24133n(layoutManager)) == null) {
            return -1;
        }
        int i3 = Integer.MIN_VALUE;
        int i4 = SubsamplingScaleImageView.TILE_SIZE_AUTO;
        int m24672U = layoutManager.m24672U();
        View view = null;
        View view2 = null;
        for (int i5 = 0; i5 < m24672U; i5++) {
            View m24673T = layoutManager.m24673T(i5);
            if (m24673T != null) {
                int m24136k = m24136k(m24673T, m24133n);
                if (m24136k <= 0 && m24136k > i3) {
                    view2 = m24673T;
                    i3 = m24136k;
                }
                if (m24136k >= 0 && m24136k < i4) {
                    view = m24673T;
                    i4 = m24136k;
                }
            }
        }
        boolean m24131p = m24131p(layoutManager, i, i2);
        if (m24131p && view != null) {
            return layoutManager.m24639o0(view);
        }
        if (!m24131p && view2 != null) {
            return layoutManager.m24639o0(view2);
        }
        if (m24131p) {
            view = view2;
        }
        if (view == null) {
            return -1;
        }
        int m24639o0 = layoutManager.m24639o0(view) + (m24130q(layoutManager) == m24131p ? -1 : 1);
        if (m24639o0 >= 0 && m24639o0 < m24649j0) {
            return m24639o0;
        }
        return -1;
    }
}
