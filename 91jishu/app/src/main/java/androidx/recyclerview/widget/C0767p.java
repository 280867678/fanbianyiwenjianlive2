package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;

/* renamed from: androidx.recyclerview.widget.p */
/* loaded from: classes.dex */
public class C0767p extends AbstractC0773t {

    /* renamed from: d */
    private AbstractC0764o f3855d;

    /* renamed from: e */
    private AbstractC0764o f3856e;

    /* renamed from: androidx.recyclerview.widget.p$a */
    /* loaded from: classes.dex */
    class C0768a extends C0760l {
        C0768a(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.C0760l, androidx.recyclerview.widget.RecyclerView.AbstractC0703z
        /* renamed from: o */
        protected void mo23127o(View view, RecyclerView.C0669a0 c0669a0, RecyclerView.AbstractC0703z.C0704a c0704a) {
            C0767p c0767p = C0767p.this;
            int[] mo23090c = c0767p.mo23090c(c0767p.f3863a.getLayoutManager(), view);
            int i = mo23090c[0];
            int i2 = mo23090c[1];
            int m23164w = m23164w(Math.max(Math.abs(i), Math.abs(i2)));
            if (m23164w > 0) {
                c0704a.m23455d(i, i2, m23164w, this.f3844j);
            }
        }

        @Override // androidx.recyclerview.widget.C0760l
        /* renamed from: v */
        protected float mo9684v(DisplayMetrics displayMetrics) {
            return 100.0f / displayMetrics.densityDpi;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.recyclerview.widget.C0760l
        /* renamed from: x */
        public int mo23126x(int i) {
            return Math.min(100, super.mo23126x(i));
        }
    }

    /* renamed from: k */
    private int m23134k(View view, AbstractC0764o abstractC0764o) {
        return (abstractC0764o.mo23145g(view) + (abstractC0764o.mo23147e(view) / 2)) - (abstractC0764o.mo23139m() + (abstractC0764o.mo23138n() / 2));
    }

    /* renamed from: l */
    private View m23133l(RecyclerView.LayoutManager layoutManager, AbstractC0764o abstractC0764o) {
        int m23638U = layoutManager.m23638U();
        View view = null;
        if (m23638U == 0) {
            return null;
        }
        int mo23139m = abstractC0764o.mo23139m() + (abstractC0764o.mo23138n() / 2);
        int i = SubsamplingScaleImageView.TILE_SIZE_AUTO;
        for (int i2 = 0; i2 < m23638U; i2++) {
            View m23639T = layoutManager.m23639T(i2);
            int abs = Math.abs((abstractC0764o.mo23145g(m23639T) + (abstractC0764o.mo23147e(m23639T) / 2)) - mo23139m);
            if (abs < i) {
                view = m23639T;
                i = abs;
            }
        }
        return view;
    }

    /* renamed from: m */
    private AbstractC0764o m23132m(RecyclerView.LayoutManager layoutManager) {
        AbstractC0764o abstractC0764o = this.f3856e;
        if (abstractC0764o == null || abstractC0764o.f3852a != layoutManager) {
            this.f3856e = AbstractC0764o.m23153a(layoutManager);
        }
        return this.f3856e;
    }

    /* renamed from: n */
    private AbstractC0764o m23131n(RecyclerView.LayoutManager layoutManager) {
        if (layoutManager.mo5270w()) {
            return m23130o(layoutManager);
        }
        if (!layoutManager.mo5292v()) {
            return null;
        }
        return m23132m(layoutManager);
    }

    /* renamed from: o */
    private AbstractC0764o m23130o(RecyclerView.LayoutManager layoutManager) {
        AbstractC0764o abstractC0764o = this.f3855d;
        if (abstractC0764o == null || abstractC0764o.f3852a != layoutManager) {
            this.f3855d = AbstractC0764o.m23151c(layoutManager);
        }
        return this.f3855d;
    }

    /* renamed from: p */
    private boolean m23129p(RecyclerView.LayoutManager layoutManager, int i, int i2) {
        return layoutManager.mo5292v() ? i > 0 : i2 > 0;
    }

    /* renamed from: q */
    private boolean m23128q(RecyclerView.LayoutManager layoutManager) {
        PointF mo10702a;
        int m23615j0 = layoutManager.m23615j0();
        if (!(layoutManager instanceof RecyclerView.AbstractC0703z.AbstractC0705b) || (mo10702a = ((RecyclerView.AbstractC0703z.AbstractC0705b) layoutManager).mo10702a(m23615j0 - 1)) == null) {
            return false;
        }
        return mo10702a.x < 0.0f || mo10702a.y < 0.0f;
    }

    @Override // androidx.recyclerview.widget.AbstractC0773t
    /* renamed from: c */
    public int[] mo23090c(RecyclerView.LayoutManager layoutManager, View view) {
        int[] iArr = new int[2];
        if (layoutManager.mo5292v()) {
            iArr[0] = m23134k(view, m23132m(layoutManager));
        } else {
            iArr[0] = 0;
        }
        if (layoutManager.mo5270w()) {
            iArr[1] = m23134k(view, m23130o(layoutManager));
        } else {
            iArr[1] = 0;
        }
        return iArr;
    }

    @Override // androidx.recyclerview.widget.AbstractC0773t
    /* renamed from: d */
    protected RecyclerView.AbstractC0703z mo23089d(RecyclerView.LayoutManager layoutManager) {
        if (!(layoutManager instanceof RecyclerView.AbstractC0703z.AbstractC0705b)) {
            return null;
        }
        return new C0768a(this.f3863a.getContext());
    }

    @Override // androidx.recyclerview.widget.AbstractC0773t
    /* renamed from: f */
    public View mo22777f(RecyclerView.LayoutManager layoutManager) {
        AbstractC0764o m23132m;
        if (layoutManager.mo5270w()) {
            m23132m = m23130o(layoutManager);
        } else if (!layoutManager.mo5292v()) {
            return null;
        } else {
            m23132m = m23132m(layoutManager);
        }
        return m23133l(layoutManager, m23132m);
    }

    @Override // androidx.recyclerview.widget.AbstractC0773t
    /* renamed from: g */
    public int mo23087g(RecyclerView.LayoutManager layoutManager, int i, int i2) {
        AbstractC0764o m23131n;
        int m23615j0 = layoutManager.m23615j0();
        if (m23615j0 == 0 || (m23131n = m23131n(layoutManager)) == null) {
            return -1;
        }
        int i3 = Integer.MIN_VALUE;
        int i4 = SubsamplingScaleImageView.TILE_SIZE_AUTO;
        int m23638U = layoutManager.m23638U();
        View view = null;
        View view2 = null;
        for (int i5 = 0; i5 < m23638U; i5++) {
            View m23639T = layoutManager.m23639T(i5);
            if (m23639T != null) {
                int m23134k = m23134k(m23639T, m23131n);
                if (m23134k <= 0 && m23134k > i3) {
                    view2 = m23639T;
                    i3 = m23134k;
                }
                if (m23134k >= 0 && m23134k < i4) {
                    view = m23639T;
                    i4 = m23134k;
                }
            }
        }
        boolean m23129p = m23129p(layoutManager, i, i2);
        if (m23129p && view != null) {
            return layoutManager.m23605o0(view);
        }
        if (!m23129p && view2 != null) {
            return layoutManager.m23605o0(view2);
        }
        if (m23129p) {
            view = view2;
        }
        if (view == null) {
            return -1;
        }
        int m23605o0 = layoutManager.m23605o0(view) + (m23128q(layoutManager) == m23129p ? -1 : 1);
        if (m23605o0 >= 0 && m23605o0 < m23615j0) {
            return m23605o0;
        }
        return -1;
    }
}
